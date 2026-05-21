package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.FollowUpComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testFollowUpReport extends SeleniumTestManager {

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

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Created Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport__validateIncorrectDateValidationMessageForCreatedDates(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Created Dates");
        Allure.step("Verify To date must be greater than From date error message for Created Dates");
        TestUtility.validateIfTrue(followUpComponents.validateIncorrectDateValidationMessageForCreatedDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Created Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Created Dates");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Notification Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport__validateIncorrectDateValidationMessageForNotificationDates(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Notification Dates");
        Allure.step("Verify To date must be greater than From date error message for Notification Dates");
        TestUtility.validateIfTrue(followUpComponents.validateIncorrectDateValidationMessageForNotificationDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Notification Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Notification Dates");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(followUpComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testFollowUpReport__validateFromDateCalendarIsOpened", groups = {"Regression"})
    public void testFollowUpReport__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(followUpComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testFollowUpReport__validateFromDateCalendarIsClosed", groups = {"Regression"})
    public void testFollowUpReport__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(followUpComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(followUpComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testFollowUpReport__validateToDateCalendarIsOpened", groups = {"Regression"})
    public void testFollowUpReport__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(followUpComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testFollowUpReport__validateToDateCalendarIsClosed", groups = {"Regression"})
    public void testFollowUpReport__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(followUpComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport__validateNoDataMessage(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(followUpComponents.verifyNoDataToDisplayMessage(rowData.get("taskId"), rowData.get("year1"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_validateGenerateReport(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.generateReport());
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }

    @Test(description = "Validate Whether No Data Message Generate Report is downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testFollowUpReport_DownloadExcelReport(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated is downloaded or not");
        Allure.step("Verify whether no report is generated is downloaded or not");
        TestUtility.validateIfTrue(followUpComponents.downloadExcel());
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated and downloaded");
    }

    @Test(description = "Validate Whether No Data Message Generate Report is downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_DownloadPDFReport(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated is downloaded or not");
        Allure.step("Verify whether no report is generated is downloaded or not");
        TestUtility.validateIfTrue(followUpComponents.downloadPDF());
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated and downloaded");
    }


    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_validateGenerateReportByTaskId(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.generateReportByTaskId("CPO-00000152"));
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }

    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testFollowUpReport_validateGenerateReportByCreator(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.generateReportByCreator("Administrator", "CPO-00000151"));
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }

    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_validateFollowUpCountCreator(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.validateFollowupCount("2"));
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }

    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_validateGenerateReportByAssignee(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.generateReportByAssignee("Administrator", "CPO-0000015"));
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }

    @Test(description = "Validate Whether No Data Message Generate Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testFollowUpReport_validateFollowUpCountAssignee(Map<String, String> rowData) {

        FollowUpComponents followUpComponents = new FollowUpComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no report is generated or not");
        Allure.step("Verify whether no report is generated or not");
        TestUtility.validateIfTrue(followUpComponents.validateFollowupCount("0"));
        Allure.step("Report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated");
    }
}