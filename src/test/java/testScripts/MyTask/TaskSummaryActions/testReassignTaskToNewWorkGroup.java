package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.ReassignTaskToNewWGComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testReassignTaskToNewWorkGroup extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn", "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");

        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "MyTasks_TC_150_Verify the Cancellation of Re-assigned Task To New WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, groups = {"Regression"})
    public void testReassignTaskToNewWorkGroup__test_verify_cancel_reassigned_task_to_new_workgroup(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        ReassignTaskToNewWGComponent reassignTaskToNewWGComponent = new ReassignTaskToNewWGComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_150_Verify the Cancellation of Re-assigned Task To New WorkGroup");
        Allure.step("MyTasks_TC_150_Verify the Cancellation of Re-assigned Task To New WorkGroup");
        findTaskComponent.captureNonAPTaskId();
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(reassignTaskToNewWGComponent.testCancelReassignedTaskToNewWG(rowData.get("WorkGroup"), rowData.get("TaskType")));
        Allure.step("MyTasks_TC_150_User navigated to task summary screen by clicking on cancel", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_150_User navigated to task summary screen by clicking on cancel");
    }

    @Test(description = "MyTasks_TC_147_Verify the Reassign Task To New Workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, groups = {"Sanity", "Regression"})// dependsOnMethods = "testReassignTaskToNewWorkGroup__test_verify_cancel_reassigned_task_to_new_workgroup",
    public void testReassignTaskToNewWorkGroup__test_verify_reassigned_task_ToNew_workgroup(Map<String, String> rowData) {

        ReassignTaskToNewWGComponent reassignTaskToNewWGComponent = new ReassignTaskToNewWGComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_147_Verify the Reassign Task To New Workgroup");
        Allure.step("MyTasks_TC_147_Verify the Reassign Task ToNew Workgroup");
        TestUtility.validateIfTrue(reassignTaskToNewWGComponent.testReassignTaskToNewWorkGroup(rowData.get("WorkGroup"), rowData.get("TaskType"), rowData.get("msgReassignToNewWG")));
        Allure.step("MyTasks_TC_147_User is able to reassign the task to new workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_147_User is able to reassign the task to new workgroup");
    }

    @Test(description = "MyTasks_TC_149_Verify the Comments section is updated or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testReassignTaskToNewWorkGroup__test_verify_reassigned_task_ToNew_workgroup", groups = {"Regression"})
    public void testReassignTaskToNewWorkGroup__test_verify_updated_reassigned_actions_in_comments(Map<String, String> rowData) {

        ReassignTaskToNewWGComponent reassignTaskToNewWGComponent = new ReassignTaskToNewWGComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_149_Verify the Comments section is updated or not");
        Allure.step("MyTasks_TC_149_Verify the Comments section is updated or not");
        TestUtility.validateIfTrue(reassignTaskToNewWGComponent.testUpdatedReassignedToNewWGActionInComments());
        Allure.step("MyTasks_TC_149_Comments section is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_149_Comments section is updated successfully");
    }

    @Test(description = "MyTasks_TC_148_Verify the Updated Recently Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testReassignTaskToNewWorkGroup__test_verify_updated_reassigned_actions_in_comments", groups = {"Regression"})
    public void testReassignTaskToNewWorkGroup__test_verify_updated_recently_list(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_148_Verify the Task Details");
        Allure.step("MyTasks_TC_148_Verify the Task Details");
        TestUtility.validateIfTrue(findTaskComponent.testTaskInUpdatedRecentlySection(rowData.get("NewTask"), TestUtility.getPropertyFileData("ReAssigned Task ID")));
        Allure.step("MyTasks_TC_148_User is able to navigate to the task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_148_User is able to navigate to the task successfully");
    }

    @Test(description = "MyTasks_TC_146_Verify the Reassign Action for Closed Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testReassignTaskToNewWorkGroup__test_verify_reassigned_actions_for_closed_tasks(Map<String, String> rowData) {

        ReassignTaskToNewWGComponent reassignTaskToNewWGComponent = new ReassignTaskToNewWGComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_146_Verify the Reassign Action for Closed Task");
        Allure.step("MyTasks_TC_146_Verify the Reassign Action for Closed Task");
        TestUtility.validateIfTrue(reassignTaskToNewWGComponent.testReassignActionForClosedTasks(rowData.get("msgReassignForClosedTask")));
        Allure.step("Comments section is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_146_Comments section is updated successfully");
    }
}