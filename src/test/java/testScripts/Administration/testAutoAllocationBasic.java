package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.AutoAllocationComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAutoAllocationBasic extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        System.out.println(rowData.get("UserName") + rowData.get("Password"));
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate autoallocation link",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1)
    public void testAutoAllocationBasic__valiadateAutoAllocationLink(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate autoallocation link");
        Allure.step("Validate autoallocation link");
        autoAllocationComponent.clickOnAdministration();
        autoAllocationComponent.clickOnAutoAllocation();
        Allure.step("User is able to click on autoallocation link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to click on autoallocation link");
    }

    @Test(description = "Valiadate user is on AutoAllocation Page",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testAutoAllocationBasic__valiadateUserIsOnAutoAllocationPage(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Valiadate user is on AutoAllocation Page");
        Allure.step("Valiadate user is on AutoAllocation Page");
        TestUtility.validateIfTrue(autoAllocationComponent.validateUserOnAutoAllocationPage());
        Allure.step("User is on AutoAllocation Page", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is on AutoAllocation Page");
    }

    @Test(description = "valiadate Auto Allocation Button is Displaying",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testAutoAllocationBasic__valiadateAutoAllocationButtonDisplaying(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "valiadate Auto Allocation Button is Displaying");
        Allure.step("valiadate Auto Allocation Button is Displaying");
        TestUtility.validateIfTrue(autoAllocationComponent.validateCreateNewAutoAllocationButton());
        Allure.step("User is able to see add new Auto Allocation Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see add new Auto Allocation Button");
    }

    @Test(description = "Validate Add Edit AutoAllocation Section",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testAutoAllocationBasic__validateAutoAllocationPopupOpened(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Add Edit AutoAllocation Section");
        Allure.step("Validate Add Edit AutoAllocation Section");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAddEditAutoAllocationSection());
        Allure.step("Add Edit AutoAllocation Section is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Add Edit AutoAllocation Section is displaying");
    }

    @Test(description = "validate user is able to Create New AutoAllocation Rule",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testAutoAllocationBasic__validateCreationNewRuleAA(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New AutoAllocation Rule");
        Allure.step("validate user is able to Create New AutoAllocation Rule");
        TestUtility.validateIfTrue(autoAllocationComponent.createNewAutoAllocationRule(rowData.get("workgroup"), rowData.get("aa_category"), rowData.get("aa_assignee"), rowData.get("aa_email")));
        Allure.step("user is able to Create New AutoAllocation Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New AutoAllocation Rule");
    }

    @Test(description = "validate Auto Allocation Rule Creation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testAutoAllocationBasic__validateAutoAllocationRuleCreated(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Auto Allocation Rule Creation");
        Allure.step("validate Auto Allocation Rule Creation");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAutoAllocationRuleCreated());
        Allure.step("User is able to create Auto Allocation Rule successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create Auto Allocation Rule successfully");
    }

    @Test(description = "validate Created Rule Type",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testAutoAllocationBasic__validateCreatedRuleType(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Created Rule Type");
        Allure.step("validate Created Rule Type");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAutoAllocationRuleType());
        Allure.step("User is able to create validate Created Rule Type", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create validate Created Rule Type");
    }

    @Test(description = "validate Content",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testAutoAllocationBasic__validateContent(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Content");
        Allure.step("validate Content");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEmailInContent());
        Allure.step("User is able to validate Content successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Content successfully");
    }

    @Test(description = "validation Edit Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9)
    public void testAutoAllocationBasic__validateEditButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validation Edit Button is Showing");
        Allure.step("validation Edit Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEditButton());
        Allure.step("User is able to validate Showing Edit Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Showing Edit Button");
    }

    @Test(description = "validate Disable Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10)
    public void testAutoAllocationBasic__validateDisabledButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Disable Button is Showing");
        Allure.step("validate Disable Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDisableButton());
        Allure.step("User is able to validate Showing Disable Button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Showing Disable Button");
    }

    @Test(description = "validate Delete Button is Showing",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testAutoAllocationBasic__validateDeleteButtonShowing(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Delete Button is Showing");
        Allure.step("validate Delete Button is Showing");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDeleteButton());
        Allure.step("User is able to see Delete Button is Showing", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Delete Button is Showing");
    }

    @Test(description = "validation Edit Rule By Criteria email Subject line",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19)
    public void testAutoAllocationBasic__validateEditRuleByCategorySubject(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validation Edit Rule By Criteria email Subject line");
        Allure.step("validation Edit Rule By Criteria email Subject line");
        TestUtility.validateIfTrue(autoAllocationComponent.editAutoAllocationRuleByCriteria(rowData.get("aa_emailSubject"), "By Text (Subject Line)"));
        Allure.step("User is able to  Edit Rule By Criteria email Subject line", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit  Rule By Criteria email Subject line");
    }

    @Test(description = "validate Content",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testAutoAllocationBasic__validateContentEditingCategory(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Content");
        Allure.step("validate Content");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAAContent());
        Allure.step("User is able to validate Content successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Content successfully");
    }

    @Test(description = "validation Edit Rule By Criteria email Subject line",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19)
    public void testAutoAllocationBasic__validateEditRuleByCategoryBody(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validation Edit Rule By Criteria email Subject line");
        Allure.step("validation Edit Rule By Criteria email Subject line");
        TestUtility.validateIfTrue(autoAllocationComponent.editAutoAllocationRuleByCriteria(rowData.get("aa_emailBody"), "By Text (Mail Body)"));
        Allure.step("User is able to  Edit Rule By Criteria email Subject line", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit  Rule By Criteria email Subject line");
    }

    @Test(description = "validate Content",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testAutoAllocationBasic__validateContentEditingCategoryMailBody(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Content");
        Allure.step("validate Content");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAAContent());
        Allure.step("User is able to validate Content successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to validate Content successfully");
    }

    @Test(description = "Verify the create button functionality in Autoallocation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27)
    public void testAutoAllocationBasic__validateEditByNewAssignee(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the create button functionality in Autoallocation");
        Allure.step("Verify the create button functionality in Autoallocation");
        TestUtility.validateIfTrue(autoAllocationComponent.editAutoAllocationRuleByAssignee(rowData.get("assignee2")));
        Allure.step("User is able to create data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create data from Auto Allocation successfully");
    }

    @Test(description = "validate Assignee Name In Task Auto Allocation By email body",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 29)
    public void testAutoAllocationBasic__validateAssigneeNameInTaskAutoAllocationByDescAssignee(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Assignee Name In Task Auto Allocation By email body");
        Allure.step("validate Assignee Name In Task Auto Allocation By email body");
        TestUtility.validateIfTrue(autoAllocationComponent.validateAssigneeNameAA(rowData.get("assignee2")));
        Allure.step("Assignee Name In Task Auto Allocation By email body", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Assignee Name In Task Auto Allocation By email body");
    }

    @Test(description = "Verfiy Auto Allocation rule disable is working",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 33)
    public void testAutoAllocationBasic__validateAutoAllocationDisableRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verfiy Auto Allocation rule disable is working");
        Allure.step("Verfiy Auto Allocation rule disable is working");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDisableRulePopup());
        Allure.step("Auto Allocation rule disable is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Auto Allocation rule disable is working");
    }

    @Test(description = "Validate Auto Allocation rule is disabled",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 34)
    public void testAutoAllocationBasic__validateAutoAllocationvalidateRuleDisabledPopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Auto Allocation rule is disabled");
        Allure.step("Validate Auto Allocation rule is disabled");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDisabledPopup());
        Allure.step("Auto Allocation rule is disabled", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Auto Allocation rule is disabled");
    }

    @Test(description = "Validate Auto Allocation rule is disabled",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 35)
    public void testAutoAllocationBasic__validateAutoAllocationvalidateRuleDisabled(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Auto Allocation rule is disabled");
        Allure.step("Validate Auto Allocation rule is disabled");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDisabled());
        Allure.step("Auto Allocation rule is disabled", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Auto Allocation rule is disabled");
    }

    @Test(description = "Validate Auto Allocation rule is disabled user is able to Enable",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 36)
    public void testAutoAllocationBasic__validateAutoAllocationvalidateEnableRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Auto Allocation rule is disabled user is able to Enable");
        Allure.step("Validate Auto Allocation rule is disabled user is able to Enable");
        TestUtility.validateIfTrue(autoAllocationComponent.validateEnableRulePopup());
        TestUtility.validateIfTrue(autoAllocationComponent.validateEnabledRulePopup());

        Allure.step("Auto Allocation rule is disabled user is able to Enable", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Auto Allocation rule is disabled user is able to Enable");
    }

    @Test(description = "Validate Auto Allocation rule user is able to Delete",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 37)
    public void testAutoAllocationBasic__validateAutoAllocationvalidateDeleteRulePopup(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Auto Allocation rule user is able to Delete");
        Allure.step("Validate Auto Allocation rule user is able to Delete");
        TestUtility.validateIfTrue(autoAllocationComponent.validateDeleteRulePopup());
        Allure.step("User is able to delete popup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete popup");
    }

    @Test(description = "Validate Auto Allocation rule user is able to Delete",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 38)
    public void testAutoAllocationBasic__validateAutoAllocationvalidateRuleDeleted(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Auto Allocation rule user is able to Delete");
        Allure.step("Validate Auto Allocation rule user is able to Delete");
        TestUtility.validateIfTrue(autoAllocationComponent.validateRuleDeleted());
        Allure.step("User is able to delete the Rule", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete the Rule");
    }
}