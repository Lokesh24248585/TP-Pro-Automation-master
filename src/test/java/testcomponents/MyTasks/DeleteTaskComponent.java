package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;

@Log4j2
public class DeleteTaskComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public DeleteTaskComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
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

    public boolean testCancelDeleteTask() {
        try {
            extentTest.log(Status.INFO, "Click on Delete Task Icon in summary page");
            Allure.step("Click on Delete Task Icon in summary page");
            log.info("Click on Delete Task Icon in summary page");
            Click(taskSummaryPageobject.btnDeleteTask);
            tu.waitFor(2);
            String msg = "Are you sure you want to delete the task " + TestUtility.getPropertyFileData("TaskID");
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                extentTest.log(Status.INFO, "Click on Cancel");
                Allure.step("Click on Cancel");
                log.info("Click on Cancel");
                alert.dismiss();
            }
            tu.waitFor(2);
            extentTest.log(Status.PASS, "Task is not deleted");
            Allure.step("Task is not deleted", io.qameta.allure.model.Status.PASSED);
            log.info("Task is not deleted");
            return isDisplayed(taskSummaryPageobject.btnDeleteTask);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to Task Summary page. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to Task Summary page. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteTask(String confirmationMsg) {
        try {
            extentTest.log(Status.INFO, "Click on Delete Task Icon in summary page");
            Allure.step("Click on Delete Task Icon in summary page");
            log.info("Click on Delete Task Icon in summary page");
            Click(taskSummaryPageobject.btnDeleteTask);
            tu.waitFor(2);
            String msg = "Are you sure you want to delete the task " + TestUtility.getPropertyFileData("TaskID");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.handlingAlert(confirmationMsg);
            extentTest.log(Status.PASS, "Task deleted successfully alert has been displayed");
            Allure.step("Task deleted successfully alert has been displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task deleted successfully alert has been displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.search, 45);
            return isDisplayed(findTaskPageobject.search);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}