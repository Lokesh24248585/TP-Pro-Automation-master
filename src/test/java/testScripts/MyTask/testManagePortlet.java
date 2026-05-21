package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.DashboardComponent;
import testcomponents.MyTasks.ManagePortletComponent;
import testconfig.SeleniumTestManager;

import java.text.ParseException;
import java.util.Map;

public class testManagePortlet extends SeleniumTestManager {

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
    @Test(description = "Validate create workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testManagePortlet__createWGForDashboard(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(loginComponent.createWorkGroup(rowData.get("workgroupname"), TestUtility.getPropertyFileData("UID"), rowData.get("workgrpid"), rowData.get("workgroupCreated"), rowData.get("workgroupDeleted")));
        TestUtility.validateIfTrue(loginComponent.testLogout());
        TestUtility.validateIfTrue(loginComponent.testReLogin(rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Verify whether the user is able to navigate to Manage Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testManagePortlet__createWGForDashboard",groups = {"Sanity", "Regression"})
    public void testManagePortlet__test_verify_navigate_to_manage_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate to Manage Portlet");
        Allure.step("Verify whether the user is able to navigate to Manage Portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead("AI Email Extraction", rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.navigateToManagePortlet());
        Allure.step("user is able to navigate to Manage Portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to navigate to Manage Portlet successfully");
    }

    @Test(description = "Verify the default Portlets on WorkGroup Lead portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testManagePortlet__test_verify_default_portlets_on_WGLead(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the default Portlets on WorkGroup Lead portlet");
        Allure.step("Verify the default Portlets on WorkGroup Lead portlet");
        TestUtility.validateIfTrue(managePortletComponent.verifyWGLeadPortletContents(rowData.get("msgOnePortlet")));
        Allure.step("Default Portlets on WorkGroup Lead portlet are validated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Default Portlets on WorkGroup Lead portlet are validated successfully");
    }

    @Test(description = "Verify whether the user is able to download the Manage Workgroup Lead Portlet in Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testManagePortlet__test_verify_export_excel_on_WGLead(Map<String, String> rowData) throws ParseException {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the Manage Workgroup Lead Portlet in Excel");
        Allure.step("Verify whether the user is able to download the Manage Workgroup Lead Portlet in Excel");
        managePortletComponent.checkportlets();
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant("AI Email Extraction", rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.verifyExportExcelWGLeadPortletContents());
        Allure.step("User is able to download the excel", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the excel");
    }

    @Test(description = "Verify the user is able to create WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testManagePortlet__test_verify_create_workgroup_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to create WorkGroup portlet");
        Allure.step("Verify the user is able to create WorkGroup portlet");
        TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletInConsultant(rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(managePortletComponent.createWorkgroupPortlet(rowData.get("Workgroup"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to create WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create WorkGroup portlet successfully");
    }

    @Test(description = "Verify the user is able to edit WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testManagePortlet__test_verify_create_workgroup_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_edit_workgroup_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to edit WorkGroup portlet");
        Allure.step("Verify the user is able to edit WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("EditWorkgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.editWorkgroupPortlet(rowData.get("Workgroup1"), rowData.get("EditWorkgroup1")));
        Allure.step("user is able to edit WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to edit WorkGroup portlet successfully");
    }

    @Test(description = "Verify the user is able to delete WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testManagePortlet__test_verify_create_workgroup_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_delete_workgroup_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to delete WorkGroup portlet");
        Allure.step("Verify the user is able to delete WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.deleteWorkgroupPortlet(rowData.get("EditWorkgroup1"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to delete WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to delete WorkGroup portlet successfully");
    }

    @Test(description = "Verify the functionality of is default checkbox in WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_is_default_checkbox_workgroup_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of is default checkbox in WorkGroup portlet");
        Allure.step("Verify the functionality of is default checkbox in WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.defaultCheckboxFunctionality(rowData.get("WGPortlet")));
        Allure.step("user is able to check and uncheck the default checkbox", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to check and uncheck the default checkbox");
    }

    @Test(description = "Verify the functionality of search in WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_search_functionality_workgroup_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of search in WorkGroup portlet");
        Allure.step("Verify the functionality of search in WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.searchFunctionality(rowData.get("SearchPortlet")));
        Allure.step("user is able to search the required workgroup portlet", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to search the required workgroup portlet");
    }

    @Test(description = "Verify the user is able to create custom WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testManagePortlet__test_verify_create_custom_portlet_in_wg_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to create custom WorkGroup portlet");
        Allure.step("Verify the user is able to create custom WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("CustomWorkgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.createCustomPortletInWorkgroupPortlet(rowData.get("Caption"), rowData.get("Role"), rowData.get("CustomWorkgroup"), rowData.get("CustomTaskType"), rowData.get("SLAStatus"), rowData.get("Hours"), rowData.get("Age"), rowData.get("AdditionalParam"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to create custom WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create custom WorkGroup portlet successfully");
    }

    @Test(description = "Verify the user is able to edit custom WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testManagePortlet__test_verify_create_custom_portlet_in_wg_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_edit_custom_portlet_in_wg_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to edit custom WorkGroup portlet");
        Allure.step("Verify the user is able to edit custom WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.editCustomPortletInWorkgroupPortlet(rowData.get("Caption"), rowData.get("EditCaption"), rowData.get("EditParam")));
        Allure.step("user is able to edit custom WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to edit custom WorkGroup portlet successfully");
    }

    @Test(description = "Verify the user is able to delete custom WorkGroup portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testManagePortlet__test_verify_edit_custom_portlet_in_wg_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_delete_custom_portlet_in_wg_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to delete custom WorkGroup portlet");
        Allure.step("Verify the user is able to delete custom WorkGroup portlet");
        TestUtility.validateIfTrue(managePortletComponent.deleteCustomPortletInWorkgroupPortlet(rowData.get("EditCaption"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to delete custom WorkGroup portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to delete custom WorkGroup portlet successfully");
    }

    @Test(description = "Verify if the consultant portlet is displayed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testManagePortlet__test_verify_consultant_portlet_display(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the consultant portlet is displayed or not");
        Allure.step("Verify if the consultant portlet is displayed or not");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.verifyConsultantPortletDisplay());
        Allure.step("consultant portlet is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "consultant portlet is displayed successfully");
    }

    @Test(description = "Verify whether the user is able to download the Consultant Portlet in Excel"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_export_excel_on_consultant(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to download the Consultant Portlet in Excel");
        Allure.step("Verify whether the user is able to download the Consultant Portlet in Excel");
        TestUtility.validateIfTrue(managePortletComponent.verifyExportExcelConsultantPortletContents());
        Allure.step("User is able to download the excel", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to download the excel");
    }

    @Test(description = "Verify the user is able to create WorkGroup portlet in Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_create_wg_portlet_in_consultant(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to create WorkGroup portlet in Consultant");
        Allure.step("Verify the user is able to create WorkGroup portlet in Consultant");
        TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletInWGLead(rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(managePortletComponent.createWorkgroupPortletInConsultant(rowData.get("ConsultantWorkgroup1")));
        Allure.step("user is able to create WorkGroup portlet in Consultant successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create WorkGroup portlet in Consultant successfully");
    }

    @Test(description = "Verify the functionality of is default checkbox in WorkGroup portlet in Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_is_default_checkbox_workgroup_portlet_in_consultant(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of is default checkbox in WorkGroup portlet in Consultant");
        Allure.step("Verify the functionality of is default checkbox in WorkGroup portlet in Consultant");
        TestUtility.validateIfTrue(managePortletComponent.defaultCheckboxFunctionalityInConsultant(rowData.get("ConsultantWGPortlet")));
        Allure.step("user is able to check and uncheck the default checkbox in Consultant", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to check and uncheck the default checkbox in Consultant");
    }

    @Test(description = "Verify the user is able to edit WorkGroup portlet in Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testManagePortlet__test_verify_create_wg_portlet_in_consultant",groups = {"Regression"})
    public void testManagePortlet__test_verify_edit_workgroup_portlet_in_consultant(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to edit WorkGroup portlet in Consultant");
        Allure.step("Verify the user is able to edit WorkGroup portlet in Consultant");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("EditConsultantWorkgroup1"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.editWorkgroupPortletInConsultant(rowData.get("ConsultantWorkgroup1"), rowData.get("EditConsultantWorkgroup1")));
        Allure.step("user is able to edit WorkGroup portlet in Consultant successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to edit WorkGroup portlet in Consultant successfully");
    }

    @Test(description = "Verify the user is able to delete WorkGroup portlet in Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testManagePortlet__test_verify_edit_workgroup_portlet_in_consultant",groups = {"Regression"})
    public void testManagePortlet__test_verify_delete_workgroup_portlet_in_consultant(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to delete WorkGroup portlet in Consultant");
        Allure.step("Verify the user is able to delete WorkGroup portlet in Consultant");
        TestUtility.validateIfTrue(managePortletComponent.deleteWorkgroupPortletInConsultant(rowData.get("EditConsultantWorkgroup1"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to delete WorkGroup portlet in Consultant successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to delete WorkGroup portlet in Consultant successfully");
    }

    @Test(description = "Verify the functionality of search in WorkGroup portlet in Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testManagePortlet__test_verify_search_functionality_workgroup_portlet_in_consultant(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of search in WorkGroup portlet in Consultant");
        Allure.step("Verify the functionality of search in WorkGroup portlet in Consultant");
        TestUtility.validateIfTrue(managePortletComponent.searchFunctionalityInConsultant(rowData.get("SearchConsultantPortlet")));
        Allure.step("user is able to search the required workgroup portlet in Consultant", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to search the required workgroup portlet in Consultant");
    }

    @Test(description = "Verify the user is able to create custom consultant portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testManagePortlet__test_verify_create_custom_portlet_in_Consultant_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to create custom consultant portlet");
        Allure.step("Verify the user is able to create custom consultant portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantCustomWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.createCustomPortletInConsultantPortlet(rowData.get("ConsultantCaption"), rowData.get("ConsultantRole"), rowData.get("ConsultantCustomWorkgroup"), rowData.get("ConsultantCustomTaskType"), rowData.get("ConsultantSLAStatus"), rowData.get("ConsultantHours"), rowData.get("ConsultantAge"), rowData.get("ConsultantAdditionalParam"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to create custom Consultant portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to create custom Consultant portlet successfully");
    }

    @Test(description = "Verify the user is able to edit custom Consultant portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testManagePortlet__test_verify_create_custom_portlet_in_Consultant_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_edit_custom_portlet_in_Consultant_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to edit custom Consultant portlet");
        Allure.step("Verify the user is able to edit custom Consultant portlet");
        TestUtility.validateIfTrue(managePortletComponent.editCustomPortletInConsultantPortlet(rowData.get("ConsultantCaption"), rowData.get("EditConsultantCaption"), rowData.get("EditConsultantParam")));
        Allure.step("user is able to edit custom Consultant portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to edit custom Consultant portlet successfully");
    }

    @Test(description = "Verify the user is able to delete custom Consultant portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testManagePortlet__test_verify_edit_custom_portlet_in_Consultant_portlet",groups = {"Regression"})
    public void testManagePortlet__test_verify_delete_custom_portlet_in_Consultant_portlet(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the user is able to delete custom Consultant portlet");
        Allure.step("Verify the user is able to delete custom Consultant portlet");
        TestUtility.validateIfTrue(managePortletComponent.deleteCustomPortletInConsultantPortlet(rowData.get("EditConsultantCaption"), rowData.get("msgDeletePortlet")));
        Allure.step("user is able to delete custom Consultant portlet successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to delete custom Consultant portlet successfully");
    }
}