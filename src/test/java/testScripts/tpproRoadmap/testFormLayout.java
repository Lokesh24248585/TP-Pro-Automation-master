package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.FormLayoutComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testFormLayout extends SeleniumTestManager {

    @Test(description = "Verify user is able to navigate to Login page through System Account"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0)
    public void testFormLayout__validate_TPPro_LoginPageThroughSystemAccount(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through System Account");
        Allure.step("Verify user is able to navigate to Login page through System Account");
        flComponent.testOpenApp(props.getProperty("TPProUrl"));
        flComponent.testLoginScreen();
        Allure.step("TP Pro Login page is displayed successfully through System Account", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through System Account");
    }

    @Test(description = "Verify user is able to navigate to Home page if he/she has assigned with single role"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSystemAccount")
    public void testFormLayout__validateTPProHomePage(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page if he/she has assigned with single role");
        Allure.step("Verify user is able to navigate to Home page if he/she has assigned with single role");
        flComponent.enterUsername(rowData.get("UserName"));
        flComponent.enterPassword(rowData.get("Password"));
        flComponent.testHomePageDisplay();
        Allure.step("user is able to navigate to Home page if he/she has assigned with single role", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to Home page if he/she has assigned with single role");
    }

    @Test(description = "Verify user is able to navigate to Login page through SSO"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSystemAccount")
    public void testFormLayout__validate_TPPro_LoginPageThroughSSO(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through SSO");
        Allure.step("Verify user is able to navigate to Login page through SSO");
        loginComponent.testLogout();
        flComponent.testLoginScreen();
        Allure.step("TP Pro Login page is displayed successfully through SSO", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through SSO");
    }

    @Test(description = "Verify user is able to navigate to role selection page  through SSO login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = {"testFormLayout__validate_TPPro_LoginPageThroughSSO", "testFormLayout__validate_TPPro_LoginPageThroughSystemAccount"})
    public void testFormLayout__validate_TPProRoleSelectionThroughSSO(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to role selection page  through SSO login");
        Allure.step("Verify user is able to navigate to role selection page  through SSO login");
        flComponent.enterUsername("qauser1");
        flComponent.enterPassword("Admin@123");
        flComponent.testBtnLogin();
        Allure.step("TP Pro Role selection page is displayed successfully through SSO login", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Role selection page is displayed successfully through SSO login");
    }

    @Test(description = "Verify user is able to see all the types of roles"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = {"testFormLayout__validate_TPPro_LoginPageThroughSSO", "testFormLayout__validate_TPPro_LoginPageThroughSystemAccount"})
    public void testFormLayout__validate_roleTypes(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to see all the types of roles");
        Allure.step("Verify user is able to see all the types of roles");
        flComponent.getRoles();
        Allure.step("User is able to see the list of roles in role selection screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the list of roles in role selection screen");
    }

    @Test(description = "Verify user is able to select QATeam1"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__selectQATeam1(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select role as QATeam1");
        Allure.step("Verify user is able to select role as QATeam1");
        flComponent.selectRole(rowData.get("Role"));
        Allure.step("User is able to select role as QATeam1 successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select role as QATeam1 successfully");
    }

    @Test(description = "Verify user is able to navigate to Home page through SSO login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__validate_TPPro_HomePageThroughSSO(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page through SSO login");
        Allure.step("Verify user is able to navigate to Home page through SSO login");
        flComponent.navigateToHomePage();
        Allure.step("TP Pro Home page is displayed successfully through SSO login", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Home page is displayed successfully through SSO login");
    }

    @Test(description = "Verify user is able to navigate to Create New Task screen as QATeam1"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__navigateToCreateNewTask(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Create New Task screen as QATeam1");
        Allure.step("Verify user is able to navigate to Create New Task screen as QATeam1");
        flComponent.navigateToCreateNewTask();
        Allure.step("User navigated to Create new task screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User navigated to Create new task screen");
    }

    @Test(description = "Verify user is able to select workgroup to create new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__selectWorkgroup(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select workgroup to create new task");
        Allure.step("Verify user is able to select workgroup to create new task");
        flComponent.selectWorkgroup(rowData.get("Workgroup"));
        Allure.step("User is able to select workgroup to create new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select workgroup to create new task successfully");
    }

    @Test(description = "Verify user is able to select taskType to create new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__selecttaskType(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select taskType to create new task");
        Allure.step("Verify user is able to select taskType to create new task");
        flComponent.selecttaskType(rowData.get("taskType"));
        Allure.step("User is able to select taskType to create new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select taskType to create new task successfully");
    }

    @Test(description = "Verify user is able to edit custom fields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__customFields(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit custom fields");
        Allure.step("Verify user is able to edit custom fields");
        flComponent.customFields(rowData.get("location"), rowData.get("requestType"), rowData.get("requestCategory"));
        Allure.step("User is able to edit custom fields successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit custom fields successfully");
    }

    @Test(description = "Verify user is able to edit system fields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__systemFields(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit system fields");
        Allure.step("Verify user is able to edit system fields");
        flComponent.systemFields(rowData.get("clientEmail"), rowData.get("clientID"), rowData.get("clientName"));
        Allure.step("User is able to edit system fields successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit system fields successfully");
    }

    @Test(description = "Verify user is able to logout"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__testLogout(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to logout");
        Allure.step("Verify user is able to logout");
        loginComponent.testLogout();
        Allure.step("User is able to logout successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to logout successfully");
    }

    @Test(description = "Verify user is able to relogin as an Admin"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__relogin(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to relogin as an Admin");
        Allure.step("Verify user is able to relogin as an Admin");
        flComponent.enterUsername("qauser1");
        flComponent.enterPassword("Admin@123");
        flComponent.testBtnLogin();
        Allure.step("User is able to relogin successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to relogin successfully");
    }

    @Test(description = "Verify user is able to select Admin"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__selectAdmin(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select role as admin");
        Allure.step("Verify user is able to select role as admin");
        flComponent.selectRole(rowData.get("Role2"));
        Allure.step("User is able to select role as admin successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select role as admin successfully");
    }

    @Test(description = "Verify user is able to navigate to Home page as an admin"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__validate_TPPro_HomePageAsAdmin(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page as an admin");
        Allure.step("Verify user is able to navigate to Home page as an admin");
        flComponent.navigateToHomePage();
        Allure.step("TP Pro Home page is displayed successfully as an admin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Home page is displayed successfully as an admin");
    }

    @Test(description = "Verify user is able to navigate to admin section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__navigateToAdministration(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to admin section");
        Allure.step("Verify user is able to navigate to admin section");
        flComponent.navigateToAdministration();
        Allure.step("user is able to navigate to admin section successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to admin section successfully");
    }

    @Test(description = "Verify user is able to navigate to manage custom fields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__manageCustomFields(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to manage custom fields");
        Allure.step("Verify user is able to navigate to manage custom fields section");
        flComponent.manageCustomFields();
        Allure.step("user is able to navigate to manage custom fields successfully as an admin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to manage custom fields successfully as an admin");
    }

    @Test(description = "Verify user is able to navigate to add new custom field"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__navigateToAddcustomFieldPage(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to add new custom field");
        Allure.step("Verify user is able to navigate to add new custom field");
        flComponent.navigateToAddcustomFieldPage();
        Allure.step("user is able to navigate to add new custom field successfully as an admin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to add new custom field successfully as an admin");
    }

    @Test(description = "Verify user is able to add new custom field"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__addCustomField(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add new custom field");
        Allure.step("Verify user is able to add new custom field");
        flComponent.addCustomField(rowData.get("Workgroup"), rowData.get("controlType"), rowData.get("controlName"), rowData.get("description"), rowData.get("createdMsg"), rowData.get("existedMsg"));
        Allure.step("user is able to add new custom field successfully as an admin", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to add new custom field successfully as an admin");
    }

    @Test(description = "Verify user is able to see the new custom field in the grid and the edit access is none"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testFormLayout__validate_TPPro_LoginPageThroughSSO")
    public void testFormLayout__newCustomFieldDisplay(Map<String, String> rowData) {

        FormLayoutComponent flComponent = new FormLayoutComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to see the new custom field in the grid and the edit access is none");
        Allure.step("Verify user is able to see the new custom field in the grid and the edit access is none");
        flComponent.newCustomFieldDisplay(rowData.get("Workgroup"), rowData.get("controlType"), rowData.get("controlName"), rowData.get("description"), rowData.get("createdMsg"), rowData.get("existedMsg"));
        Allure.step("user is able to  see the new custom field in the grid successfully and the edit access is none", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to see the new custom field in the grid successfully and the edit access is none");
    }
}