package testScripts.Reports.LoginAuditTrail;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.LoginAuditTrialComponents.MaxUserCountComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testMaxUserCount extends SeleniumTestManager {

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

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testMaxUserCount__validateFormIsSubmitted(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyFormIsSubmitted(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Report Is Generated Using From And To Dates And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testMaxUserCount__validateFormIsSubmitted", groups = {"Sanity", "Regression"})
    public void testMaxUserCount__validateGeneratingReportUsingDates(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated and excel report is downloaded");
        Allure.step("Verify report is generated and excel report is downloaded");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyGeneratingReportUsingDates(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        maxUserCountComponents.capturingTableData();
        Allure.step("Report is generated successfully and dates and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully and excel report is downloaded");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Tabular View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testMaxUserCount__validateGeneratingReportUsingDates", groups = {"Regression"})
    public void testMaxUserCount__validatePDFReportInTabularView(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for tabular view");
        Allure.step("Verify whether pdf report is generated for tabular view");
        TestUtility.validateIfTrue(maxUserCountComponents.validatePDFReportInTabularView(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated and is matched with the search result criteria", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated and is matched with the search result criteria");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testMaxUserCount__validateMandatoryfieldsMarkedWithAsterisk", groups = {"Regression"})
    public void testMaxUserCount__validateAllMandatoryfields(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields ErrorMessage"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testMaxUserCount__validateAllMandatoryfields", groups = {"Regression"})
    public void testMaxUserCount__validateMandatoryfieldsErrorMessage(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyMandatoryfieldsErrormsg(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateTypesOfReport(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Grid view and Chart view reports are present");
        Allure.step("Verify whether Grid view and Chart view reports are present");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyTypesOfReport(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Grid view and Chart view reports are present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Grid view and Chart view reports are present");
    }

    @Test(description = "Validate ChartView Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateChartViewFunctionality(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Chart View report is displayed");
        Allure.step("Verify Chart View report is displayed");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyChartView(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Chart View report is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Chart View report is displayed");
    }

    @Test(description = "Validate GridView Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateGridViewFunctionality(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Grid View report is displayed");
        Allure.step("Verify Grid View report is displayed");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyGridView(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Grid View report is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Grid View report is displayed");
    }

    @Test(description = "Validate Whether User Count Is Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateHyperlinks(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the count is matched with the hyperlink");
        Allure.step("Verify whether the count is matching with the hyperlink");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyHyperlinks(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The user count is matched with the hyperlink", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user count is matched with the hyperlink");
    }

    @Test(description = "Validate Whether ChartView And TabularView Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateChartViewAndTabularViewAreMatching(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether chart view and tabular view are matching");
        Allure.step("Verify whether chart view and tabular view are matching");
        TestUtility.validateIfTrue(maxUserCountComponents.validateDataInChartViewAndTabularView(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data in Chart view and Tabular view is matched", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data in Chart view and Tabular view is matched");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Chart View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validatePDFReportInChartView(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for chart view");
        Allure.step("Verify whether pdf report is generated for chart view");
        TestUtility.validateIfTrue(maxUserCountComponents.validatePDFReportInChartView(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testMaxUserCount__validatePDFReportInChartView", groups = {"Regression"})
    public void testMaxUserCount__validateToggleFullscreenButton(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        TestUtility.validateIfTrue(maxUserCountComponents.validateToggleFullscreenButton(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateIncorrectDateValidationMessageForDates(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Dates");
        Allure.step("Verify To date must be greater than From date error message for Dates");
        TestUtility.validateIfTrue(maxUserCountComponents.validateIncorrectDateValidationMessageForDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Dates");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(maxUserCountComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testMaxUserCount__validateFromDateCalendarIsOpened", groups = {"Regression"})
    public void testMaxUserCount__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(maxUserCountComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testMaxUserCount__validateFromDateCalendarIsClosed", groups = {"Regression"})
    public void testMaxUserCount__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(maxUserCountComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(maxUserCountComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testMaxUserCount__validateToDateCalendarIsOpened", groups = {"Regression"})
    public void testMaxUserCount__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(maxUserCountComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testMaxUserCount__validateToDateCalendarIsClosed", groups = {"Regression"})
    public void testMaxUserCount__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(maxUserCountComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateNoDataMessage(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyNoDataToDisplayMessage(rowData.get("fromyear"), rowData.get("frommonth1"), rowData.get("fromdate"), rowData.get("tomonth1"), rowData.get("todate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate User Is Able To Navigate Through Values Using Scroll Bar In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testMaxUserCount__validateScrollBar(Map<String, String> rowData) {

        MaxUserCountComponents maxUserCountComponents = new MaxUserCountComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate using scroll bar in Chart View");
        Allure.step("Verify whether the user is able to navigate using scroll bar in Chart View");
        TestUtility.validateIfTrue(maxUserCountComponents.verifyScrollBar(rowData.get("fromyear2"), rowData.get("frommonth2"), rowData.get("fromdate2"), rowData.get("toyear2"), rowData.get("tomonth2"), rowData.get("todate2")));
        Allure.step("The user is able to navigate using scroll bar in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate using scroll bar in Chart View");
    }
}