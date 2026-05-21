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

import java.util.Map;

public class testDashboard extends SeleniumTestManager {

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
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__createWGForDashboard(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify workgroup is created");
        Allure.step("Verify workgroup is created");
        TestUtility.validateIfTrue(loginComponent.createWorkGroup(rowData.get("workgroupname"), TestUtility.getPropertyFileData("UID"), rowData.get("workgrpid"), rowData.get("workgroupCreated"), rowData.get("workgroupDeleted")));
      TestUtility.validateIfTrue(loginComponent.testLogout());
      TestUtility.validateIfTrue(loginComponent.testReLogin(rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("User is able to create a new Workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a new Workgroup successfully");
    }

    @Test(description = "Dashboard_TC_01_Verify default Portlets displayed on Workgroup Lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_default_Portlets_displayed_on_Workgroup_Lead_dashboard(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_01_Verify default Portlets displayed on Workgroup Lead dashboard");
        Allure.step("Dashboard_TC_01_Verify default Portlets displayed on Workgroup Lead dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.navigateToWorkGroupLeadDashboard());
        Allure.step("Dashboard_TC_01_Default Portlets of Workgroup Lead dashboard are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_01_Default Portlets of Workgroup Lead dashboard are displayed successfully");
    }

    @Test(description = "Dashboard_TC_02_Verify default Portlets displayed on Consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_default_Portlets_displayed_on_consultant_dashboard(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_02_Verify default Portlets displayed on Consultant dashboard");
        Allure.step("Dashboard_TC_02_Verify default Portlets displayed on Consultant dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant("AI Email Extraction", rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(dashboardComponent.navigateToConsultantDashboard());
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        Allure.step("Dashboard_TC_02_Default Portlets of Consultant dashboard are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_02_Default Portlets of Consultant dashboard are displayed successfully");
    }

      @Test(description = "Dashboard_TC_03_Verify  the contents of Outstanding Tasks assigned to me Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_contents_of_Outstanding_Tasks_assigned_to_me_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_03_Verify  the contents of Outstanding Tasks assigned to me Portlet");
        Allure.step("Dashboard_TC_03_Verify  the contents of Outstanding Tasks assigned to me Portlet");
        TestUtility.validateIfTrue(dashboardComponent.outstandingTasksAssignedToMeContents(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser"), rowData.get("Workgroup"), rowData.get("User")));
        Allure.step("Dashboard_TC_03_The contents of Outstanding Tasks assigned to me Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_03_The contents of Outstanding Tasks assigned to me Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_04_Verify  the functionality of Outstanding Tasks assigned to me Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Outstanding_Tasks_assigned_to_me_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_04_Verify the functionality of Outstanding Tasks assigned to me Portlet");
        Allure.step("Dashboard_TC_04_Verify the functionality of Outstanding Tasks assigned to me Portlet");
        TestUtility.validateIfTrue(dashboardComponent.outstandingTasksAssignedToMeFunctionality());
        Allure.step("Dashboard_TC_04_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_04_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_05_Verify that all the data displayed on Outstanding Tasks assigned to me Portlet is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_Outstanding_Tasks_assigned_to_me_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_05_Verify that all the data displayed on Outstanding Tasks assigned to me Portlet is correct or not");
        Allure.step("Dashboard_TC_05_Verify that all the data displayed on Outstanding Tasks assigned to me Portlet is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.outstandingTasksAssignedToMeDataValidation());
        Allure.step("Dashboard_TC_05_The data displayed on Outstanding Tasks assigned to me Portlet is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_05_The data displayed on Outstanding Tasks assigned to me Portlet is correct");
    }

    @Test(description = "Dashboard_TC_07_Verify collapse icon of Outstanding Tasks assigned to me Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_collapse_icon_of_Outstanding_Tasks_assigned_to_me_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_07_Verify collapse icon of Outstanding Tasks assigned to me Portlet");
        Allure.step("Dashboard_TC_07_Verify collapse icon of Outstanding Tasks assigned to me Portlet");
        TestUtility.validateIfTrue(dashboardComponent.outstandingTasksAssignedToMeCollapseButtonValidation());
        Allure.step("Dashboard_TC_07_The collapse icon of Outstanding Tasks assigned to me Portlet is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_07_The collapse icon of Outstanding Tasks assigned to me Portlet is working");
    }

    @Test(description = "Dashboard_TC_014_Verify the contents of Approaching Resolution SLA Tasks Assigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_Approaching_resolution_sla_tasks_assigned(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_014_Verify the contents of Approaching Resolution SLA Tasks Assigned Portlet");
        Allure.step("Dashboard_TC_014_Verify the contents of Approaching Resolution SLA Tasks Assigned Portlet Tasks Assigned");
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATaskAssignedContents());
        Allure.step("Dashboard_TC_014_The contents of Approaching Resolution SLA Tasks Assigned Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_014_The contents of Approaching Resolution SLA Tasks Assigned Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_015_Verify  the functionality of Approaching Resolution SLA Tasks Assigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Approaching_resolution_sla_tasks_assigned_Portlet(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_015_Verify the functionality of Approaching Resolution SLA Tasks Assigned Portlet");
        Allure.step("Dashboard_TC_015_Verify the functionality of Approaching Resolution SLA Tasks Assigned Portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATasksAssignedFunctionality());
        Allure.step("Dashboard_TC_015_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_015_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_016_Verify that all the data displayed on Approaching Resolution SLA Tasks Assigned Portlet is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_approaching_resolution_Tasks_assigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_016_Verify that all the data displayed on Approaching Resolution SLA Tasks Assigned Portlet is correct or not");
        Allure.step("Dashboard_TC_016_Verify that all the data displayed on Approaching Resolution SLA Tasks Assigned Portlet is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATasksAssignedDataValidation());
        Allure.step("Dashboard_TC_016_The data displayed on Approaching Resolution SLA Tasks Assigned Portlet is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_016_The data displayed on Approaching Resolution SLA Tasks Assigned Portlet is correct");
    }

    @Test(description = "Dashboard_TC_017_Verify the contents of Approaching Resolution SLA Tasks UnAssigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_Approaching_resolution_sla_tasks_UnAssigned(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_017_Verify the contents of Approaching Resolution SLA Tasks UnAssigned Portlet");
        Allure.step("Dashboard_TC_017_Verify the contents of Approaching Resolution SLA Tasks UnAssigned Portlet Tasks UnAssigned");
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATaskUnAssignedContents());
        Allure.step("Dashboard_TC_017_The contents of Approaching Resolution SLA Tasks UnAssigned Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_017_The contents of Approaching Resolution SLA Tasks UnAssigned Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_018_Verify  the functionality of Approaching Resolution SLA Tasks Unassigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Approaching_resolution_sla_tasks_Unassigned_Portlet(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_018_Verify the functionality of Approaching Resolution SLA Tasks Unassigned Portlet");
        Allure.step("Dashboard_TC_018_Verify the functionality of Approaching Resolution SLA Tasks Unassigned Portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATasksUnassignedFunctionality());
        Allure.step("Dashboard_TC_018_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_018_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_019_Verify that all the data displayed on Approaching Resolution SLA Tasks Unassigned Portlet is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_approaching_resolution_Tasks_Unassigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_019_Verify that all the data displayed on Approaching Resolution SLA Tasks Unassigned Portlet is correct or not");
        Allure.step("Dashboard_TC_019_Verify that all the data displayed on Approaching Resolution SLA Tasks Unassigned Portlet is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.approachingResolutionSLATasksUnassignedDataValidation());
        Allure.step("Dashboard_TC_019_The data displayed on Approaching Resolution SLA Tasks Unassigned Portlet is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_019_The data displayed on Approaching Resolution SLA Tasks Unassigned Portlet is correct");
    }

    @Test(description = "Dashboard_TC_022_Verify the contents of Approaching Response SLA Tasks Assigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_Approaching_Response_sla_tasks_assigned(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_022_Verify the contents of Approaching Response SLA Tasks Assigned Portlet");
        Allure.step("Dashboard_TC_022_Verify the contents of Approaching Response SLA Tasks Assigned Portlet Tasks Assigned");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATaskAssignedContents());
        Allure.step("Dashboard_TC_022_The contents of Approaching Response SLA Tasks Assigned Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_022_The contents of Approaching Response SLA Tasks Assigned Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_023_Verify  the functionality of Approaching Response SLA Tasks Assigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Approaching_Response_sla_tasks_assigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_023_Verify the functionality of Approaching Response SLA Tasks Assigned Portlet");
        Allure.step("Dashboard_TC_023_Verify the functionality of Approaching Response SLA Tasks Assigned Portlet");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATasksAssignedFunctionality());
        Allure.step("Dashboard_TC_023_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_023_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_024_Verify that all the data displayed on Approaching Response SLA Tasks Assigned Portlet is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_approaching_Response_Tasks_assigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_024_Verify that all the data displayed on Approaching Response SLA Tasks Assigned Portlet is correct or not");
        Allure.step("Dashboard_TC_024_Verify that all the data displayed on Approaching Response SLA Tasks Assigned Portlet is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATasksAssignedDataValidation());
        Allure.step("Dashboard_TC_024_The data displayed on Approaching Response SLA Tasks Assigned Portlet is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_024_The data displayed on Approaching Response SLA Tasks Assigned Portlet is correct");
    }

    @Test(description = "Dashboard_TC_025_Verify the contents of Approaching Response SLA Tasks UnAssigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_Approaching_Response_sla_tasks_UnAssigned(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_025_Verify the contents of Approaching Response SLA Tasks UnAssigned Portlet");
        Allure.step("Dashboard_TC_025_Verify the contents of Approaching Response SLA Tasks UnAssigned Portlet Tasks UnAssigned");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATaskUnAssignedContents());
        Allure.step("Dashboard_TC_025_The contents of Approaching Response SLA Tasks UnAssigned Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_025_The contents of Approaching Response SLA Tasks UnAssigned Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_026_Verify  the functionality of Approaching Response SLA Tasks Unassigned Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Approaching_Response_sla_tasks_Unassigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_026_Verify the functionality of Approaching Response SLA Tasks Unassigned Portlet");
        Allure.step("Dashboard_TC_026_Verify the functionality of Approaching Response SLA Tasks Unassigned Portlet");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATasksUnassignedFunctionality());
        Allure.step("Dashboard_TC_026_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_026_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_027_Verify that all the data displayed on Approaching Response SLA Tasks Unassigned Portlet is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_approaching_Response_Tasks_Unassigned_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_027_Verify that all the data displayed on Approaching Response SLA Tasks Unassigned Portlet is correct or not");
        Allure.step("Dashboard_TC_027_Verify that all the data displayed on Approaching Response SLA Tasks Unassigned Portlet is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.approachingResponseSLATasksUnassignedDataValidation());
        Allure.step("Dashboard_TC_027_The data displayed on Approaching Response SLA Tasks Unassigned Portlet is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_027_The data displayed on Approaching Response SLA Tasks Unassigned Portlet is correct");
    }

    @Test(description = "Dashboard_TC_028_Verify collapse icon of Approaching SLA Tasks Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_collapse_icon_of_approaching_Tasks_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_028_Verify collapse icon of Approaching SLA Tasks Portlet");
        Allure.step("Dashboard_TC_028_Verify collapse icon of Approaching SLA Tasks Portlet");
        TestUtility.validateIfTrue(dashboardComponent.approachingSLATasksCollapseButtonValidation());
        Allure.step("Dashboard_TC_028_The collapse icon of Approaching SLA Tasks Portlet is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_028_The collapse icon of Approaching SLA Tasks Portlet is working");
    }

    @Test(description = "Dashboard_TC_029_Verify the contents of Resource wise Task Stats Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_resource_wise_task_stats(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_029_Verify the contents of Resource wise Task Stats Portlet");
        Allure.step("Dashboard_TC_029_Verify the contents of Resource wise Task Stats Portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsContents(rowData.get("Workgroup")));
        Allure.step("Dashboard_TC_029_The contents of Resource wise Task Stats Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_029_The contents of Resource wise Task Stats Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_030_Verify the contents of Resource wise Task Stats-Today Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_resource_wise_task_stats_today(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_030_Verify the contents of Resource wise Task Stats-Today Portlet");
        Allure.step("Dashboard_TC_030_Verify the contents of Resource wise Task Stats-Today Portlet");
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsTodayContents(rowData.get("Workgroup")));
        Allure.step("Dashboard_TC_030_The contents of Resource wise Task Stats-Today Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_030_The contents of Resource wise Task Stats-Today Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_031_Verify the contents of Resource wise Task Stats-Last 7 Days Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_resource_wise_task_stats_Last_7_Days(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_031_Verify the contents of Resource wise Task Stats-Last 7 Days Portlet");
        Allure.step("Dashboard_TC_031_Verify the contents of Resource wise Task Stats-Last 7 Days Portlet");
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsLast7DaysContents(rowData.get("Workgroup")));
        Allure.step("Dashboard_TC_031_The contents of Resource wise Task Stats-Last 7 Days Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_031_The contents of Resource wise Task Stats-Last 7 Days Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_032_Verify the contents of Resource wise Task Stats-All Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_resource_wise_task_stats_all(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_032_Verify the contents of Resource wise Task Stats-All Portlet");
        Allure.step("Dashboard_TC_032_Verify the contents of Resource wise Task Stats-All Portlet");
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsAllContents(rowData.get("Workgroup")));
        Allure.step("Dashboard_TC_032_The contents of Resource wise Task Stats-All Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_032_The contents of Resource wise Task Stats-All Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_033_Verify the task states of Resource wise Task Stats Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_task_states_of_resource_wise_task_stats(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_033_Verify the task states of Resource wise Task Stats Portlet");
        Allure.step("Dashboard_TC_033_Verify the task states of Resource wise Task Stats Portlet");
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsTaskStateContents(rowData.get("Workgroup")));
        Allure.step("Dashboard_TC_033_The task states of Resource wise Task Stats Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_033_The task states of Resource wise Task Stats Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_034_Verify the functionality of Resource wise Task Stats Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_resource_wise_task_stats(Map<String, String> rowData) {

        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_034_Verify the functionality of Resource wise Task Stats Portlet");
        Allure.step("Dashboard_TC_034_Verify the functionality of Resource wise Task Stats Portlet");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsFunctionality(rowData.get("WG")));
        Allure.step("Dashboard_TC_034_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_034_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_035_Verify collapse icon of Resource wise Task Stats Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_collapse_icon_of_resource_wise_task_stats_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_035_Verify collapse icon of Resource wise Task Stats Portlet");
        Allure.step("Dashboard_TC_035_Verify collapse icon of Resource wise Task Stats Portlet");
        TestUtility.validateIfTrue(dashboardComponent.resourceWiseTaskStatsCollapseButtonValidation());
        Allure.step("Dashboard_TC_035_The collapse icon of Resource wise Task Stats Portlet is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_035_The collapse icon of Resource wise Task Stats Portlet is working");
    }

    @Test(description = "Dashboard_TC_037_Verify the contents of Ageing Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_of_ageing_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_037_Verify the contents of Ageing Portlet");
        Allure.step("Dashboard_TC_037_Verify the contents of Ageing Portlet");
        TestUtility.validateIfTrue(dashboardComponent.ageingContents());
        Allure.step("Dashboard_TC_037_The contents of ageing Portlet are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_037_The contents of ageing Portlet are displayed successfully");
    }

    @Test(description = "Dashboard_TC_038_Verify the status of Ageing Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_status_of_ageing_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_038_Verify the status of Ageing Portlet");
        Allure.step("Dashboard_TC_038_Verify the status of Ageing Portlet");
        TestUtility.validateIfTrue(dashboardComponent.ageingStatusCheck());
        Allure.step("Dashboard_TC_038_The ageing portlet does not contain closed tasks", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_038_The ageing portlet does not contain closed tasks");
    }

    @Test(description = "Dashboard_TC_039_Verify the functionality of Ageing Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_ageing_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_039_Verify the functionality of Ageing Portlet");
        Allure.step("Dashboard_TC_039_Verify the functionality of Ageing Portlet");
        TestUtility.validateIfTrue(dashboardComponent.ageingFunctionality());
        Allure.step("Dashboard_TC_039_The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_039_The count is matched with find tasks filter successfully");
    }

    @Test(description = "Dashboard_TC_040_Verify collapse icon of Ageing Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_collapse_icon_of_ageing_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_040_Verify collapse icon of Ageing Portlet");
        Allure.step("Dashboard_TC_040_Verify collapse icon of Ageing Portlet");
        TestUtility.validateIfTrue(dashboardComponent.ageingCollapseButtonValidation());
        Allure.step("Dashboard_TC_040_The collapse icon of Ageing Portlet is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_040_The collapse icon of Ageing Portlet is working");
    }

    @Test(description = "Dashboard_TC_045_Verify contents of Workgroup portlet on Dashboard for consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_contents_of_wg_portlet_for_consultant(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_045_Verify contents of Workgroup portlet on Dashboard for consultant");
        Allure.step("Dashboard_TC_045_Verify contents of Workgroup portlet on Dashboard for consultant");
       TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletInWGLead(rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.verifyConsultantPortletDisplay());
        TestUtility.validateIfTrue(managePortletComponent.createWorkgroupPortletInConsultant(rowData.get("ConsultantWorkgroup")));
        TestUtility.validateIfTrue(dashboardComponent.contentsOfWGPortletForConsultant(rowData.get("ConsultantWorkgroup")));
        Allure.step("Dashboard_TC_045_The contents of workgroup portlet on dashboard for consultant is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_045_The contents of workgroup portlet on dashboard for consultant is displayed successfully");
    }

    @Test(description = "Dashboard_TC_050_Verify the collapse button of Workgroup on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 32, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_consultant",groups = {"Regression"})
    public void testDashboard__test_verify_the_collapse_button_of_wg_on_consultant_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Dashboard_TC_050_Verify the collapse button of Workgroup on consultant dashboard");
        Allure.step("Dashboard_TC_050_Verify the collapse button of Workgroup on consultant dashboard");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletCollapseButtonOnConsultantDashboard(rowData.get("ConsultantWorkgroup")));
        Allure.step("Dashboard_TC_050_The collapse icon of workgroup is working on consultant dashboard", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Dashboard_TC_050_The collapse icon of workgroup is working on consultant dashboard");
    }

    @Test(description = "Verify the edit functionality of Workgroup on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_consultant",groups = {"Regression"})
    public void testDashboard__test_verify_the_edit_button_functionality_of_wg_on_consultant_Portlet(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the edit functionality of Workgroup on consultant dashboard");
        Allure.step("Verify the edit functionality of Workgroup on consultant dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("EditConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(dashboardComponent.editWorkgroupPortletOnConsultantDashboard(rowData.get("ConsultantWorkgroup"), rowData.get("EditConsultantWorkgroup")));
        Allure.step("The user is able to edit the workgroup on consultant dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to edit the workgroup on consultant dashboard successfully");
    }

    @Test(description = "Verify the delete functionality of Workgroup on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 34, dependsOnMethods = "testDashboard__test_verify_the_edit_button_functionality_of_wg_on_consultant_Portlet",groups = {"Regression"})
    public void testDashboard__test_verify_the_delete_button_functionality_of_wg_on_consultant_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the delete functionality of Workgroup on consultant dashboard");
        Allure.step("Verify the delete functionality of Workgroup on consultant dashboard");
        TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletOnConsultantDashboard(rowData.get("EditConsultantWorkgroup"), rowData.get("msgDeletePortlet"), rowData.get("msgConfirmationDelete")));
        Allure.step("The user is able to delete the workgroup on consultant dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to delete the workgroup on consultant dashboard successfully");
    }

    @Test(description = "Verify contents of Workgroup portlet on Dashboard for Workgroup Lead"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 35, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify contents of Workgroup portlet on Dashboard for consultant");
        Allure.step("Verify contents of Workgroup portlet on Dashboard for Workgroup Lead");
        TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletInConsultant(rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.navigateToManagePortlet());
        TestUtility.validateIfTrue(managePortletComponent.createWorkgroupPortlet(rowData.get("Workgroup"), rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(dashboardComponent.contentsOfWGPortletForWorkgroupLead(rowData.get("Workgroup")));
        Allure.step("The contents of Workgroup portlet on Dashboard for Workgroup Lead is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The contents of Workgroup portlet on Dashboard for Workgroup Lead is displayed successfully");
    }

    @Test(description = "Verify the functionality of Workgroup Portlet on Dashboard for Workgroup Lead"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 37, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_wg_portlet_for_wg_lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify  the functionality of Workgroup Portlet on Dashboard for Workgroup Lead");
        Allure.step("Verify  the functionality of Workgroup Portlet on Dashboard for Workgroup Lead");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletFunctionality(rowData.get("Workgroup")));
        Allure.step("The count is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of All Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 38, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_all_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of All Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of All Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletAllTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of all tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of all tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Recently Created Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 39, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Created_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Created Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of Recently Created Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletRecentlyCreatedTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of Recently Created tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Created tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Recently Updated Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 40, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Updated_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Updated Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of Recently Updated Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletRecentlyUpdatedTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of Recently Updated tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Updated tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Recently Resolved Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 41, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Resolved_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Resolved Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of Recently Resolved Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletRecentlyResolvedTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of Recently Resolved tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Resolved tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Created By Me Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 42, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Created_By_Me_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Created By Me Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of Created By Me Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletCreatedByMeTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of Created By Me tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Created By Me tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Assigned to me Tasks link on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 43, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Assigned_to_me_tasks_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Assigned to me Tasks link on Workgroup Portlet");
        Allure.step("Verify the functionality of Assigned to me Tasks link on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletAssignedtomeTasksFunctionality(rowData.get("Workgroup")));
        Allure.step("The count of Assigned to me tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Assigned to me tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the contents and functionality of Pie chart on Workgroup Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 44, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_and_functionality_of_pie_chart_on_wg_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents and functionality of Pie chart on Workgroup Portlet");
        Allure.step("Verify the contents and functionality of Pie chart on Workgroup Portlet");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletPieChartContentsAndFunctionality(rowData.get("Workgroup")));
        Allure.step("The pie chart of the corresponding workgroup is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The pie chart of the corresponding workgroup is displayed successfully");
    }

    @Test(description = "Verify the collapse button of Workgroup on workgroup lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 45, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_collapse_button_of_wg_on_wg_Lead_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the collapse button of Workgroup on workgroup lead dashboard");
        Allure.step("Verify the collapse button of Workgroup on workgroup lead dashboard");
        TestUtility.validateIfTrue(dashboardComponent.workgroupPortletCollapseButtonONWGLeadDashboard(rowData.get("Workgroup")));
        Allure.step("The collapse and expand buttons of the corresponding workgroup are working successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The collapse and expand buttons of the corresponding workgroup are working successfully");
    }

    @Test(description = "Verify the edit functionality of Workgroup on workgroup lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 52, dependsOnMethods = "testDashboard__test_verify_contents_of_wg_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_edit_button_functionality_of_wg_on_wg_Lead_Portlet(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the edit functionality of Workgroup on workgroup lead dashboard");
        Allure.step("Verify the edit functionality of Workgroup on workgroup lead dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("EditWorkgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(dashboardComponent.editWorkgroupPortletOnWGLeadDashboard(rowData.get("Workgroup"), rowData.get("EditWorkgroup")));
        Allure.step("The user is able to edit the workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to edit the workgroup successfully");
    }

    @Test(description = "Verify the delete functionality of Workgroup on workgroup lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 53, dependsOnMethods = "testDashboard__test_verify_the_edit_button_functionality_of_wg_on_wg_Lead_Portlet",groups = {"Regression"})
    public void testDashboard__test_verify_the_delete_button_functionality_of_wg_on_wg_Lead_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the delete functionality of Workgroup on workgroup lead dashboard");
        Allure.step("Verify the delete functionality of Workgroup on workgroup lead dashboard");
        TestUtility.validateIfTrue(dashboardComponent.deleteWorkgroupPortletOnWGLeadDashboard(rowData.get("EditWorkgroup"), rowData.get("msgDeletePortlet"), rowData.get("msgConfirmationDelete")));
        Allure.step("The user is able to delete the workgroup successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to delete the workgroup successfully");
    }

    @Test(description = "Verify contents of Custom portlet on Dashboard for Workgroup Lead"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 54, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify contents of Custom portlet on Dashboard for workgrouplead");
        Allure.step("Verify contents of Custom portlet on Dashboard for for workgrouplead");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("Workgroup"), rowData.get("User")));
        TestUtility.validateIfTrue(managePortletComponent.navigateToManagePortlet());
        TestUtility.validateIfTrue(managePortletComponent.createCustomPortletInWorkgroupPortlet(rowData.get("Caption"), rowData.get("Role"), rowData.get("CustomWorkgroup"), rowData.get("CustomTaskType"), rowData.get("SLAStatus"), rowData.get("Hours"), rowData.get("Age"), rowData.get("AdditionalParam"), rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(dashboardComponent.contentsOfCustomPortletForWorkgroupLead(rowData.get("Caption"), rowData.get("SLAStatus"), rowData.get("Hours"), rowData.get("Age"), rowData.get("AdditionalParam")));
        Allure.step("The contents of Custom portlet on Dashboard for Workgroup Lead are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The contents of Custom portlet on Dashboard for Workgroup Lead are displayed");
    }

    @Test(description = "Verify the functionality of Custom portlet on Dashboard for Workgroup Lead"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 54, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Sanity", "Regression"})
    public void testDashboard__test_verify_the_functionality_of_Custom_portlet_on_Dashboard_for_Workgroup_Lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Custom portlet on Dashboard for Workgroup Lead");
        Allure.step("Verify the functionality of Custom portlet on Dashboard for Workgroup Lead");
        TestUtility.validateIfTrue(dashboardComponent.customPortletForWorkgroupLeadFunctionality(rowData.get("Caption")));
        Allure.step("The count of Custom portlet on Dashboard for Workgroup Lead tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Custom portlet on Dashboard for Workgroup Lead is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Total Outstanding tasks on Custom portlet for Workgroup Lead"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 55, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Total_outstanding_tasks_on_Custom_portlet_for_Workgroup_Lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Total Outstanding tasks on Custom portlet for Workgroup Lead");
        Allure.step("Verify the functionality of Total Outstanding tasks on Custom portlet for Workgroup Lead");
        TestUtility.validateIfTrue(dashboardComponent.totalOutstandingTasksOncustomPortletForWGLeadFunctionality(rowData.get("Caption")));
        Allure.step("The total outstanding tasks functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The total outstanding tasks functionality is verified");
    }

    @Test(description = "Verify that all the data displayed on Custom portlet for Workgroup Lead is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 56, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_validate_the_data_of_custom_portlet_for_workgroup_lead(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that all the data displayed on Custom portlet for Workgroup Lead is correct or not");
        Allure.step("Verify that all the data displayed on Custom portlet for Workgroup Lead is correct or not");
        TestUtility.validateIfTrue(dashboardComponent.customPortletOnWGLeadDataValidation(rowData.get("Caption")));
        Allure.step("The data displayed on Custom portlet for Workgroup Lead is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The displayed on Custom portlet for Workgroup Lead is correct");
    }

    @Test(description = "Verify the functionality of Recently Created Tasks link on custom portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 57, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Created_tasks_on_custom_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Created Tasks link on custom portlet");
        Allure.step("Verify the functionality of Recently Created Tasks link on custom portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletRecentlyCreatedTasksFunctionality(rowData.get("Caption")));
        Allure.step("The count of Recently Created tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Created tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Recently Updated Tasks link on custom portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 58, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Updated_tasks_on_custom_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Updated Tasks link on custom portlet");
        Allure.step("Verify the functionality of Recently Updated Tasks link on custom portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletRecentlyUpdatedTasksFunctionality(rowData.get("Caption")));
        Allure.step("The count of Recently Updated tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Updated tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the functionality of Recently Resolved Tasks link on custom portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 59, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_Recently_Resolved_tasks_on_custom_portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Recently Resolved Tasks link on custom portlet");
        Allure.step("Verify the functionality of Recently Resolved Tasks link on custom portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletRecentlyResolvedTasksFunctionality(rowData.get("Caption")));
        Allure.step("The count of Recently Resolved tasks is matched with find tasks filter successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The count of Recently Resolved tasks is matched with find tasks filter successfully");
    }

    @Test(description = "Verify the contents and functionality of Pie chart on custom Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 60, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_and_functionality_of_pie_chart_on_custom_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents and functionality of Pie chart on custom Portlet");
        Allure.step("Verify the contents and functionality of Pie chart on custom Portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletPieChartContentsAndFunctionality(rowData.get("Caption")));
        Allure.step("The pie chart of the corresponding custom is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The pie chart of the corresponding custom is displayed successfully");
    }

    @Test(description = "Verify the functionality of SLA based stats on custom Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 61, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_sla_based_stats_on_custom_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of SLA based stats on custom Portlet");
        Allure.step("Verify the functionality of SLA based stats on custom Portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletSLAbasedstatsFunctionality(rowData.get("Caption"), rowData.get("Hours")));
        Allure.step("The SLA based stats on custom Portlet is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The SLA based stats on custom Portlet is displayed successfully");
    }

    @Test(description = "Verify the functionality of Ageing based stats on custom Portlet"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 62, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_functionality_of_ageing_based_stats_on_custom_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the functionality of Ageing based stats on custom Portlet");
        Allure.step("Verify the functionality of Ageing based stats on custom Portlet");
        TestUtility.validateIfTrue(dashboardComponent.customPortletAgeingbasedstatsFunctionality(rowData.get("Caption"), rowData.get("Age")));
        Allure.step("The Ageing based stats on custom Portlet is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Ageing based stats on custom Portlet is displayed successfully");
    }

    @Test(description = "Verify the Ageing based stats on custom Portlet contains closed tasks or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 63, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_closed_status_of_ageing_based_stats_on_custom_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Ageing based stats on custom Portlet contains closed tasks or not");
        Allure.step("Verify the Ageing based stats on custom Portlet contains closed tasks or not");
        TestUtility.validateIfTrue(dashboardComponent.verifyCustomPortletAgeingbasedstatsClosedTasks(rowData.get("Caption"), rowData.get("Age")));
        Allure.step("The Ageing based stats on custom Portlet does not contains closed state tasks", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Ageing based stats on custom Portlet does not contains closed state tasks");
    }

    @Test(description = "Verify the collapse button of custom portlet on WorkgroupLead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 64, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_collapse_button_of_custom_wg_on_wglead_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the collapse button of custom portlet on WorkgroupLead dashboard");
        Allure.step("Verify the collapse button of custom portlet on WorkgroupLead dashboard");
        TestUtility.validateIfTrue(dashboardComponent.customPortletCollapseButtonOnWGLeadDashboard(rowData.get("Caption")));
        Allure.step("The collapse icon of workgroup is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The collapse icon of workgroup is working");
    }

    @Test(description = "Verify the edit functionality of custom portlet on workgroup lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 65, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_wg_lead",groups = {"Regression"})
    public void testDashboard__test_verify_the_edit_button_functionality_of_custom_portlet_on_wg_Lead_Dashboard(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the edit functionality of custom portlet on workgroup lead dashboard");
        Allure.step("Verify the edit functionality of custom portlet on workgroup lead dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsWorkGroupLead(rowData.get("EditWorkgroup"), TestUtility.getPropertyFileData("UID")));
        TestUtility.validateIfTrue(dashboardComponent.editCustomPortletOnWGLeadDashboard(rowData.get("Caption"), rowData.get("EditCaption"), rowData.get("EditParam")));
        Allure.step("The user is able to edit the custom workgroup on workgroup lead dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to edit the custom workgroup on workgroup lead dashboard successfully");
    }

    @Test(description = "Verify the delete functionality of custom portlet on workgroup lead dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 66, dependsOnMethods = "testDashboard__test_verify_the_edit_button_functionality_of_custom_portlet_on_wg_Lead_Dashboard",groups = {"Regression"})
    public void testDashboard__test_verify_the_delete_button_functionality_of_custom_portlet_on_wg_Lead_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the delete functionality of custom portlet on workgroup lead dashboard");
        Allure.step("Verify the delete functionality of custom portlet on workgroup lead dashboard");
        TestUtility.validateIfTrue(dashboardComponent.deleteCustomPortletOnWGLeadDashboard(rowData.get("EditCaption"), rowData.get("msgDeletePortlet"), rowData.get("msgConfirmationDelete")));
        Allure.step("The user is able to delete the custom portlet on workgroup lead dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to delete the custom portlet on workgroup lead dashboard successfully");
    }

    @Test(description = "Verify contents of Custom portlet on Dashboard for Consultant"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 67, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_contents_of_custom_portlet_for_consultant(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify contents of Consultant portlet on Dashboard for consultant");
        Allure.step("Verify contents of Consultant portlet on Dashboard for consultant");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(managePortletComponent.navigateToManagePortlet());
        TestUtility.validateIfTrue(managePortletComponent.createCustomPortletInConsultantPortlet(rowData.get("ConsultantCaption"), rowData.get("ConsultantRole"), rowData.get("ConsultantCustomWorkgroup"), rowData.get("ConsultantCustomTaskType"), rowData.get("ConsultantSLAStatus"), rowData.get("ConsultantHours"), rowData.get("ConsultantAge"), rowData.get("ConsultantAdditionalParam"), rowData.get("msgDeletePortlet")));
        TestUtility.validateIfTrue(dashboardComponent.contentsOfCustomPortletForConsultant(rowData.get("ConsultantCaption"), rowData.get("ConsultantSLAStatus"), rowData.get("ConsultantHours"), rowData.get("ConsultantAge"), rowData.get("ConsultantAdditionalParam")));
        Allure.step("The contents of Custom portlet on Dashboard for Consultant are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The contents of Custom portlet on Dashboard for Consultant are displayed");
    }

    @Test(description = "Verify the collapse button of custom portlet on Consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 68, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_consultant",groups = {"Regression"})
    public void testDashboard__test_verify_the_collapse_button_of_custom_wg_on_consultant_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the collapse button of custom portlet on Consultant dashboard");
        Allure.step("Verify the collapse button of custom portlet on Consultant dashboard");
        TestUtility.validateIfTrue(dashboardComponent.customPortletCollapseButtonOnConsultantDashboard(rowData.get("ConsultantCaption")));
        Allure.step("The collapse icon of workgroup is working", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The collapse icon of workgroup is working");
    }

    @Test(description = "Verify the edit functionality of custom portlet on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 69, dependsOnMethods = "testDashboard__test_verify_contents_of_custom_portlet_for_consultant",groups = {"Regression"})
    public void testDashboard__test_verify_the_edit_button_functionality_of_custom_portlet_on_consultant_Dashboard(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the edit functionality of custom portlet on consultant dashboard");
        Allure.step("Verify the edit functionality of custom portlet on consultant dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("EditWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(dashboardComponent.editCustomPortletOnConsultantDashboard(rowData.get("ConsultantCaption"), rowData.get("EditConsultantCaption"), rowData.get("EditConsultantParam")));
        Allure.step("The user is able to edit the custom workgroup on consultant dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to edit the custom workgroup on consultant dashboard successfully");
    }

    @Test(description = "Verify the delete functionality of custom portlet on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 70, dependsOnMethods = "testDashboard__test_verify_the_edit_button_functionality_of_custom_portlet_on_consultant_Dashboard",groups = {"Regression"})
    public void testDashboard__test_verify_the_delete_button_functionality_of_custom_portlet_on_consultant_Portlet(Map<String, String> rowData) {

        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the delete functionality of custom portlet on consultant dashboard");
        Allure.step("Verify the delete functionality of custom portlet on consultant dashboard");
        TestUtility.validateIfTrue(dashboardComponent.deleteCustomPortletOnConsultantDashboard(rowData.get("EditConsultantCaption"), rowData.get("msgDeletePortlet"), rowData.get("msgConfirmationDelete")));
        Allure.step("The user is able to delete the custom portlet on consultant dashboard successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to delete the custom portlet on consultant dashboard successfully");
    }

    @Test(description = "Verify the contents and functionality of Last 7 days graph on consultant dashboard"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 71, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDashboard__test_verify_the_contents_and_functionality_of_last_7_Days_on_consultant_Portlet(Map<String, String> rowData) {
        ManagePortletComponent managePortletComponent = new ManagePortletComponent(tc.getDriver(), extentTest);
        DashboardComponent dashboardComponent = new DashboardComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents and functionality of Last 7 days graph on consultant dashboard");
        Allure.step("Verify the contents and functionality of Last 7 days graph on consultant dashboard");
        TestUtility.validateIfTrue(managePortletComponent.assignUserAsConsultant(rowData.get("ConsultantWorkgroup"), rowData.get("NonUser")));
        TestUtility.validateIfTrue(dashboardComponent.last7daysGraphOnConsultantDashboard(rowData.get("ConsultantWorkgroup")));
        Allure.step("The Last 7 days graph on consultant dashboard is working successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Last 7 days graph on consultant dashboard is working successfully");
    }
}