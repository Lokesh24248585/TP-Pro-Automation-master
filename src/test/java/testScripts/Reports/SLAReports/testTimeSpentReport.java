package testScripts.Reports.SLAReports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.SLAComponents.TimeSpentReportComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testTimeSpentReport extends SeleniumTestManager {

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

    @Test(description = "Validate Report Is Generated Using Workgroup Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testTimeSpentReport__validateGeneratingReportUsingWorkgroupFilter(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the workgroup filter and excel report is downloaded");
        Allure.step("Verify report is generated using the workgroup filter and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportUsingWorkgroupFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the workgroup filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the workgroup filter and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The Selected Created Dates By The User And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testTimeSpentReport__validateGeneratingReportUsingWorkgroupFilter", groups = {"Regression"})
    public void testTimeSpentReport__validateDataForSelectedCreatedDates(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected created dates and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected created dates and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportUsingCreatedDates(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected created dates and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected created dates and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The CreatedBy Option And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testTimeSpentReport__validateDataForSelectedCreatedDates", groups = {"Regression"})
    public void testTimeSpentReport__validateGeneratingReportUsingUsingCreatedByOption(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the CreatedBy option and excel report is downloaded");
        Allure.step("Verify report is generated using the CreatedBy option and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportUsingCreatedBy(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("textCreatedBy")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the CreatedBy option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the CreatedBy option and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The Assignee Option Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, groups = {"Regression"})
    public void testTimeSpentReport__validateGeneratingReportUsingAssigneeOption(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the Assignee option and excel report is downloaded");
        Allure.step("Verify report is generated using the Assignee option and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportUsingAssignee(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("textAssignee")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the Assignee option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the Assignee option and excel report is downloaded");
    }

    @Test(description = "Validate Whether The Task Types Is Added in Time Spent Report  and report is getting  generated by selecting Task Type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testTimeSpentReport__validateGeneratingReportUsingAssigneeOption", groups = {"Regression"})
    public void testTimeSpentReport__validateTaskTypeIsAddedInReport(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the task type is added in Time Spent Report and report is generated to the selected tasktype");
        Allure.step("Verify whether the task type is added in Time Spent Report and report is generated to the selected tasktype");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyTaskTypeIsAddedInReport(rowData.get("workgroupSelect"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("textCreatedBy")));
        Allure.step("Task type drop-down is available in Time Spent Report and data is displayed according to the selected tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task type drop-down is available in Time Spent Report and data is displayed according to the selected tasktype");
    }

    @Test(description = "Validate Whether Data is displayed according To The 'TaskType' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testTimeSpentReport__validateTaskTypeIsAddedInReport", groups = {"Regression"})
    public void testTimeSpentReport__validateDataForSelectedTaskType(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected tasktype and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected tasktype and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportAsPerTaskType(rowData.get("workgroupSelect"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected tasktype and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected tasktype and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The 'Priority' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testTimeSpentReport__validateDataForSelectedTaskType", groups = {"Regression"})
    public void testTimeSpentReport__validateDataForSelectedPriority(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected priority and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected priority and excel report is downloaded");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyGeneratingReportUsingPriority(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("prioritySelect")));
        timeSpentReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected priority and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected priority and excel report is downloaded");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testTimeSpentReport__validateMandatoryfieldsMarkedWithAsterisk", groups = {"Sanity", "Regression"})
    public void testTimeSpentReport__validateAllMandatoryfields(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields ErrorMessage"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testTimeSpentReport__validateAllMandatoryfields", groups = {"Regression"})
    public void testTimeSpentReport__validateMandatoryfieldsErrorMessage(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateTypesOfReport(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Tabular view report is present");
        Allure.step("Verify whether Tabular view report is present");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Tabular view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Tabular view report is present");
    }

    @Test(description = "Validate User Is Not Able To Select Multiple Values For Workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateSelectingWorkGroup(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select only one workGroup and the selected workgroup is present in the report");
        Allure.step("Verify user is able to select only one workGroup and the selected workgroup is present in the report");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifySelectingWorkGroup(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to select only one workGroup and the selected workgroup is present in the report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select only one workGroup and the selected workgroup is present in the report");
    }

    @Test(description = "Validate Selecting Multiple Options For TaskType "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testTimeSpentReport__validateSelectingWorkGroup", groups = {"Regression"})
    public void testTimeSpentReport__validateSelectingMultipleOptionsForTaskType(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyTaskTypeInReport(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Tabular View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validatePDFReportInTabularView(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(timeSpentReportComponents.validatePDFReportInTabularView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Created Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateIncorrectDateValidationMessageForCreatedDates(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Created Dates");
        Allure.step("Verify To date must be greater than From date error message for Created Dates");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateIncorrectDateValidationMessageForCreatedDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Created Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Created Dates");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testTimeSpentReport__validateFromDateCalendarIsOpened", groups = {"Regression"})
    public void testTimeSpentReport__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testTimeSpentReport__validateFromDateCalendarIsClosed", groups = {"Regression"})
    public void testTimeSpentReport__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testTimeSpentReport__validateToDateCalendarIsOpened", groups = {"Regression"})
    public void testTimeSpentReport__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testTimeSpentReport__validateToDateCalendarIsClosed", groups = {"Regression"})
    public void testTimeSpentReport__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(timeSpentReportComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateNoDataMessage(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyNoDataToDisplayMessage(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("nodatamnth"), rowData.get("nodatadate"), rowData.get("nodatamnth"), rowData.get("nodatadate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Whether Values Under Column Are Displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateColumnValues(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether values under column are displayed");
        Allure.step("Verify whether values under column are displayed");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyColumnValues(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Values under column are displayed correctly ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Values under column are displayed correctly ");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateFormIsSubmitted(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Functionality Of Reset Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testTimeSpentReport__validateFunctionalityOfResetButton(Map<String, String> rowData) {

        TimeSpentReportComponents timeSpentReportComponents = new TimeSpentReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether all selected fields are reset to their default values");
        Allure.step("Verify whether all selected fields are reset to their default values");
        TestUtility.validateIfTrue(timeSpentReportComponents.verifyFunctionalityOfResetButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("All selected fields are reset to their default values", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All selected fields are reset to their default values");
    }
}