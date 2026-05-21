package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.ManageKnowledgeArticlesTestComponents;
import testcomponents.Administration.ReportSchedulingComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testReportScheduling extends SeleniumTestManager {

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

    @Test(description = "Validate Report Schedule link"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateReportScheduling(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Report Schedule link");
        Allure.step("Validate Report Schedule link");
        reportSchedulingComponent.clickOnAdministration();
        reportSchedulingComponent.clickOnReportScheduling();
        Allure.step("User is able to access Report Schedule link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to access Report Schedule link");
    }

    @Test(description = "validate User On Report Scheduling Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateUserOnReportSchedulingPage(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate User On Report Scheduling Page");
        Allure.step("validate User On Report Scheduling Page");
        reportSchedulingComponent.validateUserOnReportSchedulingPage();
        Allure.step("User On Report Scheduling Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User On Report Scheduling Page");
    }

    @Test(description = "validate Create New Report Scheduling Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateCreateNewReportSchedulingButton(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Create New Report Scheduling Button");
        Allure.step("validate Create New Report Scheduling Button");
        reportSchedulingComponent.validateCreateNewReportSchedulingButton();
        reportSchedulingComponent.clickOnCreateNewReportSchedulingButton();
        Allure.step("Create New Report Scheduling Button is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Create New Report Scheduling Button is displaying");
    }

    @Test(description = "validate Creation New Report Scheduling"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleCreation(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Creation New Report Scheduling");
        Allure.step("validate Creation New Report Scheduling");
        reportSchedulingComponent.validateScheduleCreation("schedule", "Daily", "AIE - AI Email Extraction", "Ageing", "Last 1 day", "abc@wns.com");
        Allure.step("New Report Scheduling is Created", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "New Report Scheduling is Created");
    }

    @Test(description = "validate New created Report Scheduling name in table"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleCreatedIsListed(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate New created Report Scheduling name listed in table");
        Allure.step("validate New created Report Scheduling name listed in table");
        reportSchedulingComponent.validateScheduleCreatedIsListed();
        Allure.step("New created Report Scheduling name listed in table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "validate New created Report Scheduling name listed in table");
    }

    @Test(description = "validate Schedule Created Has Disable Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleCreatedHasDisableButton(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Schedule Created Has Disable Button");
        Allure.step("validate Schedule Created Has Disable Button");
        reportSchedulingComponent.validateScheduleCreatedHasDisableButton();
        Allure.step("Schedule Created Has Disable Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Schedule Created Has Disable Button");
    }

    @Test(description = "validate Schedule Created Has Enable Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleCreatedHasEnableButton(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Schedule Created Has Enable Button");
        Allure.step("validate Schedule Created Has Enable Button");
        reportSchedulingComponent.validateScheduleCreatedHasEnableButton();
        Allure.step("Schedule Created Has Enable Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Schedule Created Has Enable Button");
    }

    @Test(description = "validate Schedule Created Has ReEnable Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleReEnabling(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Schedule Created Has re Enable Button");
        Allure.step("validate Schedule Created Has reEnable Button");
        reportSchedulingComponent.validateScheduleReEnabling();
        Allure.step("Schedule Created Has reEnable Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Schedule Created Has reEnable Button");
    }

    @Test(description = "validate SenderEmail Field is Disabled While edit"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateEmailFieldDisabledWhileEdit(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate SenderEmail Field is Disabled While edit");
        Allure.step("validate SenderEmail Field is Disabled While edit");
        reportSchedulingComponent.validateScheduleEditing();
        Allure.step("SenderEmail Field is Disabled While edit", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "SenderEmail Field is Disabled While edit");
    }

    @Test(description = "validate editing frequency Schedule"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScheduleEditingByFrequency(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate editing frequency Schedule");
        Allure.step("validate editing frequency Schedule");
        reportSchedulingComponent.validateScheduleEditingByFrequency("Monthly");
        Allure.step("editing frequency Schedule is successful", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "editing frequency Schedule is successful");
    }

    @Test(description = "Validate all columns in table"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateColumnsInTable(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate all columns in table");
        Allure.step("Validate all columns in table");
        reportSchedulingComponent.validateColumnsInTable();
        Allure.step("all columns in table are displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "all columns in table are displaying");
    }

    @Test(description = "validate Last Modified Date Column field should be updated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateLastModifiedDateColumn(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Last Modified Date Column field should be updated");
        Allure.step("validate Last Modified Date Column field should be updated");
        reportSchedulingComponent.validateLastModifiedDateColumn();
        Allure.step("Last Modified Date Column field is updated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Last Modified Date Column field is updated");
    }


    @Test(description = "validate edited frequency Schedule in table"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateFrequencyInTable(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate edited frequency Schedule in table");
        Allure.step("validate edited frequency Schedule in table");
        reportSchedulingComponent.validateFrequencyInTable("Monthly");
        Allure.step("edited frequency Schedule is displaying successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "edited frequency Schedule is displaying successfully");
    }

    @Test(description = "validate Deleting Schedule"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateDeletingSchedule(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Deleting Schedule");
        Allure.step("validate Deleting Schedule");
        reportSchedulingComponent.validateDeletingSchedule();
        Allure.step("Deleting Schedule is successful", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Deleting Schedule is successful");
    }

    @Test(description = "validate deleted Schedule should not display in table"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateScehduleIsDeleted(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate deleted Schedule should not display in table");
        Allure.step("validate deleted Schedule should not display in table");
        reportSchedulingComponent.validateScehduleIsDeleted();
        Allure.step("Deleted Schedule should is displaying in table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Deleted Schedule should is displaying in table");
    }

    @Test(description = "validate SenderEmail Field is Disabled While Creation"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testReportSchedule__validateSenderEmailFieldDisabledWhileCreation(Map<String, String> rowData) {

        ReportSchedulingComponent reportSchedulingComponent = new ReportSchedulingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate SenderEmail Field is Disabled While Creation");
        Allure.step("validate SenderEmail Field is Disabled While Creation");
        reportSchedulingComponent.validateSenderEmailFieldDisabledWhileCreation();
        Allure.step("SenderEmail Field is Disabled While Creation", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "SenderEmail Field is Disabled While Creation");
    }
}