package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.ResetPageObject;
import testcomponents.ApplicationTestComponents;

@Log4j2
public class UserProvisionComponent extends SeleniumWebActionManager implements ITestComponent {

	public static LoginPageObject loginPageobject;
	public static ResetPageObject resetPageobject;
	public static DashBoardPageObject dashboardPageobject;
	public static AdministrationPageObjects pageobject;
	public static ITestResultManager testResultManager;
	TestUtility tu = new TestUtility();
	public static ExtentTest extentTest;

	ApplicationTestComponents atc = new ApplicationTestComponents();
	WebDriver driver;

	public UserProvisionComponent(WebDriver driver, ExtentTest extentTest){
		this.driver = driver;
		loginPageobject= new LoginPageObject(driver);
		dashboardPageobject=new DashBoardPageObject(driver);
		pageobject = new AdministrationPageObjects(driver);
		resetPageobject= new ResetPageObject(driver);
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
			extentTest.log(Status.INFO, "Enter the url");
			Allure.step("Enter the url");
			log.info("Enter the url");
			openWebApp(url);
			tu.waitFor(3);
			return true;
		}catch (Exception ex) {
			atc.FailSteps("User is unable to open the application. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n"+"User is to open the application");
			return false;
		}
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
		extentTest.log(Status.INFO, name+":"+text);
		Allure.step(name+":"+text);
		log.info(name+":"+text);
	}

	public void testSSOLogin(String username,String password,String email,String role){
		extentTest.log(Status.INFO, "Click on Sign in With AD button");
		Allure.step("Click on Sign in With AD button");
		log.info("Click on Sign in With AD button");
		Click(loginPageobject.btnSSOLogin);
		microsoftCredentialsValidation(username, password, email);
		try{
			tu.waitUntilVisible(loginPageobject.selectRoleDropdown,30);
			atc.InfoSteps("Select Role");
			selectValueFromDropDown(loginPageobject.selectRoleDropdown, role);
			atc.InfoSteps("Click on submit");
			Click(loginPageobject.btnSubmit);
		}catch (Exception e){
		}
		atc.InfoSteps("Verify whether the Homepage is displayed or not");
		tu.waitUntilVisible(dashboardPageobject.textHomePage,30);
		status=isDisplayed(dashboardPageobject.textHomePage);
		atc.PassSteps("User successfully navigated to Landing screen through SSO Login");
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

	public void microsoftCredentialsValidation(String username,String password,String email){
		tu.waitUntilVisible(loginPageobject.textEmail,30);
		extentTest.log(Status.INFO, "Enter email id");
		Allure.step("Enter email id");
		log.info("Enter email id");
		Input(loginPageobject.textEmail,email);
		extentTest.log(Status.INFO, "Click on Next");
		Allure.step("Click on Next");
		log.info("Click on Next");
		Click(loginPageobject.btnNext);
		try {
			tu.waitUntilVisible(loginPageobject.btnContinue, 45);
		}catch(Exception e){
			getDriver().navigate().refresh();
			tu.waitFor(2);
			tu.waitUntilVisible(loginPageobject.btnContinue, 45);
		}
		extentTest.log(Status.INFO, "Enter uid");
		Allure.step("Enter uid");
		log.info("Enter uid");
		tu.waitFor(10);
		tu.waitUntilVisible(loginPageobject.username,30);
		Input(loginPageobject.username,username);
		extentTest.log(Status.INFO, "Click on Continue");
		Allure.step("Click on Continue");
		log.info("Click on Continue");
		Click(loginPageobject.btnContinue);
		tu.waitUntilVisible(loginPageobject.btnContinue,30);
		extentTest.log(Status.INFO, "Enter password");
		Allure.step("Enter password");
		log.info("Enter password");
		Input(loginPageobject.password,password);
		extentTest.log(Status.INFO, "Click on Continue");
		Allure.step("Click on Continue");
		log.info("Click on Continue");
		Click(loginPageobject.btnContinue);
		tu.waitFor(20);
		tu.waitUntilVisible(loginPageobject.btnNo,50);
		Click(loginPageobject.chkBoxdontShow);
		extentTest.log(Status.INFO, "Click Yes");
		Allure.step("Click Yes");
		log.info("Click Yes");
		try{
			Click(loginPageobject.btnYes);
		}catch(Exception e){
			Click(loginPageobject.btnYes);
		}
		tu.waitFor(3);
	}
}