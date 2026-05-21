package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.CreateComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testFindTaskGrid extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn","Sanity","Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify whether the user is able to navigate to Create new Task tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTaskGrid__test_navigate_to_create_new_task(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate to Create new Task tab and create a new task");
        Allure.step("Verify whether the user is able to navigate to Create new Task tab and create a new task");
        TestUtility.validateIfTrue(findTaskComponent.getFirstTask());
        TestUtility.validateIfTrue(createComponent.testNavigateToCreateTab());
        TestUtility.validateIfTrue(createComponent.validatingCreateNewTaskFields());
        TestUtility.validateIfTrue(createComponent.testMandatoryFields());
        TestUtility.validateIfTrue(createComponent.testTaskReplication(rowData.get("Workgroup"), rowData.get("Replicate"), TestUtility.getPropertyFileData("FirstTask")));
        TestUtility.validateIfTrue(createComponent.testSelectTaskType(rowData.get("Replicate"), rowData.get("TaskType")));
        TestUtility.validateIfTrue(createComponent.validateAssignee(rowData.get("Assignee")));
        TestUtility.validateIfTrue(createComponent.testEnterSystemFields(rowData.get("Replicate"), rowData.get("Assignee"), rowData.get("ClientDetails"), rowData.get("ClientID"), rowData.get("ClientName"), rowData.get("ClientEmail"), rowData.get("FollowUp"), rowData.get("Summary"), rowData.get("Description"), rowData.get("TFDay"), rowData.get("TFMonth"), rowData.get("TFYear")));
        TestUtility.validateIfTrue(createComponent.testEnterCustomFields(rowData.get("Workgroup"), rowData.get("SenderCategory"), rowData.get("PurchaseRequest"), rowData.get("OtherRequest"), rowData.get("GDPR"), rowData.get("SenderType"), rowData.get("NatureOfRequest"), rowData.get("CaseID"), rowData.get("DSRCategory")));
        TestUtility.validateIfTrue(createComponent.testFileAttachment(rowData.get("FileUploadDecision"), props.getProperty("taskFile")));
        TestUtility.validateIfTrue(createComponent.testCreateNewTask());
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskSummaryPageContents());
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskSummaryHeaderDetails(TestUtility.getPropertyFileData("NewTask")));
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskAttributeDetails(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("Client Details"), rowData.get("InitialStatus")));
        Allure.step("Task created successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task created successfully");
        TestUtility.setPropertyFileData("NewTaskForReassign", TestUtility.getPropertyFileData("NewTask"));
    }

    @Test(description = "Verify whether the user is able to edit the task from find tasks screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_edit_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to edit the task from find tasks screen");
        Allure.step("Verify whether the user is able to edit the task from find tasks screen");
        TestUtility.validateIfTrue(findTaskComponent.testEditIconInFindTasksScreen(rowData.get("EditPriority"), rowData.get("EditAssignee"), rowData.get("FollowUp"), rowData.get("msgEditTask")));
        Allure.step("User is able to edit the task from find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit the task from find tasks screen");
    }

    @Test(description = "Verify the Edited Task in Updated Recently Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testFindTaskGrid__test_edit_in_find_tasks_screen",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_updated_recently_list(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Updated Recently Tab");
        Allure.step("Verify the Updated Recently Tab");
        TestUtility.validateIfTrue(findTaskComponent.testTaskInUpdatedRecentlySection(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("FirstTask")));
        Allure.step("User is able to navigate to the corresponding task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to the corresponding task successfully");
    }

    @Test(description = "Validate the user is able to update the status of task to In Progress"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTaskGrid__test_verify_status_update_to_in_progress(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is able to update the status of task to In Progress");
        Allure.step("Validate the user is able to update the status of task to In Progress");
        TestUtility.validateIfTrue(findTaskComponent.testTaskStatusUpdateToInProgress(rowData.get("NewTaskForStatusChange"), TestUtility.getPropertyFileData("TaskID"), rowData.get("CurrentStatus"), rowData.get("UpdatedStatusIP"), rowData.get("StatusComments")));
        Allure.step("User is able to update the status of task to In Progress successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the status of task to In Progress successfully");
    }

    @Test(description = "Validate the user is able to update the status of task to Waiting On Client"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_status_update_to_waiting_on_client(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is able to update the status of task to Waiting On Client");
        Allure.step("Validate the user is able to update the status of task to Waiting On Client");
        TestUtility.validateIfTrue(findTaskComponent.testTaskStatusUpdate(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID"), rowData.get("UpdatedStatusWC"), rowData.get("StatusComments")));
        Allure.step("User is able to update the status of task to Waiting On Client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the status of task to Waiting On Client successfully");
    }

    @Test(description = "Validate the user is able to update the status of task to On Hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_status_update_to_on_hold(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is able to update the status of task to On Hold");
        Allure.step("Validate the user is able to update the status of task to On Hold");
        TestUtility.validateIfTrue(findTaskComponent.testTaskStatusUpdate(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID"), rowData.get("UpdatedStatusOH"), rowData.get("StatusComments")));
        Allure.step("User is able to update the status of task to On Hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the status of task to On Hold successfully");
    }

    @Test(description = "Validate the user is able to update the status of task to Resolved"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_status_update_to_resolved(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is able to update the status of task to Resolved");
        Allure.step("Validate the user is able to update the status of task to Resolved");
        TestUtility.validateIfTrue(findTaskComponent.testTaskStatusUpdate(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID"), rowData.get("UpdatedStatusR"), rowData.get("StatusComments")));
        Allure.step("User is able to update the status of task to Resolved successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the status of task to Resolved successfully");
    }

    @Test(description = "Verify the contents of reassigned task within workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_contents_of_reassigned_within_WG_task(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents of reassigned task");
        Allure.step("Verify the contents of reassigned task");
        TestUtility.validateIfTrue(findTaskComponent.testReassignWithinWGTaskContent(TestUtility.getPropertyFileData("NewTaskForReassign"), TestUtility.getPropertyFileData("TaskID"), rowData.get("ReAssigneeName"), rowData.get("msgReassignWithinWG")));
        Allure.step("User is unable to get the contents of reassigned tasks", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to get the contents of reassigned tasks");
    }

    @Test(description = "Verify the contents of reassigned task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_contents_of_reassigned_task(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents of reassigned task");
        Allure.step("Verify the contents of reassigned task");
        TestUtility.validateIfTrue(findTaskComponent.testReassignTaskContent(TestUtility.getPropertyFileData("NewTaskForReassign"), TestUtility.getPropertyFileData("TaskID"), rowData.get("ReassignWorkgroup"), rowData.get("ReassignTaskType"), rowData.get("msgReassign")));
        Allure.step("User is unable to get the contents of reassigned tasks", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to get the contents of reassigned tasks");
    }

    @Test(description = "Validate the user is able to update the status of task to Closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testFindTaskGrid__test_verify_contents_of_reassigned_task",groups = {"Regression"})
    public void testFindTaskGrid__test_verify_status_update_to_closed(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is able to update the status of task to Closed");
        Allure.step("Validate the user is able to update the status of task to Closed");
        TestUtility.validateIfTrue(findTaskComponent.testTaskStatusUpdate(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("ReAssigned Task ID"), rowData.get("UpdatedStatusC"), rowData.get("StatusComments")));
        Allure.step("User is able to update the status of task to Closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the status of task to Closed successfully");
    }
}