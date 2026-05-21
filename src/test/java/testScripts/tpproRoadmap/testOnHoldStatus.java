package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.OnHoldStatusComponent;
import testconfig.SeleniumTestManager;

import java.text.ParseException;
import java.util.Map;

public class testOnHoldStatus extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to navigate to find tasks screen to verify on hold status resolution"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifyOnholdStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to verify on hold status resolution");
        Allure.step("Verify user is able to navigate to find tasks screen to verify on hold status resolution");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to verify on hold status resolution successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to verify on hold status resolution successfully");
    }

    @Test(description = "Verify user is able to open a task to change the status to on hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifyOnholdStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to change the status to on hold");
        Allure.step("Verify user is able to open a task to change the status to on hold");
        holdComponent.openTaskWithStatusOtherThanClosed();
        Allure.step("User is able to  open a task to change the status to on hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to change the status to on hold successfully");
    }

    @Test(description = "Verify user is able to edit a task status to on hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToOnholdStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to on hold");
        Allure.step("Verify user is able to edit a task status to on hold");
        holdComponent.editStatus("On Hold", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to on hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to on hold successfully");
    }

    @Test(description = "Verify the status is updated to on hold or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToOnHold(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to on hold or not");
        Allure.step("Verify the status is updated to on hold or not");
        holdComponent.validateStatusChange("On Hold");
        Allure.step("The status is updated to on hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to on hold successfully");
    }

    @Test(description = "To Verify if the Resolution SLA of the Ticket is paused on updating the status to On-Hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyResolutionSLAForOnHoldStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Resolution SLA of the Ticket is paused on updating the status to On-Hold");
        Allure.step("To Verify if the Resolution SLA of the Ticket is paused on updating the status to On-Hold");
        TestUtility.validateIfTrue(holdComponent.verifyResolutionSLA());
        Allure.step("The Resolution SLA of the Ticket is paused on updating the status to On-Hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is paused on updating the status to On-Hold successfully");
    }

    @Test(description = "Validate Successful Login to check the time spent report for on hold status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyTSReportForOnHold(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check the time spent report for on hold status");
        Allure.step("Validate Successful Login to check the time spent report for on hold status");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check the time spent report for on hold status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check the time spent report for on hold status");
    }

    @Test(description = "Verify user is able to navigate to time spent report to verify time spent for on hold task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToTimeSpentReportToverifyTimespentforOnholdTask(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to time spent report to verify time spent for on hold task");
        Allure.step("Verify user is able to navigate to time spent report to verify time spent for on hold task");
        holdComponent.navigateToTimeSpentReport();
        Allure.step("User is able to navigate to time spent report to verify time spent for on hold task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to time spent report to verify time spent for on hold task successfully");
    }

    @Test(description = "Verify the report generation to check time spent for on hold task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__reportGenerationToverifyTimespentforOnholdTask(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to check time spent for on hold task");
        Allure.step("Verify the report generation to check time spent for on hold task");
        holdComponent.testReportGeneration(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("OnHoldStatus"));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "To verify the time spent calculation of the ticket in the Time Spent Report for the On Hold Status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testOnHoldStatus__verifyResolutionSLAForOnHoldStatus")
    public void testOnHoldStatus__verifyTimeSpentReportForOnHoldStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To verify the time spent calculation of the ticket in the Time Spent Report for the On Hold Status");
        Allure.step("To verify the time spent calculation of the ticket in the Time Spent Report for the On Hold Status");
        TestUtility.validateIfTrue(holdComponent.verifyTimeSpentReport(rowData.get("OnHoldStatus")));
        Allure.step("The time spent calculation of the ticket in the Time Spent Report for the On Hold Status is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The time spent calculation of the ticket in the Time Spent Report for the On Hold Status is updated successfully");
    }

    @Test(description = "Validate Successful Login to check SLA reset from On Hold to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifySLAResetForOnHoldToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check SLA reset from On Hold to other status");
        Allure.step("Validate Successful Login to check SLA reset from On Hold to other status");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check SLA reset from On Hold to other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check SLA reset from On Hold to other status");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to check SLA reset from On Hold to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifySLAResetForOnHoldToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to check SLA reset from On Hold to other status");
        Allure.step("Verify user is able to navigate to find tasks screen to check SLA reset from On Hold to other status");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to check SLA reset from On Hold to other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to check SLA reset from On Hold to other status");
    }

    @Test(description = "Verify user is able to open a task to update the status from on hold to other "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifySLAResetForOnHoldToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to update the status from on hold to other");
        Allure.step("Verify user is able to open a task to update the status from on hold to other");
        TestUtility.setPropertyFileData("TaskID", TestUtility.getPropertyFileData("task"));
        holdComponent.openTask(TestUtility.getPropertyFileData("TaskID"));
        Allure.step("User is able to  open a task to update the status from on hold to other successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to update the status from on hold to other successfully");
    }

    @Test(description = "Verify user is able to edit a task status to other status except Waiting On client"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToOthersExceptWOC(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to other status except Waiting On client");
        Allure.step("Verify user is able to edit a task status to other status except Waiting On client");
        holdComponent.editStatusToResetSLA("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to other status except Waiting On client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to other status except Waiting On client successfully");
    }

    @Test(description = "Verify the status is updated to others except waiting on client or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToOthersExceptWOC(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to others except waiting on client or not");
        Allure.step("Verify the status is updated to others except waiting on client or not");
        holdComponent.validateStatusChange("In Progress");
        Allure.step("The status is updated to others except waiting on client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to others except waiting on client successfully");
    }

    @Test(description = "To Verify if the Resolution SLA of the Ticket is not paused on updating the status from on hold to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testOnHoldStatus__verifyResolutionSLAForOnHoldStatus")
    public void testOnHoldStatus__verifyResolutionSLAForOnHoldToInProgressStatus(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Resolution SLA of the Ticket is not paused on updating the status from on hold to other status");
        Allure.step("To Verify if the Resolution SLA of the Ticket is not paused on updating the status from on hold to other status");
        TestUtility.validateIfTrue(holdComponent.verifyAddedResolutionSLAForOtherStatus());
        Allure.step("The Resolution SLA of the Ticket is not paused on updating the status from on hold to other statusother status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is not paused on updating the status from on hold to other status");
    }

    @Test(description = "Validate Successful Login to check audit trail is updated for resumed sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyAuditTrailForResumedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check audit trail is updated for resumed sla");
        Allure.step("Validate Successful Login to check audit trail is updated for resumed sla");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check audit trail is updated for resumed sla", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check audit trail is updated for resumed sla");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to check audit trail is updated for resumed sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifyAuditTrailForResumedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to check audit trail is updated for resumed sla");
        Allure.step("Verify user is able to navigate to find tasks screen to check audit trail is updated for resumed sla");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to check audit trail is updated for resumed sla", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to check audit trail is updated for resumed sla");
    }

    @Test(description = "Verify user is able to open a task to check audit trail is updated for resumed sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifyAuditTrailForResumedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to check audit trail is updated for resumed sla");
        Allure.step("Verify user is able to open a task to check audit trail is updated for resumed sla");
        holdComponent.openTaskWithRequiredStatus("On Hold", rowData.get("msgEditTask"));
        Allure.step("User is able to  open a task to check audit trail is updated for resumed sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task tto check audit trail is updated for resumed sla successfully");
    }

    @Test(description = "Verify user is able to edit a task status from on hold to other status to check audit trail is updated for resumed sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToverifyAuditTrailForResumedSLA(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status from on hold to other status to check audit trail is updated for resumed sla");
        Allure.step("Verify user is able to edit a task status from on hold to other status to check audit trail is updated for resumed sla");
        holdComponent.editStatus("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status from on hold to other status to check audit trail is updated for resumed sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status from on hold to other status to check audit trail is updated for resumed sla successfully");
    }

    @Test(description = "Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for resumed sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToverifyAuditTrailForResumedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for resumed sla");
        Allure.step("Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for resumed sla");
        holdComponent.validateStatusChange("In Progress");
        Allure.step("The status is updated to others except waiting on client from on hold to other status to check audit trail is updated for resumed sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to others except waiting on client from on hold to other status to check audit trail is updated for resumed sla successfully");
    }

    @Test(description = "To Verify if the Audit Trial captures when the Resolution SLA is resumed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyAuditTrialResumedInfo(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Audit Trial captures when the Resolution SLA is resumed");
        Allure.step("To Verify if the Audit Trial captures when the Resolution SLA is resumed");
        TestUtility.validateIfTrue(holdComponent.verifyAuditTrailInfo());
        Allure.step("The Audit Trial captures when the Resolution SLA is resumed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Audit Trial captures when the Resolution SLA is resumed");
    }

    @Test(description = "Validate Successful Login to verify waiting on client status resolution"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyWaitingOnClientStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify waiting on client status resolution");
        Allure.step("Validate Successful Login to verify waiting on client status resolution");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify waiting on client status resolution", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify waiting on client status resolution");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to verify waiting on client status resolution"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifyWaitingOnClientStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to verify waiting on client status resolution");
        Allure.step("Verify user is able to navigate to find tasks screen to verify waiting on client status resolution");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to verify waiting on client status resolution successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to verify waiting on client status resolution successfully");
    }

    @Test(description = "Verify user is able to open a task to change the status to Waiting On Client"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifyWaitingOnClientStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to change the status to Waiting On Client");
        Allure.step("Verify user is able to open a task to change the status to Waiting On Client");
        holdComponent.openTaskWithStatusOtherThanClosed();
        Allure.step("User is able to  open a task to change the status to Waiting On Client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to change the status to Waiting On Client successfully");
    }

    @Test(description = "Verify user is able to edit a task status to Waiting On Client"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToWOCStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to Waiting On Client");
        Allure.step("Verify user is able to edit a task status to Waiting On Client");
        holdComponent.editStatus("Waiting on Client", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to Waiting On Client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to Waiting On Client successfully");
    }

    @Test(description = "Verify the status is updated to Waiting On Client or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToWaitingOnClient(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to Waiting On Client or not");
        Allure.step("Verify the status is updated to Waiting On Client or not");
        holdComponent.validateStatusChange("Waiting on Client");
        Allure.step("The status is updated to Waiting On Client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to Waiting On Client successfully");
    }

    @Test(description = "To Verify if the Resolution SLA of the Ticket is paused on updating the status to Waiting on client"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyResolutionSLAForWaitingOnClientStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Resolution SLA of the Ticket is paused on updating the status to Waiting on client");
        Allure.step("To Verify if the Resolution SLA of the Ticket is paused on updating the status to Waiting on client");
        TestUtility.validateIfTrue(holdComponent.verifyResolutionSLA());
        Allure.step("The Resolution SLA of the Ticket is paused on updating the status to Waiting on client successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is paused on updating the status to Waiting on client successfully");
    }

    @Test(description = "Validate Successful Login to check the time spent report for Waiting on Client status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyTSReportForWaitingonClient(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check the time spent report for Waiting on Client status");
        Allure.step("Validate Successful Login to check the time spent report for Waiting on Client status");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check the time spent report for Waiting on Client status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check the time spent report for Waiting on Client status");
    }

    @Test(description = "Verify user is able to navigate to time spent report to verify time spent for Waiting on Client task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToTimeSpentReportToverifyTimespentforWaitingonClientTask(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to time spent report to verify time spent for Waiting on Client task");
        Allure.step("Verify user is able to navigate to time spent report to verify time spent for Waiting on Client task");
        holdComponent.navigateToTimeSpentReport();
        Allure.step("User is able to navigate to time spent report to verify time spent for Waiting on Client task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to time spent report to verify time spent for Waiting on Client task successfully");
    }

    @Test(description = "Verify the report generation to check time spent for Waiting on Client task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__reportGenerationToverifyTimespentforWaitingonClientTask(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to check time spent for Waiting on Client task");
        Allure.step("Verify the report generation to check time spent for Waiting on Client task");
        holdComponent.testReportGeneration(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate"), rowData.get("OnHoldStatus"));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "To verify the time spent calculation of the ticket in the Time Spent Report for the Waiting on client Status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testOnHoldStatus__verifyResolutionSLAForWaitingOnClientStatus")
    public void testOnHoldStatus__verifyTimeSpentReportForWaitingOnClientStatus(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To verify the time spent calculation of the ticket in the Time Spent Report for the Waiting on client Status");
        Allure.step("To verify the time spent calculation of the ticket in the Time Spent Report for the Waiting on client Status");
        TestUtility.validateIfTrue(holdComponent.verifyTimeSpentReport(rowData.get("WaitingOnClientStatus")));
        Allure.step("The time spent calculation of the ticket in the Time Spent Report for the Waiting on client Status is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The time spent calculation of the ticket in the Time Spent Report for the Waiting on client Status is updated successfully");
    }

    @Test(description = "Validate Successful Login to check SLA reset from WOC to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 32, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifySLAResetForWOCToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check SLA reset from WOC to other status");
        Allure.step("Validate Successful Login to check SLA reset from WOC to other status");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check SLA reset from WOC to other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check SLA reset from WOC to other status");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to check SLA reset from WOC to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifySLAResetForWOCToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to check SLA reset from WOC to other status");
        Allure.step("Verify user is able to navigate to find tasks screen to check SLA reset from WOC to other status");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to check SLA reset from WOC to other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to check SLA reset from WOC to other status");
    }

    @Test(description = "Verify user is able to open a task to update the status from WOC to other "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 34, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifySLAResetForWOCToOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to update the status from WOC to other");
        Allure.step("Verify user is able to open a task to update the status from WOC to other");
        TestUtility.setPropertyFileData("TaskID", TestUtility.getPropertyFileData("task"));
        holdComponent.openTask(TestUtility.getPropertyFileData("TaskID"));
        Allure.step("User is able to  open a task to update the status from WOC to other successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to update the status from WOC to other successfully");
    }

    @Test(description = "Verify user is able to edit a task status to other status except on hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 35, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToOthersExceptOnHold(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to other status except on hold");
        Allure.step("Verify user is able to edit a task status to other status except on hold");
        TestUtility tu = new TestUtility();
        tu.waitFor(50);
        holdComponent.editStatusToResetSLA("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to other status except on hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to other status except on hold successfully");
    }

    @Test(description = "Verify the status is updated to others except on hold or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 36, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToOthersExceptOnHold(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to others except on hold or not");
        Allure.step("Verify the status is updated to others except on hold or not");
        holdComponent.validateStatusChange("In Progress");
        Allure.step("The status is updated to others except on hold successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to others except on hold successfully");
    }

    @Test(description = "To Verify if the Resolution SLA of the Ticket is not paused on updating the status from Waiting on client to other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 37, dependsOnMethods = "testOnHoldStatus__verifyResolutionSLAForWaitingOnClientStatus")
    public void testOnHoldStatus__verifyResolutionSLAForWaitingOnClientToInProgressStatus(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Resolution SLA of the Ticket is not paused on updating the status from Waiting on client to other status");
        Allure.step("To Verify if the Resolution SLA of the Ticket is not paused on updating the status from Waiting on client to other status");
        TestUtility.validateIfTrue(holdComponent.verifyAddedResolutionSLAForOtherStatus());
        Allure.step("The Resolution SLA of the Ticket is not paused on updating the status from on hold to other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is not paused on updating the status from on hold to other status");
    }

    @Test(description = "Validate Successful Login to verify In Progress status resolution"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 38, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyInProgressStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify In Progress status resolution");
        Allure.step("Validate Successful Login to verify In Progress status resolution");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify In Progress status resolution", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify In Progress status resolution");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to verify In Progress status resolution"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 39, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifyInProgressStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to verify In Progress status resolution");
        Allure.step("Verify user is able to navigate to find tasks screen to verify In Progress status resolution");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to verify In Progress status resolution successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to verify In Progress status resolution successfully");
    }

    @Test(description = "Verify user is able to open a task to change the status to In Progress"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 40, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifyInProgressStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to change the status to In Progress");
        Allure.step("Verify user is able to open a task to change the status to In Progress");
        holdComponent.openTaskWithStatusOtherThanClosed();
        Allure.step("User is able to  open a task to change the status to In Progress successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to change the status to In Progress successfully");
    }

    @Test(description = "Verify user is able to edit a task status to In Progress"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 41, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToInProgressStatusResolution(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to In Progress");
        Allure.step("Verify user is able to edit a task status to In Progress");
        holdComponent.editStatus("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to In Progress successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to In Progress successfully");
    }

    @Test(description = "Verify the status is updated to In Progress or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 42, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToInProgress(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to In Progress or not");
        Allure.step("Verify the status is updated to In Progress or not");
        holdComponent.validateStatusChange("In Progress");
        Allure.step("The status is updated to In Progress successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to In Progress successfully");
    }

    @Test(description = "To Verify if the Resolution SLA of the Ticket is not paused on updating the status to in progress"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 43, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyResolutionSLAForInProgressStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Resolution SLA of the Ticket is not paused on updating the status to in progress");
        Allure.step("To Verify if the Resolution SLA of the Ticket is not paused on updating the status to in progress");
        TestUtility.validateIfTrue(holdComponent.verifyResolutionSLAForOtherStatus(rowData.get("msgEditTask")));
        Allure.step("The Resolution SLA of the Ticket is not paused on updating the status to In progress", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is not paused on updating the status to In progress");
    }

    @Test(description = "Validate Successful Login to check SLA is not reset for other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 44, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifySLAIsNotResetForOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check SLA is not reset for other status");
        Allure.step("Validate Successful Login to check SLA is not reset for other status");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check SLA is not reset for other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check SLA is not reset for other status");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to check SLA is not reset for other status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 45, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifySLAIsNotResetForOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to check SLA is not reset for other status");
        Allure.step("Verify user is able to navigate to find tasks screen to check SLA is not reset for other status");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to check SLA is not reset for other status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to check SLA is not reset for other status");
    }

    @Test(description = "Verify user is able to open a task to update the status to other except Onhold and WOC"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 46, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifySLAIsNotResetForOtherStatus(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to update the status to other except Onhold and WOC");
        Allure.step("Verify user is able to open a task to update the status to other except Onhold and WOC");
        holdComponent.openTaskWithRequiredStatus("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to  open a task to update the status to other except Onhold and WOC successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task to update the status to other successfully");
    }

    @Test(description = "Verify user is able to edit a task status to other status except on hold and WOC"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 47, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToOthersExceptOnHoldAndWOC(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status to other status except on hold and WOC");
        Allure.step("Verify user is able to edit a task status to other status except on hold and WOC");
        holdComponent.editStatusOtherThanWOCAndOnHold("Resolved", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status to other status except on hold and WOC successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status to other status except on hold and WOC successfully");
    }

    @Test(description = "Verify the status is updated to others except on hold and WOC or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 48, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToOthersExceptOnHoldAndWOC(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to others except on hold and WOC or not");
        Allure.step("Verify the status is updated to others except on hold and WOC or not");
        holdComponent.validateStatusChange("Resolved");
        Allure.step("The status is updated to others except on hold and WOC successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to others except on hold and WOC successfully");
    }

    @Test(description = "To verify if the Resolution SLA of the Ticket Is not reset on updating the status among any status except Waiting on Client /On-Hold"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 49, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyResolutionSLAForOtherStatus(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To verify if the Resolution SLA of the Ticket Is not reset on updating the status among any status except Waiting on Client /On-Hold");
        Allure.step("To verify if the Resolution SLA of the Ticket Is not reset on updating the status among any status except Waiting on Client /On-Hold");
        TestUtility.validateIfTrue(holdComponent.verifyResolutionSLAResetForOtherStatus(rowData.get("msgEditTask")));
        Allure.step("The Resolution SLA of the Ticket is not reset on updating the status among any status except Waiting on Client /On-Hold", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Resolution SLA of the Ticket is not reset on updating the status among any status except Waiting on Client /On-Hold");
    }

    @Test(description = "Validate Successful Login to check audit trail is updated for paused sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 50, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__validateTPProHomePageToverifyAuditTrailForpausedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to check audit trail is updated for paused sla");
        Allure.step("Validate Successful Login to check audit trail is updated for paused sla");
        holdComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to check audit trail is updated for paused sla", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to check audit trail is updated for paused sla");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to check audit trail is updated for paused sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 51, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__navigateToFindTaskScreenToverifyAuditTrailForpausedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to check audit trail is updated for paused sla");
        Allure.step("Verify user is able to navigate to find tasks screen to check audit trail is updated for paused sla");
        holdComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to check audit trail is updated for paused sla", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to check audit trail is updated for paused sla");
    }

    @Test(description = "Verify user is able to open a task to check audit trail is updated for paused sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 52, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__openTaskToverifyAuditTrailForpausedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task to check audit trail is updated for paused sla");
        Allure.step("Verify user is able to open a task to check audit trail is updated for paused sla");
        holdComponent.openTaskWithRequiredStatus("In Progress", rowData.get("msgEditTask"));
        Allure.step("User is able to  open a task to check audit trail is updated for paused sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task tto check audit trail is updated for paused sla successfully");
    }

    @Test(description = "Verify user is able to edit a task status from on hold to other status to check audit trail is updated for paused sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 53, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__editTaskStatusToverifyAuditTrailForpausedSLA(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit a task status from on hold to other status to check audit trail is updated for paused sla");
        Allure.step("Verify user is able to edit a task status from on hold to other status to check audit trail is updated for paused sla");
        holdComponent.editStatus("On Hold", rowData.get("msgEditTask"));
        Allure.step("User is able to edit a task status from on hold to other status to check audit trail is updated for paused sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit a task status from on hold to other status to check audit trail is updated for paused sla successfully");
    }

    @Test(description = "Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for paused sla"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 54, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifystatusIsUpdatedToverifyAuditTrailForpausedSLA(Map<String, String> rowData) {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for paused sla");
        Allure.step("Verify the status is updated to others except waiting on client from on hold to other status to check audit trail is updated for paused sla");
        holdComponent.validateStatusChange("On Hold");
        Allure.step("The status is updated to others except waiting on client from on hold to other status to check audit trail is updated for paused sla successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated to others except waiting on client from on hold to other status to check audit trail is updated for paused sla successfully");
    }

    @Test(description = "To Verify if the Audit Trial captures when the Resolution SLA is paused"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 55, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testOnHoldStatus__verifyAuditTrialInfoForSLAPaused(Map<String, String> rowData) throws ParseException {

        OnHoldStatusComponent holdComponent = new OnHoldStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "To Verify if the Audit Trial captures when the Resolution SLA is paused");
        Allure.step("To Verify if the Audit Trial captures when the Resolution SLA is paused");
        TestUtility.validateIfTrue(holdComponent.verifyAuditTrailInfoForSLAPaused(rowData.get("msgEditTask")));
        Allure.step("The Audit Trial captures when the Resolution SLA is paused", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Audit Trial captures when the Resolution SLA is paused");
    }
}