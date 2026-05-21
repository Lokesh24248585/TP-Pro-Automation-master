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
import pageobject.MyTasks.TaskSummaryPageObject;

import java.util.List;

@Log4j2
public class CommentsComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public CommentsComponent(WebDriver driver, ExtentTest extentTest) {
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

    public void mailData(String cc, String bcc, String comment, String attach, String filepath) {
        try {
            extentTest.log(Status.INFO, "Enter CC details");
            Allure.step("Enter CC details");
            log.info("Enter CC details");
            Input(taskSummaryPageobject.textCC, cc);
            extentTest.log(Status.INFO, "Enter To details");
            Allure.step("Enter BCC details");
            log.info("Enter BCC details");
            Input(taskSummaryPageobject.textBCC, bcc);
            String comments = taskSummaryPageobject.textAreaComments.getText();
            extentTest.log(Status.PASS, "Existing Comments:" + comments);
            Allure.step("Existing Comments:" + comments, io.qameta.allure.model.Status.PASSED);
            log.info("Existing Comments:" + comments);
            extentTest.log(Status.INFO, "Update Body of the email");
            Allure.step("Update Body of the email");
            log.info("Update Body of the email");
            Input(taskSummaryPageobject.textAreaComments, comment);
            if (attach.equalsIgnoreCase("Yes")) {
                extentTest.log(Status.INFO, "Click on Choose File and upload");
                Allure.step("Click on Choose File and upload");
                log.info("Click on Choose File and upload");
                TestUtility.fileUpload(taskSummaryPageobject.btnChooseFile, filepath);
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply, getDriver());
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to enter the mail data. Exception : " + ex.getMessage());
            Allure.step("User is unable to enter the mail data. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
        }
    }

    public boolean testReply(String to, String cc, String bcc, String comment, String attach, String filepath, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            TestUtility.scrollTo(taskSummaryPageobject.btnReply, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Reply");
            Allure.step("Click on Reply");
            log.info("Click on Reply");
            Click(taskSummaryPageobject.btnReply);
            tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply, 30);
            extentTest.log(Status.INFO, "Enter To details");
            Allure.step("Enter To details");
            log.info("Enter To details");
            Input(taskSummaryPageobject.textTo, to);
            mailData(cc, bcc, comment, attach, filepath);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdateReply);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Reply added successfully");
            Allure.step("Reply added successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Reply added successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
            elementDisplay(taskSummaryPageobject.textMailActions, "Task Details-Action Taken");
            return isDisplayed(taskSummaryPageobject.btnComments);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to send a reply mail. Exception : " + ex.getMessage());
            Allure.step("User is unable to send a reply mail. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReplyAll(String to, String cc, String bcc, String comment, String attach, String filepath, String msg) {
        try {
            tu.waitFor(5);
            tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            TestUtility.scrollTo(taskSummaryPageobject.btnReplyAll, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Reply All");
            Allure.step("Click on Reply All");
            log.info("Click on Reply All");
            Click(taskSummaryPageobject.btnReplyAll);
            tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply, 30);
            mailData(cc, bcc, comment, attach, filepath);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply, getDriver());
            Click(taskSummaryPageobject.btnUpdateReply);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Reply All done successfully");
            Allure.step("Reply All done successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Reply All done successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
            elementDisplay(taskSummaryPageobject.textMailActions, "Task Details-Action Taken");
            return isDisplayed(taskSummaryPageobject.btnComments);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to send a reply all mail. Exception : " + ex.getMessage());
            Allure.step("User is unable to send a reply all mail. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testForward(String to, String cc, String bcc, String comment, String attach, String filepath, String msg) {
        try {
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            TestUtility.scrollTo(taskSummaryPageobject.btnForward, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Forward");
            Allure.step("Click on Forward");
            log.info("Click on Forward");
            Click(taskSummaryPageobject.btnForward);
            tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply, 30);
            extentTest.log(Status.INFO, "Enter To details");
            Allure.step("Enter To details");
            log.info("Enter To details");
            Input(taskSummaryPageobject.textTo, to);
            mailData(cc, bcc, comment, attach, filepath);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdateReply);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Forward done successfully");
            Allure.step("Forward done successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Forward done successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
            elementDisplay(taskSummaryPageobject.textMailActions, "Task Details-Action Taken");
            return isDisplayed(taskSummaryPageobject.btnComments);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to send a Forward mail. Exception : " + ex.getMessage());
            Allure.step("User is unable to send a Forward mail. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteComment(String msgDelete, String confirmationMsg) {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            elementDisplay(taskSummaryPageobject.btnDeleteComment, "Comments - Delete Icon");
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            extentTest.log(Status.INFO, "Total number of comments before deletion:" + rows.size());
            Allure.step("Total number of comments before deletion:" + rows.size());
            log.info("Total number of comments before deletion:" + rows.size());
            extentTest.log(Status.INFO, "Click on Delete button");
            Allure.step("Click on Delete button");
            log.info("Click on Delete button");
            try {
                Click(taskSummaryPageobject.btnDeleteComment);
            } catch (Exception e) {
                Click(taskSummaryPageobject.btnDeleteComment);
            }
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.handlingAlert(msgDelete);
            tu.handlingAlert(confirmationMsg);
            extentTest.log(Status.PASS, "Comment deleted successfully");
            Allure.step("Comment deleted successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Comment deleted successfully");
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            tu.waitFor(2);
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            List<WebElement> rowsAfterDeletion = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            extentTest.log(Status.PASS, "Total number of comments after deletion:" + rowsAfterDeletion.size());
            Allure.step("Total number of comments after deletion:" + rowsAfterDeletion.size(), io.qameta.allure.model.Status.PASSED);
            log.info("Total number of comments after deletion:" + rowsAfterDeletion.size());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Comment is not deleted. Exception : " + ex.getMessage());
            Allure.step("Comment is not deleted. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}