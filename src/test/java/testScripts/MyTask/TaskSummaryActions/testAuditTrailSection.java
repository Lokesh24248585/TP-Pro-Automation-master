package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.AuditTrailComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAuditTrailSection extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn" , "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate the Audit trail is created for a manually created task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAuditTrailSection__test_verify_audit_trail_creation(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        AuditTrailComponent auditComponent = new AuditTrailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the Audit trail is created for a manually created task");
        Allure.step("Validate the Audit trail is created for a manually created task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(auditComponent.testAuditTrailCreation());
        Allure.step("Audit trail is created for a manually created task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Audit trail is created for a manually created task successfully");
    }

    @Test(description = "Verify the user is able to create a new note for a manually created task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAuditTrailSection__test_verify_audit_trail_creation",groups = {"Regression"})
    public void testAuditTrailSection__test_verify_mandatory_fields_empty_in_note_creation(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        AuditTrailComponent auditComponent = new AuditTrailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the mandatory fields empty error message in note creation");
        Allure.step("Verify the mandatory fields empty error message in note creation");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(auditComponent.testMandatoryFieldsEmptyInNoteCreation());
        Allure.step("Mandatory fields empty error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields empty error message is displayed successfully");
    }

    @Test(description = "Verify the user is able to create a new note for a manually created task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testAuditTrailSection__test_verify_audit_trail_creation",groups = {"Regression"})
    public void testAuditTrailSection__test_verify_note_creation(Map<String, String> rowData) {

        AuditTrailComponent auditComponent = new AuditTrailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to create a new note for a manually created task");
        Allure.step("Verify the user is able to create a new note for a manually created task");
        TestUtility.validateIfTrue(auditComponent.testNoteCreation(rowData.get("NoteCategory"), rowData.get("Note"), rowData.get("AttachNoteFile"), props.getProperty("taskFile"), rowData.get("AddTask"), rowData.get("AddTaskID"), rowData.get("msgNoteCreation")));
        Allure.step("user is able to create a new note for a manually created task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create a new note for a manually created task successfully");
    }

    @Test(description = "Verify the user is able to see the newly created note"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testAuditTrailSection__test_verify_note_creation",groups = {"Regression"})
    public void testAuditTrailSection__test_verify_note_updated_in_search_note(Map<String, String> rowData) {

        AuditTrailComponent auditComponent = new AuditTrailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to see the newly created note");
        Allure.step("Verify the user is able to see the newly created note");
        TestUtility.validateIfTrue(auditComponent.testSearchNoteTable(rowData.get("Note"), rowData.get("AttachNoteFile")));
        Allure.step("user is able to see the newly created note", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to see the newly created note");
    }

    @Test(description = "Verify the user is able to delete the note"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testAuditTrailSection__test_verify_note_updated_in_search_note",groups = {"Regression"})
    public void testAuditTrailSection__test_delete_note_updated_in_search_note(Map<String, String> rowData) {

        AuditTrailComponent auditComponent = new AuditTrailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to delete the note");
        Allure.step("Verify the user is able to delete the note");
        TestUtility.validateIfTrue(auditComponent.testDeleteNote(rowData.get("Note"), rowData.get("msgDelete"), rowData.get("confirmationMsg")));
        Allure.step("user is able to delete the note", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to delete the note");
    }
}