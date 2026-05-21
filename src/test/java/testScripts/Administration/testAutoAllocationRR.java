package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.AutoAllocationComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAutoAllocationRR extends SeleniumTestManager {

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
    public void testAutoAllocationRR__valiadateAutoAllocationLink(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate autoallocation link");
        Allure.step("Validate autoallocation link");
        autoAllocationComponent.clickOnAdministration();
        autoAllocationComponent.clickOnAutoAllocation();
        Allure.step("User is able to click on autoallocation link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to click on autoallocation link");
    }

    @Test(description = "Valiadate user is on AutoAllocation Page",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testAutoAllocationRR__valiadateUserIsOnAutoAllocationPage(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Valiadate user is on AutoAllocation Page");
        Allure.step("Valiadate user is on AutoAllocation Page");
        TestUtility.validateIfTrue(autoAllocationComponent.validateUserOnAutoAllocationPage());
        Allure.step("User is on AutoAllocation Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is on AutoAllocation Page");
    }

    @Test(description = "valiadate Round Robin Button is Displaying",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testAutoAllocationRR__valiadateRoundRobinButtonDisplaying(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "valiadate Round Robin Button is Displaying");
        Allure.step("valiadate Round Robin Button is Displaying");
        TestUtility.validateIfTrue(autoAllocationComponent.validateCreateNewRoundRobinButton());
        autoAllocationComponent.clickOnCreateNewRoundRobin();
        Allure.step("User is able to see add new Round Robin Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see add new Round Robin Button");
    }

    @Test(description = "validate Round Robin Popup is Opening",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testAutoAllocationRR__validateRoundRobinPopupOpened(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Round Robin Popup is Opening");
        Allure.step("validate Round Robin Popup is Opening");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRoundRobinNewPopup());
        Allure.step("User is able to see Round Robin Popup is Opening", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Round Robin Popup is Opening");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testAutoAllocationRR__validateCreationNewRuleRR(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRule(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("threshold"), rowData.get("assignee2"), rowData.get("email")));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate Round Robin Rule Creation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testAutoAllocationRR__validateRRRuleCreated(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Round Robin Rule Creation");
        Allure.step("validate Round Robin Rule Creation");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRoundRobinRuleCreated());
        Allure.step("User is able to create Round Robin Rule successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create Round Robin Rule successfully");
    }


    @Test(description = "validate Created Rule Type",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testAutoAllocationRR__validateCreatedRuleType(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Created Rule Type");
        Allure.step("validate Created Rule Type");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleType());
        Allure.step("User is able to create validate Created Rule Type", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create validate Created Rule Type");
    }

    @Test(description = "validate Content",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testAutoAllocationRR__validateContent(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Content");
        Allure.step("validate Content");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEmailInContent());
        Allure.step("User is able to validate Content successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Content successfully");
    }

    @Test(description = "validation Edit Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9)
    public void testAutoAllocationRR__validateEditButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validation Edit Button is Showing");
        Allure.step("validation Edit Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEditButton());
        Allure.step("User is able to validate Showing Edit Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Showing Edit Button");
    }

    @Test(description = "validate Disable Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10)
    public void testAutoAllocationRR__validateDisabledButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Disable Button is Showing");
        Allure.step("validate Disable Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDisableButton());
        Allure.step("User is able to validate Showing Disable Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Showing Disable Button");
    }

    @Test(description = "validate Delete Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testAutoAllocationRR__validateDeleteButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Delete Button is Showing");
        Allure.step("validate Delete Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDeleteButton());
        Allure.step("User is able to validate Delete Button which is Showing", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Delete Button which is Showing");
    }

    @Test(description = "validate Task Creation With the Round Robin",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12)
    public void testAutoAllocationRR__validateTaskCreationWithRR(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Task Creation With the Round Robin");
        Allure.step("validate Task Creation With the Round Robin");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), AutoAllocationComponent.newContent, rowData.get("summary"), rowData.get("description"), rowData.get("maxthreshold")));
        Allure.step("User is able to see Task Creation With the Round Robin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Task Creation With the Round Robin");
    }

    @Test(description = "validate Assignee Name In the Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13)
    public void testAutoAllocationRR__validateAssigneeNameInTask(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Name In the Task");
        Allure.step("validate Assignee Name In the Task");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("assignee2")));
        Allure.step("User is able to validate Assignee Name In the Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Assignee Name In the Task");
    }

    @Test(description = "validate the Email In Task",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14)
    public void testAutoAllocationRR__validateEmailInTask(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task");
        Allure.step("validate the Email In Task");
        TestUtility.validateIfTrue(autoAllocationComponent.validateClientEmailInTask(rowData.get("email")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to see the Email In Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the Email In Task");
    }

    @Test(description = "validate Edit Rule By Offline On the line Agent",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15)
    public void testAutoAllocationRR__validateEditRuleByOfflineOnlineAgent(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Edit Rule By Offline On the line Agent");
        Allure.step("validate Edit Rule By Offline On the line Agent");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEditRoundRobinRuleByOfflineOnline(rowData.get("offlineassignee")));
        Allure.step("User is able to do Edit Rule By Offline On the line Agent", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to do Edit Rule By Offline On the line Agent");
    }

    @Test(description = "validate Task Creation for Offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16)
    public void testAutoAllocationRR__validateTaskCreationOfflineTaskCreated(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Task Creation for Offline online agents");
        Allure.step("Validate Task Creation for Offline online agents");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), AutoAllocationComponent.newContent, rowData.get("summary"), rowData.get("description"), rowData.get("maxthreshold")));
        Allure.step("User is able to see Task Creation for Offline online agents", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Task Creation for Offline online agents");
    }

    @Test(description = "validate Assignee Offline and online Assignee Name",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17)
    public void testAutoAllocationRR__validateAssigneeOfflineAssigneeName(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Offline and online Assignee Name");
        Allure.step("validate Assignee Offline and online Assignee Name");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("offlineassignee")));
        Allure.step("User is able to see Assignee Offline and online Assignee Name", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Assignee Offline and online Assignee Name");
    }

    @Test(description = "validate the Email In Task Offline and Online Agent",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18)
    public void testAutoAllocationRR__validateEmailInTaskOfflineOnlineAgent(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Email In Task Offline and Online Agent");
        Allure.step("Validate the Email In Task Offline and Online Agent");
        TestUtility.validateIfTrue(autoAllocationComponent.validateClientEmailInTask(rowData.get("email")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to see the Email In Task Offline and Online Agent", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "ser is able to see the Email In Task Offline and Online Agent");
    }

    @Test(description = "validation Edit Rule By Criteria email Subject line",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19)
    public void testAutoAllocationRR__validateEditRuleByCriteriaSubject(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validation Edit Rule By Criteria email Subject line");
        Allure.step("validation Edit Rule By Criteria email Subject line");
        TestUtility.validateIfTrue(autoAllocationComponent.editRoundRobinRuleByCriteria(rowData.get("summary"), "Key words in subject line"));
        Allure.step("User is able to  Edit Rule By Criteria email Subject line", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit  Rule By Criteria email Subject line");
    }

    @Test(description = "validate the Task Creation With Round Robin Rule using Subject line",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20)
    public void testAutoAllocationRR__validateTaskCreationWithRRSubject(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Task Creation With Round Robin Rule using Subject line");
        Allure.step("validate the Task Creation With Round Robin Rule using Subject line");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), "", AutoAllocationComponent.newContent, rowData.get("description"), rowData.get("maxthreshold")));
        Allure.step("Task Creation With Round Robin Rule using Subject line", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "validate the Task Creation With Round Robin Rule using Subject line");
    }

    @Test(description = "validate Assignee Name In Task Round Robin is correct when task created by subject line",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21)
    public void testAutoAllocationRR__validateAssigneeNameInTaskRRBySubject(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Name In Task Round Robin is correct when task created by subject line");
        Allure.step("validate Assignee Name In Task Round Robin is correct when task created by subject line");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("offlineassignee")));//rowData.get("offlineassignee"))
        Allure.step("Assignee Name In Task Round Robin is correct when task created by subject line", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Assignee Name In Task Round Robin is correct when task created by subject line");
    }

    @Test(description = "validate the Task Summary",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22)
    public void testAutoAllocationRR__validateTaskSummary(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Task Summary");
        Allure.step("validate the Task Summary");
        TestUtility.validateIfTrue(autoAllocationComponent.validateSummaryInTask(AutoAllocationComponent.newContent));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to validate the Task Summary", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate the Task Summary");
    }

    @Test(description = "validate Edit Rule By Criteria Email Body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23)
    public void testAutoAllocationRR__validateEditRuleByCriteriaEmailBody(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Edit Rule By Criteria Email Body");
        Allure.step("validate Edit Rule By Criteria Email Body");
        TestUtility.validateIfTrue(autoAllocationComponent.editRoundRobinRuleByCriteria(rowData.get("description"), "Keywords in mail-body"));
        Allure.step("User is able to validate Edit Rule By Criteria Email Body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able validate Edit Rule By Criteria Email Body");
    }

    @Test(description = "validate the Task Creation With Round Robin EMail Body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24)
    public void testAutoAllocationRR__validateTaskCreationWithRREMailBody(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Task Creation With Round Robin EMail Body");
        Allure.step("validate the Task Creation With Round Robin EMail Body");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), "", rowData.get("summary"), AutoAllocationComponent.newContent, rowData.get("maxthreshold")));
        Allure.step("User is able to validate the Task Creation With Round Robin EMail Body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate the Task Creation With Round Robin EMail Body");
    }

    @Test(description = "validate Assignee Name In Task created by email body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25)
    public void testAutoAllocationRR__validateAssigneeNameInTaskRRByDesc(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Name In Task created by email body");
        Allure.step("validate Assignee Name In Task created by email body");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("qauser4")));
        Allure.step("User is able to validate Assignee Name In Task created by email body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Assignee Name In Task created by email body");
    }

    @Test(description = "validate the Task Description",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26)
    public void testAutoAllocationRR__validateTaskDescription(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate the Task Description");
        Allure.step("validate the Task Description");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDescriptionInTask(AutoAllocationComponent.newContent));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("User is able to validate the Task Description", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate the Task Description");
    }

    @Test(description = "Verify the create button functionality in Autoallocation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27)
    public void testAutoAllocationRR__validateEditByNewAssignee(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the create button functionality in Autoallocation");
        Allure.step("Verify the create button functionality in Autoallocation");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEditRoundRobinRuleByAssignee(rowData.get("assignee2")));
        Allure.step("User is able to create data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create data from Auto Allocation successfully");
    }

    @Test(description = "validate Task Creation With Round Robin EMail Body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 28)
    public void testAutoAllocationRR__validateTaskCreationWithRREMailBodyAssignee(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Task Creation With Round Robin EMail Body");
        Allure.step("validate Task Creation With Round Robin EMail Body");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), "", rowData.get("summary"), AutoAllocationComponent.newContent, rowData.get("maxthreshold")));
        Allure.step("User is able to validate Task Creation With Round Robin EMail Body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Task Creation With Round Robin EMail Body");
    }

    @Test(description = "validate Assignee Name In Task Round Robin By email body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 29)
    public void testAutoAllocationRR__validateAssigneeNameInTaskRRByDescAssignee(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Name In Task Round Robin By email body");
        Allure.step("validate Assignee Name In Task Round Robin By email body");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("assignee2")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Assignee Name In Task Round Robin By email body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Assignee Name In Task Round Robin By email body");
    }

    @Test(description = "Validate the edit rule by zero threshold",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 30)
    public void testAutoAllocationRR__validateEditByZeroThreshold(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the edit rule by zero threshold");
        Allure.step("Validate the edit rule by zero threshold");
        TestUtility.validateIfTrue(autoAllocationComponent.editRoundRobinRuleByThreshold("5"));
        Allure.step("User is able to update threshold in rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update threshold in rule");
    }


    @Test(description = "Verify task is created for zero threshold rule",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 31)
    public void testAutoAllocationRR__validateTaskCreationWithRREMailBodyThreshold(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify task is created for zero threshold rule");
        Allure.step("Verify task is created for zero threshold rule");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateNewTask(rowData.get("workgroup"), rowData.get("tasktype"), "", rowData.get("summary"), AutoAllocationComponent.newContent, rowData.get("maxthreshold")));
        Allure.step("Task is created for zero threshold rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is created for zero threshold rule");
    }

    @Test(description = "Verify task is assigned for zero threshold rule should be UNASSIGNED",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 32)
    public void testAutoAllocationRR__validateAssigneeNameUnassigned(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify task is assigned for zero threshold rule should be UNASSIGNED");
        Allure.step("Verify task is assigned for zero threshold rule should be UNASSIGNED");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName("Unassigned"));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("Task is assigned for zero threshold rule is UNASSIGNED", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned for zero threshold rule is UNASSIGNED");
    }

    @Test(description = "Verfiy round robin rule disable is working",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 33)
    public void testAutoAllocationRR__validateRRDisableRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verfiy round robin rule disable is working");
        Allure.step("Verfiy round robin rule disable is working");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDisableRulePopup());
        Allure.step("Round robin rule disable is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Round robin rule disable is working");
    }

    @Test(description = "Validate round robin rule is disabled",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 34)
    public void testAutoAllocationRR__validateRRvalidateRuleDisabledPopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate round robin rule is disabled");
        Allure.step("Validate round robin rule is disabled");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDisabledPopup());
        Allure.step("Round robin rule is disabled", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Round robin rule is disabled");
    }

    @Test(description = "Validate round robin rule is disabled",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 35)
    public void testAutoAllocationRR__validateRRvalidateRuleDisabled(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate round robin rule is disabled");
        Allure.step("Validate round robin rule is disabled");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDisabled());
        Allure.step("Round robin rule is disabled", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Round robin rule is disabled");
    }

    @Test(description = "Validate round robin rule is disabled user is able to Enable",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 36)
    public void testAutoAllocationRR__validateRRvalidateEnableRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate round robin rule is disabled user is able to Enable");
        Allure.step("Validate round robin rule is disabled user is able to Enable");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEnableRulePopup());
        TestUtility.validateIfTrue(autoAllocationComponent.validateEnabledRulePopup());

        Allure.step("Round robin rule is disabled user is able to Enable", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Round robin rule is disabled user is able to Enable");
    }

    @Test(description = "Validate round robin rule user is able to Delete",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 37)
    public void testAutoAllocationRR__validateRRvalidateDeleteRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate round robin rule user is able to Delete");
        Allure.step("Validate round robin rule user is able to Delete");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDeleteRulePopup());
        Allure.step("User is able to delete popup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete popup");
    }

    @Test(description = "Validate round robin rule user is able to Delete",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 38)
    public void testAutoAllocationRR__validateRRvalidateRuleDeleted(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate round robin rule user is able to Delete");
        Allure.step("Validate round robin rule user is able to Delete");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDeleted());
        Allure.step("User is able to delete the Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete the Rule");
    }

    @Test(description = "Validate Round robin flow for Online Available status for multiple agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 39)
    public void testAutoAllocationRR__validateTaskAssigningWithRR(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Online Available status for multiple agents");
        Allure.step("Validate Round robin flow for Online Available status for multiple agents");
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee2"), rowData.get("assignee1"), rowData.get("assignee"), rowData.get("email"), "online"));
        autoAllocationComponent.validateAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "online");
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Offline Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 40)
    public void testAutoAllocationRR__validateTaskAssigningWithRROfflineAgentOfflineOption(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Offline Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Offline Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee2"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("email"), "offline"));
        autoAllocationComponent.validateAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "offline");
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }

    @Test(description = "Validate Round robin flow for Online Available status for multiple offline online agents",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 41)
    public void testAutoAllocationRR__validateTaskAssigningWithRROfflineAgent(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Round robin flow for Online Available status for multiple offline online agents");
        Allure.step("Validate Round robin flow for Online Available status for multiple offline online agents");
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleMultipleAssignee(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee2"), rowData.get("assignee1"), rowData.get("offlineassignee"), rowData.get("email"), "online"));
        autoAllocationComponent.validateAgentAvailbilityRR(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("email"), rowData.get("summary"), rowData.get("description"), "online");
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        Allure.step("Task is assigned as per the RR rule and availability status ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is assigned as per the RR rule and availability status ");
    }
}