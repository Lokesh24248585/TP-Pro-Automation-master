package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.ManageKnowledgeArticlesTestComponents;
import testcomponents.tpproRoadMap.CustomerPortalComponent;
import testcomponents.tpproRoadMap.UserProvisionComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testKBCustomerPortalWTT extends SeleniumTestManager {

    TestUtility tu;

    @Test(description = "Validate user is on Login page of customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testKBCustomerPortalWTT__validate_customPortalLoginPage(Map<String, String> rowData) throws InterruptedException {

        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        tu = new TestUtility();
        extentTest.log(Status.INFO, "Validate user is on Login page of customer Portal");
        Allure.step("Validate user is on Login page of customer Portal");
        cpComponent.testLoginPage(props.getProperty("CustomerPortalUrl"));
        cpComponent.enterLoginCredentials(rowData.get("Email1"), rowData.get("Password1"));
        cpComponent.testLogin();
        Allure.step("Login page of customer Portal is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Login page of customer Portal is displayed successfully");
    }

    @Test(description = "Validate user is on Login page of customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, groups = "LoggedIn")
    public void testKBCustomerPortalWTT__validate_SSOLoginPage(Map<String, String> rowData) throws InterruptedException {

        tu.openNewTab();
        tu.switchNewTab();
        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to Login page through System account");
        Allure.step("Verify user is able to navigate to Login page through System account");
        upComponent.testOpenApp(props.getProperty("TPProUrlStaging"));
        upComponent.testLoginScreen();
        upComponent.testSSOLogin(rowData.get("MFAUser"), rowData.get("MFAPassword"), rowData.get("MFAEmail"), rowData.get("Role"));
        Allure.step("TP Pro Login page is displayed successfully through System account", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro Login page is displayed successfully through System account");
    }

    @Test(description = "validate user is able to Knowledge Base Article", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testKBCustomerPortalWTT__validateCreateNewKnowledgeArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to Create New Knowledge Base Article");
        Allure.step("validate user is able to Create New Knowledge Base Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateCreateNewKnowledgeArticle("test", "AIE - AI Email Extraction", "Full Formatting", "test"));
        Allure.step("user is able to Create New Knowledge Base Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to Create New Knowledge Base Article");
    }

    @Test(description = "validate Knowledge Base Menu In Customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testKBCustomerPortalWTT__validateKnowledgeBaseMenuInCustomerPortal(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Knowledge Base Menu In Customer Portal");
        Allure.step("validate Knowledge Base Menu In Customer Portal");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.validateKnowledgeBaseMenu());
        Allure.step("Knowledge Base Menu is displaying In Customer Portal", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Knowledge Base Menu is displaying In Customer Portal");
    }

    @Test(description = "Validate user is on Knowledge Base In Customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testKBCustomerPortalWTT__validateKnowledgeBasePageInCustomerPortal(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is on Knowledge Base In Customer Portal");
        Allure.step("Validate user is on Knowledge Base In Customer Portal");
        tu.switchOldTab();
        cpComponent.clickOnKnowledgeBase();
        TestUtility.validateIfTrue(cpComponent.validateKnowledgeBasePage());
        Allure.step("User is on Knowledge Base In Customer Portal", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is on Knowledge Base In Customer Portal");
    }

    @Test(description = "validate user is able to see All Articles Section In Customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testKBCustomerPortalWTT__validateAllArticlesSectionInCustomerPortal(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate user is able to see All Articles Section In Customer Portal");
        Allure.step("validate user is able to see All Articles Section In Customer Portal");
        TestUtility.validateIfTrue(cpComponent.validateAllArticlesSection());
        Allure.step("User is able to see All Articles Section In Customer Portal", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see All Articles Section In Customer Portal");
    }

    @Test(description = "Validate User is able to see Recent Articles Section In Customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testKBCustomerPortalWTT__validateRecentArticlesSectionInCustomerPortal(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to see Recent Articles Section In Customer Portal");
        Allure.step("Validate User is able to see Recent Articles Section In Customer Portal");
        TestUtility.validateIfTrue(cpComponent.validateRecentArticlesSection());
        Allure.step("User is able to see Recent Articles Section In Customer Portal", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Recent Articles Section In Customer Portal");
    }

    @Test(description = "Validate User is able to see Workgroup dropdown In Customer Portal", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testKBCustomerPortalWTT__validateWorkGroupDropDownInKBCustomerPortal(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to see Workgroup dropdown In Customer Portal");
        Allure.step("Validate User is able to see Workgroup dropdown In Customer Portal");
        TestUtility.validateIfTrue(cpComponent.validateWorkGroupDropDown());
        Allure.step("User is able to see Workgroup dropdown In Customer Portal", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Workgroup dropdown In Customer Portal");
    }

    @Test(description = "validate Article created in tppro article name is displaying In Recent Article Section", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testKBCustomerPortalWTT__validateArticleNameInRecentArticleSection(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Article created in tppro article name is displaying In Recent Article Section");
        Allure.step("validate Article created in tppro article name is displaying In Recent Article Section");
        TestUtility.validateIfTrue(cpComponent.validateArticleNameInRecentArticleSection(ManageKnowledgeArticlesTestComponents.newTitle));
        Allure.step("Article created in tppro article name is displaying In Recent Article Section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Article created in tppro article name is displaying In Recent Article Section");
    }

    @Test(description = "validate Article created in tppro article name is displaying In All Article Section", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9)
    public void testKBCustomerPortalWTT__validateArticleNameInAllArticleSection(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "validate Article created in tppro article name is displaying In All Article Section");
        Allure.step("validate Article created in tppro article name is displaying In All Article Section");
        TestUtility.validateIfTrue(cpComponent.validateArticleNameInAllArticleSection(ManageKnowledgeArticlesTestComponents.newTitle));
        Allure.step("Article created in tppro article name is displaying In All Article Section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Article created in tppro article name is displaying In All Article Section");
    }

    @Test(description = "Validate deleting article in tppro", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10)
    public void testKBCustomerPortalWTT__validateDeleteNewKnowledgeArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate deleting article in tppro");
        Allure.step("Validate deleting article in tppro");
        tu.switchNewTab();
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDeletingArticle(ManageKnowledgeArticlesTestComponents.newTitle));
        Allure.step("Article is deleted in tppro", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Article is deleted in tppro");
    }

    @Test(description = "Validate Article deleting in tppro article name is not displaying In All Article Section", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testKBCustomerPortalWTT__validateArticleNameInAllArticleSectionAfterDeletion(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Article deleting in tppro article name is not displaying In All Article Section");
        Allure.step("Validate Article deleting in tppro article name is not displaying In All Article Section");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.validateArticleNameInAllArticleSectionAfterDeletion(ManageKnowledgeArticlesTestComponents.newTitle));
        Allure.step("Article deleting in tppro article name is not displaying In All Article Section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Article deleting in tppro article name is not displaying In All Article Section");
    }

    @Test(description = "Validate Article deleting in tppro article name is not displaying In Recent Article Section", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12)
    public void testKBCustomerPortalWTT__validateArticleNameInRecentArticleSectionAfterDeletion(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        CustomerPortalComponent cpComponent = new CustomerPortalComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Article deleting in tppro article name is not displaying In Recent Article Section");
        Allure.step("Validate Article deleting in tppro article name is not displaying In Recent Article Section");
        tu.switchOldTab();
        TestUtility.validateIfTrue(cpComponent.validateArticleNameInRecentArticleSectionAfterDeletion(ManageKnowledgeArticlesTestComponents.newTitle));
        cpComponent.validatebtnLogout();
        cpComponent.testLogout();
        Allure.step("Article deleting in tppro article name is not displaying In Recent Article Section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Article deleting in tppro article name is not displaying In Recent Article Section");
    }
}