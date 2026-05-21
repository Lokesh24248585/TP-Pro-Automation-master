package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testFindTasks extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn","Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }
    @Test(description = "MyTasks_TC_194_Verify the functionality of Created Recently"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTasks__test_created_recently_section_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_194_Verify the functionality of Created Recently");
        Allure.step("MyTasks_TC_194_Verify the functionality of Created Recently");
        TestUtility.validateIfTrue(findTaskComponent.testCreatedRecentlyInFindTasks());
        Allure.step("MyTasks_TC_194_Tasks that are created recently are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_194_Tasks that are created recently are displayed successfully");
    }

    @Test(description = "MyTasks_TC_198_Verify the functionality of Updated Recently"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_updated_recently_section_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_198_Verify the functionality of Updated Recently");
        Allure.step("MyTasks_TC_198_Verify the functionality of Updated Recently");
        TestUtility.validateIfTrue(findTaskComponent.testUpdatedRecentlyInFindTasks());
        Allure.step("MyTasks_TC_198_Tasks that are Updated Recently are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_198_Tasks that are Updated Recently are displayed successfully");
    }

    @Test(description = "MyTasks_TC_197_Verify the functionality of Resolved Recently"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_resolved_recently_section_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_197_Verify the functionality of Resolved Recently");
        Allure.step("MyTasks_TC_197_Verify the functionality of Resolved Recently");
        TestUtility.validateIfTrue(findTaskComponent.testResolvedRecentlyInFindTasks());
        Allure.step("MyTasks_TC_197_Tasks that are Resolved Recently are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_197_Tasks that are Resolved Recently are displayed successfully");
    }

    @Test(description = "MyTasks_TC_195_Verify the functionality of Created By Me"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_created_by_me_section_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_195_Verify the functionality of Created By Me");
        Allure.step("MyTasks_TC_195_Verify the functionality of Created By Me");
        TestUtility.validateIfTrue(findTaskComponent.testCreatedByMeInFindTasks());
        Allure.step("MyTasks_TC_195_Tasks that are created recently are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_195_Tasks that are created recently are displayed successfully");
    }

    @Test(description = "MyTasks_TC_196_Verify the functionality of Assigned to the logged in user"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTasks__test_assigned_to_me_section_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_196_Verify the functionality of Assigned to the logged in user");
        Allure.step("MyTasks_TC_196_Verify the functionality of Assigned to me");
        TestUtility.validateIfTrue(findTaskComponent.testAssignedToMeInFindTasks());
        Allure.step("MyTasks_TC_196_Tasks that are Assigned to the logged in user are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_196_Tasks that are Assigned to the logged in user are displayed successfully");
    }

    @Test(description = "Verify whether the user is able to navigate to Task Summary Screen from Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTasks__test_open_task_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate to Task Summary Screen from Find Task");
        Allure.step("Verify whether the user is able to navigate to Task Summary Screen from Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testOpenTaskFromFindTasks());
        Allure.step("User is able to navigate to Task Summary Page of selected Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Task Summary Page of selected Task");
    }

    @Test(description = "MyTasks_TC_200_Verify whether the user is able to see the icons in the find tasks screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_icons_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_200_Verify whether the user is able to see the icons in the find tasks screen");
        Allure.step("MyTasks_TC_200_Verify whether the user is able to see the icons in the find tasks screen");
        TestUtility.validateIfTrue(findTaskComponent.testIconsInFindTasks());
        Allure.step("MyTasks_TC_200_All the icons are displayed in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_200_All the icons are displayed in find tasks screen");
    }

    @Test(description = "MyTasks_TC_201_Verify whether the user is able to download the Grid Details in Excel Format"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_export_excel_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_201_Verify whether the user is able to download the Grid Details in Excel Format");
        Allure.step("MyTasks_TC_201_Verify whether the user is able to download the Grid Details in Excel Format");
        TestUtility.validateIfTrue(findTaskComponent.testExcelDownloadInFindTasks(rowData.get("Download")));
        Allure.step("MyTasks_TC_201_File is downloaded in correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_201_File is downloaded in correct format");
    }

    @Test(description = "MyTasks_TC_202_Verify whether the user is able to search the task in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testFindTasks__test_search_valid_task_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_202_Verify whether the user is able to search the valid task in Find Task");
        Allure.step("MyTasks_TC_202_Verify whether the user is able to search the task in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchValidTaskFromFindTasks());
        Allure.step("MyTasks_TC_202_User is able to search the task in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_202_User is able to search the valid task in find tasks screen");
    }

    @Test(description = "MyTasks_TC_203_Verify whether the user is able to select multiple Tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_203_Verify whether the user is able to select multiple Tasks");
        Allure.step("MyTasks_TC_203_Verify whether the user is able to select multiple Tasks ");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksToReassign());
        Allure.step("MyTasks_TC_203_User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_203_User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "MyTasks_TC_147_148_203_Verify whether the user is able to reassign multiple Tasks to new Workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testFindTasks__test_select_multiple_tasks",groups = {"Regression"})
    public void testFindTasks__test_reassign_multiple_tasks_to_new_workgroup(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_147_148_203_Verify whether the user is able to reassign multiple Tasks to new Workgroup");
        Allure.step("MyTasks_TC_147_148_203_Verify whether the user is able to reassign multiple Tasks to new Workgroup");
        TestUtility.validateIfTrue(findTaskComponent.testReassignMultipleTasksToNewWorkgroup(rowData.get("Reassign"), rowData.get("Workgroup"), rowData.get("TaskType"), rowData.get("msgReassign")));
        Allure.step("MyTasks_TC_147_148_203_User is able to reassign multiple tasks to new Workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_147_148_203_User is able to reassign multiple tasks to new Workgroup");
    }

    @Test(description = "MyTasks_TC_204_Validate the user is not able to reassign if no task is selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_reassign_if_no_tasks_are_selected(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_204_Validate the user is not able to reassign if no task is selected");
        Allure.step("MyTasks_TC_204_Validate the user is not able to reassign if no task is selected");
        TestUtility.validateIfTrue(findTaskComponent.testReassignWithoutSelectingTask(rowData.get("msgSelectOne")));
        Allure.step("MyTasks_TC_204_User is unable to reassign if no tasks are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_204_User is unable to reassign if no tasks are selected");
    }

    @Test(description = "MyTasks_TC_205_Verify whether the user is able to select multiple Tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_different_workgroups(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_205_Verify whether the user is able to select multiple Tasks");
        Allure.step("MyTasks_TC_205_Verify whether the user is able to select multiple Tasks");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfDifferentWGsToReassign());
        Allure.step("MyTasks_TC_205_User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_205_User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "MyTasks_TC_205_Validate the user is not able to reassign if tasks of multiple workgroups are selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_different_workgroups",groups = {"Regression"})
    public void testFindTasks__test_reassign_if_multiple_tasks_of_different_workgroups_are_selected(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_205_Validate the user is not able to reassign if tasks of multiple workgroups are selected");
        Allure.step("MyTasks_TC_205_Validate the user is not able to reassign if no task is selected");
        TestUtility.validateIfTrue(findTaskComponent.testReassignForDifferentWorkGroupTasks(rowData.get("msgSelectSameWGTask")));
        Allure.step("MyTasks_TC_205_User is unable to reassign if tasks of multiple workgroups are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_205_User is unable to reassign if tasks of multiple workgroups are selected");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks of same status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_same_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks");
        Allure.step("Verify whether the user is able to select multiple Tasks ");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfSameStatusType());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Verify whether the user is able to change status of multiple Tasks of same status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_same_status_type",groups = {"Regression"})
    public void testFindTasks__test_change_status_of_multiple_tasks_of_same_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to change status of multiple Tasks of same status type");
        Allure.step("Verify whether the user is able to change status of multiple Tasks of same status type ");
        TestUtility.validateIfTrue(findTaskComponent.testChangeStatusOfMultipleTasksOfSameStatusType(rowData.get("Status1"), rowData.get("Status2"), rowData.get("StatusComments")));
        Allure.step("User is able to change status of multiple Tasks of same status type", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to change status of multiple Tasks of same status type");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks of different status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_different_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks of different status type");
        Allure.step("Verify whether the user is able to select multiple Tasks of different status type");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfDifferentStatus());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Verify whether the user is able to change status of multiple Tasks of different status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_different_status_type",groups = {"Regression"})
    public void testFindTasks__test_change_status_of_multiple_tasks_of_different_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to change status of multiple Tasks of different status type");
        Allure.step("Verify whether the user is able to change status of multiple Tasks of different status type");
        TestUtility.validateIfTrue(findTaskComponent.testChangeStatusOfMultipleTasksOfDifferentStatusType(rowData.get("msgStatusCannotChange")));
        Allure.step("Task status is not changed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task status is not changed");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks of different workgroup same status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_different_WG_same_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks of different workgroup same status type");
        Allure.step("Verify whether the user is able to select multiple Tasks of different workgroup same status type");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfDifferentWGSameStatus());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Verify whether the user is able to change status of multiple Tasks of different status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_different_WG_same_status_type",groups = {"Regression"})
    public void testFindTasks__test_change_status_of_multiple_tasks_of_different_WG_same_status_type(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to change status of multiple Tasks of different status type");
        Allure.step("Verify whether the user is able to change status of multiple Tasks of different status type");
        TestUtility.validateIfTrue(findTaskComponent.testChangeStatusOfMultipleTasks(rowData.get("msgStatusCannotChange")));
        Allure.step("Task status is not changed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to change status of multiple Tasks of different status type");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks of different workgroup and status type"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_different_WG_and_status_types(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks of different workgroup same status type");
        Allure.step("Verify whether the user is able to select multiple Tasks of different workgroup same status type");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfDifferentWGsAndStatus());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Verify whether the user is able to change status type of multiple Tasks of different wgs and status types"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_different_WG_and_status_types",groups = {"Regression"})
    public void testFindTasks__test_change_status_of_multiple_tasks_of_different_WG_and_status_types(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to change status type of multiple Tasks of different wgs and status types");
        Allure.step("Verify whether the user is able to change status type of multiple Tasks of different status type");
        TestUtility.validateIfTrue(findTaskComponent.testChangeStatusOfMultipleTasks(rowData.get("msgStatusCannotChange")));
        Allure.step("Task status is not changed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task status is not changed");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_to_reassign_within_WG(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks");
        Allure.step("Verify whether the user is able to select multiple Tasks ");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksToReassign());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the tasks in find tasks screen");
    }

    @Test(description = "Verify whether the user is able to reassign multiple Tasks within Workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_to_reassign_within_WG",groups = {"Regression"})
    public void testFindTasks__test_reassign_multiple_tasks_within_workgroup(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to reassign multiple Tasks within Workgroup");
        Allure.step("Verify whether the user is able to reassign multiple Tasks to new Workgroup");
        TestUtility.validateIfTrue(findTaskComponent.testReassignMultipleTasksWithinWorkgroup(rowData.get("ReAssigneeName"), rowData.get("msgReassignWithinWG")));
        Allure.step("User is able to reassign multiple tasks within Workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to reassign multiple tasks within Workgroup");
    }

    @Test(description = "Validate the user is not able to reassign within workgroup if no task is selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_reassign_within_workgroup_if_no_tasks_are_selected(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is not able to reassign if no task is selected");
        Allure.step("Validate the user is not able to reassign if no task is selected");
        TestUtility.validateIfTrue(findTaskComponent.testReassignWithinWGWithoutSelectingTask(rowData.get("msgSelectOne")));
        Allure.step("User is unable to reassign if no tasks are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to reassign if no tasks are selected");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks to reassign within Workgroups"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_of_different_workgroups_to_reassign_within_WG(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks");
        Allure.step("Verify whether the user is able to select multiple Tasks ");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksOfDifferentWGsToReassign());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Validate the user is not able to reassign if tasks of multiple workgroups are selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_of_different_workgroups_to_reassign_within_WG",groups = {"Regression"})
    public void testFindTasks__test_reassign_within_workgroup_if_multiple_tasks_of_different_workgroups_are_selected(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is not able to reassign if tasks of multiple workgroups are selected");
        Allure.step("Validate the user is not able to reassign if no task is selected");
        TestUtility.validateIfTrue(findTaskComponent.testReassignWithinWGForDifferentWorkGroupTasks(rowData.get("msgSelectSameWGTask")));
        Allure.step("User is unable to reassign if tasks of multiple workgroups are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to reassign if tasks of multiple workgroups are selected");
    }

    @Test(description = "Verify whether the user is able to select multiple Tasks to delete"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_select_multiple_tasks_to_delete(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to select multiple Tasks");
        Allure.step("Verify whether the user is able to select multiple Tasks ");
        TestUtility.validateIfTrue(findTaskComponent.testSelectMultipleTasksToDelete());
        Allure.step("User is able to select the tasks in find tasks screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select the valid tasks in find tasks screen");
    }

    @Test(description = "Verify the user is able to delete multiple Tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 34, dependsOnMethods = "testFindTasks__test_select_multiple_tasks_to_delete",groups = {"Regression"})
    public void testFindTasks__test_verify_delete_multiple_tasks(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the contents of reassigned task");
        Allure.step("Verify the contents of reassigned task");
        TestUtility.validateIfTrue(findTaskComponent.testDeleteMultipleTasks(rowData.get("Delete"), rowData.get("msgDeleteTask"), rowData.get("msgDeleteConfirm")));
        Allure.step("User is unable to reassign if tasks of multiple workgroups are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to reassign if tasks of multiple workgroups are selected");
    }

    @Test(description = "Validate the user is not able to reassign within workgroup if no task is selected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 35, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_delete_if_no_tasks_are_selected(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the user is not able to delete if no task is selected");
        Allure.step("Validate the user is not able to delete if no task is selected");
        TestUtility.validateIfTrue(findTaskComponent.testDeleteWithoutSelectingTask(rowData.get("msgSelectOne")));
        Allure.step("User is unable to delete if no tasks are selected", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is unable to delete if no tasks are selected");
    }

    @Test(description = "Verify whether the user is able to search by task ID in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 36, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_taskID_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by taskID");
        Allure.step("Verify whether the user is able to search the task in Find Task by taskID");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByTaskIDInFindTasksScreen());
        Allure.step("User is able to search the task in find tasks screen using taskID", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using taskID");
    }

    @Test(description = "Verify whether the user is able to search by Client ID in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 37, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_clientID_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by clientID");
        Allure.step("Verify whether the user is able to search the task in Find Task by clientID");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByClientIDInFindTasksScreen(rowData.get("FindByClientID")));
        Allure.step("User is able to search the task in find tasks screen using clientID", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using clientID");
    }

    @Test(description = "Verify whether the user is able to search by Client Name in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 38, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_clientName_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by client name");
        Allure.step("Verify whether the user is able to search the task in Find Task by client name");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByClientNameInFindTasksScreen(rowData.get("FindByClientName")));
        Allure.step("User is able to search the task in find tasks scree using client name", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using client name");
    }

    @Test(description = "Verify whether the user is able to search by text in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 39, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_text_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by text");
        Allure.step("Verify whether the user is able to search the task in Find Task by text");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByTextInFindTasksScreen(rowData.get("FindByText")));
        Allure.step("User is able to search the task in find tasks screen using text", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using text");
    }

    @Test(description = "Verify whether the user is able to search by summary in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 40, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_summary_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by summary");
        Allure.step("Verify whether the user is able to search the task in Find Task by summary");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByTextInSDInFindTasksScreen(rowData.get("FindBySummary")));
        Allure.step("User is able to search the task in find tasks screen using summary", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using summary");
    }

    @Test(description = "Verify whether the user is able to search by created user in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 41, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_created_user_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by created user");
        Allure.step("Verify whether the user is able to search the task in Find Task by created user");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByCreatedUserInFindTasksScreen(rowData.get("FindByCreatedUser")));
        Allure.step("User is able to search the task in find tasks screen using created user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using created user");
    }

    @Test(description = "Verify whether the user is able to search by created user in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 42, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_assignee_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by assigned user");
        Allure.step("Verify whether the user is able to search the task in Find Task by assigned user");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByAssigneeInFindTasksScreen(rowData.get("FindByAssignedUser")));
        Allure.step("User is able to search the task in find tasks screen using assigned user", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using assigned user");
    }

    @Test(description = "Verify whether the user is able to search by workgroup in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 42, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_workgroup_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by workgroup");
        Allure.step("Verify whether the user is able to search the task in Find Task by workgroup");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByWorkGroupInFindTasksScreen(rowData.get("FindByWG")));
        Allure.step("User is able to search the task in find tasks screen using workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using workgroup");
    }

    @Test(description = "Verify whether the user is able to search by task type in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 43, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_task_type_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by task type");
        Allure.step("Verify whether the user is able to search the task in Find Task by task type");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByTaskTypeInFindTasksScreen(rowData.get("FindByWG"), rowData.get("FindByTaskType")));
        Allure.step("User is able to search the task in find tasks screen using task type", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using task type");
    }

    @Test(description = "Verify whether the user is able to search by Status in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 44, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_status_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by Status");
        Allure.step("Verify whether the user is able to search the task in Find Task by Status");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByStatusInFindTasksScreen(rowData.get("FindByStatus")));
        Allure.step("User is able to search the task in find tasks screen using Status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using Status");
    }

    @Test(description = "Verify whether the user is able to search by priority in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 45, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_priority_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search the valid task in Find Task by priority");
        Allure.step("Verify whether the user is able to search the task in Find Task by priority");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByPriorityInFindTasksScreen(rowData.get("FindByPriority")));
        Allure.step("User is able to search the task in find tasks screen using priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the valid task in find tasks screen using priority");
    }

    @Test(description = "Verify whether the user is able to search by Updated From and To Date Ranges in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 45, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_updated_from_to_dates_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search by Updated From and To Date Ranges in Find Task");
        Allure.step("Verify whether the user is able to search by Updated From and To Date Ranges in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByUpdatedFromAndToDatesInFindTasksScreen(rowData.get("UFDay"), rowData.get("UFMonth"), rowData.get("UFYear"), rowData.get("UTDay"), rowData.get("UTMonth"), rowData.get("UTYear")));
        Allure.step("User is able to search the task in find tasks screen using updated from and to dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the task in find tasks screen using updated from and to dates");
    }

    @Test(description = "Verify whether the user is able to search by Planned From and To Date Ranges in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 46, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_planned_from_to_dates_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search by Planned From and To Date Ranges in Find Task");
        Allure.step("Verify whether the user is able to search by Planned From and To Date Ranges in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByPlannedFromAndToDatesInFindTasksScreen(rowData.get("PFDay"), rowData.get("PFMonth"), rowData.get("PFYear"),
                rowData.get("PTDay"), rowData.get("PTMonth"), rowData.get("PTYear")));
        Allure.step("User is able to search the task in find tasks screen using planned from and to dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the task in find tasks screen using planned from and to dates");
    }

    @Test(description = "Verify whether the user is able to search by Created From and To Date Ranges in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 47, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_created_from_to_dates_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search by Created From and To Date Ranges in Find Task");
        Allure.step("Verify whether the user is able to search by Created From and To Date Ranges in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByCreatedFromAndToDatesInFindTasksScreen(rowData.get("CFDay"), rowData.get("CFMonth"), rowData.get("CFYear"), rowData.get("CTDay"), rowData.get("CTMonth"), rowData.get("CTYear")));
        Allure.step("User is able to search the task in find tasks screen using created from and to dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the task in find tasks screen using created from and to dates");
    }

    @Test(description = "Verify whether the user is able to search by Resolution Due From and To Date Ranges in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 48, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_resolution_due_from_to_dates_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search by Resolution Due From and To Date Ranges in Find Task");
        Allure.step("Verify whether the user is able to search by Resolution Due From and To Date Ranges in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByResolutionFromAndToDatesInFindTasksScreen(rowData.get("ResolutionFDay"), rowData.get("ResolutionFMonth"), rowData.get("ResolutionFYear"), rowData.get("ResolutionTDay"), rowData.get("ResolutionTMonth"), rowData.get("ResolutionTYear")));
        Allure.step("User is able to search the task in find tasks screen using Resolution Due from and to dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the task in find tasks screen using Resolution Due from and to dates");
    }

    @Test(description = "Verify whether the user is able to search by Response Due From and To Date Ranges in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 49, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_search_by_response_due_from_to_dates_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to search by Response Due From and To Date Ranges in Find Task");
        Allure.step("Verify whether the user is able to search by Response Due From and To Date Ranges in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testSearchByResponseDueFromAndToDatesInFindTasksScreen(rowData.get("ResponseFDay"), rowData.get("ResponseFMonth"), rowData.get("ResponseFYear"), rowData.get("ResponseTDay"), rowData.get("ResponseTMonth"), rowData.get("ResponseTYear")));
        Allure.step("User is able to search the task in find tasks screen using Response Due from and to dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to search the task in find tasks screen using Response Due from and to dates");
    }

    @Test(description = "Verify whether the user is able to reset the search details in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 50, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_reset_search_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to reset the search details in Find Task");
        Allure.step("Verify whether the user is able to reset the search details in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testResetSearchInFindTasksScreen(rowData.get("FindByAssignedUser"), rowData.get("FindByStatus")));
        Allure.step("User is able to reset the search details in Find Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to reset the search details in Find Tasks");
    }

    @Test(description = "Verify whether the selected filters in advance search are displayed in Selected Filters Section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 51, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_selected_filters_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the selected filters in advance search are displayed in Selected Filters Section");
        Allure.step("Verify whether the selected filters in advance search are displayed in Selected Filters Section");
        TestUtility.validateIfTrue(findTaskComponent.testSelectedFiltersInFindTasksScreen(rowData.get("FindByAssignedUser"), rowData.get("FindByStatus")));
        Allure.step("Selected filters in advance search are displayed in Selected Filters Section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Selected filters in advance search are displayed in Selected Filters Section");
    }

    @Test(description = "Verify whether the user is able to delete the selected filters in Find Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 52, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testFindTasks__test_delete_selected_filters_in_find_tasks_screen(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to delete the selected filters in Find Task");
        Allure.step("Verify whether the user is able to delete the selected filters in Find Task");
        TestUtility.validateIfTrue(findTaskComponent.testDeleteSelectedFiltersInFindTasksScreen(rowData.get("FindByAssignedUser"), rowData.get("FindByStatus")));
        Allure.step("User is able to delete the selected filters in Find Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to delete the selected filters in Find Task");
    }
}