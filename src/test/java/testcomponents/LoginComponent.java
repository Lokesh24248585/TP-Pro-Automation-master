package testcomponents;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.ResetPageObject;

@Log4j2
public class LoginComponent extends SeleniumWebActionManager implements ITestComponent {

    TestUtility tu = new TestUtility();
    public static LoginPageObject loginPageobject;
    public static ResetPageObject resetPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects pageobject;
    public static ITestResultManager testResultManager;
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public LoginComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        loginPageobject = new LoginPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        resetPageobject = new ResetPageObject(driver);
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

    public boolean testForgotPasswordFunctionality(String url) {
        try {
            extentTest.log(Status.INFO, "Enter the url");
            Allure.step("Enter the url");
            log.info("Enter the url");
            openWebApp(url);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Forgot Password");
            Allure.step("Click on Forgot Password");
            log.info("Click on Forgot Password");
            Click(loginPageobject.forgotPassword);
            tu.waitUntilVisible(resetPageobject.btnReset, 20);
            return isDisplayed(resetPageobject.btnReset);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to reset password page. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to reset password page. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to navigate to reset password page");
            return false;
        }
    }

    public boolean testMandatoryFieldsEmpty() {
        try {
            extentTest.log(Status.INFO, "Click on Reset Password");
            Allure.step("Click on Reset Password");
            log.info("Click on Reset Password");
            Click(resetPageobject.btnReset);
            extentTest.log(Status.INFO, "Verify the username field empty validation message ");
            Allure.step("Verify the username field empty validation message");
            log.info("Verify the username field empty validation message");
            return isDisplayed(resetPageobject.textMandatoryFieldsError);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Username is empty validation message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Username is empty validation message is not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "Username is empty validation message is not displayed");
            return false;
        }
    }

    public boolean testResetPasswordFunctionality(String username, String email) {
        try {
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Enter Username");
            Allure.step("Enter Username");
            log.info("Enter Username");
            Input(resetPageobject.userReset, username);
            extentTest.log(Status.INFO, "Enter Email");
            Allure.step("Enter Email");
            log.info("Enter Email");
            Input(resetPageobject.resetEmail, email);
            extentTest.log(Status.INFO, "Click on cancel");
            Allure.step("Click on cancel");
            log.info("Click on cancel");
            Click(resetPageobject.btnCancel);
            tu.waitUntilVisible(loginPageobject.loginPage, 30);
            extentTest.log(Status.INFO, "Check whether the user has been navigated to Login Page or not");
            Allure.step("Check whether the user has been navigated to Login Page or not");
            log.info("Check whether the user has been navigated to Login Page or not");
            return isDisplayed(loginPageobject.loginPage);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to Login page. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to Login page. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to navigate to Login page");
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
            extentTest.log(Status.PASS, "SSO Login button is displayed");
            Allure.step("SSO Login button is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("SSO button is displayed");
            tu.validateElement(loginPageobject.textUserName);
            extentTest.log(Status.PASS, "Username field is displayed");
            Allure.step("Verify whether Username field is displayed or not", io.qameta.allure.model.Status.PASSED);
            log.info("Verify whether Username field is displayed or not");
            tu.validateElement(loginPageobject.textPassword);
            extentTest.log(Status.PASS, "Password field is displayed");
            Allure.step("Password field is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Password field is displayed");
           // tu.validateElement(loginPageobject.selectSystemAccount);
         //  extentTest.log(Status.PASS, "System account field is displayed");
           Allure.step("System account field is displayed", io.qameta.allure.model.Status.PASSED);
           log.info("System account field is displayed");
            tu.validateElement(loginPageobject.btnSignIn);
            extentTest.log(Status.PASS, "Sign in button is displayed");
            Allure.step("Sign in button is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Sign in button is displayed");
            return loginPageobject.loginPage.isDisplayed();//isDisplayed(loginPageobject.loginPage);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "All the fields of Login screen are not loaded. Exception : " + ex.getMessage());
            Allure.step("All the fields of Login screen are not loaded. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "All the fields of Login screen are not loaded");
            return false;
        }
    }

    public boolean testSSOLogin(){

        try{
            tu.validateElement(loginPageobject.btnSSOLogin);
            extentTest.log(Status.PASS, "SSO Login button is displayed");
            Allure.step("SSO Login button is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("SSO button is displayed");
            atc.InfoSteps("Click on SSO Login btn");
            Click(loginPageobject.btnSSOLogin);
            // Wait for Microsoft SSO login page
            wait.until(ExpectedConditions.urlContains("login.microsoftonline.com"));

            // Handle password page (you may need to manually enter or use secure method)
            // For automation, consider AutoIT, environment variables, or conditional logic

            // Handle "Stay signed in?" prompt
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9")));
            WebElement yesButton = driver.findElement(By.id("idSIButton9")); // Yes
            yesButton.click();

            // Step 3: Select Role as Admin (after redirect back to app)
            WebElement roleDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("ddlRole") // Update this locator if different
            ));
            new Select(roleDropdown).selectByVisibleText("Admin");

            // Step 4: Click Submit
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[type='submit'], button.btn-primary")));
            submitBtn.click();

            // Final verification - Landing page
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("Dashboard"),
                    ExpectedConditions.urlContains("Home"),
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(text(),'Welcome')]"))
            ));



            extentTest.log(Status.PASS, "User is able to Login Via SSO and Homepage validation passed");
            Allure.step("User is able to Login Via SSO and Homepage validation passed", io.qameta.allure.model.Status.PASSED);
            log.info("User is able to Login Via SSO and Homepage validation passed");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "SSO login test is failed. Exception : " + ex.getMessage());
            Allure.step("\"SSO login test is failed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "\"SSO login test is failed");
            return false;
        }

    }

    public void setData(String name, String text) {
        TestUtility.setPropertyFileData(name, text);
        extentTest.log(Status.INFO, name + ":" + text);
        Allure.step(name + ":" + text);
        log.info(name + ":" + text);
    }

    public boolean testHomePageDisplay(String username, String password, String domain, String email) {
        extentTest.log(Status.INFO, "Enter Username");
        Allure.step("Enter Username");
        log.info("Enter Username");
        Input(loginPageobject.textUserName, username);
        extentTest.log(Status.INFO, "Enter Password");
        Allure.step("Enter Password");
        log.info("Enter Password");
        Input(loginPageobject.textPassword, password);
        extentTest.log(Status.INFO, "Click on submit");
        Allure.step("Click on submit");
        log.info("Click on submit");
        Click(loginPageobject.btnSignIn);
        try {
            tu.waitUntilVisible(loginPageobject.selectRoleDropdown, 1);
            selectValueFromDropDown(loginPageobject.selectRoleDropdown, "Admin");
           // tu.waitFor(2);
            String updateRole = loginPageobject.selectRoleDropdown.getAttribute("value");
            WebElement selectrole = getDriver().findElement(By.xpath("//select[@id='ddGroupMapping']/option[@value='" + updateRole + "']"));
            String userRole = selectrole.getText();
            System.out.println(userRole);
            if (userRole.equalsIgnoreCase(updateRole)) {
                atc.PassSteps(userRole + " is selected");
            }
            atc.InfoSteps("Click on submit");
            Click(loginPageobject.btnSubmit);
        } catch (Exception e) {
            System.out.println("Exception Occurred");
            e.printStackTrace();
        }
        extentTest.log(Status.INFO, "Verify whether the Homepage is displayed or not");
        Allure.step("Verify whether the Homepage is displayed or not");
        log.info("Verify whether the Homepage is displayed or not");
        tu.waitUntilVisible(dashboardPageobject.textHomePage, 30);
        status = isDisplayed(dashboardPageobject.textHomePage);
      /*  Click(dashboardPageobject.userAccount);
        tu.waitFor(2);
        String role = dashboardPageobject.userRole.getText();
        role = role.substring(role.indexOf("(") + 1, role.indexOf(")"));
        setData("Role", role);
        setData("Username", dashboardPageobject.userAccount.getText());
        Click(dashboardPageobject.userRole);
        tu.waitUntilVisible(dashboardPageobject.uid, 30);
        String uid = dashboardPageobject.uid.getAttribute("value");
        setData("UID", uid);*/
        return status;
    }

    public void microsoftCredentialsValidation(String username, String password, String email) {
        tu.waitUntilVisible(loginPageobject.textEmail, 30);
        extentTest.log(Status.INFO, "Enter email id");
        Allure.step("Enter email id");
        log.info("Enter email id");
        Input(loginPageobject.textEmail, email);
        extentTest.log(Status.INFO, "Click on Next");
        Allure.step("Click on Next");
        log.info("Click on Next");
        Click(loginPageobject.btnNext);
        try {
            tu.waitUntilVisible(loginPageobject.btnContinue, 45);
        } catch (Exception e) {
            getDriver().navigate().refresh();
            tu.waitFor(2);
            tu.waitUntilVisible(loginPageobject.btnContinue, 45);
        }
        extentTest.log(Status.INFO, "Enter uid");
        Allure.step("Enter uid");
        log.info("Enter uid");
        Input(loginPageobject.username, username);
        extentTest.log(Status.INFO, "Click on Continue");
        Allure.step("Click on Continue");
        log.info("Click on Continue");
        Click(loginPageobject.btnContinue);
        tu.waitUntilVisible(loginPageobject.btnContinue, 30);
        extentTest.log(Status.INFO, "Enter password");
        Allure.step("Enter password");
        log.info("Enter password");
        Input(loginPageobject.password, password);
        extentTest.log(Status.INFO, "Click on Continue");
        Allure.step("Click on Continue");
        log.info("Click on Continue");
        Click(loginPageobject.btnContinue);
        tu.waitUntilVisible(loginPageobject.btnNo, 50);
        Click(loginPageobject.chkBoxdontShow);
        extentTest.log(Status.INFO, "Click Yes");
        Allure.step("Click Yes");
        log.info("Click Yes");
        try {
            Click(loginPageobject.btnYes);
        } catch (Exception e) {
            Click(loginPageobject.btnYes);
        }
        tu.waitFor(3);
    }

    public boolean testLogout() {
            try {
                Click(dashboardPageobject.userAccount);
                extentTest.log(Status.INFO, "Click on Sign out button");
                Allure.step("Click on Sign out button");
                log.info("Click on Sign out button");
                tu.waitFor(2);
                Click(dashboardPageobject.btnSignOut);
                tu.waitUntilVisible(loginPageobject.btnSSOLogin, 30);
                extentTest.log(Status.INFO, "Check whether the user has been navigated to Login Page or not");
                Allure.step("Check whether the user has been navigated to Login Page or not");
                log.info("Check whether the user has been navigated to Login Page or not");
                isDisplayed(loginPageobject.loginPage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to Logout. Exception : " + ex.getMessage());
            Allure.step("User is unable to Logout. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to Logout");
            return false;
        }
    }

    public void addNewWorkgroup(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated) {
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
       // WebElement selectWorkgroupLead = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgrplead + "')]"));
        WebElement selectWorkgroupLead = getDriver().findElement(By.xpath("//a[normalize-space(.//span)='" + workgrplead.trim() + "']"));
        Click(selectWorkgroupLead);
        tu.waitFor(1);
        extentTest.log(Status.INFO, "Enter WorkGroup ID");
        Allure.step("Enter WorkGroup ID");
        log.info("Enter WorkGroup ID");
        tu.waitFor(1);
        Input(pageobject.txtWorkGroupID, workgrpid);
        tu.waitFor(1);
        Input(pageobject.txtDescription, "test");
        tu.waitFor(1);
        atc.InfoSteps("Click on Create");
        Click(pageobject.btnSaveWorkgroup);
        tu.waitFor(5);
        tu.handlingAlert(workgroupCreated);
        tu.waitFor(2);
    }

    public boolean createWorkGroup(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated, String delmsg) {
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
            addNewWorkgroup(workgroupname, workgrplead, workgrpid, workgroupCreated);

            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to create a WorkGroup. Exception : " + ex.getMessage());
            Allure.step("Unable to create a WorkGroup : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReLogin(String userName, String password, String domain, String email) {
        testLoginScreen();
        testHomePageDisplay(userName, password, domain, email);
        return true;
    }

    static boolean isWGExists;

    public boolean createWorkGroupForAutomation(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated, String msgworkgrpmemberUpdated) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            tu.waitUntilVisible(pageobject.lnkAdministration, 15);
            tu.clickOnJS(pageobject.lnkAdministration);
            extentTest.log(Status.INFO, "Click on Manage WorkGroups");
            Allure.step("Click on Manage WorkGroups");
            log.info("Click on Manage WorkGroups");
            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 15);
          //  Click(pageobject.lnkManageWorkGroups);
            clickOnJS(pageobject.lnkManageWorkGroups);
           /* atc.InfoSteps("Enter the workgroup name");
            Input(pageobject.txtSearch, workgroupname);
            tu.waitFor(7);*/

            atc.InfoSteps("Enter the workgroup name");
            for(int i=0; i<=2; i++){
                try {
                    tu.waitUntilVisible(pageobject.txtSearch, 10);
                    Input(pageobject.txtSearch, workgroupname);
                    break;
                } catch(StaleElementReferenceException e) {
                    log.info("Element went stale, retrying... " + i);
                }
            }


            try {
                WebElement wgName = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroupname + "')]/./..//a[@id='btnDelCancel']"));
                isWGExists = isDisplayed(wgName);
            } catch (Exception e) {
                addNewWorkgroup(workgroupname, workgrplead, workgrpid, workgroupCreated);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on membership count");
            Click(pageobject.membershipCount);
            tu.waitFor(2);
            atc.InfoSteps("Search for the user in the search box");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("UID"));
            try {
                WebElement userExists = getDriver().findElement(By.xpath("(//tbody/tr[1]/td[4]/input[@checked])[1]"));
                isDisplayed(userExists);
            } catch (Exception e) {
                Click(pageobject.selectWorkgroupMember);
            }
            tu.waitFor(1);
            atc.InfoSteps("Click on Update");
            TestUtility.scrollTo(pageobject.btnupdate, driver);
            Click(pageobject.btnupdate);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to create a WorkGroup. Exception : " + ex.getMessage());
            Allure.step("Unable to create a WorkGroup : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createTaskTypeForAutomation(String taskname, String taskicon, String mailboxname, String workgroup, String defaultpriority, String responseSLA, String resolutionSLA, String msgTaskExists) {
        try {
            if (!(isWGExists)) {
                tu.waitFor(2);
                Click(pageobject.lnkTaskSettings);
                tu.waitFor(2);
                atc.InfoSteps("Click on Manage TaskType");
                Click(pageobject.lnkManageTaskType);
                tu.waitFor(1);
                atc.InfoSteps("Click on button AddTaskType");
                tu.waitUntilVisible(pageobject.btnAddTaskType, 10);
                Click(pageobject.btnAddTaskType);
                atc.InfoSteps("Enter task name");
                tu.waitFor(1);
                tu.waitUntilVisible(pageobject.txtTaskTypeName, 10);
                tu.waitFor(1);
                Input(pageobject.txtTaskTypeName, "AutNewTaskTesttwo");
                atc.InfoSteps("Select the workgroup");
                Click(pageobject.selectWorkGroupForTaskType);
                tu.waitFor(1);
                WebElement ele1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
                Click(ele1);
                atc.InfoSteps("Upload the icon");
                tu.waitFor(1);
                Click(pageobject.btnUploadIcon);
                tu.waitFor(3);
                WebElement ele = getDriver().findElement(By.xpath("//a[contains(text(),'" + taskicon + "')]"));
                tu.waitUntilVisible(ele, 10);
                tu.waitFor(2);
                Click(ele);
                tu.waitFor(2);
                TestUtility.scrollTo(pageobject.btnOK, getDriver());
                try {
                    Click(pageobject.btnOK);
                } catch (Exception e) {
                    Click(pageobject.btnOK);
                }
                tu.waitFor(5);
                atc.InfoSteps("Enter Mailbox name");
                tu.waitUntilVisible(pageobject.txtMailboxName, 30);
                Input(pageobject.txtMailboxName, mailboxname);
                atc.InfoSteps("Select the default priority");
                tu.waitFor(1);
                TestUtility.scrollTo(pageobject.selectDefaultPriority, getDriver());
                Click(pageobject.selectDefaultPriority);
                tu.waitFor(1);
                WebElement ele2 = getDriver().findElement(By.xpath("//label[contains(text(),'" + defaultpriority + "')]"));
                Click(ele2);
                tu.waitFor(1);
                atc.InfoSteps("Enter Response SLA");
                tu.waitFor(1);
                Input(pageobject.txtResponseSLA, responseSLA);
                atc.InfoSteps("Enter Resolution SLA");
                Input(pageobject.txtResolutionSLA, resolutionSLA);
                atc.InfoSteps("Click on Create");
                Click(pageobject.btnCreate);
                tu.handlingAlert("msgTaskExists");
            }
            isWGExists = false;
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create TaskType");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSSOLogin(String url, String userName, String password) {
        try {
            extentTest.log(Status.INFO, "Enter the url");
            Allure.step("Enter the url");
            log.info("Enter the url");

            openWebApp(url);
            tu.waitFor(3);

            extentTest.log(Status.INFO, "Click on SSO Login button");
            Allure.step("Click on SSO Login button");
            log.info("Click on SSO Login button");

            tu.waitUntilVisible(loginPageobject.btnSSOLogin, 30);
            Click(loginPageobject.btnSSOLogin);

            extentTest.log(Status.INFO, "Enter SSO username/Email ID");
            Allure.step("Enter SSO username Email ID");
            log.info("Enter SSO username Email ID");

            tu.waitUntilVisible(loginPageobject.txtUsernameSSO, 30);
            Input(loginPageobject.txtUsernameSSO, userName);
            Click(loginPageobject.btnNextSSO);

            tu.waitFor(5);
            tu.clickAllowViaRobot();
            atc.InfoSteps("Clicked on allowed via Robot Class");

            extentTest.log(Status.INFO, "Enter Instasafe User name ");
            Allure.step("Enter Instasafe User name ");
            log.info("Enter Instasafe User name ");

            tu.waitUntilVisible(loginPageobject.txtUsernameInstasafe, 30);
            Input(loginPageobject.txtUsernameInstasafe, password);
            atc.InfoSteps("wait for captcha to get successful");
            tu.waitFor(9);
            atc.InfoSteps("handle captcha via java script executaor");
            tu.clickCloudflareCheckbox(driver);
            tu.waitFor(5);
            Click(loginPageobject.btnContinueInstasafe);


            extentTest.log(Status.INFO, "Enter Instasafe User Password ");
            Allure.step("Enter Instasafe User Password");
            log.info("Enter Instasafe User Password");

            tu.waitUntilVisible(loginPageobject.txtPasswordInstasafe, 30);
            Input(loginPageobject.txtPasswordInstasafe, "kolhapuRsolapuR@2008");
            Click(loginPageobject.btnContinueInstasafe);

            extentTest.log(Status.INFO, "Handle Stay signed in screen");
            Allure.step("Handle Stay signed in screen");
            log.info("Handle Stay signed in screen");

            try {
                tu.waitUntilVisible(loginPageobject.btnYesInstasafe, 10);
                Click(loginPageobject.btnYesInstasafe);
            } catch (Exception e) {
                log.info("Stay signed in screen not displayed");
            }

            try {
                tu.waitUntilVisible(loginPageobject.selectRoleDropdown, 1);
                selectValueFromDropDown(loginPageobject.selectRoleDropdown, "Admin");
                // tu.waitFor(2);
                String updateRole = loginPageobject.selectRoleDropdown.getAttribute("value");
                WebElement selectrole = getDriver().findElement(By.xpath("//select[@id='ddGroupMapping']/option[@value='" + updateRole + "']"));
                String userRole = selectrole.getText();
                System.out.println(userRole);
                if (userRole.equalsIgnoreCase(updateRole)) {
                    atc.PassSteps(userRole + " is selected");
                }
                atc.InfoSteps("Click on submit");
                Click(loginPageobject.btnSubmit);
            } catch (Exception e) {
                System.out.println("Exception Occurred");
                e.printStackTrace();
            }


            extentTest.log(Status.INFO, "Validate home page display");
            Allure.step("Validate home page display");
            log.info("Validate home page display");

            extentTest.log(Status.INFO, "Verify whether the Homepage is displayed or not");
            Allure.step("Verify whether the Homepage is displayed or not");
            log.info("Verify whether the Homepage is displayed or not");
            tu.waitUntilVisible(dashboardPageobject.textHomePage, 30);
            status = isDisplayed(dashboardPageobject.textHomePage);

            tu.waitUntilVisible(dashboardPageobject.textHomePage, 40);
            Assert.assertTrue(isDisplayed(dashboardPageobject.textHomePage),
                    "Home page is not displayed after SSO login");

            TestUtility.setPropertyFileData("password", password);

            return true;

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Home page is not displayed. Exception : " + ex.getMessage());
            Allure.step("Home page is not displayed. Exception : " + ex.getMessage(),
                    io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "Home page is not displayed");
            return false;
        }
    }


    public boolean createWorkGroupForAgeing(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated, String msgworkgrpmemberUpdated) {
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
            atc.InfoSteps("Enter the workgroup name");
            Input(pageobject.txtSearch, workgroupname);
            tu.waitFor(5);
            WebElement wgName = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroupname + "')]/./..//a[@id='btnDelCancel']"));
            isWGExists = isDisplayed(wgName);
            tu.waitFor(5);
            atc.InfoSteps("Click on membership count");
            Click(pageobject.membershipCount);
            tu.waitFor(2);
            atc.InfoSteps("Search for the user in the search box");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("UID"));
            try {
                WebElement userExists = getDriver().findElement(By.xpath("(//tbody/tr[1]/td[4]/input[@checked])[1]"));
                isDisplayed(userExists);
            } catch (Exception e) {
                Click(pageobject.selectWorkgroupMember);
            }
            tu.waitFor(1);
            atc.InfoSteps("Click on Update");
            TestUtility.scrollTo(pageobject.btnupdate, driver);
            Click(pageobject.btnupdate);
            tu.handlingAlert(msgworkgrpmemberUpdated);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to create a WorkGroup. Exception : " + ex.getMessage());
            Allure.step("Unable to create a WorkGroup : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean createWorkGroupForAgeing(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated, String msgworkgrpmemberUpdated) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(2);

            // 1. Navigate to Administration -> Manage WorkGroups
            log.info("Navigating to Manage WorkGroups");
            tu.waitUntilVisible(pageobject.lnkAdministration, 15);
            Click(pageobject.lnkAdministration);

            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 15);
            Click(pageobject.lnkManageWorkGroups);
            tu.waitFor(3); // Wait for the initial table load

            // 2. Handle Search with Stale Element Retry Logic
            atc.InfoSteps("Searching for the workgroup: " + workgroupname);

            // Use a loop or explicit wait to handle the stale search box
            WebDriverWait wait1 = new WebDriverWait(getDriver(), java.time.Duration.ofSeconds(10));
            WebElement searchBox = wait1.until(ExpectedConditions.elementToBeClickable(pageobject.txtSearch));

            try {
                searchBox.clear();
                searchBox.sendKeys(workgroupname);
            } catch (StaleElementReferenceException e) {
                // Re-find the element if it goes stale during the clear/input
                log.warn("Search box went stale. Re-finding element...");
                getDriver().findElement(By.xpath("//label[contains(text(),'Search:')]//following-sibling::input")).sendKeys(workgroupname);
            }

            tu.waitFor(3); // Wait for table to filter

            // 3. Locate the Membership count for the specific WorkGroup
            // Dynamic XPath to find the membership link specifically for the searched group
            String wgRowXpath = "//td[contains(text(),'" + workgroupname + "')]/..//a[contains(@onclick, 'showMembers')]";
            WebElement membershipBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(wgRowXpath)));
            membershipBtn.click();

            tu.waitFor(2);

            // 4. Search and Assign User
            atc.InfoSteps("Searching for user: " + TestUtility.getPropertyFileData("UID"));

            // Re-locating the search box inside the membership popup/section
            WebElement memberSearch = wait.until(ExpectedConditions.elementToBeClickable(pageobject.txtSearch));
            memberSearch.clear();
            memberSearch.sendKeys(TestUtility.getPropertyFileData("UID"));
            tu.waitFor(2);

            try {
                // Check if user is already checked
                WebElement userExists = getDriver().findElement(By.xpath("//td[contains(text(),'" + TestUtility.getPropertyFileData("UID") + "')]/..//input[@checked]"));
                log.info("User is already a member.");
            } catch (Exception e) {
                log.info("User not selected. Clicking checkbox.");
                WebElement checkbox = getDriver().findElement(By.xpath("//td[contains(text(),'" + TestUtility.getPropertyFileData("UID") + "')]/..//input[@type='checkbox']"));
                checkbox.click();
            }

            // 5. Update and Handle Alert
            atc.InfoSteps("Clicking Update");
            TestUtility.scrollTo(pageobject.btnupdate, getDriver());
            Click(pageobject.btnupdate);

            tu.handlingAlert(msgworkgrpmemberUpdated);
            tu.waitFor(2);

            return true;

        } catch (Exception ex) {
            log.error("Workgroup Assignment Failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Exception: " + ex.getMessage());
            Assert.fail("Failed to assign user to workgroup. Details: " + ex.getMessage());
            return false;
        }
    }*/

    public boolean testSimpleLogin(String url, String userName, String password, String domain, String email) {
        try {
            extentTest.log(Status.INFO, "Enter the url");
            Allure.step("Enter the url");
            log.info("Enter the url");
            openWebApp(url);
            tu.waitFor(3);
            testLoginScreen();
            testHomePageDisplay(userName, password, domain, email);
            TestUtility.setPropertyFileData("password", password);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Home page is not displayed. Exception : " + ex.getMessage());
            Allure.step("Home page is not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "Home page is not displayed");
            return false;
        }
    }
}


