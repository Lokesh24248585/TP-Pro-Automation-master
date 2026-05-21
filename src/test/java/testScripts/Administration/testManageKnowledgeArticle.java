package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.ManageKnowledgeArticlesTestComponents;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testManageKnowledgeArticle extends SeleniumTestManager {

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

    @Test(description = "Validate Manage Knowledge Base link"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testManageArticle__validateManageKnowledgeBase(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Manage Knowledge Base link");
        Allure.step("Validate Manage Knowledge Base link");
        manageKnowledgeArticlesTestComponents.clickOnAdministration();
        manageKnowledgeArticlesTestComponents.clickOnManageKnowledgeBase();
        Allure.step("User is able to access manage knowledge base link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to access manage knowledge base link");
    }

    @Test(description = "Validate Manage Knowledge Article link"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2)
    public void testManageArticle__validateManageKnowledgeArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Manage Knowledge Article link");
        Allure.step("Validate Manage Knowledge Article link");
        manageKnowledgeArticlesTestComponents.clickOnManangeKnowledgeArticle();
        Allure.step("User is able to access manage knowledge Article link", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to access manage knowledge Article link");
    }

    @Test(description = "Validate number of publish button displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3)
    public void testManageArticle__validateNoOfPublishButton(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate number of publish button displaying");
        Allure.step("Validate number of publish button displaying");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishButton());
        Allure.step(" number of publish button displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, " number of publish button displaying");
    }

    @Test(description = "Validate Publish button displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4)
    public void testManageArticle__validatePublishButton(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Publish button displaying");
        Allure.step("Validate Publish button displaying");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishButtonInTable());
        Allure.step(" Publish button displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, " Publish button displaying");
    }

    @Test(description = "Validate Delete button displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5)
    public void testManageArticle__validateDeleteButton(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Delete button displaying");
        Allure.step("Validate Delete button displaying");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDeleteButtonInTable());
        Allure.step(" Delete button displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, " Delete button displaying");
    }

    @Test(description = "Validate table is displaying or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6)
    public void testManageArticle__validateCreatedWorkGroupIsDisplayedInCreateTask(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate table is displaying or not");
        Allure.step("Validate table is displaying or not");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDataInTableView());
        Allure.step("Table is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Table is displaying");
    }

    @Test(description = "Validate Edit button displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7)
    public void testManageArticle__validateEditButtonInTable(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Edit button displaying");
        Allure.step("Validate Edit button displaying");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateEditButtonInTable());
        Allure.step(" Edit button displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, " Edit button displaying");
    }

    @Test(description = "Validate Publish button will not display when Publish status is Yes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8)
    public void testManageArticle__validatePublishButtonDisplayingInYes(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Publish button will not display when Publish status is Yes");
        Allure.step("Validate Publish button will not display when Publish status is Yes");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishIconVisiblility());
        Allure.step(" Publish button is not displaying when Publish status is Yes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Publish button is not displaying when Publish status is Yes");
    }

    @Test(description = "Validate Publish button will display when Publish status is N0"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9)
    public void testManageArticle__validatePublishButtonDisplayingInNo(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Publish button will display when Publish status is NO");
        Allure.step("Validate Publish button will display when Publish status is NO");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishIconVisiblilityNo());
        Allure.step(" Publish button is not displaying when Publish status is NO", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Publish button is displaying when Publish status is NO");
    }

    @Test(description = "Validate Add New Article Button displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10)
    public void testManageArticle__validateAddNewArticleButton(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Add New Article Button displaying");
        Allure.step("Validate Add New Article Button displaying");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateAddNewArticleButton());
        Allure.step("Add New Article Button displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Add New Article Button displaying");
    }

    @Test(description = "Validate User is on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11)
    public void testManageArticle__validateUserOnAddArticleScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is on Add New Article Screen");
        Allure.step("Validate User is on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateUserIsOnAddArticleScreen());
        Allure.step("User is on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is on Add New Article Screen");
    }

    @Test(description = "Validate Title field on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12)
    public void testManageArticle__validateTitleFieldOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Title field on Add New Article Screen");
        Allure.step("Validate Title field on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateTitleFieldOnAddNewScreen());
        Allure.step("Displaying Title field on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Displaying Title field on Add New Article Screen");
    }

    @Test(description = "Validate workgroup dropdown on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13)
    public void testManageArticle__validateWorkgrpFieldOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate workgroup dropdown on Add New Article Screen");
        Allure.step("Validate workgroup dropdown on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateWorkgrpFieldOnAddNewScreen());
        Allure.step("Displaying workgroup dropdown on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Displaying workgroup dropdown on Add New Article Screen");
    }

    @Test(description = "Validate tasktype dropdown on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14)
    public void testManageArticle__validateTasktypeFieldOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate tasktype dropdown on Add New Article Screen");
        Allure.step("Validate tasktype dropdown on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateTasktypeFieldOnAddNewScreen());
        Allure.step("Displaying tasktype dropdown on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Displaying tasktype dropdown on Add New Article Screen");
    }

    @Test(description = "Validate Language dropdown on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15)
    public void testManageArticle__validateLanguageFieldOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Language dropdown on Add New Article Screen");
        Allure.step("Validate Language dropdown on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateLanguageFieldOnAddNewScreen());
        Allure.step("Displaying Language dropdown on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Displaying Language dropdown on Add New Article Screen");
    }

    @Test(description = "Validate Description field on Add New Article Screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16)
    public void testManageArticle__validateDescriptionFieldOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Description field on Add New Article Screen");
        Allure.step("Validate Description field on Add New Article Screen");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDescriptionFieldOnAddNewScreen());
        Allure.step("Displaying Description field on Add New Article Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Displaying Description field on Add New Article Screen");
    }

    @Test(description = "Validate Create button is displaying on Add New screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17)
    public void testManageArticle__validateCreateButtonOnAddNewScreen(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateCreateButtonOnAddNewScreen());
        Allure.step("Create button is displaying on Add New screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Create button is displaying on Add New screen");
    }

    @Test(description = "Validate User is able to create new Article or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18)
    public void testManageArticle__CreateNewArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to create new Article");
        Allure.step("Validate User is able to create new Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateCreateKnowledgeArticle("test", "AIE - AI Email Extraction", "Full Formatting", "test"));
        Allure.step(" User is able to create new Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create new Article");
    }

    @Test(description = "Validate User is able to see new Article in table or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19)
    public void testManageArticle__validateNewArticleDisplayingInTable(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to see new Article in table or not");
        Allure.step("Validate User is able to see new Article in table or not");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateNewArticleDisplayingInTable());
        Allure.step(" User is able to see new Article in table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see new Article in table");
    }

    @Test(description = "Validate User able to see Publish Button For New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20)
    public void testManageArticle__validatePublishButtonForNewArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see Publish Button For New Article");
        Allure.step("Validate User able to see Publish Button For New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishButtonForNewArticle());
        Allure.step("User able to see Publish Button For New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see Publish Button For New Article");
    }

    @Test(description = "Validate User able to see Edit Button For New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21)
    public void testManageArticle__validateEditButtonForNewArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see Edit Button For New Article");
        Allure.step("Validate User able to see Edit Button For New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateEditButtonForNewArticle());
        Allure.step("User able to see Edit Button For New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see Edit Button For New Article");
    }

    @Test(description = "Validate User able to Edit Button New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22)
    public void testManageArticle__validateEditKnowledgeArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to Edit Button New Article");
        Allure.step("Validate User able to Edit Button New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateEditKnowledgeArticle());
        Allure.step("User able to Edit Button New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to Edit Button New Article");
    }

    @Test(description = "Validate User able to see updated article Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23)
    public void testManageArticle__validateArticleEdited(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see updated article Article");
        Allure.step("Validate User able to see updated article Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateArticleEdited());
        Allure.step("User able to see updated article Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see updated article Article");
    }

    @Test(description = "Validate User able to see Publish status as NO For New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 24)
    public void testManageArticle__validatePublishStatusForNewArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see Publish status as NO For New Article");
        Allure.step("Validate User able to see Publish status as NO For New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishStatusForNewArticle());
        Allure.step("User able to see Publish status as NO For New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see Publish status as NO For New Article");
    }

    @Test(description = "Validate User able to see Publish status as Yes for Published New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 25)
    public void testManageArticle__validatePublishStatusForNewArticleWhenPublished(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see Publish status as Yes for Published New Article");
        Allure.step("Validate User able to see Publish status as Yes for Published New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishStatusForNewArticleWhenPublished());
        Allure.step("User able to see Publish status as Yes for Published New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see Publish status as Yes for Published New Article");
    }

    @Test(description = "Validate User able to see Publish status as Yes for Published New Article"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 26)
    public void testManageArticle__validatePublishButtonNoDisplayForYes(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User able to see Publish status as Yes for Published New Article");
        Allure.step("Validate User able to see Publish status as Yes for Published New Article");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validatePublishButtonNoDisplayForYes());
        Allure.step("User able to see Publish status as Yes for Published New Article", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User able to see Publish status as Yes for Published New Article");
    }

    @Test(description = "Validate User not able to see Edit button fot status as Yes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 27)
    public void testManageArticle__validateEditButtonNoDisplayForYes(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User not able to see Edit button fot status as Yes");
        Allure.step("Validate User not able to see Edit button fot status as Yes");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateEditButtonNoDisplayForYes());
        Allure.step("User not able to see Edit button fot status as Yes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User not able to see Edit button fot status as Yes");
    }


    @Test(description = "Validate popup should display when click on delete article button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 28)
    public void testManageArticle__validateDeleteArticlePopup(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate popup should display when click on delete article button");
        Allure.step("Validate popup should display when click on delete article button");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDeleteArticlePopup());
        Allure.step("popup is displaying when click on delete article button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "popup is displaying when click on delete article button");
    }

    @Test(description = "Validate User is able to see Article when not deleted"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 29)
    public void testManageArticle__validateDeleteCancelingArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to see Article when not deleted");
        Allure.step("Validate User is able to see Article when not deleted");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDeleteCanceling());
        Allure.step("User is able to see Article when not deleted", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see Article when not deleted");
    }

    @Test(description = "Validate User is not able to see Article when deleted"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 30)
    public void testManageArticle__validateDeletedArticle(Map<String, String> rowData) {

        ManageKnowledgeArticlesTestComponents manageKnowledgeArticlesTestComponents = new ManageKnowledgeArticlesTestComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is not able to see Article when deleted");
        Allure.step("Validate User is not able to see Article when deleted");
        TestUtility.validateIfTrue(manageKnowledgeArticlesTestComponents.validateDeletedArticle());
        Allure.step("Validate User is not able to see Article when deleted", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Validate User is not able to see Article when deleted");
    }
}