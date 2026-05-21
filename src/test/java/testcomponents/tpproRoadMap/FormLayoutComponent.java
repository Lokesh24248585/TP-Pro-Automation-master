package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.ResetPageObject;
import testcomponents.ApplicationTestComponents;

import java.util.Date;
import java.util.List;

@Log4j2
public class FormLayoutComponent extends SeleniumWebActionManager implements ITestComponent {
	public static LoginPageObject loginPageobject;
	public static ResetPageObject resetPageobject;
	public static DashBoardPageObject dashboardPageobject;
	public static CreatePageObject createPageobject;
	public static AdministrationPageObjects pageobject;
	public static ITestResultManager testResultManager;
	TestUtility tu = new TestUtility();
	public static ExtentTest extentTest;

	ApplicationTestComponents atc = new ApplicationTestComponents();
	WebDriver driver;

	public FormLayoutComponent(WebDriver driver, ExtentTest extentTest){
		this.driver = driver;
		loginPageobject= new LoginPageObject(driver);
		dashboardPageobject=new DashBoardPageObject(driver);
		createPageobject = new CreatePageObject(driver);
		resetPageobject= new ResetPageObject(driver);
		pageobject=new AdministrationPageObjects(driver);
		this.extentTest =extentTest;
	}

	public ITestResultManager getTestResultManager() {
		return testResultManager;
	}

	public void setTestResultManager(ITestResultManager resultManager) {
		testResultManager = resultManager;
	}

	@Override
	public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
		this.loginPageobject = (LoginPageObject) pageobject;
	}

	public static boolean status = true;

	public boolean testOpenApp(String url) {
		try{
			atc.InfoSteps("Enter the url");
			openWebApp(url);
			tu.waitFor(3);
			return true;
		}catch (Exception ex) {
			atc.FailSteps("User is unable to open the application. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n"+"User is to open the application");
			return false;
		}
	}

	public void validateText(WebElement element,String text,String label){
		System.out.println(element.getText());
		System.out.println(text);
		String text1=element.getText().replaceAll(" ","");
		String text2=text.replaceAll(" ","");
		tu.validateEquals(text1, text2);
		extentTest.log(Status.PASS, label+":"+element.getText());
		Allure.step(label+":"+element.getText(), io.qameta.allure.model.Status.PASSED);
		log.info(label+":"+element.getText());
	}

	public void enterUsername(String username){
		atc.InfoSteps("Enter Username");
		Input(loginPageobject.textUserName, username);
		tu.waitFor(2);
		if(loginPageobject.textUserName.getAttribute("value").contains(username))
			atc.PassSteps("User is able to enter the username successfully");
	}

	public void enterPassword(String password){
		atc.InfoSteps("Enter password");
		Input(loginPageobject.textPassword, password);
		tu.waitFor(2);
		if(loginPageobject.textPassword.getAttribute("value").contains(password))
			atc.PassSteps("User is able to enter the password successfully");
	}

	public boolean testHomePageDisplay() {

		atc.InfoSteps("Click on submit");
		Click(loginPageobject.btnSignIn);
		try{
			tu.waitUntilVisible(loginPageobject.selectRoleDropdown,10);
			selectValueFromDropDown(loginPageobject.selectRoleDropdown, "Admin");
			tu.waitFor(2);
			String updateRole = loginPageobject.selectRoleDropdown.getAttribute("value");
			WebElement selectrole = getDriver().findElement(By.xpath("//select[@id='ddGroupMapping']/option[@value='"+updateRole+"']"));
			String userRole = selectrole.getText();
			System.out.println(userRole);
			if(userRole.equalsIgnoreCase(updateRole)){
				atc.PassSteps(userRole+" is selected");
			}
			atc.InfoSteps("Click on submit");
			Click(loginPageobject.btnSubmit);
		}catch (Exception e){
		}
		atc.InfoSteps("Verify whether the Homepage is displayed or not");
		tu.waitUntilVisible(dashboardPageobject.textHomePage,30);
		status=isDisplayed(dashboardPageobject.textHomePage);
		setData("Username",dashboardPageobject.userAccount.getText());
		Click(dashboardPageobject.userAccount);
		tu.waitUntilVisible(dashboardPageobject.uid,30);
		String uid=dashboardPageobject.uid.getAttribute("value");
		setData("UID",uid);
		return status;
	}

	public void testBtnLogin(){
		atc.InfoSteps("Click on submit");
		Click(loginPageobject.btnSignIn);
		tu.waitFor(3);
	}

	public void microsoftCredentialsValidation(String username,String password,String email){
		tu.waitUntilVisible(loginPageobject.textEmail,30);
		atc.InfoSteps("Enter email id");
		Input(loginPageobject.textEmail,email);
		atc.InfoSteps("Click on Next");
		Click(loginPageobject.btnNext);
		try {
			tu.waitUntilVisible(loginPageobject.btnContinue, 45);
		}catch(Exception e){
			getDriver().navigate().refresh();
			tu.waitFor(2);
			tu.waitUntilVisible(loginPageobject.btnContinue, 45);
		}
		atc.InfoSteps("Enter uid");
		Input(loginPageobject.username,username);
		atc.InfoSteps("Click on Continue");
		Click(loginPageobject.btnContinue);
		tu.waitUntilVisible(loginPageobject.btnContinue,30);
		atc.InfoSteps("Enter password");
		Input(loginPageobject.password,password);
		atc.InfoSteps("Click on Continue");
		Click(loginPageobject.btnContinue);
		tu.waitFor(50);
		tu.waitUntilVisible(loginPageobject.btnNo,50);
		Click(loginPageobject.chkBoxdontShow);
		atc.InfoSteps("Click Yes");
		try{
			Click(loginPageobject.btnYes);
		}catch(Exception e){
			Click(loginPageobject.btnYes);
		}
		tu.waitFor(3);
	}

	public boolean testLoginScreen() {
		try {
			tu.validateElement(loginPageobject.userAuthenticationLabel);
			extentTest.log(Status.PASS, "User Authentication label is displayed");
			Allure.step("User Authentication label is displayed", io.qameta.allure.model.Status.PASSED);
			log.info("User Authentication label is displayed");
			tu.validateElement(loginPageobject.btnSSOLogin);
			extentTest.log(Status.PASS, "Sign in With AD button is displayed");
			Allure.step("Sign in With AD button is displayed", io.qameta.allure.model.Status.PASSED);
			log.info("Sign in With AD button is displayed");
			tu.validateElement(loginPageobject.textUserName);
			extentTest.log(Status.PASS, "Username field is displayed");
			Allure.step("Verify whether Username field is displayed or not", io.qameta.allure.model.Status.PASSED);
			log.info("Verify whether Username field is displayed or not");
			tu.validateElement(loginPageobject.textPassword);
			extentTest.log(Status.PASS, "Password field is displayed");
			Allure.step("Password field is displayed", io.qameta.allure.model.Status.PASSED);
			log.info("Password field is displayed");
	//		tu.validateElement(loginPageobject.selectSystemAccount);
	//		extentTest.log(Status.PASS, "System account field is displayed");
	//		Allure.step("System account field is displayed", io.qameta.allure.model.Status.PASSED);
	//		log.info("System account field is displayed");
			tu.validateElement(loginPageobject.btnSignIn);
			extentTest.log(Status.PASS, "Sign in button is displayed");
			Allure.step("Sign in button is displayed", io.qameta.allure.model.Status.PASSED);
			log.info("Sign in button is displayed");
			return isDisplayed(loginPageobject.loginPage);
		}catch (Exception ex) {
			extentTest.log(Status.FAIL, "All the fields of Login screen are not loaded. Exception : " + ex.getMessage());
			Allure.step("All the fields of Login screen are not loaded. Exception : " + ex.getMessage(),io.qameta.allure.model.Status.FAILED);
			log.info(ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n"+"All the fields of Login screen are not loaded");
			return false;
		}
	}

	public void setData(String name,String text){
		TestUtility.setPropertyFileData(name,text);
		atc.InfoSteps(name+":"+text);
		Allure.step(name+":"+text);
		log.info(name+":"+text);
	}

	public void testSSOLogin(String username,String password,String email){
		atc.InfoSteps("Click on Sign in With AD button");
		Click(loginPageobject.btnSSOLogin);
		microsoftCredentialsValidation(username, password, email);
		try{
			tu.waitUntilVisible(loginPageobject.selectRoleDropdown,30);
			atc.PassSteps("User is navigated to role selection screen successfully");
		}catch (Exception e){
		}
	}

	public void getRoles() {
		tu.waitUntilVisible(loginPageobject.selectRoleDropdown,30);
		Select selectControl = new Select(loginPageobject.selectRoleDropdown);
		List<WebElement> statusOptions = selectControl.getOptions();
		for(WebElement statusOption : statusOptions){
			atc.InfoSteps(statusOption.getText());
		}
		atc.PassSteps("The available roles are displayed");
	}

	public void selectRole(String role) {
		tu.waitUntilVisible(loginPageobject.selectRoleDropdown,30);
		atc.PassSteps("User is navigated to role selection screen successfully");
		atc.InfoSteps("Select Role");
		selectValueFromDropDown(loginPageobject.selectRoleDropdown, role);
		tu.waitFor(2);
		String updateRole = loginPageobject.selectRoleDropdown.getAttribute("value");
		WebElement selectrole = getDriver().findElement(By.xpath("//select[@id='ddGroupMapping']/option[@value='"+updateRole+"']"));
		String userRole = selectrole.getText();
		System.out.println(userRole);
		if(userRole.equalsIgnoreCase(updateRole)){
			atc.PassSteps(userRole+" is selected");
		}
		atc.InfoSteps("Click on submit");
		Click(loginPageobject.btnSubmit);
		tu.waitUntilVisible(dashboardPageobject.textHomePage,30);
	}

	public void navigateToHomePage(){
		atc.InfoSteps("Verify whether the Homepage is displayed or not");
		tu.waitUntilVisible(dashboardPageobject.textHomePage,30);
		status=isDisplayed(dashboardPageobject.textHomePage);
		setData("Username",dashboardPageobject.userAccount.getText());
		Click(dashboardPageobject.userAccount);
		tu.waitUntilVisible(dashboardPageobject.uid,30);
		String uid=dashboardPageobject.uid.getAttribute("value");
		setData("UID",uid);
		atc.PassSteps("User successfully navigated to Landing screen through SSO Login");
	}

	public void navigateToCreateNewTask() {
		tu.waitFor(5);
		atc.InfoSteps("Click on My Tasks");
		Click(dashboardPageobject.lnkMyTasks);
		tu.waitUntilClickable(dashboardPageobject.lnkCreateTask,10);
		extentTest.log(Status.PASS, "Create New Task menu is displayed");
		atc.InfoSteps("Click on Create Task");
		Click(dashboardPageobject.lnkCreateTask);
		TestUtility.scrollTo(createPageobject.btnCreateTask,getDriver());
		tu.waitUntilVisible(createPageobject.btnCreateTask,25);
		atc.PassSteps("Create new Task Screen is displayed");
	}

	public void selectWorkgroup(String workgroup) {
		atc.InfoSteps( "Click on Workgroup");
		Click(createPageobject.elementWorkgroup);
		tu.waitFor(1);
		WebElement selectWorkgroup=getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroup+"')]"));
		atc.InfoSteps("Select  Workgroup");
		Click(selectWorkgroup);
		tu.waitFor(2);
		if(createPageobject.elementWorkgroup.getText().contains(workgroup)){
			atc.PassSteps("User successfully selected the workgroup");
		}
	}

	public void selecttaskType(String taskType) {
		tu.waitFor(5);
		tu.waitUntilVisible(createPageobject.taskType, 120);
		tu.mousehoverwithElement(createPageobject.taskType);
		atc.InfoSteps("Click on Task type");
		Click(createPageobject.taskType);
		tu.waitFor(1);
		WebElement selectTaskType = getDriver().findElement(By.xpath("//label[contains(text(),'"+taskType+"')]"));
		atc.InfoSteps("Select Task type");
		tu.waitFor(2);
		Click(selectTaskType);
		tu.waitFor(2);
		if(createPageobject.taskType.getText().contains(taskType)){
			atc.PassSteps("User successfully selected the taskType");
		}
	}

	public void customFields(String location,String type,String category) {
		atc.InfoSteps("Enter Requestor Office Location");
		Input(createPageobject.requestorOfficeLocation, location);
		if (createPageobject.requestorOfficeLocation.getAttribute("value").contains(location)) {
			atc.InfoSteps("User successfully entered the location");
		} else {
			Assert.fail("Unable to enter Requestor Office Location");
		}
		atc.InfoSteps("Enter Request Type");
		Input(createPageobject.requestType, type);
		if (createPageobject.requestType.getAttribute("value").contains(type)) {
			atc.InfoSteps("User successfully entered the Request Type");
		} else {
			Assert.fail("Unable to enter Request Type");
		}
		atc.InfoSteps("Enter Request Category");
		Input(createPageobject.requestCategory, category);
		if (createPageobject.requestCategory.getAttribute("value").contains(category)) {
			atc.InfoSteps("User successfully entered the Request Category");
		} else {
			Assert.fail("Unable to enter Request Category");
		}
		atc.PassSteps("User is able to edit the custom fields");
	}

	public void systemFields(String clientEmail, String clientID, String clientName) {
		atc.InfoSteps("Enter client ID");
		Input(createPageobject.clientId, clientID);
		if (createPageobject.clientId.getAttribute("value").contains(clientID)) {
			atc.InfoSteps("User successfully entered the client ID");
		} else {
			Assert.fail("Unable to enter client ID");
		}
		atc.InfoSteps("Enter client Name");
		Input(createPageobject.clientName, clientName);
		if (createPageobject.clientName.getAttribute("value").contains(clientName)) {
			atc.InfoSteps("User successfully entered the client Name");
		} else {
			Assert.fail("Unable to enter client Name");
		}
		atc.InfoSteps("Enter client Email");
		Input(createPageobject.clientEmail, clientEmail);
		if (createPageobject.clientEmail.getAttribute("value").contains(clientEmail)) {
			atc.InfoSteps("User successfully entered the client Email");
		} else {
			Assert.fail("Unable to enter client Email");
		}
		atc.PassSteps("User is able to edit the system fields");
	}

	public void testReLogin(String username,String password,String email) {
		testLoginScreen();
		try {
			testSSOLogin(username, password, email);
		}catch(Exception e){
		}
	}

	public void navigateToAdministration() {
		TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
		tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
		tu.waitFor(2);
		atc.InfoSteps("Click on Administration");
		tu.waitUntilVisible(pageobject.lnkAdministration, 15);
		Click(pageobject.lnkAdministration);
		tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 15);
		atc.PassSteps("User is on administration page");
	}

	public void manageCustomFields() {
		atc.InfoSteps("Click on Manage Fields");
		TestUtility.scrollTo(pageobject.lnkManageFields, getDriver());
		Click(pageobject.lnkManageFields);
		tu.waitFor(1);
		atc.InfoSteps("Click on Manage Custom Fields");
		tu.waitUntilVisible(pageobject.lnkManageCustomFields, 10);
		Click(pageobject.lnkManageCustomFields);
		tu.waitFor(1);
		tu.waitUntilVisible( pageobject.btnAddCustomControl, 10);
		atc.PassSteps("User is on Manage Custom Fields page");
	}

	public void navigateToAddcustomFieldPage(){
		TestUtility.scrollTo(pageobject.btnAddCustomControl, getDriver());
		tu.waitFor(2);
		atc.InfoSteps("Click on button AddCustomControl");
		Click(pageobject.btnAddCustomControl);
		tu.waitUntilVisible(pageobject.txtControlName, 10);
		atc.PassSteps("User is on Add custom field page");
	}

	public boolean handlingAlert(String expectText) {
		Alert alert = driver.switchTo().alert();
		boolean status = false;
		// Capturing alert message.
		String alertMessage = driver.switchTo().alert().getText().toUpperCase();
		System.out.println(alertMessage);
		if (alertMessage.contains(expectText.toUpperCase())) {
			alert.accept();
			status = true;
		}
		return status;
	}

	public void addCustomField(String workgroup,String controlType,String controlname,String description,String createdMsg,String existedMsg) {
		atc.InfoSteps("Select workgroup");
		Click(pageobject.selectWorkGroupForCustomField);
		tu.waitFor(1);
		WebElement wg= getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroup+"')]"));
		Click(wg);
		tu.waitFor(1);
		Click(pageobject.selectWorkGroupForCustomField);
		atc.InfoSteps("Select control type");
		Click(pageobject.selectControlType);
		tu.waitFor(1);
		WebElement ctrlType= getDriver().findElement(By.xpath("//label[contains(text(),'"+controlType+"')]"));
		Click(ctrlType);
		tu.waitFor(1);
		atc.InfoSteps("Enter control name");
		Input(pageobject.txtControlName, controlname);
		tu.waitFor(5);
		atc.InfoSteps("Enter description");
		Input(pageobject.description, description);
		tu.waitFor(5);
		try{
			tu.waitUntilVisible(pageobject.controlValue,5);
			Input(pageobject.controlValue,"1");
			atc.InfoSteps("Click on Add");
			Click(pageobject.btnAdd);
		}catch(Exception e){
		}
		atc.InfoSteps("Click on Save");
		Click(pageobject.btnSave);
		try{
			tu.waitFor(2);
			Alert alert = driver.switchTo().alert();
			boolean status = false;
			// Capturing alert message.
			String alertMessage = driver.switchTo().alert().getText().toUpperCase();
			System.out.println(alertMessage);
			if (alertMessage.equalsIgnoreCase(createdMsg.toUpperCase())) {
				alert.accept();
				atc.PassSteps("New control created successfully");
			}else{
				atc.InfoSteps("Control already exists");
				tu.waitFor(1);
				Click(pageobject.lnkBack);
			}
		}catch(Exception e){
		}
		tu.waitUntilVisible(pageobject.btnAddCustomControl,15);
	}
	static String  curmonth;
	static String  curday;
	static String  curyear;
	public void getTodaysDate(){
		Date date = new Date();
		String date1 = String.valueOf(date);
		String tokens[] = date1.split(" ");
		String curday1 = tokens[2];
		curmonth = tokens[1];
		curyear = tokens[5];
		if (Integer.parseInt(curday1) < 10) {
			curday = curday1.replaceAll("0", "");
		} else {
			curday = curday1;
		}
	}

	public void newCustomFieldDisplay(String workgroup,String controlType,String controlName,String description,String createdMsg,String existedMsg) {
		atc.InfoSteps("Search the newly added custom field");
		Input(pageobject.searchbox,controlName);
		tu.waitFor(4);
		try {
			WebElement editAccess = getDriver().findElement(By.xpath("//td[text()='" + controlName + "']/../td[6]//span[contains(text(),'None selected')]"));
			tu.waitUntilVisible(editAccess, 15);
			atc.PassSteps("User edit access is in None");
		}catch(Exception e){
			getTodaysDate();
			String newCtrlName=curday+curmonth+curyear+"_"+controlName+"1";
			navigateToAddcustomFieldPage();
			addCustomField(workgroup,controlType,newCtrlName,description,createdMsg,existedMsg);
			newCustomFieldDisplay(workgroup,controlType,newCtrlName,description,createdMsg,existedMsg);
		}
	}
}