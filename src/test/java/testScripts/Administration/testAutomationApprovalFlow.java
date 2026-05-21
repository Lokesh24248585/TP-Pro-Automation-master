package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.AutomationApprovalComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAutomationApprovalFlow extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to navigate to Manage Approval Matrix screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAutomationApprovalFlow__navigateToManageApprovalMatrix(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Manage Approval Matrix screen");
        Allure.step("Verify user is able to navigate to Manage Approval Matrix screen");
        autComponent.navigateToManageApprovalMatrix();
        Allure.step("user is able to navigate to Manage Approval Matrix screen successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to Manage Approval Matrix screen successfully");
    }

    @Test(description = "Validate contents of Manage Approval Matrix screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testAutomationApprovalFlow__validateContents(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate contents of Manage Approval Matrix screen");
        Allure.step("Validate contents of Manage Approval Matrix screen");
        autComponent.validateContents();
        Allure.step("The contents of Manage Approval Matrix screen successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The contents of Manage Approval Matrix screen successfully");
    }

    @Test(description = "Verify user is able to add L1 Approval Matrix for particular Workgroup from Add Approval Matrix Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAutomationApprovalFlow__validateContents")
    public void testAutomationApprovalFlow__addL1ApprovalMatrix(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add L1 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        Allure.step("Verify user is able to add L1 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        autComponent.addL1Approval(rowData.get("Workgroup"), rowData.get("Approver1"), rowData.get("Approver2"), rowData.get("Approver3"), rowData.get("msgCreated"), rowData.get("msgDelete"));
        Allure.step("user is able to add L1 Approval Matrix for particular Workgroup from Add Approval Matrix successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to add L1  Approval Matrix for particular Workgroup from Add Approval Matrix successfully");
    }

    @Test(description = "Verify user is able to add L1 & L2 Approval Matrix for particular Workgroup from Add Approval Matrix Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testAutomationApprovalFlow__validateContents")
    public void testAutomationApprovalFlow__addL12ApprovalMatrix(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add L1 & L2 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        Allure.step("Verify user is able to add L1 & L2 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        autComponent.addL12Approval(rowData.get("Workgroup"), rowData.get("Approver1"), rowData.get("Approver2"), rowData.get("Approver3"), rowData.get("msgCreated"), rowData.get("msgDelete"));
        Allure.step("user is able to add L1 & L2 Approval Matrix for particular Workgroup from Add Approval Matrix successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to add L1 & L2  Approval Matrix for particular Workgroup from Add Approval Matrix successfully");
    }

    @Test(description = "Verify user is able to add L1,L2 &L3 Approval Matrix for particular Workgroup from Add Approval Matrix Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testAutomationApprovalFlow__validateContents")
    public void testAutomationApprovalFlow__addL123ApprovalMatrix(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to add L1,L2 &L3 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        Allure.step("Verify user is able to add L1,L2 &L3 Approval Matrix for particular Workgroup from Add Approval Matrix Screen");
        autComponent.addL123Approval(rowData.get("Workgroup"), rowData.get("Approver1"), rowData.get("Approver2"), rowData.get("Approver3"), rowData.get("msgCreated"), rowData.get("msgDelete"));
        Allure.step("user is able to add L1,L2 &L3 Approval Matrix for particular Workgroup from Add Approval Matrix successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to add L1,L2 &L3  Approval Matrix for particular Workgroup from Add Approval Matrix successfully");
    }

    @Test(description = "Verify user is able to edit details from Approval Matrix Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testAutomationApprovalFlow__addL1ApprovalMatrix")
    public void testAutomationApprovalFlow__editApprovalMatrix(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit details from Approval Matrix Screen");
        Allure.step("Verify user is able to edit details from Approval Matrix Screen");
        autComponent.editApprovalMatrix(rowData.get("Approver1"), rowData.get("Approver3"), rowData.get("Approver2"), rowData.get("msgEdit"));
        Allure.step("User is able to edit details from Approval Matrix Screen successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit details from Approval Matrix Screen successfully");
    }

    @Test(description = "Verify edited details are displayed on Approval Matrix Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testAutomationApprovalFlow__editApprovalMatrix")
    public void testAutomationApprovalFlow__verifyUpdatedDetails(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify edited details are displayed on Approval Matrix Screen");
        Allure.step("Verify edited details are displayed on Approval Matrix Screen");
        autComponent.verifyUpdatedDetails(rowData.get("Approver1"), rowData.get("Approver2"), rowData.get("Approver3"));
        Allure.step("Edited details are displayed on Approval Matrix Screen successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Edited details are displayed on Approval Matrix Screen successfully");
    }

    @Test(description = "Verify user is able to create L1,L2 &L3 Approval Matrix for particular Workgroup with 2 Mandatory approvers and 1 Non Mandatory approver"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testAutomationApprovalFlow__validateContents")
    public void testAutomationApprovalFlow__createMatrixWithTwoMandatoryApprovers(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to create L1,L2 &L3 Approval Matrix for particular Workgroup with 2 Mandatory approvers and 1 Non Mandatory approver");
        Allure.step("Verify user is able to create L1,L2 &L3 Approval Matrix for particular Workgroup with 2 Mandatory approvers and 1 Non Mandatory approver");
        autComponent.createMatrixWithTwoMandatoryApprovers(rowData.get("Workgroup"), rowData.get("Approver1"), rowData.get("Approver2"), rowData.get("Approver3"), rowData.get("msgCreated"), rowData.get("msgDelete"));
        Allure.step("user is able to create L1,L2 &L3 Approval Matrix for particular Workgroup with 2 Mandatory approvers and 1 Non Mandatory approver successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create L1,L2 &L3 Approval Matrix for particular Workgroup with 2 Mandatory approvers and 1 Non Mandatory approver successfully");
    }

    @Test(description = "Verify the creation of new task"
            , enabled = true, priority = 9)
    public void testAutomationApprovalFlow__testCreateNewTask() {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the creation of new task");
        Allure.step("Verify the creation of new task");
        TestUtility.validateIfTrue(autComponent.testCreateNewTask());
        Allure.step("User is able to create the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create the new master contact successfully");

    }

    @Test(description = "Validate Approval Trigger Field is empty"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testAutomationApprovalFlow__testCreateNewTask")
    public void testAutomationApprovalFlow__validateApprovalTriggerField(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Approval Trigger Field is empty");
        Allure.step("Validate Approval Trigger Field is empty");
        autComponent.validateApprovalTriggerField();
        Allure.step("Approval Trigger Field is empty", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Approval Trigger Field is empty");
    }

    @Test(description = "Verify task is opened in edit mode"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testAutomationApprovalFlow__validateApprovalTriggerField")
    public void testAutomationApprovalFlow__openTaskInEditMode(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify task is opened in edit mode");
        Allure.step("Verify task is opened in edit mode");
        autComponent.editTask();
        Allure.step("Task is opened in edit mode successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task is opened in edit mode successfully");
    }

    @Test(description = "Validate Approval Trigger Field dropdown"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testAutomationApprovalFlow__openTaskInEditMode")
    public void testAutomationApprovalFlow__validateApprovalTriggerdropdown(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Approval Trigger Field dropdown");
        Allure.step("Validate Approval Trigger Field dropdown");
        autComponent.validateApprovalTriggerdropdown();
        Allure.step("Approval Trigger Field dropdown is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Approval Trigger Field is displayed successfully");
    }

    @Test(description = "Verify task opened in read only mode after updating approval trigger"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testAutomationApprovalFlow__validateApprovalTriggerdropdown")
    public void testAutomationApprovalFlow__verifyApprovalTriggerSelected(Map<String, String> rowData) {

        AutomationApprovalComponent autComponent = new AutomationApprovalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify task opened in read only mode after updating approval trigger");
        Allure.step("Verify task opened in read only mode after updating approval trigger");
        autComponent.verifyApprovalTriggerSelected(rowData.get("Approval"), rowData.get("msgEditTask"));
        Allure.step("task opened in read only mode after updating approval trigger successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "task opened in read only mode after updating approval trigger successfully");
    }
}