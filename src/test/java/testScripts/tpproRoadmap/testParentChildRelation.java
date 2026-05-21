package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.ParentChildComponent;
import testconfig.SeleniumTestManager;

import java.text.ParseException;
import java.util.Map;

public class testParentChildRelation extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to navigate to task summary screen by opening a task from find tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__openTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to task summary screen by opening a task from find tasks");
        Allure.step("Verify user is able to navigate to task summary screen by opening a task from find tasks");
        pcComponent.testCreateNewTask();
        pcComponent.openRequiredTask();
        Allure.step("User is able to navigate to task summary screen by opening a task from find tasks successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to task summary screen by opening a task from find tasks successfully");
    }

    @Test(description = "Verify user is able to create a sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__createSubTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to create a sub task");
        Allure.step("Verify user is able to create a sub task");
        pcComponent.getParentTaskDetails();
        TestUtility.validateIfTrue(pcComponent.createSubtask());
        TestUtility.setPropertyFileData("Subtask1", TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("User is able to create a sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a sub task successfully");
    }

    @Test(description = "Verify that the fields of the Parent Task ID is cloned in the Sub Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyClonedDetails(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the fields of the Parent Task ID is cloned in the Sub Task");
        Allure.step("Verify that the fields of the Parent Task ID is cloned in the Sub Task");
        TestUtility.validateIfTrue(pcComponent.verifyClonedDetails());
        Allure.step("The fields of the Parent Task ID is cloned in the Sub Task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The fields of the Parent Task ID is cloned in the Sub Task successfully");
    }

    @Test(description = "Verify that comments notepad and audit fields of the Parent Task ID are not cloned in the Sub Task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyCommentsSection(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that comments notepad and audit fields of the Parent Task ID are not cloned in the Sub Task");
        Allure.step("Verify that comments notepad and audit fields of the Parent Task ID are not cloned in the Sub Task");
        TestUtility.validateIfTrue(pcComponent.testOtherFieldsCloned());
        Allure.step("Comments notepad and audit fields of the Parent Task ID are not cloned in the Sub Task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comments notepad and audit fields of the Parent Task ID are not cloned in the Sub Task");
    }

    @Test(description = "Create multiple subtasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__createMultipleSubtasks(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Create multiple subtasks");
        Allure.step("Create multiple subtasks");
        pcComponent.navigateToHomePage();
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        pcComponent.createSubtask();
        TestUtility.setPropertyFileData("Subtask2", TestUtility.getPropertyFileData("ChildTaskId"));
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        pcComponent.createSubtask();
        TestUtility.setPropertyFileData("Subtask3", TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("Multiple subtasks are created", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Multiple subtasks are created");
    }

    @Test(description = "Verify opening the first subtask to change status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningFirstSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening the first subtask to change status");
        Allure.step("Verify opening the first subtask to change status");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask1"));
        Allure.step("The task summary screen of the First subtask is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The task summary screen of the First subtask is displayed successfully");
    }

    @Test(description = "Verify changing the status of the first subtask to closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfFirstSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the status of the first subtask to closed");
        Allure.step("Verify changing the status of the first subtask to closed");
        pcComponent.changeStatusToClosed(rowData.get("msgEditTask"));
        Allure.step("The status of the First subtask is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the First subtask is changed successfully");
    }

    @Test(description = "Verify opening the Second subtask to change status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningSecondSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening the Second subtask to change status");
        Allure.step("Verify opening the Second subtask to change status");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask2"));
        Allure.step("The task summary screen of the Second subtask is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The task summary screen of the Second subtask is displayed successfully");
    }

    @Test(description = "Verify changing the status of the Second subtask to closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfSecondSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the status of the Second subtask to closed");
        Allure.step("VVerify changing the status of the Second subtask to closed");
        pcComponent.changeStatusToClosed(rowData.get("msgEditTask"));
        Allure.step("The status of the Second subtask is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the Second subtask is changed successfully");
    }

    @Test(description = "Verify opening the Third subtask to change status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningThirdSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening the Third subtask to change status");
        Allure.step("Verify opening the Third subtask to change status");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask3"));
        Allure.step("The task summary screen of the Third subtask is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The task summary screen of the Third subtask is displayed successfully");
    }

    @Test(description = "Verify changing the status of the Third subtask to closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfThirdSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the status of the Third subtask to closed");
        Allure.step("Verify changing the status of the Third subtask to closed");
        pcComponent.changeStatusToClosed(rowData.get("msgEditTask"));
        Allure.step("The status of the Third subtask is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the Third subtask is changed successfully");
    }

    @Test(description = "Verify the status of the Parent task is updated to closed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfParentTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status of the Parent task is updated to closed or not");
        Allure.step("Verify the status of the Parent task is updated to closed or not");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        pcComponent.verifyStatusOfTask();
        if (pcComponent.verifyStatusOfTask()) {
            pcComponent.verifyDeletingParentTask(rowData.get("msgRelatedSubtaskDel"), rowData.get("msgDelConfirm"));
        }
        Allure.step("The status of the Parent task is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the Parent task is updated successfully");
    }

    @Test(description = "Create multiple subtasks to check whether their status gets changed if the corresponding parent task is closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__createSubtasks(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Create multiple subtasks");
        Allure.step("Create multiple subtasks");
        pcComponent.navigateToHomePage();
        pcComponent.openRequiredTask();
        pcComponent.getParentTaskDetails();
        pcComponent.createSubtask();
        TestUtility.setPropertyFileData("Subtask1", TestUtility.getPropertyFileData("ChildTaskId"));
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        pcComponent.createSubtask();
        TestUtility.setPropertyFileData("Subtask2", TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("Multiple subtasks are created successfully to check whether their status gets changed if the corresponding parent task is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Multiple subtasks are created successfully to check whether their status gets changed if the corresponding parent task is closed");
    }

    @Test(description = "Validate user is on home page to update the task type of sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyHomePageDisplayToUpdateSLAofSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is on home page to update the task type of sub task");
        Allure.step("Validate user is on home page to update the task type of sub task");
        pcComponent.navigateToHomePage();
        Allure.step("TPPro Homepage is displayed successfully to update the task type of sub task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TPPro Homepage is displayed successfully to update the task type of sub task");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to update the task type of sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__navigateToFindTaskScreenToUpdateSLAofSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to update the task type of sub task");
        Allure.step("Verify user is able to navigate to find tasks screen to update the task type of sub task");
        pcComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to update the task type of sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to update the task type of sub task successfully");
    }

    @Test(description = "Verify user is able to edit the task type of sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__editTaskType(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to edit the task type of sub task");
        Allure.step("Verify user is able to navigate to edit the task type of sub task");
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask2"));
        pcComponent.editTasktype(rowData.get("tasktype1"), rowData.get("msgEditTask"));
        Allure.step("User is able to edit the task type of sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit the task type of sub task successfully");
    }

    @Test(description = "Verify resolution sla is updated based on selected task type of sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyResolutionSLA(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify resolution sla is updated based on selected task type of sub task");
        Allure.step("Verify resolution sla is updated based on selected task type of sub task");
        pcComponent.resolutionSLAcheck(rowData.get("resolutionSLA"));
        Allure.step("Resolution sla is updated based on selected task type of sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Resolution sla is updated based on selected task type of sub task successfully");
    }

    @Test(description = "Verify resolution due date is updated based on selected task type of sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyResolutionDueDate(Map<String, String> rowData) throws ParseException {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify resolution due date is updated based on selected task type of sub task");
        Allure.step("Verify resolution due date is updated based on selected task type of sub task");
        pcComponent.resolutionDueDateCheck();
        Allure.step("Resolution due date is updated based on selected task type of sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Resolution due date is updated based on selected task type of sub task successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to edit parent task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__navigateToFindTaskScreenToEditParentTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to edit parent task");
        Allure.step("Verify user is able to navigate to find tasks screen to edit parent task");
        pcComponent.navigateToHomePage();
        pcComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to edit parent task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to edit parent task successfully");
    }

    @Test(description = "Verify edit the details of parent task after creating the sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__editDetailsOfParenttask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify edit the details of parent task after creating the sub task");
        Allure.step("Verify edit the details of parent task after creating the sub task");
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        pcComponent.editTaskDetails(rowData.get("clientEmail"), rowData.get("msgEditTask"));
        Allure.step("The details of the Parent task after creating the sub task is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The details of the Parent task after creating the sub task is changed successfully");
    }

    @Test(description = "Verify opening sub task to check if the edited details of parent task are reflected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningRespectiveSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening sub task to check if the edited details of parent task are reflected");
        Allure.step("Verify opening sub task to check if the edited details of parent task are reflected");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask1"));
        Allure.step("The sub task of the corresponding parent task is opened successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The sub task of the corresponding parent task is opened successfully");
    }

    @Test(description = "Verify if the edited details of parent task after creating the sub task are reflected in the corresponding sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testParentChildRelation__verifyOpeningRespectiveSubtask")
    public void testParentChildRelation__verifyIfanychangesAreReflectedInsubtasks(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the edited details of parent task after creating the sub task are reflected in the corresponding sub task");
        Allure.step("Verify if the edited details of parent task after creating the sub task are reflected in the corresponding sub task");
        pcComponent.verifyIfanychangesAreReflectedIntask(rowData.get("clientEmail"));
        Allure.step("The changes that are made in parent task after creating sub task are not reflected in subtask", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The changes that are made in parent task after creating sub task are not reflected in subtask");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to edit Sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__navigateToFindTaskScreenToEditSubTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to edit Sub task");
        Allure.step("Verify user is able to navigate to find tasks screen to edit Sub task");
        pcComponent.navigateToHomePage();
        pcComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to edit Sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to edit Sub task successfully");
    }

    @Test(description = "Verify edit the details of Sub task after creating"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__editDetailsOfSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify edit the details of Sub task after creating the sub task");
        Allure.step("Verify edit the details of Sub task after creating the sub task");
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask2"));
        pcComponent.editTaskDetails("auti1@wns.com", rowData.get("msgEditTask"));
        Allure.step("The details of the Sub task after creating is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The details of the Sub task after creating is changed successfully");
    }

    @Test(description = "Verify opening parent task to check if the edited details of sub task are reflected"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningRespectiveparenttask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening parent task to check if the edited details of sub task are reflected");
        Allure.step("Verify opening parent task to check if the edited details of sub task are reflected");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        Allure.step("The sub task of the corresponding parent task is opened successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The sub task of the corresponding parent task is opened successfully");
    }

    @Test(description = "Verify if the edited details of sub task after creating are reflected in the corresponding parent task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyIfanychangesAreReflectedInparenttask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the edited details of sub task after creating are reflected in the corresponding parent task");
        Allure.step("Verify if the edited details of sub task after creating are reflected in the corresponding parent task");
        pcComponent.verifyIfanychangesAreReflectedIntask("auti1@wns.com");
        Allure.step("The changes that are made in sub task after creating are not reflected in parent task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The changes that are made in sub task after creating  are not reflected in parent task");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to add comments to Sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__navigateToFindTaskScreenToAddCommentsToSubTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to add comments to Sub task");
        Allure.step("Verify user is able to navigate to find tasks screen to add comments to Sub task");
        pcComponent.navigateToHomePage();
        pcComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to add comments to Sub task  successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to add comments to Sub task successfully");
    }

    @Test(description = "Verify add comments section is displayed or not for sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyaddCommentsSectionOfSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify add comments section is displayed or not for sub task");
        Allure.step("Verify add comments section is displayed or not for sub task");
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask2"));
        pcComponent.verifyaddCommentSection();
        Allure.step("The add comment section exists for the sub task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The add comment section exists for the sub task");
    }

    @Test(description = "Verify if the parent task comments are present in sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyclonedCommentsInSubtask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the parent task comments are present in sub task");
        Allure.step("Verify if the parent task comments are present in sub task");
        pcComponent.testCommentSectionCloned();
        Allure.step("The parent task related comments are not displayed in this sub task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The parent task related comments are not displayed in this sub task");
    }

    @Test(description = "Verify if the sub task creation comments are present or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifysubtaskCreationCommentsInCommentsSection(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the sub task creation comments are present or not");
        Allure.step("Verify if the sub task creation comments are present or not");
        pcComponent.testsubtaskCreationCommentsInCommentsSection();
        Allure.step("The sub task creation comments are displayed in this sub task comment section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The sub task creation comments are displayed in this sub task comment section");
    }

    @Test(description = "Verify if the user is able to add comments in sub task or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__addCommentsInCommentsSection(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to add comments in sub task or not");
        Allure.step("Verify if the user is able to add comments in sub task or not");
        pcComponent.testaddCommentsInCommentsSection(rowData.get("msgEditTask"));
        Allure.step("The user is able to add comments in sub task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to add comments in sub task");
    }

    @Test(description = "Verify if the user is able to see delete icon in comments section for the newly added comment"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 32, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyDeleteIconInCommentsSection(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to see delete icon in comments section for the newly added comment");
        Allure.step("Verify if the user is able to see delete icon in comments section for the newly added comment");
        pcComponent.testDeleteIconDisplay();
        Allure.step("The delete icon is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The delete icon is displayed successfully");
    }

    @Test(description = "Verify if the user is able to delete the newly added comment"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyDeleteComment(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to delete the newly added comment");
        Allure.step("Verify if the user is able to delete the newly added comment");
        pcComponent.testDeleteComment(rowData.get("msgDelete"), rowData.get("msgDelConfirm"));
        Allure.step("The comment is deleted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The comment is deleted successfully");
    }

    @Test(description = "Verify changing the status of the Parent task to closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 35, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfParenttask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the status of the Parent task to closed");
        Allure.step("Verify changing the status of the Parent task to closed");
        pcComponent.changeStatusToClosed(rowData.get("msgEditTask"));
        Allure.step("The status of the Parent task is changed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the Parent task is changed successfully");
    }

    @Test(description = "Verify the status of the corresponding sub tasks is updated to closed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 36, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyStatusChangeOfSubTasks(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the status of the corresponding sub tasks is updated to closed or not");
        Allure.step("Verify the status of the corresponding sub tasks is updated to closed or not");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask1"));
        pcComponent.verifyStatusOfTask();
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("Subtask2"));
        pcComponent.verifyStatusOfTask();
        Allure.step("The status of the corresponding sub tasks is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the corresponding sub tasks is updated successfully");
    }

    @Test(description = "Verify opening the Parent task to delete"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 37, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyOpeningParenttasktodelete(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify opening the Parent task to delete");
        Allure.step("Verify opening the Parent task to delete");
        pcComponent.navigateToFindTasks();
        pcComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        Allure.step("The task summary screen of the Parent task is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The task summary screen of the Parent task is displayed successfully");
    }

    @Test(description = "Verify user is able to click on delete "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 38, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyDeleteIconOfParentTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to click on delete");
        Allure.step("Verify user is able to click on delete");
        pcComponent.verifyDeleteIconOfParentTask();
        Allure.step("The delete icon in Parent task is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The delete icon in Parent task is displayed successfully");
    }

    @Test(description = "Verify user is able to get the pop up while deleting the parent task or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 39, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyDeletePopUpofParentTask(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the pop up while deleting the parent task or not");
        Allure.step("Verify user is able to get the pop up while deleting the parent task or not");
        pcComponent.verifyDeletingParentTask(rowData.get("msgRelatedSubtaskDel"), rowData.get("msgDelConfirm"));
        Allure.step("The user is able to get the pop up while deleting the parent task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to get the pop up while deleting the parent task successfully");
    }

    @Test(description = "Verify parent task is deleted or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 40, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyConfirmParentTaskDeletion(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify parent task is deleted or not");
        Allure.step("Verify parent task is deleted or not");
        pcComponent.verifyTaskIsDeleted(TestUtility.getPropertyFileData("ParentTask"));
        Allure.step("The Parent task is deleted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The Parent task is deleted successfully");
    }

    @Test(description = "Verify the corresponding sub tasks are deleted or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 41, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testParentChildRelation__verifyCorrespondingSubTasksDeletion(Map<String, String> rowData) {

        ParentChildComponent pcComponent = new ParentChildComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the corresponding sub tasks are deleted or not");
        Allure.step("Verify the corresponding sub tasks are deleted or not");
        pcComponent.verifyTaskIsDeleted(TestUtility.getPropertyFileData("Subtask1"));
        pcComponent.verifyTaskIsDeleted(TestUtility.getPropertyFileData("Subtask2"));
        Allure.step("The corresponding sub tasks are deleted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The corresponding sub tasks are deleted successfully");
    }
}