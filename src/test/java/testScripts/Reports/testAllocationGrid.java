package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.ReportsComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAllocationGrid extends SeleniumTestManager {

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

    @Test(description = "Verify whether the user is on the Allocation Grid Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAllocationGrid__test_navigate_to_report_page(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is on the Allocation Grid Page");
        Allure.step("Verify whether the user is on the Allocation Grid Page");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateUserOnAllocationGridPage());
        Allure.step("User is able to navigate to Allocation Grid Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Allocation Grid Page");
    }

    @Test(description = "Validate the fields of Allocation Grid Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAllocationGrid__test_validate_fields_of_Allocation_Grid_page(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the fields of Allocation Grid Page");
        Allure.step("Validate the fields of Allocation Grid Page");
        TestUtility.validateIfTrue(reportsComponent.validateUserOnFieldsOnTheScreen());
        Allure.step("All the fields of Allocation Grid Page are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the fields of Allocation Grid Page are displayed successfully");
    }

    @Test(description = "Verify Mandatory Fields Empty Error message for Allocation Grid section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_mandatory_Fields_empty_error_message(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is getting error message for mandatory fields empty case");
        Allure.step("Verify whether the user is getting error message for mandatory fields empty case");
        TestUtility.validateIfTrue(reportsComponent.validateEmptyFieldsValidationMessage());
        Allure.step("Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields");
    }

    @Test(description = "Verify Task Type is in disabled state"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_task_type_field_disabled(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Task Type is in disabled state");
        Allure.step("Verify whether Task Type is in disabled state");
        TestUtility.validateIfTrue(reportsComponent.validateUserNoTaskType());
        Allure.step("The Task Type is in disabled state", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Task Type is in disabled state");
    }

    @Test(description = "Validate List Of WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateListOfWorkGroups(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of WorkGroups");
        Allure.step("Validate List Of WorkGroups");
        TestUtility.validateIfTrue(reportsComponent.validateListOfWorkGroups());
        Allure.step("List of WorkGroups are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of WorkGroups are validated successfully");
    }

    @Test(description = "Validate List Of TaskTypes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateListOfTaskType(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of TaskTypes");
        Allure.step("Validate List Of TaskTypes");
        TestUtility.validateIfTrue(reportsComponent.validateListOfTaskType());
        Allure.step("List of TaskTypes are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of TaskTypes are validated successfully");
    }

    @Test(description = "Validate List Of Status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateListOfStatus(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of Status");
        Allure.step("Validate List Of Status");
        TestUtility.validateIfTrue(reportsComponent.validateListOfStatus());
        Allure.step("List of Status are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of Status are validated successfully");
    }

    @Test(description = "Verify whether the Date field is empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateDateSelectedField(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the Date field is empty");
        Allure.step("Verify whether the Date field is empty");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedField());
        Allure.step("The Date field is empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Date field is empty");
    }

    @Test(description = "Verify Incorrect date error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_Validation_Date_Range_Validation(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Incorrect date error message");
        Allure.step("Verify Incorrect date error message");
        TestUtility.validateIfTrue(reportsComponent.validateIncorrectDateValidationMessage());
        Allure.step("Incorrect date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Incorrect date error message is displayed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateDateSelectedFormatInField(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedFormatInField());
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify whether the From date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateCalendarIsOpened(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsOpened());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify whether the From date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateCalendarIsClosed(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsClosed());
        Allure.step("The From date calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is closed successfully");
    }

    @Test(description = "Verify whether the To date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateToCalendarIsOpened(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(reportsComponent.validateToCalendarIsOpened());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateToCalendarIsClosed(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsClosed());
        Allure.step("The To date calendar is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is closed");
    }

    @Test(description = "Verify whether the To Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateDateSelectedFormatInFieldToDate(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedFormatInFieldToDate());
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Verify whether the report is generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAllocationGrid__test_validateReportGenerated(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether Report View options are displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateReportViewOptions(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Report View options are displayed");
        Allure.step("Verify whether Report View options are displayed");
        TestUtility.validateIfTrue(reportsComponent.validateReportViewOptions());
        Allure.step("Report View options are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report View options are displayed successfully");
    }

    @Test(description = " Verify user is able to get the tasks count of a particular assignee"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateAssigeeNameInTable(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the tasks count of a particular assignee");
        Allure.step("Verify user is able to get the tasks count of a particular assignee");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        reportsComponent.validateReportGenerated(rowData.get("FromYear1"), rowData.get("FromMonth1"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay"));
        TestUtility.validateIfTrue(reportsComponent.validateAssigeeNameInTable("Un-Assigned"));
        Allure.step("User is able to get the tasks count of a particular assignee", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the tasks count of a particular assignee");
    }

    @Test(description = "Verify Total issue count is displaying the total tasks with a particular priority for all the Usernames"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateTaskViewScreenTaskCountBasedOnUserName(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Total issue count is displaying the total tasks with a particular priority for all the Usernames");
        Allure.step("Verify Total issue count is displaying the total tasks with a particular priority for all the Usernames");
        TestUtility.validateIfTrue(reportsComponent.validateTaskViewScreenTaskCountBasedOnUserName());
        Allure.step("Total issue count is displaying the total tasks with a particular priority for all the Usernames.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Total issue count is displaying the total tasks with a particular priority for all the Usernames.");
    }

    @Test(description = "Verify TaskView Screen Based On Filters"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateTaskViewScreenBasedOnFilters(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify task view screen based on filters");
        Allure.step("Verify task view screen based on filters");
        TestUtility.validateIfTrue(reportsComponent.validateTaskViewScreenTaskCountBasedOnUserName());
        Allure.step("Task view screen based on filters are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task view screen based on filters are displayed");
    }

    @Test(description = "Verify FromDate Range data On Task Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateFromDateOnTaskScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Data is displayed according to the time frame selected by the user");
        Allure.step("Verify Data is displayed according to the time frame selected by the user");
        TestUtility.validateIfTrue(reportsComponent.validateDateRangeOnTaskScreen(rowData.get("FromYear1"), rowData.get("FromMonth1"), rowData.get("FromDay")));
        Allure.step("Data is displayed according to the time frame selected by the user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the time frame selected by the user");
    }

    @Test(description = "Verify ToDate Range data On Task Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateToDateOnTaskScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Data is displayed according to the time frame selected by the user");
        Allure.step("Verify Data is displayed according to the time frame selected by the user");
        TestUtility.validateIfTrue(reportsComponent.validateDateRangeOnTaskScreen(rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("Data is displayed according to the time frame selected by the user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the time frame selected by the user");
    }

    @Test(description = "Verify Task Type On Task Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateTaskTypeOnTaskScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the 'Task Type' selected by the user on TaskScreen");
        Allure.step("Verify whether data is displayed according to the 'Task Type' selected by the user on TaskScreen");
        TestUtility.validateIfTrue(reportsComponent.validateTaskTypeOnTaskScreen("TaskType"));
        Allure.step("Data is displayed according to the 'Task Type' On Task Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the 'Task Type' On Task Screen");
    }

    @Test(description = "Verify WorkGroup On Task Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateWorkGroupOnTaskScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
        Allure.step("Verify whether data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
        TestUtility.validateIfTrue(reportsComponent.validateWorkGroupOnTaskScreen("AI Email Extraction"));
        Allure.step("Data is displayed according to the 'Workgroup' On Task Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the 'Workgroup' On Task Screen");
    }

    @Test(description = "Verify WorkGroup On Task Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateDuplicateFilterOnTaskScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
        Allure.step("Verify whether data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
        reportsComponent.verifyFindTaskScreenFiltersNotDuplicate();
        Allure.step("Data is displayed according to the 'Workgroup' On Task Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the 'Workgroup' On Task Screen");
    }

    @Test(description = "Verify ChartView Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validatechartViewScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        reportsComponent.validateReportGenerated(rowData.get("FromYear1"), rowData.get("FromMonth1"), "1", rowData.get("ToYear"), rowData.get("FromMonth1"), "15");
        extentTest.log(Status.INFO, "Verify whether the user is able to see the count of tasks in chart view screen");
        Allure.step("Verify whether the user is able to see the count of tasks in chart view screen");
        TestUtility.validateIfTrue(reportsComponent.validatechartViewScreen(rowData.get("TaskUnAssignedUser")));
        Allure.step("User is able to see count of tasks in chart view screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see count of tasks in chart view screen");
    }

    @Test(description = "Verify Export To Excel button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateExportExcel(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the file by clicking on Export To Excel button");
        Allure.step("Verify whether the user is able to download the file by clicking on Export Excel button");
        reportsComponent.clickOnGridViewButton();
        TestUtility.validateIfTrue(reportsComponent.validateExportExcel());
        reportsComponent.deleteFile();
        Allure.step("User is able to download the file by clicking on Export Excel button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the file by clicking on Export Excel button");
    }

    @Test(description = "Verify Export To PDF button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateExportPDF(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the file by clicking on Export To PDF button");
        Allure.step("Verify whether the user is able to download the file by clicking on Export To PDF button");
        TestUtility.validateIfTrue(reportsComponent.validateExportPDF());
        Allure.step("User is able to download the file by clicking on Export To PDF button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the file by clicking on Export To PDF button");
    }

    @Test(description = "Verify Search field "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_SearchfieldAllocationGridTable(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the file by clicking on Export To PDF button");
        Allure.step("Verify whether the user is able to download the file by clicking on Export To PDF button");
        TestUtility.validateIfTrue(reportsComponent.validateSearchFieldInTable());
        Allure.step("User is able to download the file by clicking on Export To PDF button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the file by clicking on Export To PDF button");
    }

    @Test(description = "Verify Search field "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_SearchfieldFuncationalityAllocationGridTable(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the file by clicking on Export To PDF button");
        Allure.step("Verify whether the user is able to download the file by clicking on Export To PDF button");
        TestUtility.validateIfTrue(reportsComponent.searchResultInTable("Sujana Karri"));
        Allure.step("User is able to download the file by clicking on Export To PDF button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the file by clicking on Export To PDF button");
    }

    @Test(description = "Verify priority on Task View Screen based on Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 31, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateTaskViewScreenTaskCountBasedOnPriority(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the 'Priority' selected by the user on TaskScreen");
        Allure.step("Verify whether data is displayed according to the 'Priority' selected by the user on TaskScreen");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        TestUtility.validateIfTrue(reportsComponent.validateTaskViewScreenTaskCountBasedOnPriority(rowData.get("TaskPriority"), rowData.get("TaskUnAssignedUser")));
        Allure.step("Data is displayed according to the 'Priority' On Task Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the 'Priority' On Task Screen");
    }

    @Test(description = "Verify when the data is not for the date range then message should be proper"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 32, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateNoDataScreen(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the 'Priority' selected by the user on TaskScreen");
        Allure.step("Verify whether data is displayed according to the 'Priority' selected by the user on TaskScreen");
        TestUtility.validateIfTrue(reportsComponent.validateReportGeneratedNoData());
        Allure.step("Data is displayed according to the 'Priority' On Task Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the 'Priority' On Task Screen");
    }

    @Test(description = "Verify whether the report is generated is matching with downloaded excel or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 33, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__test_validateReportWithExcel(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated is matching with downloaded excel or not");
        Allure.step("Verify whether the report is generated is matching with downloaded excel or not");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated("2023", "Sep", rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        reportsComponent.validateExportExcel();
        reportsComponent.capturingTableData();
        Allure.step("The downloaded report is generated successfully and date is same as application report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The downloaded report is generated successfully and date is same as application report");
    }

    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 34, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__validateToggleFullscreenButton(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        TestUtility.validateIfTrue(reportsComponent.validateToggleFullscreenButton());
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Validate No Extra Priorities Are Present In Bar Graph"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 35, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__validateOnlyRequiredPrioritiesAreDisplayedInBarGraph(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no extra priorities are present in the bar graph");
        Allure.step("Verify no extra priorities are present in the bar graph");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        TestUtility.validateIfTrue(reportsComponent.verifyNoExtraPrioritiesArePresentInBarGraph());
        Allure.step("No extra priorities are present in the bar graph", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No extra priorities are present in the bar graph");
    }

    @Test(description = "Validate The Results Of The priority Are Hidden After Clicking On Priority Button In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 36, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__validatePriorityColorButtonInChartView(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the results of the priority are hidden after clicking on the priority button");
        Allure.step("Verify whether the results of the priority are hidden after clicking on the priority button");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        TestUtility.validateIfTrue(reportsComponent.verifyPriorityButtonInChartView());
        Allure.step("The results of the priority are hidden after clicking on the priority button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The results of the priority are hidden after clicking on the priority button");
    }

    @Test(description = "Validate User Is Able To Navigate Through Tasks Using Scroll Bar In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 37, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAllocationGrid__validateScrollBar(Map<String, String> rowData) {

        ReportsComponent reportsComponent = new ReportsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate using scroll bar in Chart View");
        Allure.step("Verify whether the user is able to navigate using scroll bar in Chart View");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAllocationGrid();
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        TestUtility.validateIfTrue(reportsComponent.verifyScrollBar());
        Allure.step("The user is able to navigate using scroll bar in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate using scroll bar in Chart View");
    }
}