package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.CaseDistributionComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testCaseDistribution extends SeleniumTestManager {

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

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = { "Sanity", "Regression"})
    public void testCaseDistribution__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testCaseDistribution__validateAllMandatoryfields(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields Errormsg"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" ,groups = {"Regression"})
    public void testCaseDistribution__validateMandatoryfieldsErrormsg(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Case Distribution Report Is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testCaseDistribution__validateGeneratingReport(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated");
        Allure.step("Verify report is generated");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyGeneratingCaseDistrbutionReport(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully");
    }

    @Test(description = "Validate Report Without Checking Drillable"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateReportWithoutClickingOnDrillable(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report without checking drillable");
        Allure.step("Verify report without checking drillable");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyReportWithoutClickingOnDrillable(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is further drillable", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is further drillable");
    }

    @Test(description = "Validate Report By Checking Drillable"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateReportByClickingOnDrillable(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report by clicking on drillable");
        Allure.step("Verify report by clicking on drillable");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyReportWithClickingOnDrillable(rowData.get("workgroup")));
        Allure.step("Report is further drillable and pie chart of the selected workgroup is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is further drillable and pie chart of the selected workgroup is displayed");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testCaseDistribution__validateTypesOfReport(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Pie Chart and Chart view reports are present");
        Allure.step("Verify whether Pie Chart and Chart view reports are present");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Pie Chart and Chart view reports are present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Pie Chart and Chart view reports are present");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one workgroup");
        Allure.step("Verify user is able to select more than one workgroup");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyWorkGroupInReport(rowData.get("workgroup")));
        Allure.step("User is able to select more than one workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one workgroup");
    }

    @Test(description = "Validate Functionality Of Pie Chart Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFunctionalityOfPieChartButton(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count displayed in Pie Chart report");
        Allure.step("Verify whether task count displayed in Pie Chart report");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyFunctionalityOfPieChartButton(rowData.get("workgroupSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Task count is  displayed in Pie Chart report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count is displayed in Pie Chart report");
    }

    @Test(description = "Validate Pie Chart Data And Find Tasks Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testCaseDistribution__validateFunctionalityOfPieChartButton",groups = {"Regression"})
    public void testCaseDistribution__validateTaskCountInPieChart(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count in Report is matching with the task count displayed in Pie Chart");
        Allure.step("Verify whether task count in Report is matching with the task count displayed in Pie Chart");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyTaskCountInPieChartReport(rowData.get("workgroupSelect")));
        Allure.step("Task count in Report is matching with the task count displayed in Pie Chart", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count in Report is matching with the task count displayed in Pie Chart");
    }

    @Test(description = "Validate Functionality Of Pie Chart Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFunctionalityOfChartViewButton(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count is displayed in Chart View report");
        Allure.step("Verify whether task count is displayed in Chart View report");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyFunctionalityOfChartViewButton(rowData.get("workgroupSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Task count is displayed in Chart View report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count is displayed in Chart View report");
    }

    @Test(description = "Validate Chart View Data And Find Tasks Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testCaseDistribution__validateFunctionalityOfChartViewButton",groups = {"Regression"})
    public void testCaseDistribution__validateTaskCountInChartView(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count in Report is matching with the task count displayed in Chart View");
        Allure.step("Verify whether task count in Report is matching with the task count displayed in Chart View");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyTaskCountInChartViewReport(rowData.get("workgroupSelect")));
        Allure.step("Task count in Report is matching with the task count displayed in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count in Report is matching with the task count displayed in Chart View");
    }

    @Test(description = "Validate Data In Chart View Data And Pie Chart Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateChartViewAndPieChartAreMatching(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the data in Pie Chart and Chart View are matching");
        Allure.step("Verify whether the data in Pie Chart and Chart View are matching");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyChartViewAndPieChartAreMatching(rowData.get("workgroupSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The data in Pie Chart and Chart View are matching", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data in Pie Chart and Chart View are matching");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Pie Chart"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validatePDFReportInPieChart(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Pie Chart view");
        Allure.step("Verify whether pdf report is generated for Pie Chart view");
        TestUtility.validateIfTrue(caseDistributionComponents.validatePDFReportInPieChart(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Chart View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validatePDFReportInChartView(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(caseDistributionComponents.validatePDFReportInChartView(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateToggleFullscreenButton(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        TestUtility.validateIfTrue(caseDistributionComponents.validateToggleFullscreenButton(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFormIsSubmitted(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected workgroup");
        Allure.step("Verify whether data is displayed according to the selected workgroup");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyDataIsDisplayedForSelectedWorkGroup(rowData.get("workgroupData")));
        Allure.step("Data is displayed according to the selected workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected workgroup");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In PieChart"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFiltersInPieChart(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in pieChart");
        Allure.step("Verify no duplicate filters are present except the required ones in pieChart");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyDuplicateFiltersInPieChart(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("No duplicate filters are present except the required ones in pieChart", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in pieChart");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In Chart View "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFiltersInChartView(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in chart form");
        Allure.step("Verify no duplicate filters are present except the required ones in chart form");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyDuplicateFiltersInChartView(rowData.get("workgroupSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("No duplicate filters are present except the required ones in chart form", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in chart form");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateNoDataMsg(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyNoDataToDisplayMessage(rowData.get("workgroup"), rowData.get("nodatayear"), rowData.get("nodatamonth"), rowData.get("fromdate"), rowData.get("nodatamonth"), rowData.get("nodatatodate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate The Results Of The Task Count Are Hidden After Clicking On Priority Button In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validatePriorityColorButtonInChartView(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the results of the task count are hidden after clicking on the task count button");
        Allure.step("Verify whether the results of the task count are hidden after clicking on the task count button");
        TestUtility.validateIfTrue(caseDistributionComponents.verifyTaskCountButtonInChartView(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The results of the task count are hidden after clicking on the task count button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The results of the task count are hidden after clicking on the task count button");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateIncorrectDateValidationMessage(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message");
        Allure.step("Verify To date must be greater than From date error message");
        TestUtility.validateIfTrue(caseDistributionComponents.validateIncorrectDateValidationMessage(rowData.get("workgroup"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(caseDistributionComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testCaseDistribution__validateFromDateCalendarIsOpened",groups = {"Regression"})
    public void testCaseDistribution__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(caseDistributionComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testCaseDistribution__validateFromDateCalendarIsClosed",groups = {"Regression"})
    public void testCaseDistribution__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(caseDistributionComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testCaseDistribution__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(caseDistributionComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testCaseDistribution__validateToDateCalendarIsOpened",groups = {"Regression"})
    public void testCaseDistribution__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(caseDistributionComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testCaseDistribution__validateToDateCalendarIsClosed",groups = {"Regression"})
    public void testCaseDistribution__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        CaseDistributionComponents caseDistributionComponents = new CaseDistributionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(caseDistributionComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }
}