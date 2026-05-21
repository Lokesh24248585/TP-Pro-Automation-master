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

@Log4j2
public class ReassignTaskWithinWGComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTasksPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public ReassignTaskWithinWGComponent(WebDriver driver, ExtentTest extentTest) {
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

    public static boolean status = true;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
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

    public boolean testCancelReassignedTaskWithinWG(String reAssigneeName) {
        try {
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignWithinWG, getDriver());
            extentTest.log(Status.INFO, "Click on Reassign Within WorkGroup Icon in summary page");
            Allure.step("Click on Reassign Within WorkGroup Icon in summary page");
            log.info("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignWithinWG);
            tu.waitUntilVisible(createPageobject.assignee, 40);
            CreateComponent reassignee = new CreateComponent(getDriver(), extentTest);
            reassignee.validateAssignee(reAssigneeName);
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

    public boolean selectAssignee(String assigneeName) {
        try {
            atc.InfoSteps("Selecting assignee : " + assigneeName);

            tu.waitUntilClickable(taskSummaryPageobject.assigneeDropdown, 10);
            taskSummaryPageobject.assigneeDropdown.click();

            tu.waitFor(2);

            boolean isFound = false;

            for (WebElement option : taskSummaryPageobject.assigneeOptions) {
                String text = option.getText().trim();

                if (text.equalsIgnoreCase(assigneeName)) {
                    tu.scrollToElement(option);
                    option.click();
                    isFound = true;
                    break;
                }
            }

            Assert.assertTrue(isFound, "Assignee not found : " + assigneeName);
            atc.PassSteps("Assignee selected successfully : " + assigneeName);
            return true;

        } catch (Exception e) {
            atc.FailSteps("Failed to select assignee : " + e.getMessage());
            return false;
        }
    }


   /* public boolean testReassignTaskWithinWorkGroup(String reAssigneeName, String msg) {
        try {
            reAssigneeName = TestUtility.getPropertyFileData("Username");
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignWithinWG, getDriver());
            extentTest.log(Status.INFO, "Click on Reassign Within WorkGroup Icon in summary page");
            Allure.step("Click on Reassign Within WorkGroup Icon in summary page");
            log.info("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignWithinWG);
            tu.waitUntilVisible(createPageobject.assignee, 40);

           CreateComponent reassignee = new CreateComponent(getDriver(), extentTest);
           reassignee.validateAssignee(reAssigneeName);

           // selectAssignee(reAssigneeName);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateTask, "Update");
            Click(taskSummaryPageobject.btnUpdateTask);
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
            validateText(taskSummaryPageobject.assigneeName, reAssigneeName, "Assignee");
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean testReassignTaskWithinWorkGroup(String reAssigneeName, String msg) {
        try {
            // --- Smart State Initialization: Handles Sanity skips ---
            if (!isDisplayed(taskSummaryPageobject.btnReassignWithinWG)) {
                extentTest.log(Status.INFO, "Reassign Within WG icon not visible. Initializing search to open Task Summary.");
                Allure.step("Reassign Within WG icon not visible. Initializing search to open Task Summary.");
                log.info("Reassign Within WG icon not visible. Initializing search.");

                FindTasksComponent findTaskComponent = new FindTasksComponent(getDriver(), extentTest);
                boolean isSearchSuccessful = findTaskComponent.testSearchTaskInFindTasks(
                        TestUtility.getPropertyFileData("NewTask"),
                        TestUtility.getPropertyFileData("TaskID")
                );

                if (!isSearchSuccessful) {
                    extentTest.log(Status.FAIL, "Unable to find the task for reassignment.");
                    return false;
                }
                tu.waitUntilVisible(taskSummaryPageobject.btnReassignWithinWG, 30);
            }
            // -------------------------------------------------------

            reAssigneeName = TestUtility.getPropertyFileData("Username");
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnReassignWithinWG, getDriver());

            extentTest.log(Status.INFO, "Click on Reassign Within WorkGroup Icon in summary page");
            Allure.step("Click on Reassign Within WorkGroup Icon in summary page");
            log.info("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnReassignWithinWG);

            tu.waitUntilVisible(createPageobject.assignee, 40);

            CreateComponent reassignee = new CreateComponent(getDriver(), extentTest);
            reassignee.validateAssignee(reAssigneeName);
            Click(taskSummaryPageobject.headingreassigntaskwiothinwrkgrp);
             tu.waitFor(1);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateTask, "Update");
            Click(taskSummaryPageobject.btnUpdateTask);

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

            validateText(taskSummaryPageobject.assigneeName, reAssigneeName, "Assignee");
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Reassign Within WG failed: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace() + "\n");
            return false;
        }
    }

    public boolean testUpdatedReassignedWithinWGActionInComments() {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            WebElement description = getDriver().findElement(By.xpath("//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " reassigned ')]"));
            elementDisplay(description, "Task Details - Description");
            isDisplayed(taskSummaryPageobject.textTaskReAssigned);
            elementDisplay(taskSummaryPageobject.textTaskReAssigned, "Task Details - Action Taken");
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
            selectValueFromDropDown(findTasksPageobject.searchResultdropdown, "100");
            extentTest.log(Status.INFO, "Search the required Task");
            Allure.step("Search the required Task");
            log.info("Search the required Task");
            Input(findTasksPageobject.txtSearch, "Closed");
            tu.waitFor(15);
            tu.waitUntilClickable(findTasksPageobject.getFirstTask, 30);
            WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9]"));
            if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
                tu.waitFor(15);
            }
            TestUtility.setPropertyFileData("FirstTask", findTasksPageobject.getFirstTask.getText());
            WebElement selectTask = getDriver().findElement(By.xpath("(//td[@class=' Task']/./..//input)[1]"));
            TestUtility.scrollTo(selectTask, getDriver());
            tu.waitFor(15);
            atc.InfoSteps("Click on the check box to select the task");
            tu.waitFor(15);
            try {
                Click(selectTask);
            } catch (Exception e) {
                clickOnIcon(selectTask);
            }
            try {
                clickOnIcon(selectTask);
            } catch (Exception e) {

            }
            tu.waitFor(5);
            TestUtility.scrollTo(findTasksPageobject.btnReassignWithinWG, getDriver());
            atc.InfoSteps("Click on the Reassign Within Work group");
            try {
                Click(findTasksPageobject.btnReassignWithinWG);
            } catch (Exception e) {
                Click(findTasksPageobject.btnReassignWithinWG);
            }
            tu.waitFor(4);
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
}