package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testcomponents.tpproRoadMap.UserProvisionComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testWTTCreateTask extends SeleniumTestManager {

    TestUtility tu = new TestUtility();

    @Test(description = "Verify user is able to enter the credentials to Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0)
    public void testWTTCreateTask__testLogin(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter the credentials to Login");
        Allure.step("Verify user is able to enter the credentials to Login");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        cpComponent.enterLoginCredentials(rowData.get("Email1"), rowData.get("Password1"));
        cpComponent.testLogin();
        Allure.step("User is able to enter the credentials to Login successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter the credentials to Login successfully");
    }

    @Test(description = "Validate user is able to see the drop down list of available workgroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testWTTCreateTask__testLogin")
    public void testWTTCreateTask__validateListWorkgroups(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to see the drop down list of available workgroups");
        Allure.step("Validate user is able to see the drop down list of available workgroups");
        cpComponent.validateListWorkgroups();
        Allure.step("User is able to see the drop down list of available workgroups successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see the drop down list of available workgroups successfully");
    }

    @Test(description = "Verify that the user is able to create new task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testWTTCreateTask__validateListWorkgroups")
    public void testWTTCreateTask__createNewTask(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to create new task");
        Allure.step("Verify that the user is able to create new task");
        cpComponent.createNewTask(rowData.get("Workgroup"), rowData.get("taskType"), rowData.get("summary"), rowData.get("description"), rowData.get("priority"), rowData.get("msgCreateTask"));
        Allure.step("The user is able to create new task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to create new task successfully");
    }

    @Test(description = "Verify user is able to navigate to Home page through SSO login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3)
    public void testWTTCreateTask__TPPrologin(Map<String, String> rowData) {

        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Home page through SSO login");
        Allure.step("Verify user is able to navigate to Home page through SSO login");
        tu.openNewTab();
        tu.switchNewTab();
        upComponent.testOpenApp(props.getProperty("TPProUrlStaging"));
        upComponent.testSSOLogin(rowData.get("MFAUser"), rowData.get("MFAPassword"), rowData.get("MFAEmail"), rowData.get("Role2"));
        Allure.step("TP Pro Home page is displayed successfully through SSO login", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Home page is displayed successfully through SSO login");
    }

    @Test(description = "Verify whether the user is able to get the newly created task from customer portal and  edit the task status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testWTTCreateTask__TPPrologin")
    public void testWTTCreateTask__editStatus(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to get the newly created task from customer portal and  edit the task status");
        Allure.step("Verify whether the user is able to get the newly created task from customer portal and  edit the task status");
        TestUtility.validateIfTrue(cpComponent.testEditTaskStatus(rowData.get("status"), rowData.get("msgEditTask")));
        Allure.step("User is able to get the newly created task from customer portal and  edit the task status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the newly created task from customer portal and  edit the task status");
    }

    @Test(description = "Verify the status is updated in customer portal"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testWTTCreateTask__editStatus")
    public void testWTTCreateTask__verifyStatusIsUpdatedInCustomerPortal(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status is updated in customer portal");
        Allure.step("Verify the status is updated in customer portal");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.verifyUpdatedStatus(rowData.get("status")));
        tu.switchNewTab();
        cpComponent.testDeleteTask(rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm"));
        Allure.step("The status is updated in customer portal successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status is updated in customer portal successfully");
    }

    @Test(description = "Validate the published articles links mapped to the respective workgroup are displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testWTTCreateTask__TPPrologin")
    public void testWTTCreateTask__validatePublishedArticles(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the published articles links mapped to the respective workgroup are displayed");
        Allure.step("Validate the published articles links mapped to the respective workgroup are displayed");
        tu.switchOldTab();
        cpComponent.validatePublishedArticles(rowData.get("Workgroup"));
        Allure.step("The published articles links mapped to the respective workgroup are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The published articles links mapped to the respective workgroup are displayed successfully");
    }

    @Test(description = "Verify that the user is able to open an article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testWTTCreateTask__validatePublishedArticles")
    public void testWTTCreateTask__verifyUserIaAbleToOpenArticle(Map<String, String> rowData) {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to open an article");
        Allure.step("Verify that the user is able to open an article");
        cpComponent.verifyUserIsAbleToOpenArticle();
        tu.switchOldTab();
        cpComponent.validatebtnLogout();
        cpComponent.testLogout();
        Allure.step("The user is able to open an article successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to open an article successfully");
    }
}