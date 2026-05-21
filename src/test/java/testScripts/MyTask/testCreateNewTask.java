package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.CreateComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.ManagePortletComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;
import java.util.Map;

public class testCreateNewTask extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify whether the user is able to navigate to Create new Task tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, groups = {"Sanity", "Regression"}, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testCreateNewTask__test_navigate_to_create_new_task(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate to Create new Task tab");
        Allure.step("Verify whether the user is able to navigate to Create new Task tab");
  /*TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("WorkgroupName"), "qauser1"));
    TestUtility.validateIfTrue(createComponent.getInitialCount());
   // TestUtility.validateIfTrue(findTaskComponent.getFirstTask());*/
        TestUtility.validateIfTrue(createComponent.testNavigateToCreateTab());
        Allure.step("User is able to navigate to Create New Task page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Create New Task page");
    }

    @Test(description = "MyTasks_TC_108_Validate the fields of create new task screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testCreateNewTask__test_navigate_to_create_new_task",groups = {"Regression"})
    public void testCreateNewTask__test_validate_fields_of_create_new_task(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_108_Validate the fields of create new task screen");
        Allure.step("MyTasks_TC_108_Validate the fields of create new task screen");
        TestUtility.validateIfTrue(createComponent.validatingCreateNewTaskFields());
        Allure.step("MyTasks_TC_108_All the fields of create new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_108_All the fields of create new task successfully");
    }

    @Test(description = "MyTasks_TC_112 _Verify Mandatory Fields Empty Error case while creating tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testCreateNewTask__test_validate_fields_of_create_new_task",groups = {"Regression"})
    public void testCreateNewTask__test_mandatory_Fields_empty_error_message(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_112_Verify whether the user is getting error message for mandatory fields empty case");
        Allure.step("MyTasks_TC_112_Verify whether the user is getting error message for mandatory fields empty case");
        TestUtility.validateIfTrue(createComponent.testMandatoryFields());
        Allure.step("MyTasks_TC_112_Error message is displayed if the user is trying to create a new task without updating mandatory fields", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_112_Error message is displayed if the user is trying to create a new task without updating mandatory fields");
    }

    @Test(description = "MyTasks_TC_116_Verify if the user is able to replicate the task or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testCreateNewTask__test_mandatory_Fields_empty_error_message",groups = {"Regression"})
    public void testCreateNewTask__test_replicate_task(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_75_Verify if the user is able to replicate the task or not");
        Allure.step("MyTasks_TC_116_Verify if the user is able to replicate the task or not");
        TestUtility.validateIfTrue(createComponent.testTaskReplication(rowData.get("Workgroup"), rowData.get("Replicate"), TestUtility.getPropertyFileData("FirstTask")));
        Allure.step("MyTasks_TC_116_User is able to replicate the task successfully if required", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_116_User is able to replicate the task successfully if required");
    }

    @Test(description = "MyTasks_TC_72_Verify user is able to select Task type of corresponding workgroup and the resolution and response fields are auto populated or not"//dependsOnMethods = "testCreateNewTask__test_replicate_task",
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, groups = {"Sanity","Regression"})
    public void testCreateNewTask__test_auto_populating_fields(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_72_Verify whether the user is able to select Task type of corresponding workgroup and the resolution & response fields are auto populated or not");
        Allure.step("MyTasks_TC_72_Verify whether the user is able to select Task type of corresponding workgroup and the resolution and response fields are auto populated or not");
        TestUtility.validateIfTrue(createComponent.testSelectTaskType(rowData.get("Replicate"), rowData.get("TaskType")));
        Allure.step("MyTasks_TC_72_User selected the Task type and the resolution and response fields are auto populated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_72_User selected the Task type and the resolution and response fields are auto populated successfully");
    }

    @Test(description = "MyTasks_TC_117_Validate the assignee field"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testCreateNewTask__test_auto_populating_fields",groups = {"Regression"})
    public void testCreateNewTask__test_validating_task_assignee(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_117_Validate the assignee field");
        Allure.step("MyTasks_TC_117_Validate the assignee field");
        TestUtility.validateIfTrue(createComponent.validateAssignee(rowData.get("Assignee")));
        Allure.step("MyTasks_TC_117_The assignee field is validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_117_The assignee field is validated successfully");
    }

    @Test(description = "Verify user is able to enter the system fields to create a new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6,groups = {"Sanity","Regression"})// dependsOnMethods = "testCreateNewTask__test_validating_task_assignee",
    public void testCreateNewTask__test_validate_enter_system_fields(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to enter the system fields to create a new task");
        Allure.step("Verify whether the user is able to enter the system fields to create a new task");
        TestUtility.validateIfTrue(createComponent.testEnterSystemFields(rowData.get("Replicate"), rowData.get("Assignee"), rowData.get("ClientDetails"), rowData.get("ClientID"), rowData.get("ClientName"),
                rowData.get("ClientEmail"), rowData.get("FollowUp"), rowData.get("Summary"), rowData.get("Description"),
                rowData.get("TFDay"), rowData.get("TFMonth"), rowData.get("TFYear")));
        Allure.step("User is able to enter the system fields to create a new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the system fields to create a new task successfully");
    }

    @Test(description = "MyTasks_TC_114_Verify user is able to enter the custom fields to create a new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testCreateNewTask__test_validate_enter_system_fields",groups = {"Regression"})
    public void testCreateNewTask__test_validate_enter_custom_fields(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_114_Verify whether the user is able to enter the custom fields to create a new task");
        Allure.step("MyTasks_TC_114_Verify whether the user is able to enter the custom fields to create a new task");
       TestUtility.validateIfTrue(createComponent.testEnterCustomFields(rowData.get("Workgroup"), rowData.get("SenderCategory"), rowData.get("PurchaseRequest"), rowData.get("OtherRequest"), rowData.get("GDPR"), rowData.get("SenderType"), rowData.get("NatureOfRequest"), rowData.get("CaseID"), rowData.get("DSRCategory")));
        Allure.step("MyTasks_TC_114_User is able to enter the custom fields to create a new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_114_User is able to enter the custom fields to create a new task successfully");
    }

    @Test(description = "MyTasks_TC_109_Verify user is able to attach a file if needed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testCreateNewTask__test_validate_enter_custom_fields",groups = {"Regression"})
    public void testCreateNewTask__test_validate_file_attachment(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_109_Verify user is able to attach a file if needed");
        Allure.step("MyTasks_TC_109_Verify user is able to attach a file if needed");
        TestUtility.validateIfTrue(createComponent.testFileAttachment(rowData.get("FileUploadDecision"), props.getProperty("taskFile")));
        Allure.step("MyTasks_TC_109_User is able to attach a file if needed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_109_User is able to attach a file if needed");
    }

    @Test(description = "MyTasks_TC_115_118_Verify user is able to create a new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9,groups = {"Sanity","Regression"})//, dependsOnMethods = "testCreateNewTask__test_validate_file_attachment"
    public void testCreateNewTask__test_validate_create_new_task(Map<String, String> rowData) {

        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_115_118_Verify whether the user is able to create a new task");
        Allure.step("MyTasks_TC_115_118_Verify whether the user is able to create a new task");
        TestUtility.validateIfTrue(createComponent.testCreateNewTask());
        Allure.step("MyTasks_TC_115_118_User is able to create a new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_115_118_User is able to create a new task successfully");
    }

    @Test(description = "MyTasks_TC_80_81_Verify the Task Summary Page contents"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testCreateNewTask__test_validate_create_new_task",groups = {"Sanity","Regression"})//
    public void testCreateNewTask__test_verify_task_summary_contents(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_80_81_Verify the Task Summary Page contents");
        Allure.step("MyTasks_TC_80_81_Verify the Task Summary Page contents");
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskSummaryPageContents());
        Allure.step("MyTasks_TC_80_81_User is able to see the contents in the task summary screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_80_81_User is able to see the contents in the task summary screen");
    }

    @Test(description = "Verify whether the Task Summary Header details"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testCreateNewTask__test_verify_task_summary_contents",groups = {"Sanity","Regression"})
    public void testCreateNewTask__test_verify_taskHeader(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the Task Summary Header details");
        Allure.step("Verify whether the Task Summary Header details");
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskSummaryHeaderDetails(TestUtility.getPropertyFileData("NewTask")));
        Allure.step("User is able to see the Task Summary Header details in the task summary screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Task Summary Header details in the task summary screen");
    }

    @Test(description = "Verify Task Attribute Details for newly created task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testCreateNewTask__test_verify_taskHeader",groups = {"Sanity","Regression"})
    public void testCreateNewTask__test_verify_taskAttribute_details(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Task Attribute Details for newly created task");
        Allure.step("Verify Task Attribute Details for newly created task");
        TestUtility.validateIfTrue(taskSummaryComponent.testTaskAttributeDetails(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("Client Details"), rowData.get("InitialStatus")));
       // TestUtility.validateIfTrue(createComponent.getNewCount());
        Allure.step("Task Attribute details are same as provided", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task Attribute details are same as provided");
    }
}