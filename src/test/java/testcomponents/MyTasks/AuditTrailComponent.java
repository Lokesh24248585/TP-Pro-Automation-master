package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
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
import testcomponents.ApplicationTestComponents;

import java.util.List;

@Log4j2
public class AuditTrailComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    ApplicationTestComponents atc = new ApplicationTestComponents();
    public static ExtentTest extentTest;

    WebDriver driver;

    public AuditTrailComponent(WebDriver driver, ExtentTest extentTest) {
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
        atc.PassSteps(label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public void validateDataValue(WebElement element, String text, String label) {
        tu.validateNotEquals(element.getAttribute("value"), text, label + " data is not same");
        atc.PassSteps("Summary :" + element.getAttribute("value"));
        Allure.step("Summary :" + element.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
        log.info("Summary :" + element.getAttribute("value"));
    }

    public void validateText(WebElement element, String text, String label) {
        System.out.println(element.getText());
        System.out.println(text);
        String text1 = element.getText().replaceAll(" ", "");
        String text2 = text.replaceAll(" ", "");
        tu.validateEquals(text1, text2);
        atc.PassSteps(label + ":" + element.getText());
        Allure.step(label + ":" + element.getText(), io.qameta.allure.model.Status.PASSED);
        log.info(label + ":" + element.getText());
    }

    public boolean testAuditTrailCreation() {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.auditTrailTab, getDriver());
            atc.InfoSteps("Click on Audit trail");
            try {
               // Click(taskSummaryPageobject.auditTrailTab);
                clickOnJS(taskSummaryPageobject.auditTrailTab);
            } catch (Exception e) {
               // Click(taskSummaryPageobject.auditTrailTab);
                clickOnJS(taskSummaryPageobject.auditTrailTab);
            }
            tu.waitUntilVisible(taskSummaryPageobject.btnSearchAudit, 30);
            atc.InfoSteps("Click on Search");
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchAudit, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnSearchAudit);
            for (WebElement row : taskSummaryPageobject.tableAuditTrail) {
                atc.InfoSteps(row.getText());
            }
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Audit trail details are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testMandatoryFieldsEmptyInNoteCreation() {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.notepadTab, getDriver());
            atc.InfoSteps("Click on Notepad");
            try {
                Click(taskSummaryPageobject.notepadTab);
            } catch (Exception e) {
                Click(taskSummaryPageobject.notepadTab);
            }
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 30);
            atc.InfoSteps("Click on Create new note");
            TestUtility.scrollTo(taskSummaryPageobject.btnCreateNote, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnCreateNote);
            tu.waitUntilVisible(taskSummaryPageobject.btnAddNote, 45);
            atc.InfoSteps("Click on Add Note");
            Click(taskSummaryPageobject.btnAddNote);
            atc.InfoSteps("Check whether mandatory fields empty error message is displayed");
            isDisplayed(taskSummaryPageobject.textMandatoryFieldsError);
            atc.PassSteps("Mandatory fields empty error message has been displayed");
            tu.waitUntilClickable(taskSummaryPageobject.btnCloseNote, 30);
            Click(taskSummaryPageobject.btnCloseNote);
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 60);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Mandatory fields empty error message is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testNoteCreation(String noteCategory, String note, String attachFile, String filepath, String addTask, String taskId, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.notepadTab, getDriver());
            atc.InfoSteps("Click on Notepad");
            try {
                Click(taskSummaryPageobject.notepadTab);
            } catch (Exception e) {
                Click(taskSummaryPageobject.notepadTab);
            }
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 30);
            atc.InfoSteps("Click on Create new note");
            TestUtility.scrollTo(taskSummaryPageobject.btnCreateNote, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnCreateNote);
            tu.waitUntilVisible(taskSummaryPageobject.btnAddNote, 45);
            atc.InfoSteps("Click on Category");
            Click(taskSummaryPageobject.selectNoteCategory);
            WebElement categoryType = getDriver().findElement(By.xpath("//select[@id='ddlNotepadCategory']/./..//label[contains(text(),'" + noteCategory + "')]"));
            atc.InfoSteps("Select Category");
            Click(categoryType);
            tu.waitUntilVisible(taskSummaryPageobject.textNote, 30);
            atc.InfoSteps("Enter Note");
            Input(taskSummaryPageobject.textNote, note);
            if (attachFile.equalsIgnoreCase("Yes")) {
                atc.InfoSteps("Upload File");
                TestUtility.fileUpload(taskSummaryPageobject.btnAttachNoteFile, filepath);
                tu.waitUntilVisible(createPageobject.btnDeleteFile, 45);
            }
            linkTaskInNote(addTask, taskId);
            isDisplayed(taskSummaryPageobject.btnRemoveTask);
            TestUtility.scrollTo(taskSummaryPageobject.btnAddNote, getDriver());
            atc.InfoSteps("Click on Add Note");
            Click(taskSummaryPageobject.btnAddNote);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Note created successfully pop up message has been displayed");
          /* *//* tu.waitUntilClickable(taskSummaryPageobject.btnCloseNote, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnCloseNote, getDriver());*//*
            Click(taskSummaryPageobject.btnCloseNote);*/
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 60);
            atc.InfoSteps("Click on Search Note");
            Click(taskSummaryPageobject.btnSearchNote);
            WebElement searchNote = getDriver().findElement(By.xpath("//span[contains(text(),'" + note + "')]"));
            if (searchNote.getText().equalsIgnoreCase(note)) {
                atc.PassSteps("Note has been displayed successfully on search");
            } else {
                atc.FailSteps("Note has not displayed successfully on search");
                Assert.fail("Note has not displayed successfully on search");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Note details are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void linkTaskInNote(String addTask, String taskId) {
        if (addTask.equalsIgnoreCase("Yes")) {
            try {
                atc.InfoSteps("Click on Add Task");
                tu.mousehoverwithElement(taskSummaryPageobject.btnReplicate);
                Click(taskSummaryPageobject.btnReplicate);
                try {
                    tu.waitUntilVisible(taskSummaryPageobject.columnTask, 480);
                } catch (Exception e) {
                    tu.waitFor(150);
                }
                while (!(isDisplayed(taskSummaryPageobject.columnTask))) {
                    atc.InfoSteps("Click on Add Task");
                    Click(taskSummaryPageobject.btnReplicate);
                    tu.waitFor(30);
                }
                atc.InfoSteps("Wait until tasks are loaded");
                tu.waitUntilVisible(taskSummaryPageobject.columnTask, 480);
                WebElement task1 = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[1]"));
                taskId = task1.getText();
                atc.InfoSteps("Enter Task ID");
                Input(taskSummaryPageobject.textReplicateSearch, taskId);
                tu.waitFor(2);
                tu.waitUntilVisible(taskSummaryPageobject.columnTask, 120);
                tu.mousehoverwithElement(taskSummaryPageobject.columnTask);
                WebElement task = getDriver().findElement(By.xpath("//td[contains(text(),'" + taskId + "')]"));
                atc.InfoSteps("Click on Task ID");
                Click(task);
                tu.waitFor(2);
            } catch (Exception e) {
                Click(taskSummaryPageobject.textNote);
            }
        }
    }

    public boolean testSearchNoteTable(String note, String attachFile) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 60);
            atc.InfoSteps("Click on Search Note");
            Click(taskSummaryPageobject.btnSearchNote);
            WebElement searchNote = getDriver().findElement(By.xpath("//span[contains(text(),'" + note + "')]"));
            if (searchNote.getText().equalsIgnoreCase(note)) {
                atc.PassSteps("Note has been displayed successfully on search");
                if (attachFile.equalsIgnoreCase("Yes")) {
                    isDisplayed(taskSummaryPageobject.btnAttachmentConfirmation);
                    atc.PassSteps("The file is attached and reflected as attached in the note");
                }
            } else {
                atc.FailSteps("Note has not displayed successfully on search");
                Assert.fail("Note has not displayed successfully on search");
            }
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Note details are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteNote(String note, String msgDelete, String confirmationMsg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnCreateNote, 60);
            atc.InfoSteps("Click on Search Note");
            Click(taskSummaryPageobject.btnSearchNote);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='datatableNotepad']//tbody/tr"));
            atc.InfoSteps("Total number of notes before deletion:" + rows.size());
            WebElement deleteNote = getDriver().findElement(By.xpath("//span[contains(text(),'" + note + "')]/./../..//i[@title='Delete']"));
            atc.InfoSteps("Click on delete");
            try {
                Click(deleteNote);
            } catch (Exception e) {
                Click(deleteNote);
            }
            atc.InfoSteps("Check for the alert pop up");
            tu.handlingAlert(msgDelete);
            tu.handlingAlert(confirmationMsg);
            atc.PassSteps("Note deleted successfully");
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
            tu.waitFor(2);
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            List<WebElement> rowsAfterDeletion = getDriver().findElements(By.xpath("//table[@id='datatableNotepad']//tbody/tr"));
            atc.PassSteps("Total number of notes after deletion:" + rowsAfterDeletion.size());
            if (rowsAfterDeletion.size() == 1) {
                for (WebElement row : rowsAfterDeletion) {
                    row.getText();
                    atc.PassSteps("Total number of notes after deletion:" + row.getText());
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Note details are not deleted. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}