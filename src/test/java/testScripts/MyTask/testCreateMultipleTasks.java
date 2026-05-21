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

public class testCreateMultipleTasks extends SeleniumTestManager {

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

    @Test(description = "Verify whether the user is able to navigate to Create new Task tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testCreateMultipleTasks__test_navigate_to_create_new_task(Map<String, String> rowData) {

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
}