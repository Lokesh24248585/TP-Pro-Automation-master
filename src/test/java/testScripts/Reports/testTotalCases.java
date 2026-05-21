package testScripts.Reports;

import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import com.aventstack.extentreports.Status;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.TotalCasesComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testTotalCases extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0,groups = {"Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity","Regression"})
    public void testTotalCases__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(totalCasesComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testTotalCases__validateAllMandatoryfields(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(totalCasesComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields Errormsg"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateMandatoryfieldsErrormsg(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(totalCasesComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Case Distribution Report Is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testTotalCases__validateGeneratingReport(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated");
        Allure.step("Verify report is generated");
        TestUtility.validateIfTrue(totalCasesComponents.verifyGeneratingCaseDistrbutionReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully");
    }

    @Test(description = "Validate Report Without Checking Drillable"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateReportWithoutClickingOnDrillable(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report without checking drillable");
        Allure.step("Verify report without checking drillable");
        TestUtility.validateIfTrue(totalCasesComponents.verifyReportWithoutClickingOnDrillable(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is further drillable", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is further drillable");
    }

    @Test(description = "Validate Report By Checking Drillable"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateReportByClickingOnDrillable(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report by clicking on drillable");
        Allure.step("Verify report by clicking on drillable");
        TestUtility.validateIfTrue(totalCasesComponents.verifyReportWithClickingOnDrillable(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is further drillable and chart of the selected workgroup is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is further drillable and chart of the selected workgroup is displayed");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateTypesOfReport(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Chart view report is present");
        Allure.step("Verify whether Chart view report is present");
        TestUtility.validateIfTrue(totalCasesComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Chart view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Chart view report is present");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one workgroup");
        Allure.step("Verify user is able to select more than one workgroup");
        TestUtility.validateIfTrue(totalCasesComponents.verifyWorkGroupInReport(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to select more than one workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one workgroup");
    }

    @Test(description = "Validate Selecting TaskType Without Selecting WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateSelectingTaskTypeWithoutSelectingWorkGroup(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is not able to select tasktype without selecting workgroup");
        Allure.step("Verify user is not able to select tasktype without selecting workgroup");
        TestUtility.validateIfTrue(totalCasesComponents.verifyselectTaskTypeWithoutWorkgroup());
        Allure.step("User is not able to select tasktype without selecting workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to select tasktype without selecting workgroup");
    }

    @Test(description = "Validate Selecting Multiple Options For TaskType "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateSelectingMultipleOptionsForTaskType(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(totalCasesComponents.verifyTaskTypeInReport(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Validate Functionality Of Chart View Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testTotalCases__validateFunctionalityOfChartViewButton(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count is displayed in Chart View report");
        Allure.step("Verify whether task count is displayed in Chart View report");
        TestUtility.validateIfTrue(totalCasesComponents.verifyFunctionalityOfChartViewButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth1"), rowData.get("fromdate1"), rowData.get("tomonth1"), rowData.get("todate1")));
        Allure.step("Task count is displayed in Chart View report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count is displayed in Chart View report");
    }

    @Test(description = "Validate Data In Chart View Data And Find Tasks Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateChartViewAndFindTasksAreMatching(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the data in Find Tasks and Chart View are matching");
        Allure.step("Verify whether the data in  Find Tasks and Chart View are matching");
        TestUtility.validateIfTrue(totalCasesComponents.verifyChartViewAndFindTasksData(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The data in  Find Tasks and Chart View are matching", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data in  Find Tasks and Chart View are matching");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Chart View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validatePDFReportInChartView(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(totalCasesComponents.validatePDFReportInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateToggleFullscreenButton(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        TestUtility.validateIfTrue(totalCasesComponents.validateToggleFullscreenButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateIncorrectDateValidationMessage(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message");
        Allure.step("Verify To date must be greater than From date error message");
        TestUtility.validateIfTrue(totalCasesComponents.validateIncorrectDateValidationMessage(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateFormIsSubmitted(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(totalCasesComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'TaskType' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateDataForSelectedTaskType(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected tasktype");
        Allure.step("Verify whether data is displayed according to the selected tasktype");
        TestUtility.validateIfTrue(totalCasesComponents.verifyDataIsDisplayedForSelectedTaskType(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected tasktype");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected workgroup");
        Allure.step("Verify whether data is displayed according to the selected workgroup");
        TestUtility.validateIfTrue(totalCasesComponents.verifyDataIsDisplayedForSelectedWorkGroup(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected workgroup");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(totalCasesComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In Chart View "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateFiltersInChartView(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in chart view");
        Allure.step("Verify no duplicate filters are present except the required ones in chart view");
        TestUtility.validateIfTrue(totalCasesComponents.verifyDuplicateFiltersInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("No duplicate filters are present except the required ones in chart view", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in chart view");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(totalCasesComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testTotalCases__validateFromDateCalendarIsOpened",groups = {"Regression"})
    public void testTotalCases__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(totalCasesComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testTotalCases__validateFromDateCalendarIsClosed",groups = {"Regression"})
    public void testTotalCases__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(totalCasesComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(totalCasesComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testTotalCases__validateToDateCalendarIsOpened",groups = {"Regression"})
    public void testTotalCases__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(totalCasesComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testTotalCases__validateToDateCalendarIsClosed",groups = {"Regression"})
    public void testTotalCases__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(totalCasesComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateNoDataMsg(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(totalCasesComponents.verifyNoDataToDisplayMessage(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year1"), rowData.get("nodatamonth"), rowData.get("nodatafromdate"), rowData.get("nodatamonth"), rowData.get("nodatatodate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate The Results Of The Workgroup Are Hidden After Clicking On Workgroup Button In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validatePriorityColorButtonInChartView(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the results of the workgroup are hidden after clicking on the workgroup button");
        Allure.step("Verify whether the results of the workgroup are hidden after clicking on the workgroup button");
        TestUtility.validateIfTrue(totalCasesComponents.verifyWorkGroupButtonInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The results of the workgroup are hidden after clicking on the workgroup button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The results of the workgroup  are hidden after clicking on the workgroup button");
    }

    @Test(description = "Validate User Is Able To Navigate Through Tasks Using Scroll Bar In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28/*,dependsOnMethods = "testTotalCases__validatePriorityColorButtonInChartViews"*/, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTotalCases__validateScrollBar(Map<String, String> rowData) {

        TotalCasesComponents totalCasesComponents = new TotalCasesComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate using scroll bar in Chart View");
        Allure.step("Verify whether the user is able to navigate using scroll bar in Chart View");
        TestUtility.validateIfTrue(totalCasesComponents.verifyScrollBar(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("year1"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The user is able to navigate using scroll bar in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate using scroll bar in Chart View");
    }
}