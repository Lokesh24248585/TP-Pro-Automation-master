package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.tpproRoadMap.CustomerPortalPageObject;
import testcomponents.ApplicationTestComponents;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Log4j2
public class CustomerPortalComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static CustomerPortalPageObject customerpo;
    public static AdministrationPageObjects pageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public CustomerPortalComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        loginPageobject = new LoginPageObject(driver);
        customerpo=new CustomerPortalPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        dashboardPageobject=new DashBoardPageObject(driver);
        findTaskPageobject=new FindTasksPageObject(driver);
        taskSummaryPageobject=new TaskSummaryPageObject(driver);
        this.extentTest = extentTest;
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

    public void testLoginPage(String url) {
        atc.InfoSteps("Enter the url");
        openWebApp(url);
        tu.waitFor(3);
        tu.waitUntilVisible(customerpo.lnksignUp,45);
        atc.PassSteps("User is on Customer Portal Login page");
    }

    public void navigateToRegisterPage() {
        atc.InfoSteps("Click on Sign Up link");
        Click(customerpo.lnksignUp);
        tu.waitUntilVisible(customerpo.headingRegister,45);
        atc.PassSteps("User is on register page successfully");
    }

    public void enterCredentialsToRegister(String firstname, String lastname, String email, String password, String confirmPassword) {
        atc.InfoSteps("Enter firstname");
        Input(customerpo.firstname, firstname);
        atc.InfoSteps("Enter lastname");
        Input(customerpo.lastName, lastname);
        atc.InfoSteps("Enter email");
        Input(customerpo.email, email);
        atc.InfoSteps("Enter password");
        Input(customerpo.password, password);
        atc.InfoSteps("Enter confirm password");
        Input(customerpo.confirmPassword, confirmPassword);
        atc.InfoSteps("Click on sign up");
        Click(customerpo.btnSignUp);
        atc.PassSteps("User entered the details successfully");
    }

    public void testmessageUserCreation() {
        try{
            tu.waitUntilVisible(customerpo.msgUserRegistered,15);
            atc.PassSteps("User is successfully created");
        }catch(Exception e){
            atc.InfoSteps("Given user is already registered.Kindly check");
            Click(customerpo.btnCancel);
        }
    }

    public void testErrormsg() {
        tu.waitUntilVisible(customerpo.msgUserExists,25);
        atc.PassSteps("User already exists");
        Click(customerpo.btnCancel);
    }

    public void testLoginScreen(){
        atc.InfoSteps("Email is displayed");
        tu.waitUntilVisible(customerpo.email,10);
        atc.InfoSteps("Password is displayed");
        tu.waitUntilVisible(customerpo.password,10);
        atc.InfoSteps("Sign in is displayed");
        tu.waitUntilVisible(customerpo.btnSignIn,10);
        atc.PassSteps("Login screen is displayed successfully");
    }

    public void validateForgotPassword() {
        tu.waitUntilVisible(customerpo.reset,20);
        atc.PassSteps("Forgot Password-Reset Link is displayed");
    }

    public void navigateToresetPasswordPage() {
        atc.InfoSteps("Click on reset link");
        Click(customerpo.reset);
        tu.waitUntilVisible(customerpo.resetPasswordPage,20);
        atc.PassSteps("User is on reset password page");
    }

    public void validateForgotPasswordPageContents() {
        tu.waitUntilVisible(customerpo.email,10);
        atc.InfoSteps("Email field is displayed");
        tu.waitUntilVisible(customerpo.btnSubmit,10);
        atc.InfoSteps("Submit button is displayed");
        tu.waitUntilVisible(customerpo.btnCancel,10);
        atc.InfoSteps("Cancel button is displayed");
        atc.PassSteps("All the contents of forgot password page are displayed successfully");
    }

    public void enterDetailsToReset(String reset,String email) {
        atc.InfoSteps("Enter email");
        Input(customerpo.email, email);
        if(reset.equalsIgnoreCase("Yes")) {
            atc.InfoSteps("Click on Submit");
            Click(customerpo.btnSubmit);
            tu.waitFor(2);
            try {
                isDisplayed(customerpo.msgReset);
                atc.PassSteps("Confirmation message is displayed");
            }catch (Exception e){
                atc.FailSteps("Check if the user is registered or not");
            }
        }
    }

    public void enterLoginCredentials(String username,String password) {
        atc.InfoSteps("Enter email");
        Input(customerpo.email,username);
        if(customerpo.email.getAttribute("value").equalsIgnoreCase(username)) {
            atc.InfoSteps("Email is entered successfully");
        }
        atc.InfoSteps("Enter password");
        Input(customerpo.password,password);
        if(customerpo.password.getAttribute("value").equalsIgnoreCase(password)) {
            atc.InfoSteps("Password is entered successfully");
        }
        atc.PassSteps("User is able to enter the credentials");
    }

    public void testLogin() {
        atc.InfoSteps("Click on Sign In");
        Click(customerpo.btnSignIn);
        tu.waitUntilVisible(customerpo.logo,45);
    }

    public void navigateToHomePage() {
        tu.waitUntilVisible(customerpo.logo,45);
        tu.waitUntilVisible(customerpo.headingMytask,30);
        atc.PassSteps("User is on Home page and routed to My tasks successfully");
    }

    public void validatebtnCreateTask() {
        tu.waitUntilVisible(customerpo.btnCreateTask,30);
        atc.PassSteps("Create task button is displayed in My tasks screen");
    }

    public void validateMyTaskNode() {
        tu.waitUntilVisible(customerpo.lnkMyTask,30);
        WebElement activeMytask= getDriver().findElement(By.xpath("//span[contains(text(),'My Task')]/../../a[contains(@class,'active')]"));
        tu.waitUntilVisible(activeMytask,15);
        atc.PassSteps("My Tasks node is displayed and is active by default");
    }

    public void validateKnowledgeBaseNode() {
        tu.waitUntilVisible(customerpo.lnkKnowledgeBase,30);
        atc.PassSteps("User is able to see Knowledge base node");
    }

    public void testColumns() {
        tu.waitUntilVisible(customerpo.headingTaskName,10);
        atc.InfoSteps("Task Name column is displayed");
        tu.waitUntilVisible(customerpo.headingWGName,10);
        atc.InfoSteps("Workgroup name column is displayed");
        tu.waitUntilVisible(customerpo.headingTaskSummary,10);
        atc.InfoSteps("Task Summary column is displayed");
        tu.waitUntilVisible(customerpo.headingStatus,10);
        atc.InfoSteps("Status column is displayed");
        tu.waitUntilVisible(customerpo.headingCreation,10);
        atc.InfoSteps("Task Creation Date and Time column is displayed");
        atc.PassSteps("The columns are displayed");
    }

    public void testDataInColumns() {
        try{
            atc.InfoSteps("Check if any tasks are available");
            tu.waitUntilVisible(customerpo.searchResult,10);
            atc.PassSteps("Tasks are displayed");
        }catch(Exception e){
            tu.waitUntilVisible(customerpo.noRecord,10);
            atc.PassSteps("Currently no data available");
        }
    }

    public void validatebtnLogout() {
        atc.InfoSteps("Check if the logout button is displayed or not");
        tu.waitUntilVisible(customerpo.btnLogout,15);
        atc.PassSteps("Logout button is displayed");
    }

    public void testLogout() {
        atc.InfoSteps("Click on Logout");
        Click(customerpo.btnLogout);
        atc.InfoSteps("Check if the user is navigated to Sign In page or not");
        tu.waitUntilVisible(customerpo.btnSignIn,20);
        atc.PassSteps("User logged out and is on Sign In page");
    }

    public boolean verifyEnableOnCustomerPortalCheckBox(String workgroupname,String delmsg) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            tu.waitUntilVisible(pageobject.lnkAdministration, 15);
            Click(pageobject.lnkAdministration);
            extentTest.log(Status.INFO, "Click on Manage WorkGroups");
            Allure.step("Click on Manage WorkGroups");
            log.info("Click on Manage WorkGroups");
            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 15);
            Click(pageobject.lnkManageWorkGroups);
            try {
                atc.InfoSteps("Enter the workgroup name");
                Input(pageobject.txtSearch, workgroupname);
                tu.waitFor(2);
                WebElement wgNameDel = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroupname + "')]/./..//a[@id='btnDelCancel']"));
                Click(wgNameDel);
                String msg = delmsg + workgroupname + "?";
                tu.waitFor(3);
                tu.waitFor(4);
                tu.handlingAlert(msg);
            } catch (Exception e) {
            }
            extentTest.log(Status.INFO, "Click on Add New WorkGroup");
            Allure.step("Click on Add New WorkGroup");
            log.info("Click on Add New WorkGroup");
            tu.waitUntilVisible(pageobject.btnAddWorkGroup, 10);
            Click(pageobject.btnAddWorkGroup);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.txtWorkGroupName, 5);
            extentTest.log(Status.INFO, "Enter WorkGroup name");
            Allure.step("Enter WorkGroup name");
            log.info("Enter WorkGroup name");
            Input(pageobject.txtWorkGroupName, workgroupname);
            tu.waitFor(1);
            atc.InfoSteps("Check if Enable on Customer Portal checkbox is displayed or not");
            isDisplayed(pageobject.btnCustomerPortal);
            atc.PassSteps("Enable on Customer Portal checkbox is displayed");
            return isDisplayed(pageobject.btnCustomerPortal);
        }catch(Exception ex){
            atc.FailSteps("Enable on Customer Portal checkbox is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createWorkGroup(String workgroupname, String workgrplead,String workgrpid,String workgroupCreated,String delmsg){
        try{
            extentTest.log(Status.INFO, "Click on Enable On Customer Portal checkbox");
            Allure.step("Click on Enable On Customer Portal checkbox");
            log.info("Click on Enable On Customer Portal checkbox");
            Click(pageobject.btnCustomerPortal);
            extentTest.log(Status.INFO, "Click on Notify Client checkbox");
            Allure.step("Click on Notify Client checkbox");
            log.info("Click on Notify Client checkbox");
            Click(pageobject.btnNotifyClient);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Enable Notify Client checkbox");
            Allure.step("Click on Enable Notify Client checkbox");
            log.info("Click on Enable Notify Client checkbox");
            Click(pageobject.btnEnableNotifyClient);
            extentTest.log(Status.INFO, "Click on Notify Approver checkbox");
            Allure.step("Click on Notify Approver checkbox");
            log.info("Click on Notify Approver checkbox");
            Click(pageobject.btnNotifyApprover);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Enable Notify Approver checkbox");
            Allure.step("Click on Enable Notify Approver checkbox");
            log.info("Click on Enable Notify Approver checkbox");
            Click(pageobject.btnEnableNotifyApprover);
            extentTest.log(Status.INFO, "Select WorkGroup lead");
            Allure.step("Select WorkGroup lead");
            log.info("Select WorkGroup lead");
            Click(pageobject.selectWorkgroupLead);
            tu.waitFor(1);
            WebElement selectWorkgroupLead = getDriver().findElement(By.xpath("//label[contains(text(),'"+workgrplead+"')]"));
            Click(selectWorkgroupLead);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Enter WorkGroup ID");
            Allure.step("Enter WorkGroup ID");
            log.info("Enter WorkGroup ID");
            tu.waitFor(1);
            Input(pageobject.txtWorkGroupID,workgrpid);
            tu.waitFor(1);
            Input(pageobject.txtDescription,"test");
            tu.waitFor(1);
            atc.InfoSteps("Click on Create");
            Click(pageobject.btnSaveWorkgroup);
            tu.waitFor(5);
            tu.handlingAlert(workgroupCreated);
            tu.waitFor(2);
            return true;
        }catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to create a WorkGroup. Exception : " + ex.getMessage());
            Allure.step("Unable to create a WorkGroup : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public int getUsersCount(){
        tu.waitUntilVisible(customerpo.searchList,45);
        String total = customerpo.searchList.getText();
        String tokens[] = total.split(" ");
        String taskCount = tokens[5].replaceAll(",","");
        int rowCount = Integer.parseInt(taskCount);
        return rowCount;
    }

    public void verifyUsersList() {
        atc.InfoSteps("Check whether manage users screen is displayed");
        tu.waitUntilVisible(customerpo.headingManageUsers,10);
        int users=getUsersCount();
        if(users!=0) {
            atc.InfoSteps("Number of users displayed:" + users);
        }else{
            Assert.fail("Check the users displayed");
        }
        atc.PassSteps("Users are displayed");
    }

    public void searchUserToChangeStatus(String getUser){
        atc.InfoSteps("Search required user");
        Input(customerpo.search,getUser);
        tu.waitFor(2);
        String curStatus = customerpo.userStatus.getText();
        atc.InfoSteps("Click on Actions");
        Click(customerpo.btnAction);
        tu.waitUntilVisible(customerpo.changeStatus,10);
        atc.InfoSteps("Click on Change Status");
        Click(customerpo.changeStatus);
        tu.waitUntilVisible(customerpo.btnSave,10);
    }

    public void verifyUserActivationDeactivation(String getUser) {
        searchUserToChangeStatus(getUser);
        atc.InfoSteps("Check if the user is able to deactivate the account by clicking on checkbox");
        try{
            tu.waitUntilVisible(customerpo.checkedStatus,10);
            atc.InfoSteps("Account is already in activated state");
        }catch(Exception e){
            atc.InfoSteps("Account is in deactivated state");
            atc.InfoSteps("Click on checkbox to activate");
            Click(customerpo.uncheckedStatus);
        }
        atc.InfoSteps("Click on Save");
        Click(customerpo.btnSave);
        tu.waitUntilVisible(customerpo.headingManageUsers,30);
        searchUserToChangeStatus(getUser);
        try{
            tu.waitUntilVisible(customerpo.checkedStatus,10);
            Click(customerpo.checkedStatus);
        }catch(Exception e){
            atc.InfoSteps("Account is already in de-activated state");
        }
        atc.InfoSteps("Click on Save");
        Click(customerpo.btnSave);
        tu.waitUntilVisible(customerpo.headingManageUsers,30);
        atc.PassSteps("User is able to activate/deactivate the account");
    }

    public void testDeactivatedUserLogin() {
        atc.InfoSteps("Click on Sign In");
        Click(customerpo.btnSignIn);
        tu.waitUntilVisible(customerpo.accountvalidationMsg,45);
        atc.PassSteps("Unable to Login and validation message is displayed");
    }

    static String taskId ;

    public boolean taskCreationCustomerPortal(String content, String wrkgrp){
        //Vendor Queries
        customerpo.btnCreateTask.click();
        tu.selectFromDropdownByText(wrkgrp,customerpo.ddlTaskWorkGroupID);
        tu.selectFromDropdownByText("Vendor Queries",customerpo.ddlTaskType);
        customerpo.txtSummary.sendKeys(content);
        customerpo.txtEditor.sendKeys(content);
        customerpo.txtCreateTaskAPI.click();
        tu.waitFor(10);
        String txt = tu.handlingAlertAccept();
        tu.waitFor(5);

        String tokens[]=txt.split(" ");
        taskId=tokens[1];
        //taskId = txt.replaceAll("[^\\d]", "");
        System.out.println(taskId);
        return true;
    }

    public boolean validateTaskIDCreated(){
        customerpo.search.clear();
        customerpo.search.sendKeys(taskId);
        TestUtility.setPropertyFileData("TaskID",taskId);
        tu.waitFor(2);
        tu.waitUntilVisible(customerpo.tableFirstRowTaskID,15);
        Assert.assertEquals(customerpo.tableFirstRowTaskID.getText(), taskId, "Task id is not created");
        return true;
    }

    public boolean validateTaskIDStatusClosed(){
        driver.navigate().refresh();
        tu.waitFor(5);
        customerpo.search.clear();
        customerpo.search.sendKeys(taskId);
        tu.waitFor(4);
        Assert.assertEquals(customerpo.tableFirstRowTaskStatus.getText(), "Closed", "Status is not changed");
        return true;
    }
    public void validateListWorkgroups() {
        atc.InfoSteps("Click on create task button");
        Click(customerpo.btnCreateTask);
        tu.waitUntilVisible(customerpo.headingCreateTask,30);
        Select selectControl = new Select(customerpo.workgroup);
        List<WebElement> wgOptions = selectControl.getOptions();
        for(WebElement wg : wgOptions){
            atc.InfoSteps(wg.getText());
        }
        if(wgOptions.size()==0){
            Assert.fail("No workgroups are available");
        }
    }

    public void validatePublishedArticles(String workgroup) {
        atc.InfoSteps("Click on create task button");
        Click(customerpo.btnCreateTask);
        tu.waitUntilVisible(customerpo.headingCreateTask,30);
        atc.InfoSteps("Select workgroup");
        selectValueFromDropDown(customerpo.workgroup, workgroup);
        tu.waitFor(3);
        tu.waitUntilVisible(customerpo.popularArticles,15);
        for(WebElement article : customerpo.articles){
            atc.InfoSteps(article.getText());
        }
        if(customerpo.articles.size()==0){
            Assert.fail("No articles are available");
        }
        atc.PassSteps("Corresponding articles are displayed");
    }

    public void verifyUserIsAbleToOpenArticle() {
        String currentTab= getDriver().getWindowHandle();
        System.out.println(currentTab);
        String getFirstArticle=customerpo.firstArticle.getText();
        atc.InfoSteps("Click on the first article");
        Click(customerpo.firstArticle);
        tu.waitFor(5);
        try {
            if(customerpo.title.getText().contains(getFirstArticle)){
                atc.PassSteps("User is able to open article in new tab");
                tu.waitFor(5);
                status = true;
            }else{
                atc.FailSteps("User is unable to open the article in the new tab");
                status=false;
                Assert.fail("User is unable to open the article in the new tab");
            }
        }catch(Exception e){
        }
        tu.waitFor(5);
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

    public String getTime(){
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formater = new SimpleDateFormat("hhmmss");
        String time=formater.format(calendar.getTime());
        return time;
    }

    static String txtSummary;

    public void createNewTask(String workgroup,String taskType, String summary, String description,String priority, String msg) {
        atc.InfoSteps("Select workgroup");
        selectValueFromDropDown(customerpo.workgroup, workgroup);
        tu.waitFor(3);
        atc.InfoSteps("Select task type");
        selectValueFromDropDown(customerpo.taskType, taskType);
        atc.InfoSteps("Enter summary");
        getTodaysDate();
        txtSummary=curday+curmonth+curyear+summary+getTime();
        Input(customerpo.summary, txtSummary);
        atc.InfoSteps("Select priority");
        selectValueFromDropDown(customerpo.priority, priority);
        atc.InfoSteps("Enter description");
        Input(customerpo.description,description);
        tu.waitFor(2);
        TestUtility.scrollTo(customerpo.btnCreate,getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Click on create");
        Click(customerpo.btnCreate);
        tu.waitFor(5);
        Alert alert = driver.switchTo().alert();
        boolean status = false;
        // Capturing alert message.
        String alertMessage = driver.switchTo().alert().getText().toUpperCase();
        System.out.println(alertMessage);
        if (alertMessage.contains(msg.toUpperCase())) {

            alert.accept();
            status = true;
        } else {
            alert.dismiss();
            status = false;
        }
        String tokens[]=alertMessage.split(" ");
        String taskId=tokens[1];
        Input(customerpo.search, txtSummary);
        tu.waitFor(5);
        tu.waitUntilVisible(customerpo.getTaskId,10);
        if(customerpo.getFirstTask.getText().contains(txtSummary)){
            atc.PassSteps("The task: "+taskId+" is displayed");
        }else{
            Assert.fail("Check if the task:"+taskId+" is displayed or not");
        }
    }

    public void searchTask(){
        getDriver().navigate().refresh();
        tu.waitFor(10);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,30);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,getDriver());
        tu.waitFor(2);
        try{
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);}
        catch(Exception e){
        }
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks,10);
        extentTest.log(Status.INFO, "Click on Find Tasks");
        Allure.step("Click on Find Tasks");
        log.info("Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe,30);
        atc.InfoSteps( "User is on Find Tasks Screen");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown,"100");
        extentTest.log(Status.INFO, "Search the required Task");
        Allure.step("Search the required Task");
        log.info("Search the required Task");
        Input(findTaskPageobject.txtSearch, txtSummary);
        tu.waitUntilVisible(findTaskPageobject.searchResult,120);
        tu.waitFor(5);
        tu.waitFor(10);
        TestUtility.setPropertyFileData("FirstTask",findTaskPageobject.getFirstTask.getText());
        atc.InfoSteps("Enter the Task ID");
        tu.waitUntilVisible(findTaskPageobject.searchResult,30);
    }

    public boolean testDeleteTask(String msg,String confirmationMsg) {
        try {
            searchTask();
            WebElement selectTask=getDriver().findElement(By.xpath("//a[text()='"+ TestUtility.getPropertyFileData("FirstTask")+"']/./../..//input"));
            selectTask.click();
            tu.waitFor(5);
            atc.InfoSteps("Click on Delete Task Icon in summary page");
            try {
                Click(findTaskPageobject.btnDeleteTask);
            }catch(Exception e) {
                Click(findTaskPageobject.btnDeleteTask);
            }
            tu.waitFor(2);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            tu.handlingAlert(confirmationMsg);
            atc.InfoSteps("Selected Record Deleted pop up has been displayed");
            return isDisplayed(findTaskPageobject.search);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testEditTaskStatus(String status, String msg) {
        try{
            searchTask();
            tu.waitUntilClickable(findTaskPageobject.quickEdit,10);
            atc.PassSteps("User is able to see Quick Edit icon");
            Click(findTaskPageobject.quickEdit);
            tu.waitFor(3);
            try{
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            }catch(Exception e){
            }
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
            atc.InfoSteps("Edit Status");
            selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);
            if(isDisplayed(taskSummaryPageobject.notifyClientChecked)){
                extentTest.log(Status.INFO, "Uncheck Notify Client");
                Allure.step("Uncheck Notify Client");
                log.info("Uncheck Notify Client");
                try {
                    tu.waitFor(2);
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }catch(Exception e){
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
            tu.waitFor(4);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.InfoSteps("Task Edited successfully");
            return true;
        }catch (Exception ex) {
            atc.FailSteps("User is unable to edit the task in tppro. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public boolean verifyUpdatedStatus(String status) {
        try{
            getDriver().navigate().refresh();
            tu.waitFor(2);
            Input(customerpo.search, txtSummary);
            tu.waitFor(5);
            tu.waitUntilVisible(customerpo.getTaskStatus,10);
            if(customerpo.getTaskStatus.getText().contains(status)){
                atc.PassSteps("The status is updated");
            }else{
                Assert.fail("The status is not updated");
            }
            return true;
        }catch (Exception ex) {
            atc.FailSteps("The status is not updated in customer portal. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public boolean validateKnowledgeBaseMenu() {
        Assert.assertTrue( customerpo.lnkMenuKnowledgeBase.isDisplayed(), "Knowledge Base link is not displaying");
        return true;
    }

    public boolean validateKnowledgeBasePage() {
        Assert.assertTrue( customerpo.headerKnowledgeBase.isDisplayed(), "User is not on Knowledge Base screen");
        return true;
    }

    public boolean validateWorkGroupDropDown() {
        Assert.assertTrue( customerpo.ddpWorkgrpKB.isDisplayed(), "WorkGroup DropDown is not displaying");
        return true;
    }

    public boolean validateRecentArticlesSection() {
        Assert.assertTrue( customerpo.recentArticleName.isDisplayed(), "Recent Articles Section is not displaying");
        return true;
    }

    public boolean validateAllArticlesSection() {
        Assert.assertTrue( customerpo.AllArticleName.isDisplayed(), "All Articles Section is not displaying");
        return true;
    }

    public boolean clickOnKnowledgeBase() {
        customerpo.lnkMenuKnowledgeBase.click();
        return true;
    }

    public boolean validateArticleNameInRecentArticleSection(String articleTitle) {
        driver.navigate().refresh();
        tu.waitFor(5);
        clickOnKnowledgeBase();
        customerpo.ddpWorkgrpKB.click();
        customerpo.ddpWorkgrpKBSelectAll.click();
        customerpo.ddpWorkgrpKBAIEmailExtraction.click();
        customerpo.headerKnowledgeBase.click();
        tu.waitFor(2);
        customerpo.searchKB.sendKeys(articleTitle);
        tu.waitFor(2);
        try{
            Assert.assertEquals(customerpo.recentArticleName.getText(),articleTitle, "Article name is not displaying");
            return true;
        }catch (NoSuchElementException e){
            atc.FailSteps("Article not displaying in customer portal");
            return false;
        }
    }

    public boolean validateArticleNameInAllArticleSection(String articleTitle) {
        driver.navigate().refresh();
        tu.waitFor(5);
        clickOnKnowledgeBase();
        customerpo.ddpWorkgrpKB.click();
        customerpo.ddpWorkgrpKBSelectAll.click();
        customerpo.ddpWorkgrpKBAIEmailExtraction.click();
        customerpo.headerKnowledgeBase.click();
        tu.waitFor(2);
        customerpo.searchKB.sendKeys(articleTitle);
        tu.waitFor(2);
        try{
            Assert.assertEquals(customerpo.AllArticleName.getText(),articleTitle, "Article name is not displaying");
            return true;
        }catch (NoSuchElementException e){
            atc.FailSteps("Article not displaying in customer portal");
            return false;
        }
    }

    public boolean validateArticleNameInRecentArticleSectionAfterDeletion(String articleTitle) {
        driver.navigate().refresh();
        tu.waitFor(5);
        clickOnKnowledgeBase();
        customerpo.ddpWorkgrpKB.click();
        customerpo.ddpWorkgrpKBSelectAll.click();
        customerpo.ddpWorkgrpKBAIEmailExtraction.click();
        tu.waitFor(2);
        customerpo.searchKB.sendKeys(articleTitle);
        tu.waitFor(2);
        try {
            Assert.assertEquals(customerpo.recentArticleName.getText(),articleTitle, "Article name is not displaying");
        }catch (Exception e){
            atc.PassSteps("Article Name In RecentArticle Section After Deletion is not displaying");
        }
        return true;
    }

    public boolean validateArticleNameInAllArticleSectionAfterDeletion(String articleTitle) {
        driver.navigate().refresh();
        tu.waitFor(5);
        clickOnKnowledgeBase();
        customerpo.ddpWorkgrpKB.click();
        customerpo.ddpWorkgrpKBSelectAll.click();
        customerpo.ddpWorkgrpKBAIEmailExtraction.click();
        tu.waitFor(2);
        customerpo.searchKB.sendKeys(articleTitle);
        tu.waitFor(2);
        try {
            Assert.assertEquals(customerpo.AllArticleName.getText(),articleTitle, "Article name is not displaying");
        }catch (Exception e){
            atc.PassSteps("Article Name In All Article Section After Deletion is not displaying");
        }
        return true;
    }
}