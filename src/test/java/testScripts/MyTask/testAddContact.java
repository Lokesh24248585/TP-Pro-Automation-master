package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.AddContactComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAddContact extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn", "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "MyTask_TC205_Verify the creation of new Master contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Sanity", "Regression"})
    public void testAddContact__test_verify_creation_of_master_contact(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC205_Verify the creation of new Master contact");
        Allure.step("MyTask_TC205_Verify the creation of new Master contact");
        TestUtility.validateIfTrue(findTaskComponent.getFirstTask());
        TestUtility.validateIfTrue(contactComponent.createMasterContact(rowData.get("Suffix"), rowData.get("FirstName"), rowData.get("MiddleName"), rowData.get("LastName"), rowData.get("Company"), rowData.get("Workgroup"), rowData.get("Email"), rowData.get("BusinessPhone"), rowData.get("BusinessFax"), rowData.get("HomePhone"), rowData.get("Mobile"), rowData.get("msgMasterContactCreated"), rowData.get("msgMasterContactDelete")));
        Allure.step("MyTask_TC205_User is able to create the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC205_User is able to create the new master contact successfully");
    }

    @Test(description = "MyTask_TC206_Verify whether the created Master contact comes under suggestions on Task summary screen for same workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testAddContact__test_verify_creation_of_master_contact",groups = {"Regression"})
    public void testAddContact__test_verify_suggestion_box_in_find_tasks_for_same_workgroup(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC206_Verify whether the created Master contact comes under suggestions on Task summary screen for same workgroup");
        Allure.step("MyTask_TC206_Verify whether the created Master contact comes under suggestions on Task summary screen for same workgroup");
        TestUtility.validateIfTrue(contactComponent.suggestionDisplayForSameWorkgroup(rowData.get("Email")));
        Allure.step("MyTask_TC206The created Master contact comes under suggestions on Task summary screen for same workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC206_The created Master contact comes under suggestions on Task summary screen for same workgroup successfully");
    }

    @Test(description = "MyTask_TC208_Verify whether the non created Master contact comes under suggestions on Task summary screen for same workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_suggestion_box_in_find_tasks_for_non_existing_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC208_Verify whether the non created Master contact comes under suggestions on Task summary screen for same workgroup");
        Allure.step("MyTask_TC208_Verify whether the non created Master contact comes under suggestions on Task summary screen for same workgroup");
        TestUtility.validateIfTrue(contactComponent.suggestionEmailDisplayForNonCreatedContact(rowData.get("NonCreatedEmail")));
        Allure.step("MyTask_TC208_The non created Master contact comes under suggestions on Task summary screen for same workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC208_The non created Master contact comes under suggestions on Task summary screen for same workgroup successfully");
    }

    @Test(description = "MyTask_TC209_Verify the edit of new Master contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAddContact__test_verify_creation_of_master_contact",groups = {"Regression"})
    public void testAddContact__test_verify_edit_of_master_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC209_Verify the edit of new Master contact");
        Allure.step("MyTask_TC209_Verify the edit of new Master contact");
        TestUtility.validateIfTrue(contactComponent.editMasterContact(rowData.get("Email"), rowData.get("EditCompany"), rowData.get("UpdatedEmail"), rowData.get("EditBusinessPhone"), rowData.get("msgMasterContactUpdated")));
        Allure.step("MyTask_TC209_User is able to edit the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC209_User is able to edit the new master contact successfully");
    }

    @Test(description = "MyTask_TC210_Verify the delete of new Master contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_delete_of_master_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC210_Verify the delete of new Master contact");
        Allure.step("MyTask_TC210_Verify the delete of new Master contact");
        TestUtility.validateIfTrue(contactComponent.deleteMasterContact(rowData.get("UpdatedEmail"), rowData.get("msgMasterContactDelete")));
        Allure.step("MyTask_TC210_User is able to delete the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC210_User is able to delete the new master contact successfully");
    }

    @Test(description = "MyTask_TC211_Verify whether the user is able to download the Master Contact in Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_export_excel_on_master_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);

        extentTest.log(Status.INFO, "MyTask_TC211_Verify whether the user is able to download the Master Contact in Excel");
        Allure.step("MyTask_TC211_Verify whether the user is able to download the Master Contact in Excel");
        TestUtility.validateIfTrue(contactComponent.verifyExportExcelMasterContact());
        Allure.step("MyTask_TC211_User is able to download the excel of master contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC211_User is able to download the excel master contact");
    }

    @Test(description = "MyTask_TC212_Verify the functionality of search in Master Contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testAddContact__test_verify_edit_of_master_contact",groups = {"Regression"})
    public void testAddContact__test_verify_search_functionality_in_master_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC212_Verify the functionality of search in Master Contact");
        Allure.step("MyTask_TC212_Verify the functionality of search in Master Contact");
        TestUtility.validateIfTrue(contactComponent.searchFunctionality(rowData.get("UpdatedEmail")));
        Allure.step("MyTask_TC212_user is able to search the required Master Contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC212_user is able to search the required Master Contact");
    }

    @Test(description = "MyTask_TC213_Verify the Columns displayed in Master Contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_columns_displayed_in_grid_view(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC213_Verify the Columns displayed in Master Contact");
        Allure.step("MyTask_TC213_Verify the Columns displayed in Master Contact");
        TestUtility.validateIfTrue(contactComponent.validateColumnsInMasterContact());
        Allure.step("MyTask_TC213_Columns are displayed Master Contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC213_Columns are displayed Master Contact successfully");
    }

    @Test(description = "MyTask_TC214_Verify the mandatory fields empty error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_mandatory_fields_empty(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC214_Verify the mandatory fields empty error message");
        Allure.step("MyTask_TC214_Verify the mandatory fields empty error message");
        TestUtility.validateIfTrue(contactComponent.mandatoryMasterContactFields());
        Allure.step("MyTask_TC214_user is able to search the required Master Contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC214_user is able to search the required Master Contact");
    }

    @Test(description = "MyTask_TC215_Verify the creation of new Personal contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" , groups = {"Sanity", "Regression"})
    public void testAddContact__test_verify_creation_of_Personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC215_Verify the creation of new Personal contact");
        Allure.step("MyTask_TC215_Verify the creation of new Personal contact");
        TestUtility.validateIfTrue(contactComponent.createPersonalContact(rowData.get("PSuffix"), rowData.get("PFirstName"), rowData.get("PMiddleName"), rowData.get("PLastName"),
                rowData.get("PCompany"), rowData.get("PWorkgroup"), rowData.get("PEmail"), rowData.get("PBusinessPhone"), rowData.get("PBusinessFax"), rowData.get("PHomePhone"),
                rowData.get("PMobile"), rowData.get("msgPersonalContactCreated"), rowData.get("msgPersonalContactDelete")));
        Allure.step("MyTask_TC215_User is able to create the new Personal contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC215_User is able to create the new Personal contact successfully");
    }

    @Test(description = "MyTask_TC216_Verify whether the created Personal contact comes under suggestions on Task summary screen for same workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testAddContact__test_verify_creation_of_Personal_contact",groups = {"Regression"})
    public void testAddContact__test_verify_suggestion_box_for_personal_contact_in_find_tasks_for_same_workgroup(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC216_Verify whether the created Personal contact comes under suggestions on Task summary screen for same workgroup");
        Allure.step("MyTask_TC216_Verify whether the created Personal contact comes under suggestions on Task summary screen for same workgroup");
        TestUtility.validateIfTrue(contactComponent.suggestionDisplayForSameWorkgroupForPersonalContact(rowData.get("PEmail")));
        Allure.step("MyTask_TC216_The created Personal contact comes under suggestions on Task summary screen for same workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC216_The created Personal contact comes under suggestions on Task summary screen for same workgroup successfully");
    }

    @Test(description = "MyTask_TC218_Verify whether the non created Personal contact comes under suggestions on Task summary screen for same workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_suggestion_box_in_find_tasks_for_non_existing_personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC218_Verify whether the non created Personal contact comes under suggestions on Task summary screen for same workgroup");
        Allure.step("MyTask_TC218_Verify whether the non created Personal contact comes under suggestions on Task summary screen for same workgroup");
        TestUtility.validateIfTrue(contactComponent.suggestionEmailDisplayForNonCreatedPersonalContact(rowData.get("NonCreatedPersonalEmail")));
        Allure.step("MyTask_TC218_The non created Personal contact comes under suggestions on Task summary screen for same workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC218_The non created Personal contact comes under suggestions on Task summary screen for same workgroup successfully");
    }

    @Test(description = "MyTask_TC221_Verify whether the user is able to download the Personal Contact in Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_export_excel_on_Personal_Contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC221_Verify whether the user is able to download the Personal Contact in Excel");
        Allure.step("MyTask_TC221_Verify whether the user is able to download the Personal Contact in Excel");
        TestUtility.validateIfTrue(contactComponent.verifyExportExcelPersonalContact());
        Allure.step("MyTask_TC221_User is able to download the excel of Personal contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC221_User is able to download the excel Personal contact");
    }

    @Test(description = "MyTask_TC222_Verify the functionality of search in Personal Contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_search_functionality_in_Personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC222_Verify the functionality of search in Personal Contact");
        Allure.step("MyTask_TC222_Verify the functionality of search in Personal Contact");
        TestUtility.validateIfTrue(contactComponent.searchFunctionalityInPersonalContact(rowData.get("PEmail")));
        Allure.step("MyTask_TC222_user is able to search the required Personal Contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC222_user is able to search the required Personal Contact");
    }

    @Test(description = "MyTask_TC219_Verify the edit of new Personal contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testAddContact__test_verify_creation_of_Personal_contact",groups = {"Regression"})
    public void testAddContact__test_verify_edit_of_Personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC219_Verify the edit of new Personal contact");
        Allure.step("MyTask_TC219_Verify the edit of new Personal contact");
        TestUtility.validateIfTrue(contactComponent.editPersonalContact(rowData.get("PEmail"), rowData.get("EditPCompany"), rowData.get("UpdatedPEmail"), rowData.get("EditPBusinessPhone"), rowData.get("msgPersonalContactUpdated")));
        Allure.step("MyTask_TC219_User is able to edit the new Personal contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC219_User is able to edit the new Personal contact successfully");
    }

    @Test(description = "MyTask_TC220_Verify the delete of new Personal contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_delete_of_Personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC220_Verify the delete of new Personal contact");
        Allure.step("MyTask_TC220_Verify the delete of new Personal contact");
        TestUtility.validateIfTrue(contactComponent.deletePersonalContact(rowData.get("UpdatedPEmail"), rowData.get("msgPersonalContactDelete")));
        Allure.step("MyTask_TC220_User is able to delete the new Personal contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC220_User is able to delete the new Personal contact successfully");
    }

    @Test(description = "MyTask_TC223_Verify the Columns displayed in Personal Contact"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_columns_displayed_in_grid_view_in_personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC223_Verify the Columns displayed in Personal Contact");
        Allure.step("MyTask_TC223_Verify the Columns displayed in Personal Contact");
        TestUtility.validateIfTrue(contactComponent.validateColumnsInPersonalContact());
        Allure.step("MyTask_TC223_Columns are displayed Personal Contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC223_Columns are displayed Personal Contact successfully");
    }

    @Test(description = "MyTask_TC224_Verify the mandatory fields empty error message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAddContact__test_verify_mandatory_fields_empty_in_personal_contact(Map<String, String> rowData) {

        AddContactComponent contactComponent = new AddContactComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTask_TC224_Verify the mandatory fields empty error message");
        Allure.step("MyTask_TC224_Verify the mandatory fields empty error message");
        TestUtility.validateIfTrue(contactComponent.mandatoryPersonalContactFields());
        Allure.step("MyTask_TC224_user is able to search the required Personal Contact", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTask_TC224_user is able to search the required Personal Contact");
    }
}