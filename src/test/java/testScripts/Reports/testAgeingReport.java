package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.AgeingReportComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAgeingReport extends SeleniumTestManager {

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

    @Test(description = "Validate assign user in workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" ,groups = {"Regression"})
    public void testAgeingReport__assignWGForAgeing(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(loginComponent.createWorkGroupForAgeing("Accounts Payable", TestUtility.getPropertyFileData("UID"), "AUT", rowData.get("workgroupCreated"), rowData.get("msgworkgrpmemberUpdated")));
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Verify whether the user is on the Ageing Report Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" ,groups = {"Sanity", "Regression"})
    public void testAgeingReport__test_navigate_to_report_page(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is on the Ageing Report Page");
        Allure.step("Verify whether the user is on the Ageing Report Page");
        reportsComponent.clickOnReportHeaderLink();
        reportsComponent.clickOnAgeingReport();
        TestUtility.validateIfTrue(reportsComponent.validateUserOnAgeingReportPage());
        Allure.step("User is able to navigate to Ageing Report Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Ageing Report Page");
    }

    @Test(description = "Validate the fields of Ageing Report Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validate_fields_of_Allocation_Grid_page(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the fields of Ageing Report Page");
        Allure.step("Validate the fields of Ageing Report Page");
        TestUtility.validateIfTrue(reportsComponent.validateUserOnFieldsOnTheScreen());
        Allure.step("All the fields of Ageing Report Page are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the fields of Ageing Report Page are displayed successfully");
    }

    @Test(description = "Verify Mandatory Fields Empty Error message for Ageing Report section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_mandatory_Fields_empty_error_message(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is getting error message for mandatory fields empty case");
        Allure.step("Verify whether the user is getting error message for mandatory fields empty case");
        TestUtility.validateIfTrue(reportsComponent.validateEmptyFieldsValidationMessage());
        Allure.step("Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Error message is displayed if the user is trying to clicking on Show Report without filling mandatory fields");
    }

    @Test(description = "Verify Task Type is in disabled state"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_task_type_field_disabled(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Task Type is in disabled state");
        Allure.step("Verify whether Task Type is in disabled state");
        TestUtility.validateIfTrue(reportsComponent.validateUserNoTaskType());
        Allure.step("The Task Type is in disabled state", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Task Type is in disabled state");
    }

    @Test(description = "Validate List Of WorkGroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateListOfWorkGroups(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of WorkGroups");
        Allure.step("Validate List Of WorkGroups");
        TestUtility.validateIfTrue(reportsComponent.validateListOfWorkGroups());
        Allure.step("List of WorkGroups are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of WorkGroups are validated successfully");
    }

    @Test(description = "Validate List Of TaskTypes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateListOfTaskType(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of TaskTypes");
        Allure.step("Validate List Of TaskTypes");
        TestUtility.validateIfTrue(reportsComponent.validateListOfTaskType());
        Allure.step("List of TaskTypes are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of TaskTypes are validated successfully");
    }

    @Test(description = "Validate List Of Status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateListOfPriority(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate List Of Status");
        Allure.step("Validate List Of Status");
        TestUtility.validateIfTrue(reportsComponent.validateListOfPriority());
        Allure.step("List of Status are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "List of Status are validated successfully");
    }

    @Test(description = "Verify whether the Date field is empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateDateSelectedField(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the Date field is empty");
        Allure.step("Verify whether the Date field is empty");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedField());
        Allure.step("The Date field is empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Date field is empty");
    }

    @Test(description = "Verify Incorrect date error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_Validation_Date_Range_Validation(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Incorrect date error message");
        Allure.step("Verify Incorrect date error message");
        TestUtility.validateIfTrue(reportsComponent.validateIncorrectDateValidationMessage());
        Allure.step("Incorrect date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Incorrect date error message is displayed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateDateSelectedFormatInField(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedFormatInField());
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify whether the From date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateCalendarIsOpened(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsOpened());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify whether the From date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateCalendarIsClosed(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsClosed());
        Allure.step("The From date calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is closed successfully");
    }

    @Test(description = "Verify whether the To date calendar is opened"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateToCalendarIsOpened(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(reportsComponent.validateToCalendarIsOpened());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateToCalendarIsClosed(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(reportsComponent.validateCalendarIsClosed());
        Allure.step("The To date calendar is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is closed");
    }

    @Test(description = "Verify whether the To Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateDateSelectedFormatInFieldToDate(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(reportsComponent.validateDateSelectedFormatInFieldToDate());
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Verify that user is unable to select multiple Workgroup value or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateMultipleWorkgroup(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is unable to select multiple Workgroup value");
        Allure.step("Verify that user is unable to select multiple Workgroup value");
        TestUtility.validateIfTrue(reportsComponent.validateMultipleValuesWorkgroup());
        Allure.step("user is unable to select multiple Workgroup value", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is unable to select multiple Workgroup value");
    }

    @Test(description = "Verify whether the report is generated with no data"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" ,groups = {"Sanity", "Regression"})
    public void testAgeingReport__test_validateReportGenerated(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(reportsComponent.validateReportGenerated(rowData.get("FromYear1"), rowData.get("FromMonth1"), rowData.get("FromDay1"), rowData.get("ToYear1"), rowData.get("ToMonth1"), rowData.get("ToDay1")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify on clicking reset button all fields should be empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateResetButton(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify on clicking reset button all fields should be empty");
        Allure.step("Verify on clicking reset button all fields should be empty");
        reportsComponent.clickReset();
        TestUtility.validateIfTrue(reportsComponent.validateEmptyFieldsValidationMessage());
        Allure.step("On clicking reset button all fields should be empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "On clicking reset button all fields should be empty");
    }

    @Test(description = "Verify whether the report is generated with  data"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAgeingReport__test_validateReportGeneratedWithData(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated");
        Allure.step("Verify whether the report is generated");
        TestUtility.validateIfTrue(reportsComponent.validateReportGeneratedWithData(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        Allure.step("The report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully");
    }

    @Test(description = "Verify whether the report is generated with data can be exported PDF"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedExportToPDF(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reportsComponent.validateExportToPDF());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAgeingReport__test_validateReportGeneratedExportToExcel(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reportsComponent.validateExportToExcel());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedExportToPrint(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reportsComponent.validateExportToPrint());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify whether the report is generated with data can be exported Print"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedSearchField(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated with data can be exported PDF");
        Allure.step("Verify whether the report is generated with data can be exported PDF");
        TestUtility.validateIfTrue(reportsComponent.validateSearchFieldInTable());
        Allure.step("The report is generated successfully and downloaded to PDF", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and downloaded to PDF");
    }

    @Test(description = "Verify search functionality in the generated report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedSearchFieldTaskId(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify search functionality in the generated report");
        Allure.step("Verify search functionality in the generated report");
        TestUtility.validateIfTrue(reportsComponent.searchResultInTable("AIE-00000432"));
        Allure.step("search functionality in the generated report should be working fine", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "search functionality in the generated report should be working fine");
    }

    @Test(description = "Verify the Taskid searched should only display in the table"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedSearchFieldTaskIdResult(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Taskid searched should only display in the table");
        Allure.step("Verify the Taskid searched should only display in the table");
        TestUtility.validateIfTrue(reportsComponent.searchResultDateTableTaskId("AIE-00000432"));
        Allure.step("The Taskid searched should only display in the table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Taskid searched should only display in the table");
    }

    @Test(description = "Verify the report is generated with Ageing Data in it"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedSearchFieldTaskAgeing(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report is generated with Ageing Data in it");
        Allure.step("Verify the report is generated with Ageing Data in it");
        TestUtility.validateIfTrue(reportsComponent.searchResultDateTableAgeing("53"));
        Allure.step("the report is generated with Ageing Data in it", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "the report is generated with Ageing Data in it");
    }

    @Test(description = "Verify the report is generated with Priority Data in it"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedSearchFieldTaskPriority(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the report is generated with Priority Data in it");
        Allure.step("Verify the report is generated with Priority Data in it");
        TestUtility.validateIfTrue(reportsComponent.searchResultDateTablePriority("Medium"));
        Allure.step("The report is generated successfully and Priority is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and Priority is correct");
    }

    @Test(description = "Verify whether the report is generated and matched with downloaded excel data"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAgeingReport__test_validateReportGeneratedWithExcelData(Map<String, String> rowData) {

        AgeingReportComponent reportsComponent = new AgeingReportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the report is generated and matched with downloaded excel data");
        Allure.step("Verify whether the report is generated and matched with downloaded excel data");
        TestUtility.validateIfTrue(reportsComponent.validateReportGeneratedWithData(rowData.get("FromYear"), rowData.get("FromMonth"), rowData.get("FromDay"), rowData.get("ToYear"), rowData.get("ToMonth"), rowData.get("ToDay")));
        reportsComponent.validateExportToExcel();
        reportsComponent.capturingTableData();
        Allure.step("The report is generated successfully and matched with excel", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The report is generated successfully and matched with excel");
    }
}