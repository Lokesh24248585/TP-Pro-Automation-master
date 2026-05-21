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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.*;
import testcomponents.ApplicationTestComponents;

import java.time.Duration;

@Log4j2
public class FeedbackComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static FeedbackPageObject feedbackPageObject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public FeedbackComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        feedbackPageObject = new FeedbackPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        this.extentTest = extentTest;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();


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

    static String taskid;

    public boolean testCreateNewTask() {
        atc.InfoSteps("Validate creation of task");
        driver.navigate().refresh();
        tu.waitFor(5);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {
        }
        tu.waitFor(3);
        atc.InfoSteps("Click on Task Management");
        // Click(dashboardPageobject.lnkTaskManagement1);
        clickOnJS(dashboardPageobject.lnkTaskManagement1);
        tu.waitFor(2);
        atc.InfoSteps("Click on Create Task");
        dashboardPageobject.lnkCreateTask.click();
        tu.waitFor(5);
       /* createPageobject.elementWorkgroup.click();
       // tu.optionIterator(createPageobject.workgroups, "AIE - AI Email Extraction");*/
        atc.InfoSteps("Select Workgroup");
        tu.selectworkgroup(createPageobject.workgroups1, "AP - Accounts Payable");
        tu.waitFor(5);
       /* createPageobject.taskType.click();
        tu.optionIterator(createPageobject.taskTypes, "Others");*/
        atc.InfoSteps("Select Task Type");
        tu.selectTaskType(createPageobject.tasktypeDropdown, "Emails");
        atc.InfoSteps("enter client email");
        createPageobject.clientEmail.sendKeys("abc@wns.com");


        atc.InfoSteps("Enter Summary");
        createPageobject.summary.sendKeys("summary");
        atc.InfoSteps("Enter Description");
        createPageobject.description.sendKeys("desc");
        tu.waitFor(2);
        TestUtility.scrollTo(createPageobject.btnCreateTask, driver);
        atc.InfoSteps("Click on Create Task");
        tu.clickOnJS(createPageobject.btnCreateTask);
        tu.waitFor(4);
        taskid = taskSummaryPageobject.taskId.getText();
        System.out.println(taskid);
        Assert.assertTrue(taskid.contains("AP-00"), "Taskid is not created");
        return true;
    }

    public boolean validateUserOnTaskSummaryScreen() {
        atc.InfoSteps("Validate user is on task summary screen");
        Assert.assertTrue(taskid.contains("AP-00"), "Taskid is not created");
        return true;
    }

    public boolean validateCommentSecDisplaying() {
        atc.InfoSteps("Validate comment section is displaying");
        Assert.assertTrue(taskSummaryPageobject.commentSection.isDisplayed());
        return true;
    }

    public void ClickReplyAll() {
        atc.InfoSteps("Click Template Reply all");
        TestUtility.scrollTo(feedbackPageObject.replyAllFirstRow, driver);
        tu.clickOnJS(feedbackPageObject.replyAllFirstRow);
    }

    public boolean ValidateReplyAll() {
        atc.InfoSteps("Validate user is on task summary screen");
        Assert.assertTrue(feedbackPageObject.replyAllFirstRow.isDisplayed());
        return true;
    }

    public boolean validateTemplates() {
        atc.InfoSteps("Validate user is on task summary screen");
        Assert.assertTrue(taskSummaryPageobject.textAddComment.isDisplayed());
        return true;
    }

    public boolean validateToEmailField() {
        atc.InfoSteps("Validate user is able to see ToEmail Field");
        Assert.assertTrue(feedbackPageObject.txtToMail.isDisplayed());
        return true;
    }

    public boolean validateCCEmailField() {
        atc.InfoSteps("Validate user is able to see CC Mail Field");
        Assert.assertTrue(feedbackPageObject.txtCcMail.isDisplayed());
        return true;
    }

    public boolean validateBCCEmailField() {
        atc.InfoSteps("Validate user is able to see BCC Email Field");
        Assert.assertTrue(feedbackPageObject.txtBCcmail.isDisplayed());
        return true;
    }

    public boolean validateTemplateDropdown() {
        atc.InfoSteps("Validate user is able to see Template Dropdown");
        Assert.assertTrue(feedbackPageObject.ddlCommentsTemplate.isDisplayed());
        return true;
    }

    /*public  void enableCheckboxIfNotSelected(WebElement checkbox) {
        try {
            if (!checkbox.isSelected()) {
                atc.InfoSteps("Checkbox is not selected. Enabling it now");
                checkbox.click();
                atc.InfoSteps("Checkbox enabled successfully");
            } else {
                atc.InfoSteps("Checkbox is already enabled");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to enable checkbox", e);
        }
    }*/

    public void enableCheckboxIfNotSelected(WebElement checkbox) {
        try {
            // 1. Explicitly wait for the checkbox to be clickable to avoid NoSuchElement/NotVisible errors
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(checkbox));

            // 2. Scroll the checkbox to the center of the screen to clear the footer overlay
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", checkbox);

            // 3. Check selection status
            if (!checkbox.isSelected()) {
                atc.InfoSteps("Checkbox is not selected. Enabling it now");

                // 4. Use your existing JS click method to bypass UI interceptions
                clickOnIcon(checkbox);

                atc.InfoSteps("Checkbox enabled successfully");
            } else {
                atc.InfoSteps("Checkbox is already enabled");
            }
        } catch (Exception e) {
            atc.FailSteps("Failed to interact with checkbox. Error: " + e.getMessage());
            throw new RuntimeException("Failed to enable checkbox", e);
        }
    }

    public void ClickTemplateDropdown() {
        atc.InfoSteps("Click Template Dropdown");
        enableCheckboxIfNotSelected(feedbackPageObject.richTextCheckbox);
        TestUtility.scrollTo(feedbackPageObject.ddlCommentsTemplate, driver);
        tu.waitFor(2);
        tu.clickOnJS(feedbackPageObject.ddlCommentsTemplate);
    }

    public boolean validateClosureTemplateDropdown() {
        atc.InfoSteps("Validate user is able to see Closure Template Dropdown");
        Assert.assertTrue(feedbackPageObject.templateClosureEmail.isDisplayed());
        return true;
    }

    public boolean validateFeedbackTemplateDropdown() {
        atc.InfoSteps("Validate user is able to see Feedback Template Dropdown");
        Assert.assertTrue(feedbackPageObject.templateFeedbackLinks.isDisplayed());
        return true;
    }

   /* public boolean clickOnCancelButton() {
        atc.InfoSteps("Validate user is able to see Feedback Template Dropdown");
        feedbackPageObject.txtCancelReplyTask.click();
        return true;
    }*/

    public boolean clickOnCancelButton() {
        try {
            atc.InfoSteps("Checking state of Comment Section");

            // If Cancel button is NOT visible, it means the drawer is closed
            if (isDisplayed(feedbackPageObject.txtCancelReplyTask)) {
                atc.InfoSteps("Drawer is closed. Clicking Reply All to open.");
                feedbackPageObject.replyAllFirstRow.click();
                // Optional: add a small wait here if the UI is slow
                tu.waitUntilVisible(feedbackPageObject.txtCancelReplyTask,5);
            }

            atc.InfoSteps("Clicking on Cancel Button");
            feedbackPageObject.txtCancelReplyTask.click();
            return true;

        } catch (Exception e) {
            atc.FailSteps("Failed to handle Cancel/Reply state: " + e.getMessage());
            return false;
        }
    }

    public boolean addClosureEmail(String toEmail) {
        ClickReplyAll();
        feedbackPageObject.txtToMail.clear();
        feedbackPageObject.txtToMail.sendKeys(toEmail);
        ClickTemplateDropdown();
        atc.InfoSteps("Click on template closure email");
        feedbackPageObject.templateClosureEmail.click();
        feedbackPageObject.txtUpdateReplyTask.click();
        tu.waitFor(5);
        tu.handlingAlert("Task updated successfully");
        tu.waitFor(5);
        tu.scrollToBottom1();
        atc.InfoSteps("scrolled to bottom");
        tu.waitFor(3);
        return true;
    }

    public boolean validateClosureCommentUpdate() {
        tu.waitFor(3);
        atc.InfoSteps("Click on btn expand first row");
        feedbackPageObject.btnExpandFirstRow.click();
        tu.waitFor(3);
        atc.InfoSteps("validate response email subject");
        Assert.assertTrue(feedbackPageObject.responseEmailSubject.getText().contains(taskid + " Your ticket has been Closed"));
        return true;
    }

    public boolean validateTicketStatus() {
        Assert.assertEquals(feedbackPageObject.ticketStatus.getText(), "Closed", "Status is not changed to closed");
        return true;
    }

    public boolean addFeebackLinkComment(String toEmail) {
        ClickReplyAll();
        feedbackPageObject.txtToMail.sendKeys(toEmail);
        ClickTemplateDropdown();
        feedbackPageObject.templateFeedbackLinks.click();
        feedbackPageObject.txtUpdateReplyTask.click();
        tu.waitFor(5);
        tu.handlingAlert("Task updated successfully");
        tu.waitFor(5);
        return true;
    }

    public boolean validateFeedbackCommentUpdate() {
        tu.scrollToBottom1();
        atc.InfoSteps("scrolled to bottom");
        feedbackPageObject.btnExpandFirstRow.click();
        Assert.assertTrue(feedbackPageObject.responseEmailSubject.getText().contains(taskid));
        return true;
    }

    public void clickOnAddComment() {
        tu.waitFor(2);
        TestUtility.scrollTo(feedbackPageObject.scrollcomment, driver);
        tu.clickOnJS(feedbackPageObject.btnAddComments);
    }

    public boolean validateAddCommentsClosureTemplate(String toEmail) {
        TestUtility.scrollTo(feedbackPageObject.btnAddComments, driver);
        tu.waitFor(2);
        tu.clickOnJS(feedbackPageObject.btnAddComments);
        tu.waitFor(2);
        feedbackPageObject.txtToMail.clear();
        feedbackPageObject.txtToMail.sendKeys(toEmail);
        ClickTemplateDropdown();
        feedbackPageObject.templateClosureEmail.click();
        TestUtility.scrollTo(feedbackPageObject.btnUpdateAddComment, driver);
        tu.clickOnJS(feedbackPageObject.btnUpdateAddComment);
        return true;
    }

    public boolean validateAddCommentsFeedbackTemplate(String toEmail) {
        tu.waitFor(2);
        tu.clickOnJS(feedbackPageObject.btnAddComments);
        tu.waitFor(2);
        feedbackPageObject.txtToMail.clear();
        feedbackPageObject.txtToMail.sendKeys(toEmail);
        ClickTemplateDropdown();
        feedbackPageObject.templateFeedbackLinks.click();
        TestUtility.scrollTo(feedbackPageObject.btnUpdateAddComment, driver);
        tu.clickOnJS(feedbackPageObject.btnUpdateAddComment);
        return true;
    }

    public boolean validateRatingResponseLink() {
        driver.navigate().refresh();
        tu.waitFor(10);
        tu.waitFor(5);
        tu.waitUntilVisible(dashboardPageobject.lnkRatingResponse, 20);
        Assert.assertTrue(dashboardPageobject.lnkRatingResponse.isDisplayed());
        tu.waitUntilClickable(dashboardPageobject.lnkRatingResponse, 15);
        tu.waitFor(2);
        try {
           // dashboardPageobject.lnkRatingResponse.click();
            clickOnJS(dashboardPageobject.lnkRatingResponse);
        } catch (Exception e) {
            tu.waitFor(3);
            //dashboardPageobject.lnkRatingResponse.click();
            clickOnJS(dashboardPageobject.lnkRatingResponse);
        }
        return true;
    }

    public boolean validateRatingResponseData(String task) {
        tu.waitUntilVisible(feedbackPageObject.ddlFeedbackDurations, 15);
        tu.selectFromDropdownByText("Last 7 Days", feedbackPageObject.ddlFeedbackDurations);
        feedbackPageObject.tableSearch.sendKeys(task);
        Assert.assertEquals(feedbackPageObject.taskFirstRowRatingResponseTable.getText(), task, "Rating response record is not found");
        tu.waitFor(2);
        return true;
    }

    public boolean validateChartIsVisible() {
        tu.selectFromDropdownByText("Last 7 Days", feedbackPageObject.ddlFeedbackDurations);
        tu.waitFor(5);
        Assert.assertTrue(feedbackPageObject.tabelView.isDisplayed());
        return true;
    }

    public boolean validateRatingResponseReportLink() {
        driver.navigate().refresh();
        tu.waitFor(10);
        dashboardPageobject.lnkReports.click();
        tu.waitFor(10);
        Assert.assertTrue(feedbackPageObject.lnkRatingResponseReports.isDisplayed());
        tu.clickOnJS(feedbackPageObject.lnkRatingResponseReports);
        tu.waitFor(5);
        return true;
    }

    public boolean validateRatingResponseReportsData(String task) {
        tu.waitFor(2);
        feedbackPageObject.workdropdown.click();
        atc.InfoSteps("Select workgroup");
        tu.selectFromDropdownByText("Accounts Payable", feedbackPageObject.ddlTaskWorkGroupID);
        feedbackPageObject.datePickerFrom.click();
        tu.waitFor(2);
        selectDate("2023", "Nov", "1");
        feedbackPageObject.datePickerFrom.click();
        selectDate("2023", "Nov", "16");
        tu.waitFor(2);
        feedbackPageObject.btnShowReports.click();
        tu.waitFor(4);
        feedbackPageObject.tableSearch.sendKeys(task);
        Assert.assertEquals(feedbackPageObject.taskFirstRowRatingResponseReportsTable.getText(), task, "Rating response record in reports is not found");
        return true;
    }

    static int count = 0;

    public void selectDate(String yearvalue, String monthvalue, String dayvalue) {
        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            yearHeader.click();
            tu.waitFor(1);

            count++;
        }
        try {
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year' or  'year active'][text() = '" + yearvalue + "']"));
            selectYear.click();
            tu.waitFor(1);

            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);

            selectDate(yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month' or 'month active'][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day' or 'day active'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }
}