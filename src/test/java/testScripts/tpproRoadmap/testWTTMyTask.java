package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testWTTMyTask extends SeleniumTestManager {

    @Test(description = "Validate user is on Login page of customer Portal"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testWTTMyTask__validate_customPortalLoginPage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is on Login page of customer Portal");
        Allure.step("Validate user is on Login page of customer Portal");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        Allure.step("Login page of customer Portal is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login page of customer Portal is displayed successfully");
    }

    @Test(description = "Verify user is able to enter the credentials to Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testWTTMyTask__validate_customPortalLoginPage")
    public void testWTTMyTask__enterLoginCredentials(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter the credentials to Login");
        Allure.step("Verify user is able to enter the credentials to Login");
        cpComponent.enterLoginCredentials(rowData.get("Username"), rowData.get("Password"));
        Allure.step("User is able to enter the credentials to Login successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the credentials to Login successfully");
    }

    @Test(description = "Verify user is able to navigate to Customer portal my tasks page"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials"})
    public void testWTTMyTask__navigateToHomePage(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Customer portal my tasks page");
        Allure.step("Verify user is able to navigate to Customer portal my tasks page");
        cpComponent.testLogin();
        cpComponent.navigateToHomePage();
        Allure.step("User is able to navigate to Customer portal my tasks page successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Customer portal my tasks page successfully");
    }

    @Test(description = "Validate create task button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__validatebtnCreateTask(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate create task button");
        Allure.step("Validate create task button");
        cpComponent.validatebtnCreateTask();
        Allure.step("Create task button is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Create task button is displayed successfully");
    }

    @Test(description = "Validate my task node"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__validateMyTasknode(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate my task node");
        Allure.step("Validate my task node");
        cpComponent.validateMyTaskNode();
        Allure.step("My Task node is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "My Task node is displayed successfully");
    }

    @Test(description = "Validate Knowledge base node"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials"})
    public void testWTTMyTask__validateKnowledgeBaseNode(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Knowledge base node");
        Allure.step("Validate Knowledge base node");
        cpComponent.validateKnowledgeBaseNode();
        Allure.step("Knowledge base node is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Knowledge base node is displayed successfully");
    }

    @Test(description = "Validate the columns displayed in my tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__validateMyTaskColumns(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the columns displayed in my tasks");
        Allure.step("Validate the columns displayed in my tasks");
        cpComponent.testColumns();
        Allure.step("The columns under my tasks screen are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The columns under my tasks screen are displayed successfully");
    }

    @Test(description = "Validate the data displayed in my tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__testDataInColumns(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the data displayed in my tasks");
        Allure.step("Validate the data displayed in my tasks");
        cpComponent.testDataInColumns();
        Allure.step("The data if any is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data if any is displayed successfully");
    }

    @Test(description = "Validate logout button is displayed if the user clicks on profile"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__validateLogout(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate logout button is displayed if the user clicks on profile");
        Allure.step("Validate logout button is displayed if the user clicks on profile");
        cpComponent.validatebtnLogout();
        Allure.step("The logout button is displayed if the user clicks on profile successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The logout button is displayed if the user clicks on profile successfully");
    }

    @Test(description = "Verify that a user can sign out of the application by clicking on the Sign Out button in the top right corner."
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = {"testWTTMyTask__validate_customPortalLoginPage", "testWTTMyTask__enterLoginCredentials", "testWTTMyTask__navigateToHomePage"})
    public void testWTTMyTask__testLogout(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that a user can sign out of the application by clicking on the Sign Out button in the top right corner.");
        Allure.step("Verify that a user can sign out of the application by clicking on the Sign Out button in the top right corner.");
        cpComponent.testLogout();
        Allure.step("User is able to logout successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to logout successfully");
    }
}