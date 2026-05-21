package testScripts.Reports.LoginAuditTrail;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.LoginAuditTrialComponents.LoginAnalysisComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAuditTrailLoginAnalysis extends SeleniumTestManager {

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

    @Test(description = "Verify whether the user is on the Login Analysis Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testAuditTrailLoginAnalysis__test_navigate_to_report_page(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is on the Login Analysis Page");
        Allure.step("Verify whether the user is on the Login Analysis Page");
        loginAnalysisComponent.clickOnReportHeaderLink();
        loginAnalysisComponent.clickOnLoginAuditTrail();
        loginAnalysisComponent.clickOnLoginAnalysis();
        TestUtility.validateIfTrue(loginAnalysisComponent.validateUserOnLoginAnaylsis());
        Allure.step("User is able to navigate to Login Analysis Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Login Analysis Page");
    }

    @Test(description = "Validate the fields of Login Analysis Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validate_fields_of_LoginAnalysis_page(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the fields of Login Analysis Page");
        Allure.step("Validate the fields of Login Analysis Page");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateUserOnFieldsOnTheScreen());
        Allure.step("All the fields of Login Analysis Page are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the fields of Login Analysis Page are displayed successfully");
    }

    @Test(description = "Verify Mandatory Fields Empty Error message for Login Analysis section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_mandatory_Fields_empty_error_message(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is getting error message for mandatory fields empty case");
        Allure.step("Verify whether the user is getting error message for mandatory fields empty case");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateEmptyFieldsValidationMessage());
        Allure.step("Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields");
    }

    @Test(description = "Validate List Of WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateListOfWorkGroups(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of WorkGroups");
        Allure.step("Validate List Of WorkGroups");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateListOfWorkGroups(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToMonth"), rowData.get("ToDay")));
        loginAnalysisComponent.capturingTableData();
        Allure.step("List of WorkGroups are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of WorkGroups are validated successfully");
    }

    @Test(description = "Validate Report Is Generated For Desired Workgroup And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testAuditTrailLoginAnalysis__validateGeneratingReportForDesiredWorkgroup(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated for desired workgroup and excel report is downloaded");
        Allure.step("Verify report is generated for desired workgroup and excel report is downloaded");
        TestUtility.validateIfTrue(loginAnalysisComponent.verifyWorkGroupInReport(rowData.get("workgroupSelect"), rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToMonth"), rowData.get("ToDay")));
        loginAnalysisComponent.capturingTableData();
        Allure.step("Report is generated successfully for desired workgroup and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully for desired workgroup and excel report is downloaded");
    }


    @Test(description = "Verify whether the Date field is empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateDateSelectedField(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the Date field is empty");
        Allure.step("Verify whether the Date field is empty");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateDateSelectedField());
        Allure.step("The Date field is empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Date field is empty");
    }

    @Test(description = "Verify Incorrect date error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_Validation_Date_Range_Validation(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Incorrect date error message");
        Allure.step("Verify Incorrect date error message");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateIncorrectDateValidationMessage());
        Allure.step("Incorrect date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Incorrect date error message is displayed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateDateSelectedFormatInField(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateDateSelectedFormatInField());
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify whether the From date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateCalendarIsOpened(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateCalendarIsOpened());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify whether the From date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateCalendarIsClosed(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateCalendarIsClosed());
        Allure.step("The From date calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is closed successfully");
    }

    @Test(description = "Verify whether the To date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateToCalendarIsOpened(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateToCalendarIsOpened());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateToCalendarIsClosed(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateCalendarIsClosed());
        Allure.step("The To date calendar is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is closed");
    }

    @Test(description = "Verify whether the To Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateDateSelectedFormatInFieldToDate(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateDateSelectedFormatInFieldToDate());
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Verify whether the report is generated with no data"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGenerated(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated with data can be exported PDF"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedExportToPDF(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateExportToPDF());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedExportToExcel(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateExportToExcel());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedExportToPrint(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateExportToPrint());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedSearchField(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateSearchFieldInTable());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify search functionality in the generated report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedSearchFieldUsername(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify search functionality in the generated report");
        Allure.step("Verify search functionality in the generated report");
        TestUtility.validateIfTrue(loginAnalysisComponent.searchResultInTable("u408749"));
        Allure.step("search functionality in the generated report should be working fine", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "search functionality in the generated report should be working fine");
    }

    @Test(description = "Verify whether the report is generated by firstname"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedByFirstName(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateReportGeneratedByFirstName(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        loginAnalysisComponent.capturingTableData();
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated by Lastname"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedByLastName(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateReportGeneratedByLastName(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        loginAnalysisComponent.capturingTableData();
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated by Username"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedByUserName(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateReportGeneratedByUserName(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        loginAnalysisComponent.capturingTableData();
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated by Login count"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedLoginCount(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateUserNameLoginCount(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated by incorrect Username"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testAuditTrailLoginAnalysis__test_validateReportGeneratedWithNoData(Map<String, String> rowData) {

        LoginAnalysisComponent loginAnalysisComponent = new LoginAnalysisComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(loginAnalysisComponent.validateReportGeneratedByIncorrectUserName(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }
}