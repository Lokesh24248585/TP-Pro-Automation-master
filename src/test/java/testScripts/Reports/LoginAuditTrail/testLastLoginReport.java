package testScripts.Reports.LoginAuditTrail;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.LoginAuditTrialComponents.LastLoginReportComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testLastLoginReport extends SeleniumTestManager {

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

    @Test(description = "Validate Report Is Generated Using Desired Workgroup And Dates And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testLastLoginReport__validateGeneratingReportUsingDesiredWorkgroupAndDates(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the desired workgroup and dates and excel report is downloaded");
        Allure.step("Verify report is generated using the desired workgroup and dates and excel report is downloaded");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyGeneratingReportUsingDesiredWorkgroupAndDate(rowData.get("workgroup"), rowData.get("year"), rowData.get("month"), rowData.get("fromdate"), rowData.get("month"), rowData.get("todate")));
        lastLoginReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the desired workgroup and dates and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the desired workgroup and dates and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using FirstName Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testLastLoginReport__validateGeneratingReportUsingDesiredWorkgroupAndDates", groups = {"Regression"})
    public void testLastLoginReport__validateGeneratingReportUsingFirstNameFilter(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the firstname filter and excel report is downloaded");
        Allure.step("Verify report is generated using the firstname filter and excel report is downloaded");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyGeneratingReportUsingFirstNameFilter(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("firstName")));
        lastLoginReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the firstname filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the firstname filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using LastName Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testLastLoginReport__validateGeneratingReportUsingFirstNameFilter", groups = {"Regression"})
    public void testLastLoginReport__validateGeneratingReportUsingLastNameFilter(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the lastname filter and excel report is downloaded");
        Allure.step("Verify report is generated using the lastname filter and excel report is downloaded");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyGeneratingReportUsingLastNameFilter(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("lastName")));
        lastLoginReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the lastname filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the lastname filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using UserName Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testLastLoginReport__validateGeneratingReportUsingLastNameFilter", groups = {"Regression"})
    public void testLastLoginReport__validateGeneratingReportUsingUserNameFilter(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the username filter and excel report is downloaded");
        Allure.step("Verify report is generated using the username filter and excel report is downloaded");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyGeneratingReportUsingUserNameFilter(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("userName")));
        lastLoginReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the username filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the username filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Not Generated And Error Messages Are Displayed If Workgroup And Dates Are Not Selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testLastLoginReport__validateGeneratingReportUsingUserNameFilter", groups = {"Regression"})
    public void testLastLoginReport__validateErrorMessageOfWorkgroupAndDateFields(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether report is not generated and error messages are displayed if workgroup and dates are not selected");
        Allure.step("Verify whether report is not generated and error messages are displayed if workgroup and dates are not selected");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyWorkgroupAndDateFieldsErrorMessage(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report is not generated and error messages are displayed if workgroup and dates are not selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is not generated and error messages are displayed if workgroup and dates are not selected");
    }

    @Test(description = "Validate Report Contains IP Address Of The Logged In Users"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testLastLoginReport__validateErrorMessageOfWorkgroupAndDateFields", groups = {"Regression"})
    public void testLastLoginReport__validateIPAddressInReport(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether report contains ip address of all the logged in users");
        Allure.step("Verify whether report contains ip address of all the logged in users");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyIPAddressInReport(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Report contains ip address of all the logged in users", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report contains ip address of all the logged in users");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testLastLoginReport__validateMandatoryfieldsMarkedWithAsterisk", groups = {"Sanity", "Regression"})
    public void testLastLoginReport__validateAllMandatoryfields(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields ErrorMessage"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testLastLoginReport__validateAllMandatoryfields", groups = {"Regression"})
    public void testLastLoginReport__validateMandatoryfieldsErrorMessage(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateTypesOfReport(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Tabular view report is present");
        Allure.step("Verify whether Tabular view report is present");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Tabular view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Tabular view report is present");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one WorkGroup");
        Allure.step("Verify user is able to select more than one WorkGroup");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyWorkGroupInReport(rowData.get("workgroupSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to select more than one WorkGroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one WorkGroup");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Tabular View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validatePDFReportInTabularView(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(lastLoginReportComponents.validatePDFReportInTabularView(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateFormIsSubmitted(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateIncorrectDateValidationMessageForDates(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Dates");
        Allure.step("Verify To date must be greater than From date error message for Dates");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateIncorrectDateValidationMessageForDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Dates");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testLastLoginReport__validateFromDateCalendarIsOpened", groups = {"Regression"})
    public void testLastLoginReport__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testLastLoginReport__validateFromDateCalendarIsClosed", groups = {"Regression"})
    public void testLastLoginReport__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testLastLoginReport__validateToDateCalendarIsOpened", groups = {"Regression"})
    public void testLastLoginReport__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testLastLoginReport__validateToDateCalendarIsClosed", groups = {"Regression"})
    public void testLastLoginReport__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(lastLoginReportComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testLastLoginReport__validateDateSelectedFormatForToDate", groups = {"Regression"})
    public void testLastLoginReport__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateNoDataMessage(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyNoDataToDisplayMessage(rowData.get("prevyear"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Functionality Of Select All Option In The Workgroup Dropdown"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testLastLoginReport__validateWorkgroupDropdown(Map<String, String> rowData) {

        LastLoginReportComponents lastLoginReportComponents = new LastLoginReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether none selected value is displayed after select all option is de-selected from the workgroup dropdown");
        Allure.step("Verify whether none selected value is displayed after select all option is de-selected from the workgroup dropdown");
        TestUtility.validateIfTrue(lastLoginReportComponents.verifyWorkgroupDropdown());
        Allure.step("None selected value is displayed after select all option is de-selected from the workgroup dropdown", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "None selected value is displayed after select all option is de-selected from the workgroup dropdown");
    }
}