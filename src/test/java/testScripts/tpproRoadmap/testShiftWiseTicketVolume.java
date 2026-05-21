package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.CreateComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testcomponents.tpproRoadMap.ShiftComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testShiftWiseTicketVolume extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to open Shift wise ticket volume report to select multiple options"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportForMultipleselect(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to select multiple options");
        Allure.step("Verify user is able to open Shift wise ticket volume report to select multiple options");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to select multiple options successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to select multiple options successfully");
    }

    @Test(description = "Verify user is able to select multiple options for the fields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyMultipleselect(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select multiple options for the fields");
        Allure.step("Verify user is able to select multiple options for the fields");
        TestUtility.validateIfTrue(shiftComponent.testSelectMultipleOptions());
        Allure.step("User is able to select multiple options for the fields successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select multiple options for the fields successfully");
    }

    @Test(description = "Validate Successful Login to verify columns of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifyColumns(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify columns of shift wise ticket volume");
        Allure.step("Validate Successful Login to verify columns of shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify columns of shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify columns of shift wise ticket volume");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify columns of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportForColumnverification(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify columns of shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify columns of shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify columns of shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify columns of shift wise ticket volume successfully");
    }

    @Test(description = "Verify the report generation to verify columns of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__reportGenerationToverifyColumns(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify columns of shift wise ticket volume");
        Allure.step("Verify the report generation to verify columns of shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.testReportGeneration(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify the columns in the Shift wise Ticket volume Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyColumns(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the columns in the Shift wise Ticket volume Report");
        Allure.step("Verify the columns in the Shift wise Ticket volume Report");
        TestUtility.validateIfTrue(shiftComponent.testcolumnsDisplay());
        Allure.step("The columns displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The columns displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Validate Successful Login to verify data of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifyData(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify data of shift wise ticket volume");
        Allure.step("Validate Successful Login to verify data of shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify data of shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify data of shift wise ticket volume");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify data of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportToverifyData(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify data of shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify data of shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify data of shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify data of shift wise ticket volume successfully");
    }

    @Test(description = "Verify the data is bucketed in the Shift wise Ticket volume Report based on creation date and time"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyDataInColumns(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data is bucketed in the Shift wise Ticket volume Report based on creation date and time");
        Allure.step("Verify the data is bucketed in the Shift wise Ticket volume Report based on creation date and time");
        TestUtility.validateIfTrue(shiftComponent.testDataInColumns(rowData.get("Workgroup"), rowData.get("WorkgroupName"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The data is bucketed in the Shift wise Ticket volume Report based on creation date and time successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data is bucketed in the Shift wise Ticket volume Report based on creation date and time successfully");
    }

    @Test(description = "Verify the data populated in the Shift wise Ticket volume Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyChannelDataInColumns(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data populated in the Shift wise Ticket volume Report");
        Allure.step("Verify the data populated in the Shift wise Ticket volume Report");
        TestUtility.validateIfTrue(shiftComponent.testChannelDataInColumns(rowData.get("Workgroup"), rowData.get("WorkgroupName"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Verify the report generation to verify data of shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__reportGenerationToverifyData(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify data of shift wise ticket volume");
        Allure.step("Verify the report generation to verify data of shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.reportGenerationBasedOnSelectedFilters(rowData.get("Workgroup"), rowData.get("WorkgroupName")));
        Allure.step("The report is generated successfully based on selected filters", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully based on selected filters");
    }

    @Test(description = "Verify the creation of task manually"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyNewlyCreatedTask(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        CreateComponent createComponent = new CreateComponent(tc.getDriver(), extentTest);
        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate to Create new Task tab and create a new task");
        Allure.step("Verify whether the user is able to navigate to Create new Task tab and create a new task");
        TestUtility.validateIfTrue(findTaskComponent.getFirstTask());
        TestUtility.validateIfTrue(createComponent.testNavigateToCreateTab());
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
    }

    @Test(description = "Validate Successful Login to verify manually created task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifymanuallyCreatedTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify manually created task details in shift wise ticket volume");
        Allure.step("Validate Successful Login to verify manually created task details in shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify manually created task details in shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify manually created task details in shift wise ticket volumee");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify manually created task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportForManuallyCreatedTaskverification(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify manually created task details in shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify manually created task details in shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify manually created task details in shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify manually created task details in shift wise ticket volume successfully");
    }

    @Test(description = "Verify the report generation to verify manually created task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyreportGenerationForNewlyCreatedTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify manually created task details in shift wise ticket volume");
        Allure.step("Verify the report generation to verify manually created task details in shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.reportGenerationForNewTask(rowData.get("Workgroup"), rowData.get("WorkgroupName")));
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Verify the data populated in the Shift wise Ticket volume Report for manual task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyDataInColumnsForNewlyCreatedTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data populated in the Shift wise Ticket volume Report for manual task");
        Allure.step("Verify the data populated in the Shift wise Ticket volume Report for manual task");
        TestUtility.validateIfTrue(shiftComponent.testDataInColumnsForNewTask());
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Validate Successful Login to verify Email task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifyEmailTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify email created task details in shift wise ticket volume");
        Allure.step("Validate Successful Login to verify email created task details in shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify email created task details in shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify email created task details in shift wise ticket volumee");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify Email created task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportForEmailTaskverification(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify Email created task details in shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify Email task details in shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify Email created task details in shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify Email created task details in shift wise ticket volume successfully");
    }

    @Test(description = "Verify the report generation to verify Email task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyreportGenerationForEmailTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify Email created task details in shift wise ticket volume");
        Allure.step("Verify the report generation to verify Email created task details in shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.reportGenerationForEmailTask(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The report for email created tasks is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report for email created tasks is generated successfully");
    }

    @Test(description = "Verify the data populated in the Shift wise Ticket volume Report for email task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyDataInColumnsForEmailTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data populated in the Shift wise Ticket volume Report for email task");
        Allure.step("Verify the data populated in the Shift wise Ticket volume Report for email task");
        TestUtility.validateIfTrue(shiftComponent.testDataInColumnsForTask());
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Validate Successful Login to verify DataImport task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifyDataImportTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify data import created task details in shift wise ticket volume");
        Allure.step("Validate Successful Login to verify data import created task details in shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify data import created task details in shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify data import created task details in shift wise ticket volumee");
    }

    @Test(description = "Verify user is able to get the task created through data import"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__getDataImportCreatedTaskFromFindtask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the task created through data import");
        Allure.step("Verify user is able to get the task created through data import");
        shiftComponent.getTaskCreatedByDataImport(rowData.get("WorkgroupName2"), rowData.get("ClientId"), rowData.get("year"), rowData.get("frommonth2"), rowData.get("fromdate2"), props.getProperty("dataimportFile"));
        Allure.step("User is able to get the task created through data import successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the task created through data import successfully");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify Data Import task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportForDataImportTaskverification(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify Data Import task details in shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify Data Import task details in shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify Data Import task details in shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify Data Import task details in shift wise ticket volume successfully");
    }

    @Test(description = "Verify the report generation to verify Data Import task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyreportGenerationForDataImportTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify DataImport task details in shift wise ticket volume");
        Allure.step("Verify the report generation to verify DataImport task details in shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.reportGenerationForDataImportTask(rowData.get("WorkgroupName2"), rowData.get("year"), rowData.get("frommonth2"), rowData.get("fromdate2")));
        Allure.step("The report for data import created tasks is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report for data import created tasks is generated successfully");
    }

    @Test(description = "Verify the data populated in the Shift wise Ticket volume Report for data import task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyDataInColumnsForDataImportTask(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data populated in the Shift wise Ticket volume Report for data import task");
        Allure.step("Verify the data populated in the Shift wise Ticket volume Report for data import task");
        TestUtility.validateIfTrue(shiftComponent.testDataInColumnsForTask());
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Validate Successful Login to verify Excel download in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__validateTPProHomePageToverifyExcelDownload(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login to verify Excel download in shift wise ticket volume");
        Allure.step("Validate Successful Login to verify Excel download in shift wise ticket volume");
        shiftComponent.navigateToHomePage();
        Allure.step("TP Pro homepage is displayed successfully to verify Excel download in shift wise ticket volume", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully to verify Excel download in shift wise ticket volumee");
    }

    @Test(description = "Verify user is able to open Shift wise ticket volume report to verify Excel download in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyOpenShiftwiseticketReportToverifyExcelDownload(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open Shift wise ticket volume report to verify Excel download in shift wise ticket volume");
        Allure.step("Verify user is able to open Shift wise ticket volume report to verify Excel download in shift wise ticket volume");
        shiftComponent.navigateToShiftWiseReport();
        Allure.step("User is able to open Shift wise ticket volume report to verify Excel download in shift wise ticket volume successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open Shift wise ticket volume report to verify Excel download in shift wise ticket volume successfully");
    }

    @Test(description = "Verify the report generation to verify Email task details in shift wise ticket volume"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyreportGenerationToverifyExcelDownload(Map<String, String> rowData) {

        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report generation to verify Excel download in shift wise ticket volume");
        Allure.step("Verify the report generation to verify Excel download in shift wise ticket volume");
        TestUtility.validateIfTrue(shiftComponent.testReportGeneration(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify the Excel button in Shift wise Ticket volume Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyExcelDownload(Map<String, String> rowData) {
        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);

        extentTest.log(Status.INFO, "Verify the excel download in Shift wise Ticket volume Report");
        Allure.step("Verify the excel download in Shift wise Ticket volume Report");
        TestUtility.validateIfTrue(shiftComponent.testDownloadFile());
        Allure.step("The excel is downloaded successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The excel is downloaded successfully");
    }

    @Test(description = "Validate the data in downloaded excel of Shift wise Ticket volume Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testShiftWiseTicketVolume__verifyDownloadedExcelData(Map<String, String> rowData) {
        ShiftComponent shiftComponent = new ShiftComponent(tc.getDriver(), extentTest);

        extentTest.log(Status.INFO, "Validate the data in downloaded excel of Shift wise Ticket volume Report");
        Allure.step("Validate the data in downloaded excel of Shift wise Ticket volume Report");
        TestUtility.validateIfTrue(shiftComponent.testDownloadedExcelData());
        Allure.step("The downloaded data is matched with the table data successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The downloaded data is matched with the table data successfully");
    }
}