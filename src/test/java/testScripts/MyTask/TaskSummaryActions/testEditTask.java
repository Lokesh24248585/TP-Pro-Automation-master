package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.EditTaskComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testEditTask extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0,  groups = {"LoggedIn" , "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify the Edit Task Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testEditTask__test_verify_editTask(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        EditTaskComponent editTaskComponent = new EditTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Edit Task Functionality");
        Allure.step("Verify the Edit Task Functionality");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(editTaskComponent.testEditTaskAttributes(rowData.get("Status"), rowData.get("Priority"), rowData.get("EditAssignee"), rowData.get("NotifyClient"), rowData.get("To"), rowData.get("CC"), rowData.get("msgEditTask")));
        Allure.step("User is able to edit the details in the task attributes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit the details in the task attributes");
    }

    @Test(description = "Verify the Updated Recently Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testEditTask__test_verify_editTask",groups = {"Regression"})
    public void testEditTask__test_verify_updated_recently_list(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Updated Recently Tab");
        Allure.step("Verify the Updated Recently Tab");
        TestUtility.validateIfTrue(findTaskComponent.testTaskInUpdatedRecentlySection(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        Allure.step("User is able to navigate to the corresponding task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to the corresponding task successfully");
    }
}