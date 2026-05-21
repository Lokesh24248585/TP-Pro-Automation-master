package testScripts.Login;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testLogin extends SeleniumTestManager {

    @Test(description = "Login_TC_23_Validate Forgot Password Functionality of TPProRoadmap1"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0)
    public void testLogin__validate_Forgot_Password(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Login_TC_23_Validate Forgot Password");
        Allure.step("Login_TC_23_Validate Forgot Password");
        TestUtility.validateIfTrue(loginComponent.testForgotPasswordFunctionality(props.getProperty("TPProUrl")));
        Allure.step("Login_TC_23_User navigated to reset password page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login_TC_23_User navigated to reset password page successfully");
    }

    @Test(description = "Login_TC_23_Validate Mandatory Fields empty error message in reset password page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testLogin__validate_Forgot_Password")
    public void testLogin__validate_test_mandatory_fields_for_reset(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Login_TC_23_Validate Mandatory Fields empty error message in reset password page");
        Allure.step("Login_TC_23_Validate Mandatory Fields empty error message in reset password page");
        TestUtility.validateIfTrue(loginComponent.testMandatoryFieldsEmpty());
        Allure.step("Login_TC_23_Username is empty validation message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login_TC_23_Username is empty validation message is displayed successfully");
    }

    @Test(description = "Login_TC_23_Validate navigating to Login Page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testLogin__validate_test_mandatory_fields_for_reset")
    public void testLogin__validate_reset_password_functionality(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Login_TC_23_Validate navigating to Login Page");
        Allure.step("Login_TC_23_Validate navigating to Login Page");
        TestUtility.validateIfTrue(loginComponent.testResetPasswordFunctionality(rowData.get("UserName"), rowData.get("Email")));
        Allure.step("Login_TC_23_User navigated to Login page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login_TC_23_User navigated to Login page successfully");
    }

    @Test(description = "Login_TC_01_Verify all the components on login screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testLogin__validate_reset_password_functionality")
    public void testLogin__validate_login_screen(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Login_TC_01_Verify all the components on login screen");
        Allure.step("Login_TC_01_Verify all the components on login screen");
        TestUtility.validateIfTrue(loginComponent.testLoginScreen());
        Allure.step("Login_TC_01_User is able to see all the fields of Login page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login_TC_01_User is able to see all the fields of Login page successfully");
    }

    @Test(description = "Login_TC_03_18_TC21_TC22_Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testLogin__validate_login_screen", groups = "LoggedIn")
    public void testLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Login_TC_03_18_21_22_Validate Successful Login");
        Allure.step("Login_TC_03_18_21_TC22_Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testHomePageDisplay(rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("Login_TC_03_18_21_22_TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login_TC_03_18_21_22_TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate create workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testLogin__validate_TPPro_HomePage")
    public void testLogin__createWGForDashboard(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(loginComponent.createWorkGroupForAutomation(rowData.get("workgroupname"), TestUtility.getPropertyFileData("UID"), rowData.get("workgrpid"), rowData.get("workgroupCreated"), rowData.get("msgworkgrpmemberUpdated")));
        TestUtility.validateIfTrue(loginComponent.createTaskTypeForAutomation(rowData.get("taskname"), rowData.get("taskicon"), rowData.get("mailboxname"), rowData.get("workgroupname"), rowData.get("defaultpriority"), rowData.get("responseSLA"), rowData.get("resolutionSLA"), rowData.get("msgTaskExists")));
        TestUtility.validateIfTrue(loginComponent.createTaskTypeForAutomation(rowData.get("taskname2"), rowData.get("taskicon"), rowData.get("mailboxname2"), rowData.get("workgroupname"), rowData.get("defaultpriority"), rowData.get("responseSLA2"), rowData.get("resolutionSLA2"), rowData.get("msgTaskExists")));
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Validate create EU GDPR workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testLogin__validate_TPPro_HomePage")
    public void testLogin__createEUGDPRWGForDashboard(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(loginComponent.createWorkGroupForAutomation(rowData.get("euworkgroupname"), TestUtility.getPropertyFileData("UID"), rowData.get("euworkgrpid"), rowData.get("workgroupCreated"), rowData.get("msgworkgrpmemberUpdated")));
        TestUtility.validateIfTrue(loginComponent.createTaskTypeForAutomation(rowData.get("eutaskname"), rowData.get("eutaskicon"), rowData.get("eumailboxname"), rowData.get("euworkgroupname"), rowData.get("defaultpriority"), rowData.get("euresponseSLA"), rowData.get("euresolutionSLA"), rowData.get("msgTaskExists")));
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }



}