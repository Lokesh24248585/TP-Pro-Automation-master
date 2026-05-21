package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.text.ParseException;

@Log4j2
public class ReassignTaskToNewWGComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTasksPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public ReassignTaskToNewWGComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTasksPageobject = new FindTasksPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.taskSummaryPageobject = (TaskSummaryPageObject) pageobject;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    public static boolean status = true;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public void setData(String name, String text) {
        TestUtility.setPropertyFileData(name, text);
        extentTest.log(Status.INFO, name + ":" + text);
        Allure.step(name + ":" + text);
        log.info(name + ":" + text);
    }

    public void validateDataValue(WebElement element, String text, String label) {
        tu.validateNotEquals(element.getAttribute("value"), text, label + " data is not same");
        extentTest.log(Status.PASS, "Summary :" + element.getAttribute("value"));
        Allure.step("Summary :" + element.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
        log.info("Summary :" + element.getAttribute("value"));
    }

    public void validateText(WebElement element, String text, String label) {
        System.out.println(element.getText());
        System.out.println(text);
        String text1 = element.getText().replaceAll(" ", "");
        String text2 = text.replaceAll(" ", "");
        tu.validateEquals(text1, text2);
        extentTest.log(Status.PASS, label + ":" + element.getText());
        Allure.step(label + ":" + element.getText(), io.qameta.allure.model.Status.PASSED);
        log.info(label + ":" + element.getText());
    }

    public boolean testCancelReassignedTaskToNewWG(String workGroup, String taskType) {
        try {
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignToNewWG, 30);
            setData("Resolution Due Date", taskSummaryPageobject.resolutionDueDate.getText());
            setData("Response Due Date", taskSummaryPageobject.responseDueDate.getText());
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignToNewWG, getDriver());
            extentTest.log(Status.INFO, "Click on Reassign ToNew WorkGroup Icon in summary page");
            Allure.step("Click on Reassign ToNew WorkGroup Icon in summary page");
            log.info("Click on Reassign ToNew WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignToNewWG);
            tu.waitUntilVisible(taskSummaryPageobject.selectWorkGroup, 40);
            extentTest.log(Status.INFO, "Select Workgroup");
            Allure.step("Select Workgroup");
            log.info("Select Workgroup");
            selectValueFromDropDown(taskSummaryPageobject.selectWorkGroup, workGroup);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Select Task type");
            Allure.step("Select Task type");
            log.info("Select Task type");
            tu.waitFor(2);
            selectValueFromDropDown(taskSummaryPageobject.selectTaskType, taskType);
            tu.waitFor(2);
            elementDisplay(taskSummaryPageobject.btnCancelTask, "Cancel");
            extentTest.log(Status.INFO, "Click on Cancel");
            Allure.step("Click on Cancel");
            log.info("Click on Cancel");
            Click(taskSummaryPageobject.btnCancelTask);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            elementDisplay(taskSummaryPageobject.pageTaskSummary, "Task Summary");
            return isDisplayed(taskSummaryPageobject.pageTaskSummary);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to task summary page. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to task summary page. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

/*
    public boolean testReassignTaskToNewWorkGroup(String workGroup, String taskType, String msg) {
        try {
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignToNewWG, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignToNewWG, getDriver());
            extentTest.log(Status.INFO, "Click on Reassign ToNew WorkGroup Icon in summary page");
            Allure.step("Click on Reassign ToNew WorkGroup Icon in summary page");
            log.info("Click on Reassign ToNew WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignToNewWG);
            tu.waitUntilVisible(taskSummaryPageobject.selectWorkGroup, 40);
            extentTest.log(Status.INFO, "Select Workgroup");
            Allure.step("Select Workgroup");
            log.info("Select Workgroup");
            selectValueFromDropDown(taskSummaryPageobject.selectWorkGroup, workGroup);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Select Task type");
            Allure.step("Select Task type");
            log.info("Select Task type");
            tu.waitFor(2);
            selectValueFromDropDown(taskSummaryPageobject.selectTaskType, taskType);
            tu.waitFor(2);
            tu.validateNotEquals(createPageobject.resolutionSLA.getAttribute("value"), null, "Resolution SLA is not auto populated");
            extentTest.log(Status.PASS, "Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            Allure.step("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            tu.validateNotEquals(createPageobject.responseSLA.getAttribute("value"), null, "Response SLA is not auto populated");
            extentTest.log(Status.PASS, "Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            Allure.step("Response SLA :" + createPageobject.responseSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateReassignTaskNwWg1, "Update");
            Click(taskSummaryPageobject.btnUpdateReassignTaskNwWg1);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task re-assigned successfully message is displayed");
            Allure.step("Task re-assigned successfully message is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task re-assigned successfully message is displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary");
            setData("ReAssigned Task ID", taskSummaryPageobject.taskId.getText());
            setData("TaskID", taskSummaryPageobject.taskId.getText());
            tu.validateNotEquals(taskSummaryPageobject.resolutionDueDate.getText(), TestUtility.getPropertyFileData("Resolution Due Date"), "Resolution Due Date is not updated");
            extentTest.log(Status.PASS, "Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
            Allure.step("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText(), io.qameta.allure.model.Status.PASSED);
            log.info("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
            tu.validateNotEquals(taskSummaryPageobject.responseDueDate.getText(), TestUtility.getPropertyFileData("Response Due Date"), "Response Due Date is not updated");
            extentTest.log(Status.PASS, "Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());
            Allure.step("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText(), io.qameta.allure.model.Status.PASSED);
            log.info("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());
            validateText(taskSummaryPageobject.workGroupName, workGroup, "Workgroup");
            validateText(taskSummaryPageobject.taskTypeName, taskType, "Task type");
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean testReassignTaskToNewWorkGroup(String workGroup, String taskType, String msg) {
        try {
            // --- Smart State Initialization: Ensures Sanity reliability ---
            if (!isDisplayed(taskSummaryPageobject.btnReassignToNewWG)) {
                extentTest.log(Status.INFO, "Reassign icon not visible. Initializing search to open Task Summary.");
                Allure.step("Reassign icon not visible. Initializing search to open Task Summary.");
                log.info("Reassign icon not visible. Initializing search.");

                FindTasksComponent findTaskComponent = new FindTasksComponent(getDriver(), extentTest);
                boolean isSearchSuccessful = findTaskComponent.testSearchTaskInFindTasks(
                        TestUtility.getPropertyFileData("NewTask"),
                        TestUtility.getPropertyFileData("TaskID")
                );

                if (!isSearchSuccessful) {
                    extentTest.log(Status.FAIL, "Unable to find the task to perform reassignment.");
                    return false;
                }
                tu.waitUntilVisible(taskSummaryPageobject.btnReassignToNewWG, 30);
            }
            // -------------------------------------------------------------

            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignToNewWG, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignToNewWG, getDriver());

            extentTest.log(Status.INFO, "Click on Reassign ToNew WorkGroup Icon in summary page");
            Allure.step("Click on Reassign ToNew WorkGroup Icon in summary page");
            log.info("Click on Reassign ToNew WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignToNewWG);

            tu.waitUntilVisible(taskSummaryPageobject.selectWorkGroup, 40);
            extentTest.log(Status.INFO, "Select Workgroup");
            Allure.step("Select Workgroup");
            log.info("Select Workgroup");
            selectValueFromDropDown(taskSummaryPageobject.selectWorkGroup, workGroup);
            tu.waitFor(2);

            extentTest.log(Status.INFO, "Select Task type");
            Allure.step("Select Task type");
            log.info("Select Task type");
            tu.waitFor(2);
            selectValueFromDropDown(taskSummaryPageobject.selectTaskType, taskType);
            tu.waitFor(2);

            tu.validateNotEquals(createPageobject.resolutionSLA.getAttribute("value"), null, "Resolution SLA is not auto populated");
            extentTest.log(Status.PASS, "Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            Allure.step("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));

            tu.validateNotEquals(createPageobject.responseSLA.getAttribute("value"), null, "Response SLA is not auto populated");
            extentTest.log(Status.PASS, "Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            Allure.step("Response SLA :" + createPageobject.responseSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Response SLA :" + createPageobject.responseSLA.getAttribute("value"));

            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateReassignTaskNwWg1, "Update");
            Click(taskSummaryPageobject.btnUpdateReassignTaskNwWg1);

            tu.waitFor(3);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);

            extentTest.log(Status.PASS, "Task re-assigned successfully message is displayed");
            Allure.step("Task re-assigned successfully message is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task re-assigned successfully message is displayed");

            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary");

            setData("ReAssigned Task ID", taskSummaryPageobject.taskId.getText());
            setData("TaskID", taskSummaryPageobject.taskId.getText());

            tu.validateNotEquals(taskSummaryPageobject.resolutionDueDate.getText(), TestUtility.getPropertyFileData("Resolution Due Date"), "Resolution Due Date is not updated");
            extentTest.log(Status.PASS, "Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
            Allure.step("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText(), io.qameta.allure.model.Status.PASSED);
            log.info("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());

            tu.validateNotEquals(taskSummaryPageobject.responseDueDate.getText(), TestUtility.getPropertyFileData("Response Due Date"), "Response Due Date is not updated");
            extentTest.log(Status.PASS, "Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());
            Allure.step("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText(), io.qameta.allure.model.Status.PASSED);
            log.info("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());

            validateText(taskSummaryPageobject.workGroupName, workGroup, "Workgroup");
            validateText(taskSummaryPageobject.taskTypeName, taskType, "Task type");

            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Reassign Task failed: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace() + "\n");
            return false;
        }
    }

    public boolean testUpdatedReassignedToNewWGActionInComments() {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            WebElement description = getDriver().findElement(By.xpath("//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " reassigned')]"));
            elementDisplay(description, "Task Details - Description");
            isDisplayed(taskSummaryPageobject.textModifiedWorkGroup);
            elementDisplay(taskSummaryPageobject.textModifiedWorkGroup, "Task Details - Action Taken");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Comments section is not updated related to the reassigned action. Exception : " + ex.getMessage());
            Allure.step("Comments section is not updated related to the reassigned action. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignActionForClosedTasks(String msg) {
        try {
            FindTasksComponent closedTask = new FindTasksComponent<>(getDriver(), extentTest);
            closedTask.navigateToFindTasks();
            Click( findTasksPageobject.searchAll);
            selectValueFromDropDown(findTasksPageobject.searchResultdropdown, "100");
            extentTest.log(Status.INFO, "Search the required Task");
            Allure.step("Search the required Task");
            log.info("Search the required Task");
            Input(findTasksPageobject.txtSearch, "Closed");
            tu.waitFor(15);
            tu.waitUntilVisible(findTasksPageobject.getFirstTask, 30);
            WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9]"));
            if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
                tu.waitFor(15);
            }
            TestUtility.setPropertyFileData("FirstTask", findTasksPageobject.getFirstTask.getText());
            WebElement selectTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]//input[@type='checkbox']"));
            TestUtility.scrollTo(selectTask, getDriver());
            tu.waitFor(15);
            atc.InfoSteps("Click on the check box to select the task");
            tu.waitFor(15);
            try {
                Click(selectTask);
            } catch (Exception e) {
                Click(selectTask);
            }
            tu.waitFor(5);
            atc.InfoSteps("Click on the Reassign to New Work group");
            try {
                Click(findTasksPageobject.btnReassignToNewWG);
            } catch (Exception e) {
                Click(findTasksPageobject.btnReassignToNewWG);
            }
            tu.waitFor(7);
            tu.handlingAlert(msg);
            atc.PassSteps("Closed Task cannot be reassigned alert has been displayed");
            tu.waitUntilVisible(findTasksPageobject.lnkCreatedByMe, 45);
            atc.PassSteps("User is on Find Tasks screen");
            tu.waitFor(2);
            return status;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is able to reassign the task. Exception : " + ex.getMessage());
            Allure.step("User is able to reassign the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void validateUpdatedDueDates() throws ParseException {
        String requestedDate = taskSummaryPageobject.textRequestReceivedDate.getText();
        String responseSLA = taskSummaryPageobject.textResponseSLA.getText();
        String resolutionSLA = taskSummaryPageobject.textResolutionSLA.getText();
        tu.validateNotEquals(taskSummaryPageobject.resolutionDueDate.getText(), TestUtility.getPropertyFileData("Resolution Due Date"), "Resolution Due Date is not updated");
        extentTest.log(Status.PASS, "Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
        Allure.step("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText(), io.qameta.allure.model.Status.PASSED);
        log.info("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
        tu.validateNotEquals(taskSummaryPageobject.responseDueDate.getText(), TestUtility.getPropertyFileData("Response Due Date"), "Response Due Date is not updated");
        extentTest.log(Status.PASS, "Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());
        Allure.step("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText(), io.qameta.allure.model.Status.PASSED);
        log.info("Updated Response Due Date :" + taskSummaryPageobject.responseDueDate.getText());
    }
}