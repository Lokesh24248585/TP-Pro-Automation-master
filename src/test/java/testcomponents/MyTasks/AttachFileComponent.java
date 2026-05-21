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

@Log4j2
public class AttachFileComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public AttachFileComponent(WebDriver driver, ExtentTest extentTest) {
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

    public boolean testFileNotAttached(String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnAttach, 30);
            extentTest.log(Status.INFO, "Click on Attach File");
            Allure.step("Click on Attach File");
            log.info("Click on Attach File");
            Click(taskSummaryPageobject.btnAttach);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageAttachmentFiles, 30);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdateAttachment);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "File not attached error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("File not attached error message is not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testCancelFileAttachment() {
        try {
            extentTest.log(Status.INFO, "Click on Cancel");
            Allure.step("Click on Cancel");
            log.info("Click on Cancel");
            tu.waitUntilVisible(taskSummaryPageobject.btnCancelAttachment, 30);
            Click(taskSummaryPageobject.btnCancelAttachment);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is not navigated to Task Summary screen. Exception : " + ex.getMessage());
            Allure.step("User is not navigated to Task Summary screen. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

   /* public boolean testAttachFile(String filepath, String msg) {
        try {

            tu.waitUntilVisible(taskSummaryPageobject.btnAttach, 30);
            extentTest.log(Status.INFO, "Click on Attach File");
            Allure.step("Click on Attach File");
            log.info("Click on Attach File");
            Click(taskSummaryPageobject.btnAttach);
            tu.waitUntilVisible(taskSummaryPageobject.pageAttachmentFiles, 30);
            extentTest.log(Status.INFO, "Click on choose file and upload");
            Allure.step("Click on choose file and upload");
            log.info("Click on choose file and upload");
            TestUtility.fileUpload(taskSummaryPageobject.btnChooseFile, filepath);
            isDisplayed(createPageobject.btnDeleteFile);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdateAttachment);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "File attached successfully");
            Allure.step("File attached successfully", io.qameta.allure.model.Status.PASSED);
            log.info("File attached successfully");
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "File is not attached. Exception : " + ex.getMessage());
            Allure.step("File is not attached. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean testAttachFile(String filepath, String msg) {
        try {
            // --- PREREQUISITE NAVIGATION LOGIC FOR SANITY RUNS ---
            // If the Attach button is not visible, it means we need to navigate to the task first
            if (!isDisplayed(taskSummaryPageobject.btnAttach)) {
                extentTest.log(Status.INFO, "Attach button not visible. Performing prerequisite navigation...");

                FindTasksComponent findTaskComponent = new FindTasksComponent(driver, extentTest);
                TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(driver, extentTest);

                // Search for the task created in the previous class
                findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID"));

                // Click the Action icon to reveal the Attach button
                taskSummaryComponent.testActionIcons();
            }
            // -----------------------------------------------------

            tu.waitUntilVisible(taskSummaryPageobject.btnAttach, 30);
            extentTest.log(Status.INFO, "Click on Attach File");
            Allure.step("Click on Attach File");
            log.info("Click on Attach File");
            Click(taskSummaryPageobject.btnAttach);

            tu.waitUntilVisible(taskSummaryPageobject.pageAttachmentFiles, 30);
            extentTest.log(Status.INFO, "Click on choose file and upload");
            Allure.step("Click on choose file and upload");
            log.info("Click on choose file and upload");
            TestUtility.fileUpload(taskSummaryPageobject.btnChooseFile, filepath);

            isDisplayed(createPageobject.btnDeleteFile);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdateAttachment);

            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);

            extentTest.log(Status.PASS, "File attached successfully");
            Allure.step("File attached successfully", io.qameta.allure.model.Status.PASSED);
            log.info("File attached successfully");

            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            return true;

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "File is not attached. Exception : " + ex.getMessage());
            Allure.step("File is not attached. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Exception in testAttachFile: " + ex.getMessage());
            // Standard Assert.fail to mark the test as failed in TestNG reports
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean testUpdatedFileAttachmentActionInComments(String download) {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingAttachment, getDriver());
            tu.waitFor(5);
           // tu.mousehoverwithElement(taskSummaryPageobject.btnAttachmentSectionExpand);
            tu.waitFor(2);
           /* try {
                Click(taskSummaryPageobject.btnAttachmentSectionExpand);
                Click(taskSummaryPageobject.btnAttachmentSectionExpand);
            } catch (Exception e) {
                taskSummaryPageobject.btnAttachmentSectionExpand.click();
                taskSummaryPageobject.btnAttachmentSectionExpand.click();
            }*/
            tu.waitFor(5);
            WebElement attachmentConfirmation = getDriver().findElement(By.xpath("//a[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " attached')]"));
            elementDisplay(attachmentConfirmation, "Attachments - Comments");
            if (download.equalsIgnoreCase("TRUE")) {
                WebElement downloadFile = getDriver().findElement(By.xpath("//a[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " attached')]/ancestor::tr[1]//a[@title='Download file']"));
                Click(downloadFile);
            }
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            WebElement description = getDriver().findElement(By.xpath("//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " attached')]"));
            elementDisplay(description, "Task Details - Description");
            isDisplayed(taskSummaryPageobject.textFileAttached);
            elementDisplay(taskSummaryPageobject.textFileAttached, "Task Details - Action Taken");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Attachment section and Comments section is not updated related to the reassigned action. Exception : " + ex.getMessage());
            Allure.step("Attachment section and Comments section is not updated related to the reassigned action. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testRemoveFile(String msgFileDelete, String confirmationMsg) {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingAttachment, getDriver());
            WebElement btnDelete = getDriver().findElement(By.xpath("//a[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " attached')]/ancestor::td/following-sibling::td/a[@title='Delete']"));
            elementDisplay(btnDelete, "Attachments - Delete File");
            extentTest.log(Status.INFO, "Click on Delete button");
            Allure.step("Click on Delete button");
            log.info("Click on Delete button");
            try {
                Click(btnDelete);
            } catch (Exception e) {
                Click(btnDelete);
            }
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.handlingAlert(msgFileDelete);
            tu.handlingAlert(confirmationMsg);
            extentTest.log(Status.PASS, "File deleted successfully");
            Allure.step("File deleted successfully", io.qameta.allure.model.Status.PASSED);
            log.info("File deleted successfully");
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            return true;

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "File is not removed. Exception : " + ex.getMessage());
            Allure.step("File is not removed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}