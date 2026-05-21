package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.UserProvisionComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testUserProvisioning extends SeleniumTestManager {

    @Test(description = "Verify user is able to navigate to Login page through System account"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class,priority=0,groups="LoggedIn"  )
    public void testUserProvisioning__validate_TPPro_LoginPageThroughSystemAccount(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through System account");
        Allure.step("Verify user is able to navigate to Login page through System account");
        upComponent.testOpenApp(props.getProperty("TPProUrl"));
        upComponent.testLoginScreen();
        Allure.step("TP Pro Login page is displayed successfully through System account", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through System account");
    }

    @Test(description = "Verify user is able to enter username"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority=1,dependsOnMethods ="testUserProvisioning__validate_TPPro_LoginPageThroughSystemAccount" )
    public void testUserProvisioning__enterUsername(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter username");
        Allure.step("Verify user is able to enter username");
        upComponent.enterUsername(rowData.get("UserName"));
        Allure.step("User is able to enter the username successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the username successfully");
    }

    @Test(description = "Verify user is able to enter Password"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority=2,dependsOnMethods ="testUserProvisioning__validate_TPPro_LoginPageThroughSystemAccount"  )
    public void testUserProvisioning__enterPassword(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter Password");
        Allure.step("Verify user is able to enter Password");
        upComponent.enterPassword(rowData.get("Password"));
        Allure.step("User is able to enter the Password successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the Password successfully");
    }

    @Test(description = "Verify user is able to navigate to Home page through System account"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority=3,dependsOnMethods ="testUserProvisioning__validate_TPPro_LoginPageThroughSystemAccount" )
    public void testUserProvisioning__validate_TPPro_HomePageThroughSystemAccount(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page through System account");
        Allure.step("Verify user is able to navigate to Home page through System account");
        upComponent.testHomePageDisplay();
        Allure.step("TP Pro Home page is displayed successfully through System account", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Home page is displayed successfully through System account");
    }

    @Test(description = "Verify user is able to navigate to Login page through SSO"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class,priority=4,dependsOnMethods ="testUserProvisioning__validate_TPPro_LoginPageThroughSystemAccount" )
    public void testUserProvisioning__validate_TPPro_LoginPageThroughSSO(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through SSO");
        Allure.step("Verify user is able to navigate to Login page through SSO");
        loginComponent.testLogout();
        upComponent.testLoginScreen();
        Allure.step("TP Pro Login page is displayed successfully through SSO", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through SSO");
    }

    @Test(description = "Verify user is able to navigate to Home page through SSO login"
            ,dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority=5,dependsOnMethods ="testUserProvisioning__validate_TPPro_LoginPageThroughSSO" )
    public void testUserProvisioning__validate_TPPro_HomePageThroughSSO(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page through SSO login");
        Allure.step("Verify user is able to navigate to Home page through SSO login");
        upComponent.testSSOLogin(rowData.get("MFAUser"),rowData.get("MFAPassword"), rowData.get("MFAEmail"), rowData.get("Role") );
        Allure.step("TP Pro Home page is displayed successfully through SSO login", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Home page is displayed successfully through SSO login");
    }
}