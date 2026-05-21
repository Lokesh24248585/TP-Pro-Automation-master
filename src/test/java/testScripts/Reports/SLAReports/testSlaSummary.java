package testScripts.Reports.SLAReports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.SLAComponents.SLASummaryTestComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testSlaSummary extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify whether the user is able to generate SLA Summary Report using the Workgroup filter"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__generateSLASummaryReportWorkgroup(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to generate SLA Summary Report using the Workgroup filter");
        Allure.step("Verify whether the user is able to generate SLA Summary Report using the Workgroup filter");
        TestUtility.validateIfTrue(slaSummaryComponents.generateSLASummaryReportWorkgroup(rowData.get("workgroupgdpr"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("User is able to generate SLA Summary Report using the Workgroup filter", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate SLA Summary Report using the Workgroup filter");
    }

    @Test(description = "Verify if Report is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__reportGenerateTasktype(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if Report is generated");
        Allure.step("Verify if Report is generated");
        TestUtility.validateIfTrue(slaSummaryComponents.reportGenerateTasktype(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("tasktypebreach")));
        Allure.step("Report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully");
    }

    @Test(description = "Verify whether the user is able to generate SLA Summary Report using the Created date filter"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__generateSLASummaryReportCreatedDate(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to generate SLA Summary Report using the Created date filter");
        Allure.step("Verify whether the user is able to generate SLA Summary Report using the Created date filter");
        TestUtility.validateIfTrue(slaSummaryComponents.generateSLASummaryReportCreatedDate(rowData.get("workgroup"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("tasktypebreach")));
        Allure.step("User is able to generate SLA Summary Report using the Created date filter", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate SLA Summary Report using the Created date filter");
    }

    @Test(description = "Verify whether the user is able to generate SLA Summary Report using the Created by filter"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__generateSLASummaryReportCreatedBy(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to generate SLA Summary Report using the Created by filter");
        Allure.step("Verify whether the user is able to generate SLA Summary Report using the Created by filter");
        TestUtility.validateIfTrue(slaSummaryComponents.generateSLASummaryReportCreatedBy(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("username")));
        Allure.step("User is able to generate SLA Summary Report using the Created by filter", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate SLA Summary Report using the Created by filter");
    }


    @Test(description = "Verify whether the user is able to generate SLA Summary Report using the Assignee filter"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__generateSLASummaryReportAssignee(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to generate SLA Summary Report using the Assignee filter");
        Allure.step("Verify whether the user is able to generate SLA Summary Report using the Assignee filter");
        TestUtility.validateIfTrue(slaSummaryComponents.generateSLASummaryReportAssignee(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("username")));
        Allure.step("User is able to generate SLA Summary Report using the Assignee filter", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate SLA Summary Report using the Assignee filter");
    }

    @Test(description = "Verify whether the user is able to generate SLA Summary Report using the Priority filter"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__generateSLASummaryReportPriority(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to generate SLA Summary Report using the Priority filter");
        Allure.step("Verify whether the user is able to generate SLA Summary Report using the Priority filter");
        TestUtility.validateIfTrue(slaSummaryComponents.generateSLASummaryReportPriority(rowData.get("workgroup"), rowData.get("tasktypebreach"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("User is able to generate SLA Summary Report using the Priority filter", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate SLA Summary Report using the Priority filter");
    }

    @Test(description = "Verify whether the error message is displayed when the user leaves the mandatory fields blank."
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__validateEmptyMandatoryFieldsError(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the error message is displayed when the user leaves the mandatory fields blank.");
        Allure.step("Verify whether the error message is displayed when the user leaves the mandatory fields blank.");
        TestUtility.validateIfTrue(slaSummaryComponents.validateEmptyMandatoryFieldsError());
        Allure.step("Alert message is displayed when the mandatory fields are blank.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Alert message is displayed when the mandatory fields are blank.");
    }

    @Test(description = "Validate Mandatory fields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSlaSummary__validateEmptyMandatoryFieldsError")
    public void testSlaSummary__verifyAsterisk(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatory fields are marked with asterisk");
        Allure.step("Verify mandatory fields are marked with asterisk");
        TestUtility.validateIfTrue(slaSummaryComponents.verifyAsterisk());
        Allure.step("Mandatory fields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory fields are marked with asterisk");
    }

    @Test(description = "Verify all the mandatory fields are displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__validateAllMandatoryfieldsInSLAsummary(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(slaSummaryComponents.validateAllMandatoryfieldsInSLAsummary());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }


    @Test(description = "Verify whether Tabular view report is present"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__validateTabularViewOfReports(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Tabular view report is present");
        Allure.step("Verify whether Tabular view report is present");
        TestUtility.validateIfTrue(slaSummaryComponents.validateTabularViewOfReports(rowData.get("workgroup"), rowData.get("tasktypebreach"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Tabular view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Tabular view report is present");
    }

    @Test(description = "Verify whether Due To date must be greater than Due From date error message is displayed",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__verifyDueToDateGreaterThanDueFrom(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Due To date must be greater than Due From date error message is displayed");
        Allure.step("Verify whether Due To date must be greater than Due From date error message is displayed");
        TestUtility.validateIfTrue(slaSummaryComponents.verifyDueToDateGreaterThanDueFrom(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("'Due To date must be greater than Due From date' error message is displayed to the user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "'Due To date must be greater than Due From date' error message is displayed to the user");
    }


    @Test(description = "Verify whether Created To date must be greater than Created From date error message is displayed",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__verifyCreatedToDateGreaterThanCreatedFrom(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Created To date must be greater than Created From date error message is displayed");
        Allure.step("Verify whether Created To date must be greater than Created From date error message is displayed");
        TestUtility.validateIfTrue(slaSummaryComponents.verifyCreatedToDateGreaterThanCreatedFrom(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("'Created To date must be greater than Created From date' error message is displayed to the user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "'Created To date must be greater than Created From' date error message is displayed to the user");
    }

    @Test(description = "Verify show report button",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__showReports(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify show report button");
        Allure.step("Verify show report button.");
        TestUtility.validateIfTrue(slaSummaryComponents.showReports(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("Show reports button works successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Show reports button works successfully");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testSlaSummary__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(slaSummaryComponents.validateCalendarIsOpenedForCreatedFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSlaSummary__validateFromDateCalendarIsOpened")
    public void testSlaSummary__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(slaSummaryComponents.validateCalendarIsClosedForCreatedFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSlaSummary__validateFromDateCalendarIsClosed")
    public void testSlaSummary__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        SLASummaryTestComponents slaSummaryComponents = new SLASummaryTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(slaSummaryComponents.validateDateSelectedFormatInFieldForCreatedFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }
}