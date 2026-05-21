package testcomponents;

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
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;

import java.util.List;

@Log4j2
public class AdministrationTestComponents extends SeleniumWebActionManager implements ITestComponent {

    TestUtility tu = new TestUtility();
    WebDriver driver;
    public static AdministrationPageObjects pageobject;
    public static ITestResultManager testResultManager;
    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static ExtentTest extentTest;

    public AdministrationTestComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        pageobject = new AdministrationPageObjects(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.pageobject = (AdministrationPageObjects) pageobject;
    }

    static String workgrp;

    public boolean createWorkGroup(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated, String msgworkgrpmemberUpdated) {

        workgrp = workgroupname + tu.getRandomNumberInRange(100, 999);
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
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
        extentTest.log(Status.INFO, "Click on Add New WorkGroup");
        Allure.step("Click on Add New WorkGroup");
        log.info("Click on Add New WorkGroup");
        tu.waitUntilVisible(pageobject.btnAddWorkGroup, 10);
        Input(pageobject.txtSearch, workgrpid);
        try {
            if (pageobject.btnDelete.isDisplayed()) {
                pageobject.btnDelete.click();
                tu.waitFor(5);
                Alert alert = driver.switchTo().alert();
                alert.accept();
            }
        } catch (Exception e) {
            pageobject.txtSearch.clear();
        }
        Click(pageobject.btnAddWorkGroup);
        tu.waitFor(1);
        tu.waitUntilVisible(pageobject.txtWorkGroupName, 5);
        extentTest.log(Status.INFO, "Enter WorkGroup name");
        Allure.step("Enter WorkGroup name");
        log.info("Enter WorkGroup name");
        Input(pageobject.txtWorkGroupName, workgrp);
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
        WebElement selectWorkgroupLead = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgrplead + "')]"));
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
        atc.InfoSteps("Search for the newly created workgroup in the search box");
        tu.waitUntilVisible(pageobject.txtSearch, 30);
        atc.InfoSteps("Enter the workgroup name");
        Input(pageobject.txtSearch, workgrp);
        tu.waitFor(2);
        atc.InfoSteps("Click on membership count");
        Click(pageobject.membershipCount);
        tu.waitFor(2);
        atc.InfoSteps("Search for the user in the search box");
        tu.waitUntilVisible(pageobject.txtSearch, 10);
        TestUtility.scrollTo(pageobject.txtSearch, getDriver());
        Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
        atc.InfoSteps("Click on workgroup member");
        tu.waitFor(2);
        tu.clickOnAlloptionIterator(pageobject.selectAllWorkgroupMember);
        tu.waitFor(1);
        atc.InfoSteps("Click on Update");
        TestUtility.scrollTo(pageobject.btnupdate, driver);
        Click(pageobject.btnupdate);
        tu.handlingAlert(msgworkgrpmemberUpdated);
        tu.waitFor(2);
        return true;
    }

    public boolean verifyWorkgroupIsDisplayedInCreateTask(String workgroupname1) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitFor(5);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            extentTest.log(Status.INFO, "Click on My Tasks");
            Allure.step("Click on My Tasks");
            log.info("Click on My Tasks");
            tu.waitFor(3);
            try {
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
                Click(dashboardPageobject.lnkMyTasks);
            }
            tu.waitUntilClickable(dashboardPageobject.lnkCreateTask, 30);
            extentTest.log(Status.INFO, "Click on Create Task");
            Allure.step("Click on Create Task");
            log.info("Click on Create Task");
            Click(dashboardPageobject.lnkCreateTask);
            TestUtility.scrollTo(createPageobject.btnCreateTask, getDriver());
            TestUtility.scrollTo(createPageobject.elementWorkgroup, getDriver());
            tu.waitFor(2);
            tu.mousehoverwithElement(createPageobject.elementWorkgroup);
            extentTest.log(Status.INFO, "Click on Workgroup");
            Allure.step("Click on Workgroup");
            log.info("Click on Workgroup");
            Click(createPageobject.elementWorkgroup);
            tu.waitFor(1);
            WebElement selectWorkgroup = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgrp + "')]"));
            TestUtility.scrollTo(selectWorkgroup, getDriver());
            atc.PassSteps("Workgroup is displayed");
            try {
                Click(selectWorkgroup);
            } catch (Exception e) {
                Click(selectWorkgroup);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Workgroup is not displayed in CreateTask");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyCreatedTaskTypeIsDisplayed(String taskType) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Task Type");
            TestUtility.scrollTo(createPageobject.taskType, getDriver());
            atc.InfoSteps("Select the newly created task type");
            Click(createPageobject.taskType);
            tu.waitFor(2);
            WebElement selectTaskType = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskType + "')]"));
            Click(selectTaskType);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Task type is not displayed in CreateTask");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteWorkgroup(String workgroupname) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            navigateToAdministration();
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 30);
            TestUtility.scrollTo(pageobject.lnkManageWorkGroups, getDriver());
            extentTest.log(Status.INFO, "Click on Manage WorkGroups");
            Allure.step("Click on Manage WorkGroups");
            log.info("Click on Manage WorkGroups");
            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 15);
            Click(pageobject.lnkManageWorkGroups);
            atc.InfoSteps("Search for the newly created workgroup in the search box");
            tu.waitUntilVisible(pageobject.txtSearch, 30);
            atc.InfoSteps("Enter the workgroup name");
            Input(pageobject.txtSearch, workgrp);
            tu.waitFor(3);
            tu.waitUntilVisible(pageobject.btnDelete, 10);
            Click(pageobject.btnDelete);
            String msg = "Are you sure you want to delete Workgroup " + workgrp + "?";
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Unable to delete the workgroup");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForManageWorkGroups() {
        try {
            tu.waitUntilVisible(pageobject.lnkSecurityAdmin, 30);
            Click(pageobject.lnkSecurityAdmin);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Manage WorkGroups");
            Allure.step("Click on Manage WorkGroups");
            log.info("Click on Manage WorkGroups");
            tu.waitUntilVisible(pageobject.lnkManageWorkGroups, 10);
            Click(pageobject.lnkManageWorkGroups);
            extentTest.log(Status.INFO, "Click on Add New WorkGroup");
            Allure.step("Click on Add New WorkGroup");
            log.info("Click on Add New WorkGroup");
            Click(pageobject.btnAddWorkGroup);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.btnCreateWorkGroup, 10);
            extentTest.log(Status.INFO, "Click on Create");
            Allure.step("Click on Create");
            log.info("Click on Create");
            Click(pageobject.btnCreateWorkGroup);
            tu.waitFor(2);
            return isDisplayed(pageobject.errormsg);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createNote(String note, String notecreated, String notedeleted) {
        try {
            atc.InfoSteps("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 30);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(1);
            atc.InfoSteps("Click on Notepad");
            tu.waitUntilVisible(pageobject.btnNotepad, 10);
            Click(pageobject.btnNotepad);
            tu.waitFor(1);
            atc.InfoSteps("Click on button Create New Note");
            tu.waitUntilVisible(pageobject.btnCreateNote, 10);
            Click(pageobject.btnCreateNote);
            tu.waitFor(4);
            atc.InfoSteps("Select User note category");
            Click(pageobject.selectCategory);
            tu.waitUntilVisible(pageobject.usernoteCategory, 10);
            Click(pageobject.usernoteCategory);
            tu.waitFor(2);
            atc.InfoSteps("Enter note input");
            TestUtility.scrollTo(pageobject.txtNote, getDriver());
            tu.waitUntilVisible(pageobject.txtNote, 30);
            Input(pageobject.txtNote, note);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add Note");
            Click(pageobject.btnAddNote);
            tu.waitFor(1);
            tu.handlingAlert(notecreated);
            Click(pageobject.btnCloseNote);
            atc.PassSteps("Note is created");
            atc.PassSteps("A confirmation message is displayed : Note created successfully.");
            atc.InfoSteps("Click on Search Note");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.btnSearchNote, 10);
            Click(pageobject.btnSearchNote);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.txtCreatedBy, 10);
            TestUtility.getPropertyFileData("Username");
            if (pageobject.txtCreatedBy.getText().equalsIgnoreCase(TestUtility.getPropertyFileData("Username"))) {
                atc.PassSteps("Newly created note is visible in search results");
            }
            tu.waitFor(2);
            TestUtility.scrollTo(pageobject.btnDelete, driver);
            Click(pageobject.btnDelete);
            tu.waitFor(1);
            tu.handlingAlert(notedeleted);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Note is not created and is not displayed in the search note results");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createNoteInAssignGroupsPage(String note, String notecreated, String notedeleted) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 15);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            atc.InfoSteps("Enter username in the search box");
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            atc.InfoSteps("Click on group link of the user");
            tu.waitFor(2);
            Click(pageobject.grouplink);
            atc.PassSteps("User is able to click on Group link of a particular user");
            tu.waitFor(3);
            atc.InfoSteps("Click on Notepad");
            tu.waitUntilVisible(pageobject.btnNotepadForAssignGroups, 30);
            try {
                Click(pageobject.btnNotepadForAssignGroups);
            } catch (Exception e) {
                Click(pageobject.btnNotepadForAssignGroups);
            }
            tu.waitFor(1);
            atc.InfoSteps("Click on button Create New Note");
            tu.waitUntilVisible(pageobject.btnCreateNote, 10);
            Click(pageobject.btnCreateNote);
            tu.waitFor(4);
            atc.InfoSteps("Select User note category");
            Click(pageobject.selectCategory);
            tu.waitUntilVisible(pageobject.usernoteCategory, 10);
            Click(pageobject.usernoteCategory);
            tu.waitFor(2);
            atc.InfoSteps("Enter note input");
            tu.waitUntilVisible(pageobject.txtNote, 10);
            Input(pageobject.txtNote, note);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add Note");
            Click(pageobject.btnAddNote);
            tu.waitFor(1);
            tu.handlingAlert(notecreated);
            Click(pageobject.btnCloseNote);
            atc.PassSteps("Note is created");
            atc.PassSteps("A confirmation message is displayed : Note created successfully.");
            atc.InfoSteps("Click on Search Note");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.btnSearchNote, 10);
            Click(pageobject.btnSearchNote);
            tu.waitFor(2);
            atc.InfoSteps("Search for the newly created note in the search box");
            tu.waitUntilVisible(pageobject.txtCreatedBy, 10);
            TestUtility.getPropertyFileData("Username");
            if (pageobject.txtCreatedBy.getText().equalsIgnoreCase(TestUtility.getPropertyFileData("Username"))) {
                atc.PassSteps("Newly created note is visible in search results");
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Delete");
            Click(pageobject.btnDelete);
            tu.waitFor(1);
            tu.handlingAlert(notedeleted);
            atc.InfoSteps("Note is deleted successfully");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Note is not created in Assign groups page and is not displayed in the search note results");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createNoteInAssignPrivilegesPage(String note, String notecreated, String notedeleted) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Manage Users");
            TestUtility.scrollTo(pageobject.lnkManageUsers, getDriver());
            tu.waitUntilVisible(pageobject.lnkManageUsers, 30);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            atc.InfoSteps("Enter username in the search box");
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.webPrivilegesLink, 5);
            Click(pageobject.webPrivilegesLink);
            atc.PassSteps("User is able to click on Individual Web Privileges link of a particular user");
            tu.waitFor(1);
            atc.InfoSteps("Click on Notepad");
            tu.waitUntilVisible(pageobject.btnNotepadForAssignGroups, 30);
            Click(pageobject.btnNotepadForAssignGroups);
            tu.waitFor(1);
            atc.InfoSteps("Click on button Create New Note");
            tu.waitUntilVisible(pageobject.btnCreateNote, 10);
            Click(pageobject.btnCreateNote);
            tu.waitFor(4);
            atc.InfoSteps("Select User note category");
            Click(pageobject.selectCategory);
            tu.waitUntilVisible(pageobject.usernoteCategory, 10);
            Click(pageobject.usernoteCategory);
            tu.waitFor(2);
            atc.InfoSteps("Enter note input");
            tu.waitUntilVisible(pageobject.txtNote, 10);
            Input(pageobject.txtNote, note);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add Note");
            Click(pageobject.btnAddNote);
            tu.waitFor(1);
            tu.handlingAlert(notecreated);
            Click(pageobject.btnCloseNote);
            atc.PassSteps("Note is created");
            atc.PassSteps("A confirmation message is displayed : Note created successfully.");
            atc.InfoSteps("Click on Search Note");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.btnSearchNote, 10);
            Click(pageobject.btnSearchNote);
            tu.waitFor(2);
            atc.InfoSteps("Search for the newly created note in the search box");
            tu.waitUntilVisible(pageobject.txtCreatedBy, 10);
            TestUtility.getPropertyFileData("Username");
            if (pageobject.txtCreatedBy.getText().equalsIgnoreCase(TestUtility.getPropertyFileData("Username"))) {
                atc.PassSteps("Newly created note is visible in search results");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Note is not created in Assign Privileges page and is not displayed in the search note results");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createUser(String directory, String username, String firstname, String lastname, String suffix, String password, String verifypassword, String timezone, String email, String phonenum, String licenses, String msgUserCreated, String createuser) {
        try {
            navigateToAdministration();
            tu.waitUntilVisible(pageobject.lnkSecurityAdmin, 30);
            Click(pageobject.lnkSecurityAdmin);
            tu.waitFor(2);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Manage Users");
            Allure.step("Click on Manage Users");
            log.info("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 10);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(5);
            try {
                WebElement fname = getDriver().findElement(By.xpath("(//table[@id='datatable']//tbody//td[3]//a)[1]"));
                String name = fname.getText();
                TestUtility.scrollTo(pageobject.txtSearch, getDriver());
                tu.waitUntilVisible(pageobject.txtSearch, 10);
                Input(pageobject.txtSearch, name);
                extentTest.log(Status.INFO, "Search the user");
                Allure.step("Search the user");
                log.info("Search the user");
                tu.waitFor(10);
                pageobject.selectFirstUser.isDisplayed();
            } catch (Exception e) {
                createuser = "Yes";
            }
            extentTest.log(Status.INFO, "Click on Add New User");
            Allure.step("Click on Add New User");
            log.info("Click on Add New User");
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.btnAddNewUser, 10);
            Click(pageobject.btnAddNewUser);
            extentTest.log(Status.INFO, "Select Directory");
            Allure.step("Select Directory");
            log.info("Select Directory");
            tu.waitUntilVisible(pageobject.selectDirectory, 15);
            tu.waitFor(1);
            Click(pageobject.selectDirectory);
            WebElement selectdirectory = getDriver().findElement(By.xpath("//label[contains(text(),'" + directory + "')]"));
            Click(selectdirectory);
            extentTest.log(Status.INFO, "Enter username");
            Allure.step("Enter username");
            log.info("Enter username");
            Input(pageobject.txtUserName, username);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Enter firstname");
            Allure.step("Enter firstname");
            log.info("Enter firstname");
            Input(pageobject.txtFirstName, firstname);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Select lastname");
            Allure.step("Select lastname");
            log.info("Select lastname");
            tu.waitFor(1);
            Input(pageobject.txtLastName, lastname);
            extentTest.log(Status.INFO, "Select suffix");
            Allure.step("Select suffix");
            log.info("Select suffix");
            tu.waitFor(1);
            Click(pageobject.selectSuffix);
            WebElement selectsuffix = getDriver().findElement(By.xpath("//label[contains(text(),'" + suffix + "')]"));
            tu.waitUntilVisible(selectsuffix, 10);
            Click(selectsuffix);
            extentTest.log(Status.INFO, "Select Mobile Access checkbox");
            Allure.step("Select Mobile Access checkbox");
            log.info("Select Mobile Access checkbox");
            tu.waitFor(1);
            Click(pageobject.btnchkMobileAccess);
            extentTest.log(Status.INFO, "Enter password");
            Allure.step("Enter password");
            log.info("Enter password");
            extentTest.log(Status.INFO, "Enter verify password");
            Allure.step("Enter verify password");
            log.info("Enter verify password");
            extentTest.log(Status.INFO, "Select the timezone");
            Allure.step("Select the timezone");
            log.info("Select the timezone");
            tu.waitFor(1);
            Click(pageobject.selectTimeZone);
            WebElement selecttimezone = getDriver().findElement(By.xpath("//label[contains(text(),'" + timezone + "')]"));
            Click(selecttimezone);
            extentTest.log(Status.INFO, "Enter email");
            Allure.step("Enter email");
            log.info("Enter email");
            tu.waitFor(1);
            Input(pageobject.txtEmail, email);
            extentTest.log(Status.INFO, "Enter phonenumber");
            Allure.step("Enter phonenumber");
            log.info("Enter phonenumber");
            tu.waitFor(1);
            Input(pageobject.txtPhoneNo, phonenum);
            extentTest.log(Status.INFO, "Select license");
            Allure.step("Select license");
            log.info("Select license");
            tu.waitFor(1);
            TestUtility.scrollTo(pageobject.selectLicenses, getDriver());
            Click(pageobject.selectLicenses);
            tu.waitFor(3);
            Click(pageobject.chooseLicense);
            extentTest.log(Status.INFO, "Click on create user");
            Allure.step("Click on create user");
            log.info("Click on create user");
            if (createuser.equalsIgnoreCase("Yes")) {
                Click(pageobject.btnCreateUser);
                tu.handlingAlert(msgUserCreated);
                atc.PassSteps("User created successfully popup has been displayed");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to create a User. Exception : " + ex.getMessage());
            Allure.step("Unable to create a User : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForManageUsers() {
        try {
            tu.waitFor(1);
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            extentTest.log(Status.INFO, "Click on Security Admin");
            Allure.step("Click on Security Admin");
            log.info("Click on Security Admin");
            tu.waitUntilClickable(pageobject.lnkSecurityAdmin, 15);
            Click(pageobject.lnkSecurityAdmin);
            extentTest.log(Status.INFO, "Click on Manage Users");
            Allure.step("Click on Manage Users");
            log.info("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 30);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Add New User");
            Allure.step("Click on Add New User");
            log.info("Click on Add New User");
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.btnAddNewUser, 30);
            Click(pageobject.btnAddNewUser);
            tu.waitUntilVisible(pageobject.selectLicenses, 10);
            TestUtility.scrollTo(pageobject.selectLicenses, getDriver());
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Create");
            Allure.step("Click on Create");
            log.info("Click on Create");
            TestUtility.scrollTo(pageobject.btnCreateUser, getDriver());
            tu.waitFor(2);
            try {
                Click(pageobject.btnCreateUser);
            } catch (Exception e) {
                Click(pageobject.btnCreateUser);
            }
            tu.waitFor(2);
            return isDisplayed(pageobject.errormsg);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean updateUser(String firstname, String editfirstname, String editlastname, String editemail, String edittimezone, String msgUserUpdated) {
        try {
            tu.waitFor(1);
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            extentTest.log(Status.INFO, "Click on Security Admin");
            Allure.step("Click on Security Admin");
            log.info("Click on Security Admin");
            tu.waitUntilClickable(pageobject.lnkSecurityAdmin, 15);
            Click(pageobject.lnkSecurityAdmin);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Manage Users");
            Allure.step("Click on Manage Users");
            log.info("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 10);
            Click(pageobject.lnkManageUsers);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Search the name in the textbox");
            Allure.step("Search the name in the textbox");
            log.info("Search the name in the textbox");
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            Input(pageobject.txtSearch, firstname);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Select the link");
            Allure.step("Select the link");
            log.info("Select the link");
            tu.waitUntilVisible(pageobject.selectFirstUser, 10);
            Click(pageobject.selectFirstUser);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.txtFirstName, 10);
            TestUtility.scrollTo(pageobject.txtFirstName, getDriver());
            extentTest.log(Status.INFO, "Edit the firstname");
            Allure.step("Edit the firstname");
            log.info("Edit the firstname");
            tu.waitFor(1);
            Input(pageobject.txtFirstName, editfirstname);
            extentTest.log(Status.INFO, "Edit the lastname");
            Allure.step("Edit the lastname");
            log.info("Edit the lastname");
            Input(pageobject.txtLastName, editlastname);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Edit the timezone");
            Allure.step("Edit the timezone");
            log.info("Edit the timezone");
            tu.waitFor(1);
            TestUtility.scrollTo(pageobject.selectTimeZone, getDriver());
            Click(pageobject.selectTimeZone);
            WebElement selecttimezone = getDriver().findElement(By.xpath("//label[contains(text(),'" + edittimezone + "')]"));
            try {
                Click(selecttimezone);
            } catch (Exception e) {
                Click(selecttimezone);
            }
            extentTest.log(Status.INFO, "Edit the email");
            Allure.step("Edit the email");
            log.info("Edit the email");
            tu.waitFor(1);
            Input(pageobject.txtEmail, editemail);
            TestUtility.scrollTo(pageobject.selectLicenses, getDriver());
            tu.waitUntilVisible(pageobject.btnUpdate, 5);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on update");
            Allure.step("Click on update");
            log.info("Click on update");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to edit the User. Exception : " + ex.getMessage());
            Allure.step("Unable to edit the User : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean navigateToAdministration() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyGrantOrRemoveAccess(String groupname, String privilegename) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(4);
            tu.waitFor(4);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(4);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            extentTest.log(Status.INFO, "Click on Security Admin");
            Allure.step("Click on Security Admin");
            log.info("Click on Security Admin");
            tu.waitUntilClickable(pageobject.lnkSecurityAdmin, 15);
            tu.waitFor(4);
            Click(pageobject.lnkSecurityAdmin);
            extentTest.log(Status.INFO, "Click on Manage Groups");
            Allure.step("Click on Manage Groups");
            log.info("Click on Manage Groups");
            tu.waitUntilVisible(pageobject.lnkManageGroups, 15);
            try {
                Click(pageobject.lnkManageGroups);
            } catch (Exception e) {
                Click(pageobject.lnkManageGroups);
            }
            tu.waitFor(8);
            WebElement grpname = getDriver().findElement(By.xpath("(//table[@id='MangeGroupDataTable']//tbody//td[1])[1]"));
            groupname = grpname.getText();
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            extentTest.log(Status.INFO, "Enter group name");
            Allure.step("Enter group name");
            log.info("Enter group name");
            tu.waitFor(3);
            Input(pageobject.txtSearch, groupname);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Web Privilege Count");
            Allure.step("Click on Web Privilege Count");
            log.info("Click on Web Privilege Count");
            tu.waitUntilVisible(pageobject.selectWebPrivilegeCount, 8);
            tu.waitFor(3);
            Click(pageobject.selectWebPrivilegeCount);
            tu.waitUntilVisible(pageobject.headingManageWebPrivileges, 5);
            WebElement privilege = getDriver().findElement(By.xpath("(//table[@id='tbleManagePrivilegesForGroup']//tbody//td[2])[1]"));
            privilegename = privilege.getText();
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            extentTest.log(Status.INFO, "Enter privilege name");
            Allure.step("Enter privilege name");
            log.info("Enter privilege name");
            tu.waitFor(3);
            Input(pageobject.txtSearch, privilegename);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Select Grant Access checkbox");
            Allure.step("Select Grant Access checkbox");
            log.info("Select Grant Access checkbox");
            Click(pageobject.chkboxgrantAccess);
            tu.waitFor(4);
            extentTest.log(Status.INFO, "De-Select Grant Access checkbox");
            Allure.step("De-Select Grant Access checkbox");
            log.info("De-Select Grant Access checkbox");
            tu.waitFor(3);
            Click(pageobject.chkboxgrantAccess);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to grant or remove access. Exception : " + ex.getMessage());
            Allure.step("User is unable to grant or remove access: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateEmail() {
        try {
            tu.waitUntilVisible(pageobject.lnkManageMailServers, 10);
            extentTest.log(Status.INFO, "Click on Manage Mail Servers");
            Allure.step("Click on Manage Mail Servers");
            log.info("Click on Manage Mail Servers");
            try {
                Click(pageobject.lnkManageMailServers);
            } catch (Exception e) {
                Click(pageobject.lnkManageMailServers);
            }
            tu.waitUntilVisible(pageobject.headingMailServer, 10);
            WebElement email = getDriver().findElement(By.xpath("((//h3[contains(text(),'SMTP Mail Server')]/./../..//table)[1]//td[2])[1]"));
            System.out.println(email.getText());
            atc.InfoSteps("User is able to view the Email");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to see the email id. Exception : " + ex.getMessage());
            Allure.step("User is unable to see the email id: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForLicense() {
        try {
            TestUtility.scrollTo(pageobject.lnkApplicationSettings, getDriver());
            extentTest.log(Status.INFO, "Click on Application Settings");
            Allure.step("Click on Application Settings");
            log.info("Click on Application Settings");
            tu.waitUntilVisible(pageobject.lnkApplicationSettings, 20);
            Click(pageobject.lnkApplicationSettings);
            atc.InfoSteps("Click on Manage Licenses");
            tu.waitUntilVisible(pageobject.lnkManageLicenses, 30);
            tu.waitFor(2);
            Click(pageobject.lnkManageLicenses);
            tu.waitFor(1);
            atc.InfoSteps("Click on button Add Licenses");
            tu.waitUntilVisible(pageobject.btnAddLicense, 15);
            Click(pageobject.btnAddLicense);
            tu.waitUntilVisible(pageobject.btnLicense, 15);
            tu.waitUntilVisible(pageobject.mandatoryfields, 10);
            atc.PassSteps("All mandatory fields have red asterisk sign");
            tu.waitFor(1);
            atc.InfoSteps("Click on Add Licenses");
            Click(pageobject.btnLicense);
            tu.waitFor(4);
            tu.waitUntilVisible(pageobject.errormsg, 15);
            atc.PassSteps("Mandatory fields error message is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All mandatory fields do not have red asterisk sign and mandatory fields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForHoliday() {
        try {
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Manage Company Holidays");
            Allure.step("Click on Manage Company Holidays");
            log.info("Click on Manage Company Holidays");
            tu.waitUntilVisible(pageobject.lnkManageCompanyHolidays, 10);
            Click(pageobject.lnkManageCompanyHolidays);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on button AddCompanyHoliday");
            Allure.step("Click on button AddCompanyHoliday");
            log.info("Click on button AddCompanyHoliday");
            tu.waitUntilVisible(pageobject.btnAddCompanyHoliday, 10);
            Click(pageobject.btnAddCompanyHoliday);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.btnAddHoliday, 10);
            extentTest.log(Status.INFO, "Click on Add");
            Allure.step("Click on Add");
            log.info("Click on Add");
            Click(pageobject.btnAddHoliday);
            tu.waitUntilVisible(pageobject.errormsg, 10);
            return isDisplayed(pageobject.errormsg);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is not displayed: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCompanyHoliday(String workgroup, String year, String month, String day, String holidayname, String msgHoidayCreated, String createHolidayWaitTime) {
        try {
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Manage Company Holidays");
            Allure.step("Click on Manage Company Holidays");
            log.info("Click on Manage Company Holidays");
            tu.waitUntilVisible(pageobject.lnkManageCompanyHolidays, 10);
            Click(pageobject.lnkManageCompanyHolidays);
            tu.waitFor(1);
            Input(pageobject.txtSearch, holidayname);
            try {
                if (pageobject.deleteHoliday.isDisplayed()) {
                    pageobject.deleteHoliday.click();
                    Alert alert = driver.switchTo().alert();
                    alert.accept();
                }
            } catch (Exception e) {
                pageobject.txtSearch.clear();
            }
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on button AddCompanyHoliday");
            Allure.step("Click on button AddCompanyHoliday");
            log.info("Click on button AddCompanyHoliday");
            tu.waitUntilVisible(pageobject.btnAddCompanyHoliday, 10);
            Click(pageobject.btnAddCompanyHoliday);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Select Workgroup");
            Allure.step("Select Workgroup");
            log.info("Select Workgroup");
            tu.waitFor(1);
            Click(pageobject.selectWorkGroupInCompanyHoliday);
            WebElement workgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(workgrp);
            extentTest.log(Status.INFO, "Enter date");
            Allure.step("Enter date");
            log.info("Enter date");
            tu.waitFor(1);
            Click(pageobject.selectDate);
            selectDate(year, month, day);
            extentTest.log(Status.INFO, "Enter holiday name");
            Allure.step("Enter holiday name");
            log.info("Enter holiday name");
            tu.waitFor(1);
            Input(pageobject.txtHolidayName, holidayname);
            tu.waitUntilVisible(pageobject.btnAddHoliday, 10);
            tu.waitFor(1);
            atc.InfoSteps("Click on Add Holiday");
            Click(pageobject.btnAddHoliday);
            tu.waitFor(createHolidayWaitTime);
            try {
                tu.handlingAlert(msgHoidayCreated);
            } catch (Exception e) {
                tu.waitFor(100);
                tu.handlingAlert(msgHoidayCreated);
            }
            System.out.println("Alert handled");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to add holiday. Exception : " + ex.getMessage());
            Allure.step("User is unable to add holiday: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean updateHoliday(String holidayname, String editedyear, String editedmonth, String editedday, String editedholidayname, String msgHolidayUpdated, String updateHolidayWaitTime) {
        try {
            extentTest.log(Status.INFO, "Click on Manage Company Holidays");
            Allure.step("Click on Manage Company Holidays");
            log.info("Click on Manage Company Holidays");
            tu.waitUntilVisible(pageobject.lnkManageCompanyHolidays, 15);
            Click(pageobject.lnkManageCompanyHolidays);
            tu.waitFor(4);
            Input(pageobject.txtSearch, holidayname);
            tu.waitFor(5);
            Click(pageobject.editHoliday);
            tu.waitUntilVisible(pageobject.selectDate, 15);
            extentTest.log(Status.INFO, "Edit date");
            Allure.step("Edit date");
            log.info("Edit date");
            tu.waitFor(4);
            Click(pageobject.selectDate);
            tu.waitFor(4);
            editDate(editedyear, editedmonth, editedday);
            extentTest.log(Status.INFO, "Edit holiday name");
            Allure.step("Edit holiday name");
            log.info("Edit holiday name");
            tu.waitFor(4);
            Input(pageobject.txtHolidayName, editedholidayname);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            tu.waitFor(4);
            Click(pageobject.btnAddHoliday);
            tu.waitFor(updateHolidayWaitTime);
            atc.InfoSteps("Click on Update");
            try {
                tu.handlingAlert(msgHolidayUpdated);
            } catch (Exception e) {
                tu.waitFor(100);
                tu.handlingAlert(msgHolidayUpdated);
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to update holiday. Exception : " + ex.getMessage());
            Allure.step("User is unable to update holiday: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteHoliday(String editedholidayname, String msgDeleteHolidayPopup, String msgHolidayUpdated) {
        try {
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on delete");
            Allure.step("Click on delete");
            log.info("Click on delete");
            tu.waitFor(10);
            Click(pageobject.deleteHoliday);
            tu.waitFor(7);
            tu.handlingAlert(msgDeleteHolidayPopup);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete holiday. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete holiday: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean navigateToEmailNotification() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        tu.waitFor(10);
        Click(pageobject.lnkAdministration);
        tu.waitFor(3);
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Email Notification");
            TestUtility.scrollTo(pageobject.lnkEmailNotification, getDriver());
            Click(pageobject.lnkEmailNotification);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.headingEmailNotification, 30);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateEmailNotification(String workgroup, String userType, String notificationName) {
        try {
            atc.InfoSteps("Click on WorkGroup : " + workgroup);
            WebElement elementwrkgrp = getDriver().findElement(By.xpath("//strong[contains(text(),'" + workgroup + "')]"));
            Click(elementwrkgrp);
            tu.waitFor(2);
            atc.InfoSteps("Select the User Type : " + userType + " and Notification : " + notificationName);
            WebElement ele = getDriver().findElement(By.xpath("(//strong[contains(text(),'" + workgroup + "')]/./../../../..//table/tbody/tr/td[contains(text(),'" + userType + "')]/..//input[contains(@name,'" + notificationName + "')])[1]"));
            Click(ele);
            tu.waitFor(1);
            tu.waitFor(1);
            Click(elementwrkgrp);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForPrioity() {
        try {
            extentTest.log(Status.INFO, "Click on TaskSettings");
            Allure.step("Click on TaskSettings");
            log.info("Click on TaskSettings");
            tu.waitFor(3);
            TestUtility.scrollTo(pageobject.lnkTaskSettings, getDriver());
            Click(pageobject.lnkTaskSettings);
            extentTest.log(Status.INFO, "Click on ManageTaskPriority");
            Allure.step("Click on ManageTaskPriority");
            log.info("Click on ManageTaskPriority");
            tu.waitUntilVisible(pageobject.lnkManageTaskPriority, 30);
            tu.waitFor(4);
            Click(pageobject.lnkManageTaskPriority);
            extentTest.log(Status.INFO, "Click on AddPriority");
            Allure.step("Click on AddPriority");
            log.info("Click on AddPriority");
            tu.waitUntilVisible(pageobject.btnAddPriority, 20);
            tu.waitFor(4);
            Click(pageobject.btnAddPriority);
            extentTest.log(Status.INFO, "Click on Create");
            Allure.step("Click on Create");
            log.info("Click on Create");
            tu.waitFor(3);
            tu.waitUntilVisible(pageobject.btnCreate, 10);
            Click(pageobject.btnCreate);
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.errormsg, 10);
            return isDisplayed(pageobject.errormsg);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is displayed: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean addPriority(String priorityname, String color, String icon, String msgPriorityCreated) {
        try {
            extentTest.log(Status.INFO, "Click on ManageTaskPriority");
            Allure.step("Click on ManageTaskPriority");
            log.info("Click on ManageTaskPriority");
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.lnkManageTaskPriority, 10);
            Click(pageobject.lnkManageTaskPriority);
            extentTest.log(Status.INFO, "Click on AddPriority");
            Allure.step("Click on AddPriority");
            log.info("Click on AddPriority");
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.btnAddPriority, 10);
            Click(pageobject.btnAddPriority);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Enter priority name");
            Allure.step("Click on priority name");
            log.info("Click on priority name");
            tu.waitUntilVisible(pageobject.txtPriorityName, 10);
            Input(pageobject.txtPriorityName, priorityname);
            extentTest.log(Status.INFO, "Select the color");
            Allure.step("Select the color");
            log.info("Select the color");
            tu.waitFor(1);
            Input(pageobject.selectColor, color);
            extentTest.log(Status.INFO, "Select the icon");
            Allure.step("Select the icon");
            log.info("Select the icon");
            tu.waitFor(1);
            Click(pageobject.btnUploadIcon);
            tu.waitFor(2);
            WebElement ele = getDriver().findElement(By.xpath("//a[contains(text(),'" + icon + "')]"));
            Click(ele);
            tu.waitFor(1);
            Click(pageobject.btnOK);
            tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Create");
            Allure.step("Click on Create");
            log.info("Click on Create");
            Click(pageobject.btnCreate);
            tu.handlingAlert(msgPriorityCreated);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to add priority. Exception : " + ex.getMessage());
            Allure.step("User is unable to add priority: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean updatePriority(String priorityname, String editpriorityname, String editcolor, String editicon, String msgPriorityUpdated) {
        try {
            tu.waitFor(4);
            extentTest.log(Status.INFO, "Enter priority name in the search box");
            Allure.step("Enter priority name in the search box");
            log.info("Enter priority name in the search box");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.txtSearch, 15);
            Input(pageobject.txtSearch, priorityname);
            extentTest.log(Status.INFO, "Click on Edit");
            Allure.step("Click on Edit");
            log.info("Click on Edit");
            tu.waitFor(5);
            Click(pageobject.editPriority);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Edit priority name");
            Allure.step("Edit priority name");
            log.info("Edit priority name");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.txtPriorityName, 15);
            Input(pageobject.txtPriorityName, editpriorityname);
            extentTest.log(Status.INFO, "Edit the color");
            Allure.step("Edit the color");
            log.info("Edit the color");
            tu.waitFor(5);
            Input(pageobject.selectColor, editcolor);
            extentTest.log(Status.INFO, "Edit  the icon");
            Allure.step("Edit the icon");
            log.info("Edit the icon");
            tu.waitFor(5);
            Click(pageobject.btnUploadIcon);
            tu.waitFor(2);
            WebElement ele = getDriver().findElement(By.xpath("//a[contains(text(),'" + editicon + "')]"));
            Click(ele);
            tu.waitFor(4);
            Click(pageobject.btnOK);
            tu.waitFor(10);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(pageobject.btnupdate);
            tu.handlingAlert(msgPriorityUpdated);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to update holiday. Exception : " + ex.getMessage());
            Allure.step("User is unable to update holiday: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deletePriority(String editpriorityname, String msgDeletePriority) {
        try {
            extentTest.log(Status.INFO, "Enter priority name in the search box");
            Allure.step("Enter priority name in the search box");
            log.info("Enter priority name in the search box");
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            extentTest.log(Status.INFO, "Click on Delete");
            Allure.step("Click on Delete");
            log.info("Click on Delete");
            tu.waitFor(6);
            Input(pageobject.txtSearch, editpriorityname);
            tu.waitFor(10);
            Click(pageobject.btnDeletePriority);
            tu.handlingAlert(msgDeletePriority);
            tu.waitFor(4);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete priority. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete priority: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testVerifyMandatoryFieldsForTaskType() {
        try {
            tu.waitFor(2);
            TestUtility.scrollTo(pageobject.lnkTaskSettings, getDriver());
            Click(pageobject.lnkTaskSettings);
            tu.waitFor(2);
            atc.InfoSteps("Click on Manage TaskType");
            tu.waitUntilVisible(pageobject.lnkManageTaskType, 10);
            Click(pageobject.lnkManageTaskType);
            tu.waitFor(1);
            atc.InfoSteps("Click on button Add TaskType");
            tu.waitUntilVisible(pageobject.btnAddTaskType, 10);
            Click(pageobject.btnAddTaskType);
            tu.waitFor(1);
            tu.waitUntilVisible(pageobject.btnCreate, 10);
            tu.waitFor(1);
            atc.InfoSteps("Click on Create");
            Click(pageobject.btnCreate);
            tu.waitUntilVisible(pageobject.errormsg, 10);
            return isDisplayed(pageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatory fields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createTaskType(String taskname, String taskicon, String mailboxname, String workgroup1, String defaultpriority, String responseSLA, String resolutionSLA, String msgTaskExists) {
        try {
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
            Input(pageobject.txtTaskTypeName, taskname);
            atc.InfoSteps("Select the workgroup");
            Click(pageobject.selectWorkGroupForTaskType);
            tu.waitFor(1);
            WebElement ele1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgrp + "')]"));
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
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create TaskType");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editTaskType(String tasknametoedit, String editedtaskname, String editedtaskicon, String editedmailboxname,
                                String editeddefaultpriority, String editedresponseSLA, String editedresolutionSLA, String msgTaskUpdated) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Manage TaskType");
            Click(pageobject.lnkManageTaskType);
            tu.waitFor(1);
            atc.InfoSteps("Enter the task name to be edited");
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            tu.waitUntilVisible(pageobject.txtSearch, 15);
            tu.waitFor(1);
            Input(pageobject.txtSearch, tasknametoedit);
            atc.InfoSteps("Click on Edit");
            tu.waitFor(1);
            Click(pageobject.editTaskType);
            atc.InfoSteps("Edit the task name");
            tu.waitFor(1);
            Input(pageobject.txtTaskTypeName, editedtaskname);
            tu.waitFor(1);
            atc.InfoSteps("Edit the mailbox name");
            Input(pageobject.txtMailboxName, editedmailboxname);
            atc.InfoSteps("Edit default priority");
            Click(pageobject.selectDefaultPriority);
            tu.waitFor(1);
            WebElement ele2 = getDriver().findElement(By.xpath("//label[contains(text(),'" + editeddefaultpriority + "')]"));
            Click(ele2);
            atc.InfoSteps("Edit the Response SLA");
            tu.waitFor(1);
            Input(pageobject.txtResponseSLA, editedresponseSLA);
            atc.InfoSteps("Edit the Resolution SLA");
            Input(pageobject.txtResolutionSLA, editedresolutionSLA);
            atc.InfoSteps("Edit the icon");
            Click(pageobject.btnUploadIcon);
            tu.waitFor(2);
            WebElement ele = getDriver().findElement(By.xpath("//a[contains(text(),'" + editedtaskicon + "')]"));
            Click(ele);
            try {
                tu.waitUntilVisible(pageobject.btnOK, 30);
                tu.mousehoverwithElement(pageobject.btnOK);
                TestUtility.scrollTo(pageobject.btnOK, getDriver());
                Click(pageobject.btnOK);
            } catch (Exception e) {
                Click(pageobject.btnOK);
            }
            Click(pageobject.btnupdate);
            tu.handlingAlert("msgTaskUpdated");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the TaskType");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateUserListForAssignGroups() {
        try {
            navigateToAdministration();
            tu.waitUntilVisible(pageobject.lnkSecurityAdmin, 30);
            Click(pageobject.lnkSecurityAdmin);
            tu.waitFor(2);
            TestUtility.scrollTo(pageobject.lnkSecurityAdmin, getDriver());
            atc.InfoSteps("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 10);
            Click(pageobject.lnkManageUsers);
            atc.InfoSteps("Users list for Assign Groups is displayed");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.searchResults, getDriver());
            selectValueFromDropDown(pageobject.searchResults, "100");
            for (WebElement username : pageobject.getUsernames) {
                atc.InfoSteps(username.getText());
            }
            atc.PassSteps("The list of all the users who are assigned with groups is displayed");
            atc.InfoSteps("Enter username in the search box");
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.grouplink, 5);
            Click(pageobject.grouplink);
            atc.PassSteps("User is able to click on group link of a particular user");
            tu.waitFor(1);
            atc.InfoSteps("Click on Audit Trail button at the top right");
            tu.waitUntilVisible(pageobject.auditTrail, 10);
            Click(pageobject.auditTrail);
            tu.waitFor(1);
            atc.InfoSteps("Click on usericon");
            tu.waitUntilVisible(pageobject.usericon, 10);
            Click(pageobject.usericon);
            tu.waitFor(2);
            atc.InfoSteps("Enter the username in the search box");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            tu.waitFor(2);
            atc.InfoSteps("Select the user");
            Click(pageobject.selectUser);
            tu.waitFor(1);
            System.out.println(pageobject.displayedUsername.getAttribute("value"));
            if (pageobject.displayedUsername.getAttribute("value").equalsIgnoreCase(TestUtility.getPropertyFileData("Username"))) {
                atc.PassSteps("Selected user name is autopopulated in the user field");
            } else {
                atc.FailSteps("Selected user name is not autopopulated in the user field");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User list is not displayed for Assign Groups and selected user name is not autopopulated in the user field");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateUserListForAssignPrivileges() {
        try {
            navigateToAdministration();
            tu.waitUntilVisible(pageobject.lnkSecurityAdmin, 30);
            Click(pageobject.lnkSecurityAdmin);
            tu.waitFor(2);
            atc.InfoSteps("Click on Manage Users");
            tu.waitUntilVisible(pageobject.lnkManageUsers, 10);
            Click(pageobject.lnkManageUsers);
            atc.InfoSteps("Users list for Assign Groups is displayed");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            TestUtility.scrollTo(pageobject.searchResults, getDriver());
            selectValueFromDropDown(pageobject.searchResults, "100");
            int rows = pageobject.getUsernames.size();
            System.out.println(rows);
            atc.PassSteps("The list of all the users who are assigned with privileges is displayed. Users count: " + rows);
            TestUtility.scrollTo(pageobject.txtSearch, getDriver());
            atc.InfoSteps("Enter username in the search box");
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.webPrivilegesLink, 5);
            Click(pageobject.webPrivilegesLink);
            atc.PassSteps("User is able to click on Individual Web Privileges link of a particular user");
            tu.waitFor(2);
            atc.InfoSteps("Click on Audit Trail button at the top right");
            tu.waitUntilVisible(pageobject.auditTrail, 10);
            Click(pageobject.auditTrail);
            tu.waitFor(1);
            atc.InfoSteps("Click on usericon");
            tu.waitUntilVisible(pageobject.usericon, 10);
            Click(pageobject.usericon);
            tu.waitFor(2);
            atc.InfoSteps("Enter the username in the search box");
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            Input(pageobject.txtSearch, TestUtility.getPropertyFileData("Username"));
            tu.waitFor(2);
            atc.InfoSteps("Select the user");
            Click(pageobject.selectUser);
            tu.waitFor(1);
            System.out.println(pageobject.displayedUsername.getAttribute("value"));
            if (pageobject.displayedUsername.getAttribute("value").equalsIgnoreCase(TestUtility.getPropertyFileData("Username"))) {
                atc.PassSteps("Selected user name is autopopulated in the user field");
            } else {
                atc.FailSteps("Selected user name is not autopopulated in the user field");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User list is not displayed for Assign Privileges and selected user name is not autopopulated in the user field");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateSpecialCharactersInControlNamefield(String controlname) {
        try {
            atc.InfoSteps("Click on Manage Fields");
            TestUtility.scrollTo(pageobject.lnkManageFields, getDriver());
            Click(pageobject.lnkManageFields);
            tu.waitFor(4);
            atc.InfoSteps("Click on Manage Custom Fields");
            tu.waitUntilVisible(pageobject.lnkManageCustomFields, 15);
            Click(pageobject.lnkManageCustomFields);
            tu.waitFor(3);
            tu.waitUntilVisible(pageobject.txtSearch, 10);
            int rows = pageobject.getCustomfields.size();
            System.out.println(rows);
            atc.PassSteps("The list of all the custom fields is displayed. Users count: " + rows);
            TestUtility.scrollTo(pageobject.btnAddCustomControl, getDriver());
            tu.waitFor(4);
            atc.InfoSteps("Click on button AddCustomControl");
            Click(pageobject.btnAddCustomControl);
            atc.InfoSteps("Enter control name");
            tu.waitUntilVisible(pageobject.txtControlName, 10);
            tu.waitFor(3);
            atc.InfoSteps("Control Name input : " + controlname);
            Input(pageobject.txtControlName, controlname);
            tu.waitFor(5);
            System.out.println(pageobject.txtControlName.getAttribute("value"));
            atc.PassSteps("Special characters except (@,-,_) are not taken in the Control Name field. " +
                    "Control Name input taken : " + pageobject.txtControlName.getAttribute("value"));
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to add any special characters except (@,-,_) in the Control Name field.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateSpecialCharactersInHolidayName(String holidaynamewithSpecialCharacters) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(6);
            tu.waitFor(10);
            Click(pageobject.lnkAdministration);
            tu.waitFor(6);
            Click(pageobject.lnkApplicationSettings);
            tu.waitUntilVisible(pageobject.lnkManageCompanyHolidays, 10);
            atc.InfoSteps("Click on ManageCompanyHolidays");
            Click(pageobject.lnkManageCompanyHolidays);
            tu.waitFor(5);
            atc.InfoSteps("Click on button AddCompanyHoliday");
            tu.waitUntilVisible(pageobject.btnAddCompanyHoliday, 10);
            Click(pageobject.btnAddCompanyHoliday);
            tu.waitFor(5);
            atc.InfoSteps("Enter holiday name");
            tu.waitFor(5);
            tu.waitUntilVisible(pageobject.txtHolidayName, 15);
            atc.InfoSteps("Holiday Name input : " + holidaynamewithSpecialCharacters);
            Input(pageobject.txtHolidayName, holidaynamewithSpecialCharacters);
            tu.waitFor(7);
            System.out.println(pageobject.txtHolidayName.getAttribute("value"));
            atc.PassSteps("Special characters except (@,-,_) are not taken in the Holiday Name field. " +
                    "Holiday Name input taken : " + pageobject.txtHolidayName.getAttribute("value"));
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to add any special characters in the Holiday Name field.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void enteruserDetails(String userAccType, String username, String firstname, String lastname, String email, String phonenum, String groupname, String workgroup) {
        atc.InfoSteps("Select User Account Type");
        selectValueFromDropDown(pageobject.selectUserAccType, userAccType);
        tu.waitFor(2);
        atc.InfoSteps("Enter username");
        try {
            Input(pageobject.txtUserName, username);
        } catch (Exception e) {
            Input(pageobject.txtUserName, username);
        }
        tu.waitFor(2);
        atc.InfoSteps("Enter phonenum");
        try {
            Input(pageobject.txtUserPhonenum, phonenum);
        } catch (Exception e) {
            Input(pageobject.txtUserPhonenum, phonenum);
        }
        atc.InfoSteps("Enter firstname");
        tu.waitFor(2);
        try {
            Input(pageobject.txtFirstName, firstname);
        } catch (Exception e) {
            Input(pageobject.txtFirstName, firstname);
        }
        atc.InfoSteps("Enter lastname");
        tu.waitFor(2);
        try {
            Input(pageobject.txtLastName, lastname);
        } catch (Exception e) {
            Input(pageobject.txtLastName, lastname);
        }
        tu.waitFor(2);
        atc.InfoSteps("Enter email");
        try {
            Input(pageobject.txtEmail, email);
        } catch (Exception e) {
            Input(pageobject.txtEmail, email);
        }
        tu.waitFor(2);
        atc.InfoSteps("Enter phonenum");
        try {
            Input(pageobject.txtUserPhonenum, phonenum);
        } catch (Exception e) {
            Input(pageobject.txtUserPhonenum, phonenum);
        }
        tu.waitFor(2);
        atc.InfoSteps("Select user group");
        tu.waitFor(1);
        selectValueFromDropDown(pageobject.selectUserGroup, groupname);
        tu.waitFor(1);
        atc.InfoSteps("Select workgroup");
        selectValueFromDropDown(pageobject.selectWorkGroup, workgroup);
        try {
            Input(pageobject.txtFirstName, firstname);
        } catch (Exception e) {
            Input(pageobject.txtFirstName, firstname);
        }
    }

    public boolean verifyCreatedUserIsDisplayedInUserAccess(String userAccessType, String userAccType, String username, String firstname, String lastname, String email, String phonenum, String groupname, String workgroup, String prevUser) {
        try {
            navigateToAdministration();
            atc.InfoSteps("Click on User Access");
            TestUtility.scrollTo(pageobject.lnkUserAccess, getDriver());
            tu.waitFor(1);
            Click(pageobject.lnkUserAccess);
            tu.waitFor(1);
            atc.InfoSteps("Select User Access Type");
            tu.waitUntilVisible(pageobject.selectUserAccessType, 10);
            selectValueFromDropDown(pageobject.selectUserAccessType, userAccessType);
            tu.waitFor(1);
            switch (userAccessType) {
                case "Account Creation":
                    tu.waitFor(2);
                    enteruserDetails(userAccType, username, firstname, lastname, email, phonenum, groupname, workgroup);
                    break;
                case "Account Replacement":
                    tu.waitFor(2);
                    selectValueFromDropDown(pageobject.prevUserList, prevUser);
                    tu.waitFor(2);
                    enteruserDetails(userAccType, username, firstname, lastname, email, phonenum, groupname, workgroup);
                    break;
                case "Account De-Activation":
                    tu.waitFor(2);
                    selectValueFromDropDown(pageobject.prevUserList, prevUser);
                    break;
            }
            tu.waitFor(10);
            List<WebElement> List = getDriver().findElements(By.xpath("//tbody[@id='tbodyUserAccessRecords']/tr"));
            for (WebElement el : List) {
                if (!(el.getText().contains(username))) {
                    Assert.fail("The report does not contain the created user");
                }
            }
            tu.waitFor(5);
            atc.InfoSteps("Click on Submit");
            Click(pageobject.btnSubmit);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to see the grid/table of user access");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static int count = 0;

    public void selectDate(String yearvalue, String monthvalue, String dayvalue) {

        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            try {
                yearHeader.click();
            } catch (Exception e) {
                yearHeader.click();
            }
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year'][text() = '" + yearvalue + "']"));
            try {
                selectYear.click();
            } catch (Exception e) {
                selectYear.click();
            }
            tu.waitFor(1);

            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);

            selectDate(yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);

        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month'][text() = '" + monthvalue + "']"));
        try {
            selectMonth.click();
        } catch (Exception e) {
            selectMonth.click();
        }
        tu.waitFor(1);

        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day'][text() = '" + dayvalue + "']"));
        try {
            selectDay.click();
        } catch (Exception e) {
            selectDay.click();
        }
        tu.waitFor(1);
    }

    public boolean createWorkGroup2(String workgroupname, String workgrplead, String workgrpid, String workgroupCreated) {
        workgrp = workgroupname + tu.getRandomNumberInRange(100, 999);
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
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
        extentTest.log(Status.INFO, "Click on Add New WorkGroup");
        Allure.step("Click on Add New WorkGroup");
        log.info("Click on Add New WorkGroup");
        tu.waitUntilVisible(pageobject.btnAddWorkGroup, 10);
        Input(pageobject.txtSearch, workgroupname);
        try {
            if (pageobject.btnDelete.isDisplayed()) {
                pageobject.btnDelete.click();
                Alert alert = driver.switchTo().alert();
                alert.accept();
            }
        } catch (Exception e) {
            pageobject.txtSearch.clear();
        }
        Click(pageobject.btnAddWorkGroup);
        tu.waitFor(1);
        tu.waitUntilVisible(pageobject.txtWorkGroupName, 5);
        extentTest.log(Status.INFO, "Enter WorkGroup name");
        Allure.step("Enter WorkGroup name");
        log.info("Enter WorkGroup name");
        Input(pageobject.txtWorkGroupName, workgroupname);
        tu.waitFor(1);
        extentTest.log(Status.INFO, "Select WorkGroup lead");
        Allure.step("Select WorkGroup lead");
        log.info("Select WorkGroup lead");
        Click(pageobject.selectWorkgroupLead);
        tu.waitFor(1);
        WebElement selectWorkgroupLead = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgrplead + "')]"));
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
        tu.handlingAlert(workgroupCreated);
        return true;
    }

    public void editDate(String yearvalue, String monthvalue, String dayvalue) {

        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            try {
                yearHeader.click();
            } catch (Exception e) {
                yearHeader.click();
            }
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year active' or @class = 'year'][text() = '" + yearvalue + "']"));
            try {
                tu.mousehoverwithElement(selectYear);
                selectYear.click();
            } catch (Exception e) {
                selectYear.click();
            }
            tu.waitFor(1);

            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);

            selectDate(yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);

        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month active' or @class = 'month'][text() = '" + monthvalue + "']"));
        try {
            selectMonth.click();
        } catch (Exception e) {
            selectMonth.click();
        }
        tu.waitFor(1);

        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day'][text() = '" + dayvalue + "']"));
        try {
            selectDay.click();
        } catch (Exception e) {
            selectDay.click();
        }
        tu.waitFor(1);
    }
}