package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.ReconcilationComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testReconcillation extends SeleniumTestManager {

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

    @Test(description = "Verify whether the user is on the Reconcilation Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testReconcilation__test_navigate_to_report_page(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is on the Reconcilation Page");
        Allure.step("Verify whether the user is on the Reconcilation Page");
        reconcilationComponent.clickOnReportHeaderLink();
        reconcilationComponent.clickOnReconciliation();
        TestUtility.validateIfTrue(reconcilationComponent.validateUserOnReconcilation());
        Allure.step("User is able to navigate to Reconcilation Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Reconcilation Page");
    }

    @Test(description = "Validate the fields of Reconcilation Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validate_fields_of_Reconcilation_page(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the fields of Reconcilation Page");
        Allure.step("Validate the fields of Reconcilation Page");
        TestUtility.validateIfTrue(reconcilationComponent.validateUserOnFieldsOnTheScreen());
        Allure.step("All the fields of Reconcilation Page are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the fields of Reconcilation Page are displayed successfully");
    }

    @Test(description = "Verify Mandatory Fields Empty Error message for Reconcilation section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_mandatory_Fields_empty_error_message(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is getting error message for mandatory fields empty case");
        Allure.step("Verify whether the user is getting error message for mandatory fields empty case");
        TestUtility.validateIfTrue(reconcilationComponent.validateEmptyFieldsValidationMessage());
        Allure.step("Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields");
    }

    @Test(description = "Validate List Of WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateListOfWorkGroups(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of WorkGroups");
        Allure.step("Validate List Of WorkGroups");
        TestUtility.validateIfTrue(reconcilationComponent.validateListOfWorkGroups(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("List of WorkGroups are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of WorkGroups are validated successfully");
    }

    @Test(description = "Validate List Of WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateExcelData(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate excel data with application");
        Allure.step("Validate excel data with application");
        reconcilationComponent.capturingTableData();
        reconcilationComponent.deleteFile();
        Allure.step("PASS: excel data with application", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PASS: excel data with application");
    }

    @Test(description = "Verify whether the Date field is empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateDateSelectedField(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the Date field is empty");
        Allure.step("Verify whether the Date field is empty");
        TestUtility.validateIfTrue(reconcilationComponent.validateDateSelectedField());
        Allure.step("The Date field is empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Date field is empty");
    }

    @Test(description = "Verify Incorrect date error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_Validation_Date_Range_Validation(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Incorrect date error message");
        Allure.step("Verify Incorrect date error message");
        TestUtility.validateIfTrue(reconcilationComponent.validateIncorrectDateValidationMessage());
        Allure.step("Incorrect date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Incorrect date error message is displayed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateDateSelectedFormatInField(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(reconcilationComponent.validateDateSelectedFormatInField());
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify whether the From date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateCalendarIsOpened(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(reconcilationComponent.validateCalendarIsOpened());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify whether the From date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateCalendarIsClosed(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(reconcilationComponent.validateCalendarIsClosed());
        Allure.step("The From date calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is closed successfully");
    }

    @Test(description = "Verify whether the To date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateToCalendarIsOpened(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(reconcilationComponent.validateToCalendarIsOpened());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateToCalendarIsClosed(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(reconcilationComponent.validateCalendarIsClosed());
        Allure.step("The To date calendar is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is closed");
    }

    @Test(description = "Verify whether the To Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateDateSelectedFormatInFieldToDate(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(reconcilationComponent.validateDateSelectedFormatInFieldToDate());
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Verify whether the report is generated with no data"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateReportGenerated(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(reconcilationComponent.validateReportGenerated(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated with data can be exported PDF"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateReportGeneratedExportToPDF(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reconcilationComponent.validateExportToPDF());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testReconcilation__test_validateReportGeneratedExportToExcel(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reconcilationComponent.validateExportToExcel());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateReportGeneratedExportToPrint(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reconcilationComponent.validateExportToPrint());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testReconcilation__test_validateReportGeneratedSearchField(Map<String, String> rowData) {

        ReconcilationComponent reconcilationComponent = new ReconcilationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reconcilationComponent.validateSearchFieldInTable());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }
}