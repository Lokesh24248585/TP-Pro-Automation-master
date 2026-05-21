package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.DeleteTaskComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testDeleteTask extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn" , "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify the Delete Task -Cancel Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1,groups = {"Regression"})//, dependsOnGroups = "createNewTask"
    public void testDeleteTask__test_verify_cancel_deletion(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        DeleteTaskComponent deleteTaskComponent = new DeleteTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Delete Task-Cancel Functionality");
        Allure.step("Verify the Delete Task-Cancel Functionality");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(deleteTaskComponent.testCancelDeleteTask());
        Allure.step("User is able to cancel the deletion successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to cancel the deletion successfully");
    }

    @Test(description = "Verify the Delete Task Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testDeleteTask__test_verify_cancel_deletion",groups = {"Regression"})
    public void testDeleteTask__test_verify_delete_Task(Map<String, String> rowData) {

        DeleteTaskComponent deleteTaskComponent = new DeleteTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Delete Task Functionality");
        Allure.step("Verify the Delete Task Functionality");
        TestUtility.validateIfTrue(deleteTaskComponent.testDeleteTask(rowData.get("msgConfirmedDeletion")));
        Allure.step("User is able to delete the task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete the task successfully");
    }
}