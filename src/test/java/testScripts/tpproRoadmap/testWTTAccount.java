package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testWTTAccount extends SeleniumTestManager {

    @Test(description = "Validate user is on Login page of customer Portal"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testAccountRegistration__validate_customPortalLoginPage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is on Login page of customer Portal");
        Allure.step("Validate user is on Login page of customer Portal");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        Allure.step("Login page of customer Portal is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login page of customer Portal is displayed successfully");
    }

    @Test(description = "Verify user is able to navigate to register page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testAccountRegistration__navigateToRegisterPage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to register page");
        Allure.step("Verify user is able to navigate to register page");
        cpComponent.navigateToRegisterPage();
        Allure.step("User is able to navigate to register page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to register page successfully");
    }

    @Test(description = "Verify user is able to enter the details to register"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testAccountRegistration__enterCredentialsToRegister(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter the details to register");
        Allure.step("Verify user is able to enter the details to register");
        cpComponent.enterCredentialsToRegister(rowData.get("Firstname"), rowData.get("Lastname"), rowData.get("Email"), rowData.get("Password"), rowData.get("ConfirmPassword"));
        Allure.step("User is able to enter the details to register successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the details to register successfully");
    }

    @Test(description = "Verify  user is able to get the message of successful user creation"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testAccountRegistration__testmessageUserCreation(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify  user is able to get the message of successful user creation");
        Allure.step("Verify  user is able to get the message of successful user creation");
        cpComponent.testmessageUserCreation();
        Allure.step("User is able to get the message of successful user creation", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the message of successful user creation");
    }

    @Test(description = "Verify Signing up for already existing user"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testAccountRegistration__alreadyExistinguser(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Signing up for already existing user");
        Allure.step("Verify Signing up for already existing user");
        cpComponent.getDriver().navigate().refresh();
        cpComponent.navigateToRegisterPage();
        cpComponent.enterCredentialsToRegister(rowData.get("Firstname"), rowData.get("Lastname"), rowData.get("Email"), rowData.get("Password"), rowData.get("ConfirmPassword"));
        Allure.step("User navigated to sign up page and provided existing user details", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User navigated to sign up page and provided existing user details");
    }

    @Test(description = "Verify user already exists error message is displayed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testAccountRegistration__testErrormsg(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user already exists error message is displayed or not");
        Allure.step("Verify user already exists error message is displayed or not");
        cpComponent.testErrormsg();
        Allure.step("User already exists error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User already exists error message is displayed successfully");
    }

    @Test(description = "Validate user is on Login page of customer Portal"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testAccountRegistration__validate_customPortalLoginPage")
    public void testForgotPassword__testLoginPage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is on Login page of customer Portal");
        Allure.step("Validate user is on Login page of customer Portal");
        cpComponent.testLoginScreen();
        Allure.step("Login page of customer Portal is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login page of customer Portal is displayed successfully");
    }

    @Test(description = "Validate Forgot Password link is displayed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testForgotPassword__testLoginPage")
    public void testForgotPassword__testForgotPasswordLink(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Forgot Password link is displayed or not");
        Allure.step("Validate Forgot Password link is displayed or not");
        cpComponent.validateForgotPassword();
        Allure.step("Forgot Password link is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Forgot Password link is displayed successfully");
    }

    @Test(description = "Verify user is able to navigate to reset password page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testForgotPassword__testLoginPage")
    public void testForgotPassword__navigateToresetPasswordPage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to reset password page");
        Allure.step("Verify user is able to navigate to reset password page");
        cpComponent.navigateToresetPasswordPage();
        Allure.step("User is able to navigate to reset password page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to reset password page successfully");
    }

    @Test(description = "Validate Forgot Password page contents"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testForgotPassword__testLoginPage")
    public void testForgotPassword__testForgotPasswordPageContents(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Forgot Password page contents");
        Allure.step("Validate Forgot Password page contents");
        cpComponent.validateForgotPasswordPageContents();
        Allure.step("Forgot Password page contents are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Forgot Password page contents are displayed successfully");
    }

    @Test(description = "Verify whether the user is able to enter email and submit to reset password"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testForgotPassword__testLoginPage")
    public void testForgotPassword__enterDetailsToReset(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to enter email and submit to reset password");
        Allure.step("Verify whether the user is able to enter email and submit to reset password");
        cpComponent.enterDetailsToReset(rowData.get("Reset"), rowData.get("Email"));
        Allure.step("user is able to enter email and submit to reset password successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to enter email and submit to reset password successfully");
    }
}