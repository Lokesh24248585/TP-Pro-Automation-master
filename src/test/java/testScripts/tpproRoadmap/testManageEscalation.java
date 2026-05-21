package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.ManageEscalationComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testManageEscalation extends SeleniumTestManager {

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

    @Test(description = "Validate Manage Escalation Trigger Menu appear under Admin Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void tesManageEscalationTriggerMenuappearunderAdminTab(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Manage Escalation Trigger Menu appear under Admin Tab");
        Allure.step("Validate Manage Escalation Trigger Menu appear under Admin Tab");
        manageEscalationComponent.testManageEscalationTriggerMenuAppearUnderAdminTab();
        Allure.step("Manage Escalation Trigger Menu appear under Admin Tab  successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Manage Escalation Trigger Menu appear under Admin Tab  successfully");
    }

    @Test(description = "Verify user is able to Add New Escalation"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void test_UserIsAble_TOAddNewEscalation(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to Add New Escalation");
        Allure.step("Validate user is able to Add New Escalation");
        manageEscalationComponent.test_UserIsAbleTOAddNewEscalation(rowData.get("workGroup"), rowData.get("taskType"), rowData.get("fieldName"), rowData.get("fieldValue"), rowData.get("emailTO"), rowData.get("emailCC"), rowData.get("Escalationtype"), rowData.get("hrs"), rowData.get("minute"));
        Allure.step("User is able to Add New Escalation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to Add New Escalation successfully");
    }

    @Test(description = " Verify Grid is appearing on Manage Escalation Screen and  under Operations we have two Action icon Edit and Delete"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testonManageEscalationScreen__underOperationswehavetwoActioniconEditandDelete(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Grid is appearing on Manage Escalation Screen and under Operations we have two Action icon Edit and Delete");
        Allure.step("Validate Grid is appearing on Manage Escalation Screen and  under Operations we have two Action icon Edit and Delete");
        manageEscalationComponent.testonManageEscalationScreen__underOperationswehavetwoActioniconEditandDelete();
        Allure.step("Grid is appearing on Manage Escalation Screen and under Operations we have two Action icon Edit and Delete", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Grid is appearing on Manage Escalation Screen and under Operations we have two Action icon Edit and Delete");
    }

    @Test(description = " Verify User navigates to Edit Escalation Matrix and Update Escalation successfully"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testusernavigatesto_EditEscalationMatrixscreen(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user navigates to Edit Escalation Matrix screen.");
        Allure.step("Validate user navigates to Edit Escalation Matrix screen.");
        manageEscalationComponent.test_UserNavigatesTo_EditEscalationMatrixScreen_andUpdateEscalationSuccessfully(rowData.get("emailTO"), rowData.get("updatedEmail"), rowData.get("updatedCC"), rowData.get("updatedTaskType"));
        Allure.step("User navigates to Edit Escalation Matrix and Update Escalation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User navigates to Edit Escalation Matrix and Update Escalation successfully");
    }

    @Test(description = " Verify updated details are displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testusernavigatesto_EditEscalationMatrixscreen")
    public void testUserIsabletoSeeUpdatedData(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify updated details are displayed.");
        Allure.step("Verify updated details are displayed");
        manageEscalationComponent.testupdatedDetails(rowData.get("updatedEmail"));
        Allure.step("updated details are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "updated details are displayed successfully");
    }

    @Test(description = "Verify User is able to Delete Escalation successfully"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "test_UserIsAble_TOAddNewEscalation")
    public void test_UserCIsableToDeleteEscalationTrigger(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to Delete Escalation successfully");
        Allure.step("Validate User is able to Delete Escalation successfully");
        manageEscalationComponent.testTheDeleteFunctionality_OnManageEscalationScreen(rowData.get("updatedEmail"));
        Allure.step("User is able to Delete Escalation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to Delete Escalation successfully");
    }

    @Test(description = "confirm Delete Escalation Trigger"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testconfirmDeleteEscalationTrigger(Map<String, String> rowData) {

        ManageEscalationComponent manageEscalationComponent = new ManageEscalationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Delete Escalation Trigger");
        Allure.step("Validate Delete Escalation Trigger");
        manageEscalationComponent.confirmDeleteEscalationTrigger(rowData.get("updatedEmail"));
        Allure.step("confirm Delete Escalation Trigger. Successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "confirm Delete Escalation Trigger. Successfully");
    }
}