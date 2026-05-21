package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testWTTAdmin extends SeleniumTestManager {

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

    @Test(description = "Verify Enable on customer portal check box"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testWTTAdmin__verifyEnableOnCustomerPortalCheckBox(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Enable on customer portal check box");
        Allure.step("Verify Enable on customer portal check box");
        cpComponent.verifyEnableOnCustomerPortalCheckBox("Customer Portal Workgroup", rowData.get("workgroupDeleted"));
        Allure.step("Enable on customer portal check box is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Enable on customer portal check box is displayed successfully");
    }

    @Test(description = "Validate create workgroup for customer portal"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testWTTAdmin__verifyEnableOnCustomerPortalCheckBox")
    public void testWTTAdmin__createWGForCustomerPortal(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(cpComponent.createWorkGroup("Customer Portal Workgroup", TestUtility.getPropertyFileData("UID"), "CPW", rowData.get("workgroupCreated"), rowData.get("workgroupDeleted")));
        TestUtility.validateIfTrue(loginComponent.testLogout());
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Verify user is able to enter the credentials to Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3)
    public void testWTTAdmin__testLogin(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter the credentials to Login");
        Allure.step("Verify user is able to enter the credentials to Login");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        cpComponent.enterLoginCredentials(rowData.get("AdminUsername"), rowData.get("Password"));
        cpComponent.testLogin();
        Allure.step("User is able to enter the credentials to Login successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the credentials to Login successfully");
    }

    @Test(description = "Verify user is able to see the available users list"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testWTTAdmin__testLogin")
    public void testWTTAdmin__verifyUsersList(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to see the available users list");
        Allure.step("Verify user is able to see the available users list");
        cpComponent.verifyUsersList();
        Allure.step("Customer Portal Users List is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Customer Portal Users List is displayed successfully");
    }

    @Test(description = "Verify that the Admin user can deactivate/activate a user account."
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testWTTAdmin__verifyUsersList")
    public void testWTTAdmin__verifyUserActivationDeactivation(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to see the available users list");
        Allure.step("Verify user is able to see the available users list");
        cpComponent.verifyUserActivationDeactivation(rowData.get("GetUser"));
        Allure.step("Customer Portal Users List is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Customer Portal Users List is displayed successfully");
    }

    @Test(description = "Verify that the deactivated user is unable to log in and receives the correct validation message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testWTTAdmin__verifyUserActivationDeactivation")
    public void testWTTAdmin__testDeactivatedUserLogin(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the deactivated user is unable to log in and receives the correct validation message");
        Allure.step("Verify that the deactivated user is unable to log in and receives the correct validation message");
        cpComponent.validatebtnLogout();
        cpComponent.testLogout();
        cpComponent.enterLoginCredentials(rowData.get("GetUser"), rowData.get("Password"));
        cpComponent.testDeactivatedUserLogin();
        Allure.step("The deactivated user is unable to log in and receives the correct validation message successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The deactivated user is unable to log in and receives the correct validation message successfully");
    }
}