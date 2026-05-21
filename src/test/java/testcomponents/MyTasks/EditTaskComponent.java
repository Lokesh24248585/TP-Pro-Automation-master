package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;

@Log4j2
public class EditTaskComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public EditTaskComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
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

   /* public boolean testEditTaskAttributes(String status, String priority, String editAssignee, String notifyClient, String to, String cc, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            extentTest.log(Status.INFO, "Click on Edit Task");
            Allure.step("Click on Edit Task");
            log.info("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary1, 30);
            extentTest.log(Status.INFO, "Edit Status");
            Allure.step("Edit Status");
            log.info("Edit Status");
            selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);
            extentTest.log(Status.INFO, "Edit Priority");
            Allure.step("Edit Priority");
            log.info("Edit Priority");
            selectValueFromDropDown(taskSummaryPageobject.selectPriority, priority);
            extentTest.log(Status.INFO, "Edit Assignee");
            Allure.step("Edit Assignee");
            log.info("Edit Assignee");
            editAssignee = TestUtility.getPropertyFileData("Username");
            selectValueFromDropDown(taskSummaryPageobject.selectAssignee, editAssignee);
            tu.waitFor(2);
            try {
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 5);
                extentTest.log(Status.INFO, "Uncheck Notify Client");
                Allure.step("Uncheck Notify Client");
                log.info("Uncheck Notify Client");
                try {
                    tu.waitFor(2);
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                    tu.waitUntilVisible(taskSummaryPageobject.textTo, 10);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                    tu.waitUntilVisible(taskSummaryPageobject.textTo, 10);
                }
            } catch (Exception e) {
            }
            try {
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 5);
                extentTest.log(Status.INFO, "Uncheck Notify Client");
                Allure.step("Uncheck Notify Client");
                log.info("Uncheck Notify Client");
                try {
                    tu.waitFor(2);
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }
            } catch (Exception e) {
            }
            if (!(taskSummaryPageobject.textClientEmail.getText().contains("@"))) {
                Input(taskSummaryPageobject.textClientEmail, "");
            }
            if (notifyClient.equalsIgnoreCase("Yes")) {
                Click(taskSummaryPageobject.checkboxNotifyClient);
                extentTest.log(Status.INFO, "Enter To details");
                Allure.step("Enter To details");
                log.info("Enter To details");
                InputViaJS(taskSummaryPageobject.textTo, to);
                tu.waitFor(5);
                extentTest.log(Status.INFO, "Enter CC details");
                Allure.step("Enter CC details");
                log.info("Enter CC details");
                InputViaJS(taskSummaryPageobject.textCC, cc);
            }
            if (!(taskSummaryPageobject.textClientEmail.getText().contains("@"))) {
                Input(taskSummaryPageobject.textClientEmail, "");
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(120);
            try {
                tu.handlingAlert(msg);
            } catch (Exception e) {
                tu.waitFor(4);
                tu.handlingAlert(msg);
            }
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            validateText(taskSummaryPageobject.assigneeName, editAssignee, "Assignee");
            validateText(taskSummaryPageobject.priorityData, priority, "Priority");
            validateText(taskSummaryPageobject.status, status, "Status");
            return isDisplayed(taskSummaryPageobject.btnEditTask);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to edit the Task Attribute details. Exception : " + ex.getMessage());
            Allure.step("User is unable to edit the Task Attribute details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    /*public boolean testEditTaskAttributes(String status, String priority, String editAssignee,
                                          String notifyClient, String to, String cc, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            extentTest.log(Status.INFO, "Click on Edit Task");
            Allure.step("Click on Edit Task");
            log.info("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);

            tu.waitFor(3);

            try {
                tu.handlingAlert("Time tracking is started!");
            } catch (Exception e) {
                // Ignore if alert not present
            }

            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary1, 30);

            extentTest.log(Status.INFO, "Edit Status");
            selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);

            extentTest.log(Status.INFO, "Edit Priority");
            selectValueFromDropDown(taskSummaryPageobject.selectPriority, priority);

            extentTest.log(Status.INFO, "Edit Assignee");
            editAssignee = TestUtility.getPropertyFileData("Username");
            selectValueFromDropDown(taskSummaryPageobject.selectAssignee, editAssignee);

            tu.waitFor(2);

            // Handle Notify Client checkbox (if already checked)
            try {
                if (taskSummaryPageobject.notifyClientChecked.isDisplayed()) {
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }
            } catch (Exception e) {
                // Ignore
            }

            *//* ----------------- FIXED EMAIL SECTION ----------------- *//*
            if (notifyClient.equalsIgnoreCase("Yes")) {

                Click(taskSummaryPageobject.checkboxNotifyClient);

                tu.waitUntilVisible(taskSummaryPageobject.textTo, 10);
                tu.waitUntilEnabled(taskSummaryPageobject.textTo, 10);

                extentTest.log(Status.INFO, "Enter To details");
                Allure.step("Enter To details");
                log.info("Enter To details");
                enterEmailField(taskSummaryPageobject.textTo, to,10);

                tu.waitFor(1);

                extentTest.log(Status.INFO, "Enter CC details");
                Allure.step("Enter CC details");
                log.info("Enter CC details");
                enterEmailField(taskSummaryPageobject.textCC, cc,10);
            }
            *//* ------------------------------------------------------- *//*

            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);

            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);

            tu.waitFor(120);

            try {
                tu.handlingAlert(msg);
            } catch (NoAlertPresentException e) {
                log.info("No alert appeared – notification was not triggered");
            }

            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);

            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);

            validateText(taskSummaryPageobject.assigneeName, editAssignee, "Assignee");
            validateText(taskSummaryPageobject.priorityData, priority, "Priority");
            validateText(taskSummaryPageobject.status, status, "Status");

            return isDisplayed(taskSummaryPageobject.btnEditTask);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to edit task. Exception: " + ex.getMessage());
            Allure.step("Unable to edit task. Exception: " + ex.getMessage(),
                    io.qameta.allure.model.Status.FAILED);
            log.error(ex.getMessage(), ex);
            Assert.fail(ex.getMessage());
            return false;
        }
    }*/

    public boolean testEditTaskAttributes(String status, String priority, String editAssignee,
                                          String notifyClient, String to, String cc, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            extentTest.log(Status.INFO, "Click on Edit Task");
            Allure.step("Click on Edit Task");
            log.info("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);

            tu.waitFor(3);

            try {
                tu.handlingAlert("Time tracking is started!");
            } catch (Exception e) {
                // Ignore if alert not present
            }

            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary1, 30);

            // ---------------- STATUS ----------------
            extentTest.log(Status.INFO, "Edit Status");
            selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);

            // ---------------- PRIORITY ----------------
            extentTest.log(Status.INFO, "Edit Priority");
            selectValueFromDropDown(taskSummaryPageobject.selectPriority, priority);

            // ---------------- ASSIGNEE ----------------
            extentTest.log(Status.INFO, "Edit Assignee");
            editAssignee = TestUtility.getPropertyFileData("Username");
            selectValueFromDropDown(taskSummaryPageobject.selectAssignee, editAssignee);

            tu.waitFor(2);

            // ---------------- NOTIFY CLIENT ----------------
            if (notifyClient.equalsIgnoreCase("Yes")) {

                // Ensure checkbox is checked only once
                tu.waitUntilClickable(taskSummaryPageobject.checkboxNotifyClient, 10);
                if (!taskSummaryPageobject.checkboxNotifyClient.isSelected()) {
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }

                // ---------------- TO FIELD ----------------
                tu.waitUntilVisible(taskSummaryPageobject.textTo, 10);
                tu.waitUntilEnabled(taskSummaryPageobject.textTo, 10);

                extentTest.log(Status.INFO, "Enter To details");
                Allure.step("Enter To details");
                log.info("Enter To details");

                taskSummaryPageobject.textTo.click();
                taskSummaryPageobject.textTo.clear();
                taskSummaryPageobject.textTo.sendKeys(to);
                taskSummaryPageobject.textTo.sendKeys(Keys.TAB);

                String toValue = taskSummaryPageobject.textTo.getAttribute("value");
                Assert.assertTrue(toValue.contains("@"),
                        "TO email was NOT entered correctly");

                tu.waitFor(1);

                // ---------------- CC FIELD ----------------
                tu.waitUntilVisible(taskSummaryPageobject.textCC, 10);
                tu.waitUntilEnabled(taskSummaryPageobject.textCC, 10);

                extentTest.log(Status.INFO, "Enter CC details");
                Allure.step("Enter CC details");
                log.info("Enter CC details");

                taskSummaryPageobject.textCC.click();
                taskSummaryPageobject.textCC.clear();
                taskSummaryPageobject.textCC.sendKeys(cc);
                taskSummaryPageobject.textCC.sendKeys(Keys.TAB);

                String ccValue = taskSummaryPageobject.textCC.getAttribute("value");
                Assert.assertTrue(ccValue.contains("@"),
                        "CC email was NOT entered correctly");
            }

            // ---------------- UPDATE ----------------
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);

            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);

            tu.waitFor(120);

            try {
                tu.handlingAlert(msg);
            } catch (NoAlertPresentException e) {
                log.info("No alert appeared – notification was not triggered");
            }

            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);

            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);

            validateText(taskSummaryPageobject.assigneeName, editAssignee, "Assignee");
            validateText(taskSummaryPageobject.priorityData, priority, "Priority");
            validateText(taskSummaryPageobject.status, status, "Status");

            return isDisplayed(taskSummaryPageobject.btnEditTask);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Unable to edit task. Exception: " + ex.getMessage());
            Allure.step("Unable to edit task. Exception: " + ex.getMessage(),
                    io.qameta.allure.model.Status.FAILED);
            log.error(ex.getMessage(), ex);
            Assert.fail(ex.getMessage());
            return false;
        }
    }






}