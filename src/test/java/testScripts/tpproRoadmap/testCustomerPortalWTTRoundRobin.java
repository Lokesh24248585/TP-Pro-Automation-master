package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.AutoAllocationComponent;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testcomponents.tpproRoadMap.UserProvisionComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testCustomerPortalWTTRoundRobin extends SeleniumTestManager {

    TestUtility tu;

    @Test(description = "Validate user is on Login page of customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testCustomerPortalWTTRoundRobin__validate_customPortalLoginPage(Map<String, String> rowData) throws InterruptedException {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        tu = new TestUtility();
        extentTest.log(Status.INFO, "Validate user is on Login page of customer Portal");
        Allure.step("Validate user is on Login page of customer Portal");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        cpComponent.enterLoginCredentials(rowData.get("Email1"), rowData.get("Password1"));
        cpComponent.testLogin();
        Allure.step("Login page of customer Portal is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login page of customer Portal is displayed successfully");
    }

    @Test(description = "Validate user is on Login page of customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, groups = "LoggedIn")
    public void testCustomerPortalWTTRoundRobin__validate_SSOLoginPage(Map<String, String> rowData) throws InterruptedException {

        tu.openNewTab();
        tu.switchNewTab();
        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through System account");
        Allure.step("Verify user is able to navigate to Login page through System account");
        upComponent.testOpenApp(props.getProperty("TPProUrlStaging"));
        upComponent.testLoginScreen();
        upComponent.testSSOLogin(rowData.get("MFAUser"), rowData.get("MFAPassword"), rowData.get("MFAEmail"), rowData.get("Role"));
        Allure.step("TP Pro Login page is displayed successfully through System account", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through System account");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testWTTRoundRobin__validateCreationNewRoundRobinByEmail(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        System.out.println(rowData.get("workgroup"));
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleByDiffCriteria(rowData.get("workgroup"), rowData.get("criteria"), rowData.get("maxthreshold"), rowData.get("assignee"), rowData.get("email"), "offline"));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testWTTRoundRobin__validateTaskCreationForEmailRuleCP(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.taskCreationCustomerPortal(AutoAllocationComponent.newContent, rowData.get("workgroup")));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testWTTRoundRobin__validateTaskCreationInCPTable(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        TestUtility.validateIfTrue(cpComponent.validateTaskIDCreated());
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testWTTRoundRobin__validateAssigneeName(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchNewTab();
        TestUtility.validateIfTrue(autoAllocationComponent.validateTaskIdCreated(rowData.get("email")));
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("assignee")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testWTTRoundRobin__validateTaskStatusForEmailRuleCP(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.validateTaskIDStatusClosed());
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testWTTRoundRobin__validateCreationNewRoundRobinBySummary(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchNewTab();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleByDiffCriteria(rowData.get("workgroup"), "Keywords in subject line", rowData.get("threshold"), rowData.get("assignee"), rowData.get("summary"), "offline"));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testWTTRoundRobin__validateTaskCreationForEmailSubjectCP(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.taskCreationCustomerPortal(AutoAllocationComponent.newContent, rowData.get("workgroup")));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9)
    public void testWTTRoundRobin__validateTaskCreationInCPTableForSummary(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        TestUtility.validateIfTrue(cpComponent.validateTaskIDCreated());
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10)
    public void testWTTRoundRobin__validateAssigneeNameForSummaryRule(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        System.out.println(rowData.get("email"));
        System.out.println(rowData.get("assignee"));
        tu.switchNewTab();
        TestUtility.validateIfTrue(autoAllocationComponent.validateTaskIdCreated(rowData.get("email")));
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("assignee")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testWTTRoundRobin__validateTaskStatusForSubjectRuleCP(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.validateTaskIDStatusClosed());
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12)
    public void testWTTRoundRobin__validateCreationNewRoundRobinByDescription(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchNewTab();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        TestUtility.validateIfTrue(autoAllocationComponent.createNewRoundRobinRuleByDiffCriteria(rowData.get("workgroup"), "Keywords in mail-body", rowData.get("threshold"), rowData.get("assignee"), rowData.get("description"), "offline"));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13)
    public void testWTTRoundRobin__validateTaskCreationForEmailBodyCP(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.taskCreationCustomerPortal(AutoAllocationComponent.newContent, rowData.get("workgroup")));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14)
    public void testWTTRoundRobin__validateTaskCreationInCPTableForDescription(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        TestUtility.validateIfTrue(cpComponent.validateTaskIDCreated());
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }

    @Test(description = "validate user is able to Create New Round Robin Rule", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15)
    public void testWTTRoundRobin__validateAssigneeNameForDescriptionRule(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Round Robin Rule");
        Allure.step("validate user is able to Create New Round Robin Rule");
        tu.switchNewTab();
        TestUtility.validateIfTrue(autoAllocationComponent.validateTaskIdCreated(rowData.get("email")));
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeName(rowData.get("assignee")));
        autoAllocationComponent.changeStatusOfTask();
        autoAllocationComponent.validateDeleteRulePopup();
        autoAllocationComponent.validateRuleDeleted();
        tu.switchOldTab();
        cpComponent.validatebtnLogout();
        cpComponent.testLogout();
        tu.switchNewTab();
        autoAllocationComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("user is able to Create New Round Robin Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Round Robin Rule");
    }
}