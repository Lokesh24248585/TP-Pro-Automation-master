package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.TimeTrackingComponent;
import testcomponents.tpproRoadMap.UserProvisionComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testTimeTracking extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        UserProvisionComponent upComponent = new UserProvisionComponent(tc.getDriver(), extentTest);
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify user is able to navigate to task summary screen by opening a task from find tasks"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__openTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to task summary screen by opening a task from find tasks");
        Allure.step("Verify user is able to navigate to task summary screen by opening a task from find tasks");
        timeComponent.openRequiredTask();
        Allure.step("User is able to navigate to task summary screen by opening a task from find tasks successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to task summary screen by opening a task from find tasks successfully");
    }

    @Test(description = "Verify the timer related icons are displayed or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__timerIcons(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the timer related icons are displayed or not");
        Allure.step("Verify the timer related icons are displayed or not");
        timeComponent.timerIcons();
        Allure.step("The timer related icons are not displayed ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The timer related icons are not displayed ");
    }

    @Test(description = "Verify user is able to create a sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__createSubTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to create a sub task");
        Allure.step("Verify user is able to create a sub task");
        timeComponent.getParentTaskDetails();
        TestUtility.validateIfTrue(timeComponent.createSubtask());
        TestUtility.setPropertyFileData("Subtask1", TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("User is able to create a sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a sub task successfully");
    }

    @Test(description = "Verify if the user is able to open the task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__openTaskForFirstEdit(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to open the task");
        Allure.step("Verify if the user is able to open the task");
        timeComponent.navigateToFindTasks();
        //timeComponent.searchTask(TestUtility.getPropertyFileData("ChildTaskId"));
        timeComponent.openTask(TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("The task screen is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The task screen is opened");
    }

    @Test(description = "Verify if the user is able to edit the task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__editTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to edit the task");
        Allure.step("Verify if the user is able to edit the task");
        timeComponent.editTask();
        Allure.step("The edit task screen is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The edit task screen is opened");
    }

    @Test(description = "Verify if the timer is already running"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__verifyAlreadyRunningtimer(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the timer is already running");
        Allure.step("Verify if the timer is already running");
        timeComponent.verifyAlreadyRunningtimer();
        Allure.step("The timer is not started", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The timer is not started");
    }

    @Test(description = "Verify if the timer is started"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__verifytimerIsStarted(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the timer is started");
        Allure.step("Verify if the timer is started");
        timeComponent.verifytimerIsStarted(rowData.get("msgTimerStart"));
        Allure.step("The timer is started successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The timer is started successfully");
    }

    @Test(description = "Verify changing the status of the task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testTimeTracking__verifytimerIsStarted")
    public void testTimeTracking__verifyStatusChangeOfTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the status of the task");
        Allure.step("Verify changing the status of the task");
        timeComponent.changeStatus(rowData.get("msgTimerPaused"));
        Allure.step("The status of the task is edited successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The status of the task is edited successfully");
    }

    @Test(description = "Verify changing the description of the task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testTimeTracking__verifyStatusChangeOfTask")
    public void testTimeTracking__verifyDescriptionChangeOfTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify changing the description of the task");
        Allure.step("Verify changing the description of the task");
        timeComponent.changeDescription(rowData.get("msgResumeTimer"), rowData.get("description"));
        Allure.step("The description of the task is edited successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The description of the task is edited successfully");
    }

    @Test(description = "Verify user is able to update the changes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testTimeTracking__verifyDescriptionChangeOfTask")
    public void testTimeTracking__verifytaskIsEdited(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to update the changes");
        Allure.step("Verify user is able to update the changes");
        timeComponent.verifytaskIsEdited(rowData.get("msgEditTask"));
        Allure.step("user is able to update the changes successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to update the changes successfully");
    }

    @Test(description = "Verify user is able to stop the timer"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testTimeTracking__verifytaskIsEdited")
    public void testTimeTracking__verifytimerIsStopped(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to stop the timer");
        Allure.step("Verify user is able to stop the timer");
        timeComponent.verifytimerIsStopped(rowData.get("msgStopTimer"), rowData.get("msgEditTask"));
        Allure.step("user is able to stop the timer successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "user is able to stop the timer successfully");
    }

    @Test(description = "Verify if the updated data is populated under time tracking tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testTimeTracking__verifytaskIsEdited")
    public void testTimeTracking__verifytimeTrackingTab(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the updated data is populated under time tracking tab");
        Allure.step("Verify if the updated data is populated under time tracking tab");
        timeComponent.verifytimeTrackingTab();
        Allure.step("The updated data is populated under time tracking tab successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The updated data is populated under time tracking tab successfully");
    }

    @Test(description = "Verify if the user is able to pause the timer"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testTimeTracking__verifytaskIsEdited")
    public void testTimeTracking__testPauseTimer(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to pause the timer");
        Allure.step("Verify if the user is able to pause the timer");
        timeComponent.testPauseTimer(rowData.get("msgTimerStart"), rowData.get("msgTimerPaused"));
        Allure.step("The user is able to pause the timer successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to pause the timer successfully");
    }

    @Test(description = "Verify if the timer is getting resumed from the paused time"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testTimeTracking__testPauseTimer")
    public void testTimeTracking__testResumedTimer(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the timer is getting resumed from the paused time");
        Allure.step("Verify if the timer is getting resumed from the paused time");
        timeComponent.testResumedTimer(rowData.get("msgResumeTimer"));
        Allure.step("The timer is getting resumed from the paused time successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The timer is getting resumed from the paused time successfully");
    }

    @Test(description = "Validate if the pause icon is displayed after user resumed the timer"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testTimeTracking__testResumedTimer")
    public void testTimeTracking__validatePauseIconAfterResumed(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate if the pause icon is displayed after user resumed the timer");
        Allure.step("Validate if the pause icon is displayed after user resumed the timer");
        timeComponent.validatePauseIconAfterResumed();
        Allure.step("The pause icon is displayed after user resumed the timer successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The pause icon is displayed after user resumed the timer successfully");
    }

    @Test(description = "Verify user is able to create a sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__createSubTask2(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to create a sub task");
        Allure.step("Verify user is able to create a sub task");
        timeComponent.navigateToFindTasks();
        timeComponent.openTask(TestUtility.getPropertyFileData("ParentTask"));
        TestUtility.validateIfTrue(timeComponent.createSubtask());
        TestUtility.setPropertyFileData("Subtask2", TestUtility.getPropertyFileData("ChildTaskId"));
        Allure.step("User is able to create a sub task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create a sub task successfully");
    }

    @Test(description = "Verify user is able to change status of sub task to Closed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testTimeTracking__createSubTask2")
    public void testTimeTracking__changeStatusToClosed(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to change status of sub task to Closed");
        Allure.step("Verify user is able to change status of sub task to Closed");
        timeComponent.changeStatusToClosed("Closed", rowData.get("msgEditTask"), rowData.get("msgTimerStart"));
        Allure.step("User is able to change status of sub task to Closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to change status of sub task to Closed successfully");
    }

    @Test(description = "Verify if the user is able to open the closed status task for edit"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testTimeTracking__changeStatusToClosed")
    public void testTimeTracking__openClosedTaskForFirstEdit(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to open the closed status task for edit");
        Allure.step("Verify if the user is able to open the closed status task for edit");
        timeComponent.navigateToFindTasks();
        timeComponent.openTask(TestUtility.getPropertyFileData("ChildTaskId"));
        timeComponent.editTask();
        Allure.step("The user is able to open the closed status task for edit", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to open the closed status task for edit");
    }

    @Test(description = "Verify if the timer is started for the closed task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testTimeTracking__openClosedTaskForFirstEdit")
    public void testTimeTracking__timerForClosedTask(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the timer is started for the closed task");
        Allure.step("Verify if the timer is started for the closed task");
        timeComponent.timerForClosedTask(rowData.get("msgTimerStart"));
        Allure.step("The timer is not started for the closed task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The timer is not started for the closed task");
    }

    @Test(description = "Verify user is able to navigate to User Time tracking report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testTimeTracking__navigateToUserTimeTrackingReport(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to User Time tracking report");
        Allure.step("Verify user is able to navigate to User Time tracking report");
        timeComponent.navigateToUserTimeTrackingReport();
        Allure.step("The user is able to navigate to User Time tracking report successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate to User Time tracking report successfully");
    }

    @Test(description = "Verify user is able to generate the User Time tracking report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testTimeTracking__navigateToUserTimeTrackingReport")
    public void testTimeTracking__verifyReportIsgenerated(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to generate the User Time tracking report");
        Allure.step("Verify user is able to generate the User Time tracking report");
        timeComponent.verifyReportIsgenerated("AI Email Extraction", TestUtility.getPropertyFileData("UID"));
        Allure.step("The user is able to generate the User Time tracking report successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able togenerate the User Time tracking report successfully");
    }

    @Test(description = "Verify the data under each columns are displayed in User Time tracking report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testTimeTracking__verifyReportIsgenerated")
    public void testTimeTracking__validateColumns(Map<String, String> rowData) {

        TimeTrackingComponent timeComponent = new TimeTrackingComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the columns are displayed in User Time tracking report");
        Allure.step("Verify all the columns are displayed in User Time tracking report");
        timeComponent.validateDataInColumns("AI Email Extraction", TestUtility.getPropertyFileData("UID"));
        Allure.step("The data under each columns are displayed in User Time tracking report successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data under each columns are displayed in User Time tracking report successfully");
    }
}