package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.LinkTaskComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testLinkTask extends SeleniumTestManager {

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

    @Test(description = "MyTasks_TC_136_TC_138Verify the Invalid Link Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1,groups = {"Regression"})//, dependsOnGroups = "createNewTask"
    public void testLinkTask__test_verify_invalid_linkTask(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        LinkTaskComponent linkTaskComponent = new LinkTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_136_TC_138Verify the Invalid Link Task");
        Allure.step("MyTasks_TC_136_TC_138Verify the Invalid Link Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(linkTaskComponent.testInvalidLinkTask(TestUtility.getPropertyFileData("NewTask"), rowData.get("InvalidTaskID"), rowData.get("UpdateLinkAssignee"), rowData.get("LinkAssignee"), rowData.get("msgInvalidLinkTask")));
        Allure.step("MyTasks_TC_136_TC_138User is unable to link the task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_136_TC_138User is unable to link the task");
    }

    @Test(description = "MyTasks_TC_141_Verify the Cancellation of Link Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testLinkTask__test_verify_invalid_linkTask",groups = {"Regression"})
    public void testLinkTask__test_verify_cancel_linkTask(Map<String, String> rowData) {

        LinkTaskComponent linkTaskComponent = new LinkTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_141_Verify the Cancellation of Link Task");
        Allure.step("MyTasks_TC_141_Verify the Cancellation of Link Task");
        TestUtility.validateIfTrue(linkTaskComponent.testCancelLinkTask(rowData.get("InvalidTaskID")));
        Allure.step("MyTasks_TC_141_User navigated to task summary screen by clicking on cancel", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_141_User navigated to task summary screen by clicking on cancel");
    }

    @Test(description = "MyTasks_TC_137_Verify the Link Task Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2,groups = {"Sanity", "Regression"})//, dependsOnMethods = "testLinkTask__test_verify_cancel_linkTask"
    public void testLinkTask__test_verify_linkTask(Map<String, String> rowData) {

        LinkTaskComponent linkTaskComponent = new LinkTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_137Verify the Link Task Functionality");
        Allure.step("MyTasks_TC_137_Verify the Link Task Functionality");
        TestUtility.validateIfTrue(linkTaskComponent.testLinkTask(rowData.get("UpdateLinkAssignee"), rowData.get("LinkAssignee"), rowData.get("msglinkTask"), rowData.get("workgroup"), rowData.get("taskType"), rowData.get("clientEmail")));
        Allure.step("MyTasks_TC_137_User is able to link the task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_137_User is able to link the task successfully");
    }

    @Test(description = "MyTasks_TC_140_Verify the Comments section is updated or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testLinkTask__test_verify_linkTask",groups = {"Regression"})
    public void testLinkTask__test_verify_updated_link_actions_in_comments(Map<String, String> rowData) {

        LinkTaskComponent linkTaskComponent = new LinkTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_140_Verify the Comments section is updated or not");
        Allure.step("MyTasks_TC_140_Verify the Comments section is updated or not");
        TestUtility.validateIfTrue(linkTaskComponent.testUpdatedLinkActionInComments());
        Allure.step("MyTasks_TC_140_Comments section is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_140_Comments section is updated successfully");
    }

    @Test(description = "Verify the Linked Task Details"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testLinkTask__test_verify_updated_link_actions_in_comments",groups = {"Regression"})
    public void testLinkTask__test_verify_linkedTask(Map<String, String> rowData) {

        LinkTaskComponent linkTaskComponent = new LinkTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Linked Task Details");
        Allure.step("Verify the Linked Task Details");
        TestUtility.validateIfTrue(linkTaskComponent.testLinkedTaskDetails());
        Allure.step("User is able to navigate to the linked task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to the linked task successfully");
    }

    @Test(description = "MyTasks_TC_139_Verify the Updated Recently Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testLinkTask__test_verify_linkedTask",groups = {"Regression"})
    public void testLinkTask__test_verify_updated_recently_list(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_139_Verify the Updated Recently Tab");
        Allure.step("MyTasks_TC_139_Verify the Updated Recently Tab");
        TestUtility.validateIfTrue(findTaskComponent.testTaskInUpdatedRecentlySection(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        Allure.step("MyTasks_TC_139_User is able to navigate to the corresponding task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_139_User is able to navigate to the corresponding task successfully");
    }
}