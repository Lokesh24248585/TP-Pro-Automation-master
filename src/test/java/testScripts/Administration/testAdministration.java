package testScripts.Administration;

import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import com.aventstack.extentreports.Status;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.AdministrationTestComponents;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAdministration extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate Create WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateCreateWorkGroup(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(administrationTestComponents.createWorkGroup(rowData.get("workgroupname"), rowData.get("workgrplead"), rowData.get("workgrpid"), rowData.get("workgroupCreated"), rowData.get("msgworkgrpmemberUpdated")));
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Validate Mandatoryfileds Error Message For TaskType"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testAdministration__validateCreateWorkGroup")
    public void testAdministration__validateMandatoryfiledsErrorMessageForTaskType(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Mandatory fields Error Message For TaskType is displayed");
        Allure.step("Validate Mandatory fields Error Message For TaskType is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForTaskType());
        Allure.step("Mandatory fields Error Message For TaskType is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields Error Message For TaskType is displayed");
    }

    @Test(description = "Validate Create TaskType"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testAdministration__validateMandatoryfiledsErrorMessageForTaskType")
    public void testAdministration__validateCreateTaskType(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to create TaskType");
        Allure.step("Verify user is able to create TaskType");
        TestUtility.validateIfTrue(administrationTestComponents.createTaskType(rowData.get("taskname"), rowData.get("taskicon"), rowData.get("mailboxname"), rowData.get("workgroupname"), rowData.get("defaultpriority"), rowData.get("responseSLA"), rowData.get("resolutionSLA"), rowData.get("msgTaskExists")));
        Allure.step("User is able to create TaskType", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create TaskType");
    }

    @Test(description = "Validate Edit TaskType"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testAdministration__validateCreateTaskType")
    public void testAdministration__validateEditTaskType(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit TaskType");
        Allure.step("Verify user is able to edit TaskType");
        TestUtility.validateIfTrue(administrationTestComponents.editTaskType(rowData.get("tasknametoedit"), rowData.get("editedtaskname"), rowData.get("editedtaskicon"), rowData.get("editedmailboxname"),
                rowData.get("editeddefaultpriority"), rowData.get("editedresponseSLA"), rowData.get("editedresolutionSLA"), rowData.get("msgTaskUpdated")));
        Allure.step("User is able to edit TaskType", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit TaskType");
    }

    @Test(description = "Validate Created WorkGroup Is Displayed In CreateTask"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testAdministration__validateEditTaskType")
    public void testAdministration__validateCreatedWorkGroupIsDisplayedInCreateTask(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is displayed in CreateTask");
        Allure.step("Verify workgroup is displayed in CreateTask");
        TestUtility.validateIfTrue(administrationTestComponents.verifyWorkgroupIsDisplayedInCreateTask(rowData.get("workgroupname")));
        Allure.step("Workgroup is displayed in CreateTask successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Workgroup is displayed in CreateTask successfully");
    }

    @Test(description = "Validate Created TaskType Is Displayed In CreateTask"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testAdministration__validateCreatedWorkGroupIsDisplayedInCreateTask")
    public void testAdministration__validateCreatedTaskTypeIsDisplayedInCreateTask(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify TaskType is displayed");
        Allure.step("Verify TaskType is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.verifyCreatedTaskTypeIsDisplayed(rowData.get("editedtaskname")));
        Allure.step("TaskType is displayed in CreateTask successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TaskType is displayed in CreateTask successfully");
    }

    @Test(description = "Validate Delete WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testAdministration__validateCreatedTaskTypeIsDisplayedInCreateTask")
    public void testAdministration__validateDeleteWorkGroup(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(administrationTestComponents.deleteWorkgroup(rowData.get("workgroupname")));
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Validate Mandatory fields Error Message For Manage WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testAdministration__validateDeleteWorkGroup")
    public void testAdministration__verifyMandatoryfieldsErrorMessageForManageWorkGroups(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate mandatory fields error message for Manage WorkGroups is displayed");
        Allure.step("Validate mandatory fields error message for Manage WorkGroups is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForManageWorkGroups());
        Allure.step("Mandatory fields error message for is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields error message for Manage WorkGroups is displayed successfully");
    }

    @Test(description = "Validate Note Creation"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testAdministration__verifyMandatoryfieldsErrorMessageForManageWorkGroups")
    public void testAdministration__createNote(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify note is created and is displayed in the search note results");
        Allure.step("Verify note is created and is displayed in the search note results");
        TestUtility.validateIfTrue(administrationTestComponents.createNote((rowData.get("note")), (rowData.get("notecreated")), rowData.get("notedeleted")));
        Allure.step("Note is created and is displayed in the search note results successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Note is created and is displayed in the search note results successfully");
    }

    @Test(description = "Validate Note Creation In Assign Groups Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testAdministration__createNote")
    public void testAdministration__createNoteInAssignGroupsPage(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify note is created for Assign groups and is displayed in the search note results");
        Allure.step("Verify note is created for Assign groups and is displayed in the search note results");
        TestUtility.validateIfTrue(administrationTestComponents.createNoteInAssignGroupsPage((rowData.get("note")), (rowData.get("notecreated")), rowData.get("notedeleted")));
        Allure.step("Note is created for Assign groups and is displayed in the search note results successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Note is created for Assign groups and is displayed in the search note results successfully");
    }

    @Test(description = "Validate Note Creation In Assign Privileges Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testAdministration__createNoteInAssignGroupsPage")
    public void testAdministration__createNoteInAssignPrivilegesPage(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify note is created for Assign Privileges and is displayed in the search note results");
        Allure.step("Verify note is created for Assign Privileges and is displayed in the search note results");
        TestUtility.validateIfTrue(administrationTestComponents.createNoteInAssignPrivilegesPage((rowData.get("note")), (rowData.get("notecreated")), rowData.get("notedeleted")));
        Allure.step("Note is created for Assign Privileges and is displayed in the search note results successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Note is created for Assign Privileges and is displayed in the search note results successfully");
    }

    @Test(description = "ValidateUserListForAssignGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testAdministration__validateUserListForAssignGroups(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user list is displayed for Assign Groups and selected user is autopopulated in the user field");
        Allure.step("Verify user list is displayed for Assign Groups and selected user is autopopulated in the user field");
        TestUtility.validateIfTrue(administrationTestComponents.validateUserListForAssignGroups());
        Allure.step("User list is displayed for Assign Groups and selected user is autopopulated in the user field", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User list is displayed for Assign Groups and selected user is autopopulated in the user field");
    }

    @Test(description = "ValidateUserListForAssignPrivileges"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12)
    public void testAdministration__validateUserListForAssignPrivileges(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user list is displayed for Assign Privileges and selected user is autopopulated in the user field");
        Allure.step("Verify user list is displayed for Assign Privileges and selected user is autopopulated in the user field");
        TestUtility.validateIfTrue(administrationTestComponents.validateUserListForAssignPrivileges());
        Allure.step("User list is displayed for Assign Privileges and selected user is autopopulated in the user field", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User list is displayed for Assign Privileges and selected user is autopopulated in the user field");
    }

    @Test(description = "Validate Create User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13)
    public void testAdministration__createUser(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is created");
        Allure.step("Verify user is created");
        TestUtility.validateIfTrue(administrationTestComponents.createUser((rowData.get("directory")), rowData.get("username"), rowData.get("firstname"), rowData.get("lastname"),
                rowData.get("suffix"), rowData.get("password"), rowData.get("verifypassword"), rowData.get("timezone"), rowData.get("email"), rowData.get("phonenum"),
                rowData.get("licenses"), rowData.get("msgUserCreation"), rowData.get("createuser")));
        Allure.step("User is able to create a new User successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new User successfully");
    }

    @Test(description = "Validate Mandatory fields Error Message For Manage Users"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__verifyMandatoryfieldsErrorMessageForManageUsers(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Mandatory fields Error Message For Manage Users is displayed");
        Allure.step("Validate Mandatory fields Error Message For Manage Users is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForManageUsers());
        Allure.step("Mandatory fields Error Message For Manage Users is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields Error Message For Manage Users is displayed successfully");
    }

    @Test(description = "Validate Update User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testAdministration__verifyMandatoryfieldsErrorMessageForManageUsers")
    public void testAdministration__updateUser(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user details are updated");
        Allure.step("Verify user details are updated");
        TestUtility.validateIfTrue(administrationTestComponents.updateUser((rowData.get("firstname")), (rowData.get("editfirstname")), rowData.get("editlastname"), rowData.get("editemail"),
                rowData.get("edittimezone"), rowData.get("msgUserUpdated")));
        Allure.step("User details are updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User details are updated successfully");
    }

    @Test(description = "Validate Grant or Remove Access"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateGrantOrRemoveAccess(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to grant or remove access");
        Allure.step("Verify user is able to grant or remove access");
        TestUtility.validateIfTrue(administrationTestComponents.verifyGrantOrRemoveAccess((rowData.get("groupname")), (rowData.get("privilegename"))));
        Allure.step("User is able to grant or remove access", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to grant or remove access");
    }

    @Test(description = "Validate Mandatory fields Error Message For Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateMandatoryfieldsErrorMessageForPriority(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatory fields error message is displayed");
        Allure.step("Verify mandatory fields error message is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForPrioity());
        Allure.step("Mandatory fields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields error message is displayed");
    }

    @Test(description = "Validate Add Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateAddPriority(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add priority");
        Allure.step("Verify user is able to add priority");
        TestUtility.validateIfTrue(administrationTestComponents.addPriority(rowData.get("priorityname"), rowData.get("color"),
                rowData.get("icon"), rowData.get("msgPriorityCreated")));
        Allure.step("User is able to add priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to add priority");
    }

    @Test(description = "Validate Update Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateUpdatePriority(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to update priority");
        Allure.step("Verify user is able to update priority");
        TestUtility.validateIfTrue(administrationTestComponents.updatePriority(rowData.get("priorityname"), rowData.get("editpriorityname"),
                rowData.get("editcolor"), rowData.get("editicon"), rowData.get("msgPriorityUpdated")));
        Allure.step("User is able to update priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update priority");
    }

    @Test(description = "Validate Delete Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateDeletePriority(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to delete priority");
        Allure.step("Verify user is able to delete priority");
        TestUtility.validateIfTrue(administrationTestComponents.deletePriority(rowData.get("editpriorityname"), rowData.get("msgDeletePriority")));
        Allure.step("User is able to delete priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete priority");
    }

    @Test(description = "ValidateSpecialCharactersInControlNameField"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateSpecialCharactersInControlNameField(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify User is not able to add any special characters except (@,-,_) in the Control Name field.");
        Allure.step("Verify User is not able to add any special characters except (@,-,_) in the Control Name field.");
        TestUtility.validateIfTrue(administrationTestComponents.validateSpecialCharactersInControlNamefield(rowData.get("controlname")));
        Allure.step("User is not able to add any special characters except (@,-,_) in the Control Name field.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to add any special characters except (@,-,_) in the Control Name field.");
    }

    @Test(description = "Validate Mandatoryfileds Error Message For License"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateMandatoryfiledsErrorMessageForLicense(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate whether all mandatory fields have red asterisk sign and mandatory fields error message is displayed");
        Allure.step("Validate whether all mandatory fields have red asterisk sign and mandatory fields error message is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForLicense());
        Allure.step("All mandatory fields have red asterisk sign and mandatory fields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All mandatory fields have red asterisk sign and mandatory fields error message is displayed");
    }

    @Test(description = "Validate Email"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateEmail(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to see the email id");
        Allure.step("Verify user is able to see the email id");
        TestUtility.validateIfTrue(administrationTestComponents.validateEmail());
        Allure.step("User is able to view the Email", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to view the Email");
    }

    @Test(description = "ValidateSpecialCharactersInHolidayNameField"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateSpecialCharactersInHolidayNameField(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify User is not able to add any special characters in the Holiday Name field.");
        Allure.step("Verify User is not able to add any special characters in the Holiday Name field.");
        TestUtility.validateIfTrue(administrationTestComponents.validateSpecialCharactersInHolidayName(rowData.get("holidaynamewithSpecialCharacters")));
        Allure.step("User is not able to add any special characters in the Holiday Name field.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to add any special characters in the Holiday Name field.");
    }

    @Test(description = "Validate Mandatoryfileds Error Message For Holiday"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateMandatoryfiledsErrorMessageForHoliday(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Mandatory fields Error Message For Holiday is displayed");
        Allure.step("Validate Mandatory fields Error Message For Holiday is displayed");
        TestUtility.validateIfTrue(administrationTestComponents.testVerifyMandatoryFieldsForHoliday());
        Allure.step("Mandatory fields Error Message For Holiday is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields Error Message For Holiday is displayed");
    }

    @Test(description = "Validate Company Holiday"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateCompanyHoliday(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add holiday");
        Allure.step("Verify user is able to add holiday");
        TestUtility.validateIfTrue(administrationTestComponents.validateCompanyHoliday((rowData.get("workgroup")), (rowData.get("year")), (rowData.get("month")), (rowData.get("day")), (rowData.get("holidayname")), rowData.get("msgHolidayCreated"), props.getProperty("createHolidayWaitTime")));
        Allure.step("User is able to add holiday", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to add holiday");
    }

    @Test(description = "Validate Update Company Holiday"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateUpdateCompanyHoliday(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit holiday");
        Allure.step("Verify user is able to edit holiday");
        TestUtility.validateIfTrue(administrationTestComponents.updateHoliday(rowData.get("holidayname"), rowData.get("editedyear"),
                rowData.get("editedmonth"), rowData.get("editedday"), rowData.get("editedholidayname"), rowData.get("msgHolidayUpdated"), props.getProperty("updateHolidayWaitTime")));
        Allure.step("User is able to edit holiday", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit holiday");
    }

    @Test(description = "Validate Delete Company Holiday"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateDeleteCompanyHoliday(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to delete holiday");
        Allure.step("Verify user is able to delete holiday");
        TestUtility.validateIfTrue(administrationTestComponents.deleteHoliday(rowData.get("editedholidayname"), rowData.get("msgDeleteHolidayPopup"), rowData.get("msgHolidayUpdated")));
        Allure.step("User is able to delete holiday", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete holiday");
    }

    @Test(description = "Validate Email Notification"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__navigateToEmailNotification(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select or de-select email notifications");
        Allure.step("Verify user is able to select or de-select email notifications");
        TestUtility.validateIfTrue(administrationTestComponents.navigateToEmailNotification());
        Allure.step("User is able to select or de-select email notifications", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select or de-select email notifications");
    }

    @Test(description = "Validate Email Notification"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAdministration__validateEmailNotification(Map<String, String> rowData) {

        AdministrationTestComponents administrationTestComponents = new AdministrationTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select or de-select email notifications");
        Allure.step("Verify user is able to select or de-select email notifications");
        TestUtility.validateIfTrue(administrationTestComponents.validateEmailNotification(rowData.get("workgroup"), rowData.get("userType"), rowData.get("notificationName")));
        Allure.step("User is able to select or de-select email notifications", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select or de-select email notifications");
    }
}