package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.AutoAllocationSubTaskComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testSubTaskRRAutoAllocation extends SeleniumTestManager {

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

    @Test(description = "Validate autoallocation link",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1)
    public void testSubTaskRRAutoAllocation__valiadateAutoAllocationLink(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate autoallocation link");
        Allure.step("Validate autoallocation link");
        autoAllocationSubTaskComponent.clickOnAdministration();
        autoAllocationSubTaskComponent.clickOnAutoAllocation();
        Allure.step("User is able to click on autoallocation link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to click on autoallocation link");
    }

    @Test(description = "Valiadate user is on AutoAllocation Page",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testSubTaskRRAutoAllocation__valiadateUserIsOnAutoAllocationPage(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Valiadate user is on AutoAllocation Page");
        Allure.step("Valiadate user is on AutoAllocation Page");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateUserOnAutoAllocationPage());
        Allure.step("User is on AutoAllocation Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is on AutoAllocation Page");
    }

    @Test(description = "valiadate Round Robin Button is Displaying",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testSubTaskRRAutoAllocation__valiadateRoundRobinButtonDisplaying(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "valiadate Round Robin Button is Displaying");
        Allure.step("valiadate Round Robin Button is Displaying");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateCreateNewRoundRobinButton());
        autoAllocationSubTaskComponent.clickOnCreateNewRoundRobin();
        Allure.step("User is able to see add new Round Robin Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see add new Round Robin Button");
    }

    @Test(description = "validate Round Robin Popup is Opening",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testSubTaskRRAutoAllocation__validateRoundRobinPopupOpened(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Round Robin Popup is Opening");
        Allure.step("validate Round Robin Popup is Opening");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateRoundRobinNewPopup());
        Allure.step("User is able to see Round Robin Popup is Opening", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Round Robin Popup is Opening");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testSubTaskRRAutoAllocation__validateCreationNewRuleRR(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRule(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee"), rowData.get("email")));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate Round Robin Rule Creation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testSubTaskRRAutoAllocation__validateRRRuleCreated(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Round Robin Rule Creation");
        Allure.step("validate Round Robin Rule Creation");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateRoundRobinRuleCreated());
        Allure.step("User is able to create Round Robin Rule successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create Round Robin Rule successfully");
    }

    @Test(description = "validate Created Rule Type",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testSubTaskRRAutoAllocation__validateCreatedRuleType(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Created Rule Type");
        Allure.step("validate Created Rule Type");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateRuleType());
        Allure.step("User is able to create validate Created Rule Type", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create validate Created Rule Type");
    }

    @Test(description = "validate Content",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testSubTaskRRAutoAllocation__validateContent(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Content");
        Allure.step("validate Content");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateEmailInContent());
        Allure.step("User is able to validate Content successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Content successfully");
    }

    @Test(description = "validate Task Creation With the Round Robin",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = false, priority = 12)
    public void testSubTaskRRAutoAllocation__validateCancelSubTask(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Task Creation With the Round Robin");
        Allure.step("validate Task Creation With the Round Robin");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.testCreateNewTask());
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.cancelSubTask());
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to see Task Creation With the Round Robin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Task Creation With the Round Robin");
    }

    @Test(description = "validate Task Creation With the Round Robin",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13)
    public void testSubTaskRRAutoAllocation__validateTaskCreationWithRR(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Task Creation With the Round Robin");
        Allure.step("validate Task Creation With the Round Robin");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.testCreateNewTask());
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.testCreateNewSubTask());
        Allure.step("User is able to see Task Creation With the Round Robin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Task Creation With the Round Robin");
    }

    @Test(description = "validate the Email In Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14)
    public void testSubTaskRRAutoAllocation__validateSubTaskCreationOnlineSingleAssignee(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task");
        Allure.step("validate the Email In Task");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateClientEmailInTask(rowData.get("email")));
        Allure.step("User is able to see the Email In Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Email In Task");
    }

    @Test(description = "validate the Email In Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15)
    public void testSubTaskRRAutoAllocation__validateSubTaskIDCreated(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task");
        Allure.step("validate the Email In Task");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateSubTaskIDCreated());
        Allure.step("User is able to see the Email In Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Email In Task");
    }

    @Test(description = "validate the Email In Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16)
    public void testSubTaskRRAutoAllocation__validateParentIDAssigned(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task");
        Allure.step("validate the Email In Task");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateParentIDAssigned());
        Allure.step("User is able to see the Email In Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Email In Task");
    }

    @Test(description = "validate the Email In Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17)
    public void testSubTaskRRAutoAllocation__validateSubTaskCreationOnlineSingleAssigneeName(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task");
        Allure.step("validate the Email In Task");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.validateAssigneeName(rowData.get("assignee")));
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to see the Email In Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Email In Task");
    }

    @Test(description = "Validate Round robin flow for Online Available status for multiple agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineOnlineAgentOption(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Online Available status for multiple agents");
        Allure.step("Validate Round robin flow for Online Available status for multiple agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee"), rowData.get("assignee1"), rowData.get("assignee2"), rowData.get("email"), "online"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "online");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Offline Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineAgentOfflineOption(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Offline Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Offline Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("email"), "offline"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "offline");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Online Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineAgent(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Online Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Online Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("email"), "online"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "online");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Offline Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineOnlineAgentWithMinThreshold(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Offline Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Offline Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("newthreshold"), rowData.get("assignee3"), rowData.get("assignee"), rowData.get("offlineassignee"), rowData.get("email"), "offline"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "offline");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Offline Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineOnlineAgentWithThreshold(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Offline Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Offline Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("threshold1"), rowData.get("assignee"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("email"), "offline"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "offline");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Offline Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23)
    public void testSubTaskRRAutoAllocation__validateTaskAssigningWithRROfflineOnlineAgentWithMultipleAssignees(Map<String, String> rowData) {

        AutoAllocationSubTaskComponent autoAllocationSubTaskComponent = new AutoAllocationSubTaskComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Offline Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Offline Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationSubTaskComponent.createNewRoundRobinRuleFourAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("threshold1"), rowData.get("assignee3"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("assignee"), rowData.get("email"), "offline"));
        autoAllocationSubTaskComponent.testCreateNewTask();
        autoAllocationSubTaskComponent.validateSubTaskAssignWithAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "offline");
        autoAllocationSubTaskComponent.changeStatusOfTask();
        autoAllocationSubTaskComponent.validateDeleteRulePopup();
        autoAllocationSubTaskComponent.validateRuleDeleted();
        autoAllocationSubTaskComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }
}