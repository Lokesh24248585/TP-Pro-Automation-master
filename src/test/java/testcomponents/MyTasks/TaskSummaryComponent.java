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

import java.util.List;

@Log4j2
public class TaskSummaryComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public TaskSummaryComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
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

    public boolean testTaskSummaryPageContents() {
        try {
            extentTest.log(Status.INFO, "Task ID:" + taskSummaryPageobject.taskId.getText());
            Allure.step("Task ID:" + taskSummaryPageobject.taskId.getText());
            log.info("Task ID:" + taskSummaryPageobject.taskId.getText());
            TestUtility.setPropertyFileData("TaskID", taskSummaryPageobject.taskId.getText());
            TestUtility.scrollTo(taskSummaryPageobject.pageSummary, getDriver());
            elementDisplay(taskSummaryPageobject.headingTaskAttributes, "Task Attributes section");
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary section");
            elementDisplay(taskSummaryPageobject.createdDate, "Created Date");
            elementDisplay(taskSummaryPageobject.lastUpdatedDate, "Last Updated Date");
            TestUtility.scrollToBottom();
           tu.waitFor(1);
            elementDisplay(taskSummaryPageobject.actionIcons, "Action Icon");
          elementDisplay(taskSummaryPageobject.headingAttachment, "Attachments section");
            elementDisplay(taskSummaryPageobject.headingMoreDetails, "More Details section");
            elementDisplay(taskSummaryPageobject.commentsTab, "Comments");
            elementDisplay(taskSummaryPageobject.notepadTab, "Notepad");
            elementDisplay(taskSummaryPageobject.auditTrailTab, "Audit trail");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task Summary Page contents are not displayed properly. Exception : " + ex.getMessage());
            Allure.step("Task Summary Page contents are not displayed properly. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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

    public boolean testTaskSummaryHeaderDetails(String newTask) {
        try {
            extentTest.log(Status.INFO, "Task ID:" + taskSummaryPageobject.taskId.getText());
            Allure.step("Task ID:" + taskSummaryPageobject.taskId.getText());
            log.info("Task ID:" + taskSummaryPageobject.taskId.getText());
            TestUtility.scrollTo(taskSummaryPageobject.taskId, getDriver());
            TestUtility.setPropertyFileData("TaskID", taskSummaryPageobject.taskId.getText());
            if (newTask.equalsIgnoreCase("FALSE")) {
                elementDisplay(taskSummaryPageobject.textDisplay, "Display count");
                elementDisplay(taskSummaryPageobject.btnReturnSearch, "Return to Search");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task Summary Header details are not displayed. Exception : " + ex.getMessage());
            Allure.step("Task Summary Header details are not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testTaskAttributeDetails(String newTask, String clientDetails, String status) {
        try {
            if (newTask.equalsIgnoreCase("TRUE")) {
                validateText(taskSummaryPageobject.workGroupName, TestUtility.getPropertyFileData("Workgroup"), "Workgroup");
                validateText(taskSummaryPageobject.taskTypeName, TestUtility.getPropertyFileData("Task Type"), "Task type");
                validateText(taskSummaryPageobject.priorityData, TestUtility.getPropertyFileData("Priority"), "Priority");
                validateText(taskSummaryPageobject.status, status, "Status");
                validateText(taskSummaryPageobject.createdBy, TestUtility.getPropertyFileData("Username"), "Created By");
               // validateText(taskSummaryPageobject.assigneeName, TestUtility.getPropertyFileData("Assignee"), "Assignee");
                tu.validateNotEquals(taskSummaryPageobject.textRequestReceivedDate.getText(), null, "Request received date is null");
                extentTest.log(Status.PASS, "Request Received Date :" + taskSummaryPageobject.textRequestReceivedDate.getText());
                Allure.step("Request Received Date :" + taskSummaryPageobject.textRequestReceivedDate.getText(), io.qameta.allure.model.Status.PASSED);
                log.info("Request Received Date :" + taskSummaryPageobject.textRequestReceivedDate.getText());
                tu.validateNotEquals(taskSummaryPageobject.textResponseSLA.getText(), null, "Response SLA is null");
                extentTest.log(Status.PASS, "Response SLA  :" + taskSummaryPageobject.textResponseSLA.getText());
                Allure.step("Response SLA  :" + taskSummaryPageobject.textResponseSLA.getText(), io.qameta.allure.model.Status.PASSED);
                log.info("Response SLA  :" + taskSummaryPageobject.textResponseSLA.getText());
                String resolutionSLA = taskSummaryPageobject.textResolutionSLA.getText();
                tu.validateNotEquals(resolutionSLA, null, "Resolution SLA is null");
                extentTest.log(Status.PASS, "Resolution SLA :" + resolutionSLA);
                Allure.step("Resolution SLA :" + resolutionSLA, io.qameta.allure.model.Status.PASSED);
                log.info("Resolution SLA :" + resolutionSLA);
                if (clientDetails.equalsIgnoreCase("Yes")) {
                    validateText(taskSummaryPageobject.clientID, TestUtility.getPropertyFileData("Client ID"), "Client ID");
                    validateText(taskSummaryPageobject.clientName, TestUtility.getPropertyFileData("Client Name"), "Client Name");
                    validateText(taskSummaryPageobject.clientEmail, TestUtility.getPropertyFileData("Client Email"), "Client Email");

                }
                validateText(taskSummaryPageobject.createdBy, TestUtility.getPropertyFileData("Username"), "Created By");
               // validateText(taskSummaryPageobject.assigneeName, TestUtility.getPropertyFileData("Assignee"), "Assignee");
                tu.validateNotEquals(taskSummaryPageobject.resolutionDueDate.getText(), TestUtility.getPropertyFileData("Resolution Due Date"), "Resolution Due Date is not updated");
                extentTest.log(Status.PASS, "Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
                Allure.step("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText(), io.qameta.allure.model.Status.PASSED);
                log.info("Updated Resolution Due Date :" + taskSummaryPageobject.resolutionDueDate.getText());
                tu.validateNotEquals(taskSummaryPageobject.responseDueDate.getText(), TestUtility.getPropertyFileData("Response Due Date"), "Response Due Date is not updated");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task Attribute details are mismatched. Exception : " + ex.getMessage());
            Allure.step("Task Attribute details are mismatched. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testActionIcons() {
        try {
            tu.waitFor(2);
            elementDisplay(taskSummaryPageobject.btnLinkTask, "Link Task");
            elementDisplay(taskSummaryPageobject.btnEditTask, "Edit Task");
            elementDisplay(taskSummaryPageobject.btnReassignWithinWG, "Reassign Within Workgroup");
            elementDisplay(taskSummaryPageobject.btnReassignToNewWG, "Reassign To New Workgroup");
            elementDisplay(taskSummaryPageobject.btnAttach, "Attach");
            elementDisplay(taskSummaryPageobject.btnComments, "Add Comments");
            elementDisplay(taskSummaryPageobject.btnDeleteTask, "Delete Task");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Action icons are not displayed. Exception : " + ex.getMessage());
            Allure.step("Action icons are not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static String task;

    /*public void getRequiredTask() {
        FindTasksComponent ftc = new FindTasksComponent<>(getDriver(), extentTest);
        ftc.navigateToFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount = rows.size();
        System.out.println(rowcount);
        tu.waitFor(3);
        for (int i = 1; i < rowcount; i++) {
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[@class=' Task']/a"));
            WebElement hierarchy = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[4]"));
            if (tasks.getText().contains("EGD")) {
                if (!(hierarchy.getText().contains("-"))) {
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        task = getTask.getText();
                        break;
                    }
                }
            }
        }
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
    }*/

    public void getRequiredTask() {

        FindTasksComponent ftc = new FindTasksComponent<>(getDriver(), extentTest);

        atc.InfoSteps("Navigating to Find Tasks screen");
        ftc.navigateToFindTasks();

        atc.InfoSteps("Selecting 100 entries in search result dropdown");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");

        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);

        List<WebElement> rows = getDriver()
                .findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));

        atc.InfoSteps("Total tasks found in grid : " + rows.size());

        for (int i = 1; i <= rows.size(); i++) {

            WebElement row = getDriver()
                    .findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]"));

            WebElement taskElement = row.findElement(
                    By.xpath(".//td[contains(@class,'Task')]//a"));

            WebElement hierarchyElement = row.findElement(
                    By.xpath(".//td[contains(@class,'ftcol-3')]"));

            WebElement statusElement = row.findElement(
                    By.xpath(".//td[contains(@class,'ftcol-8')]"));

            String taskText = taskElement.getText();
            String hierarchyText = hierarchyElement.getText();
            String statusText = statusElement.getText();

            atc.InfoSteps("Checking Task : " + taskText
                    + " | Hierarchy : " + hierarchyText
                    + " | Status : " + statusText);

            if (taskText.contains("EGD")) {
                atc.InfoSteps("Task starts with EGD");

                if (!hierarchyText.contains("-")) {
                    atc.InfoSteps("Hierarchy is not a sub-task");

                    if (!statusText.equalsIgnoreCase("Closed")) {
                        atc.InfoSteps("Task status is not Closed");

                        task = taskText;
                        atc.InfoSteps("Required Task Selected : " + task);
                        break;
                    } else {
                        atc.InfoSteps("Skipping task as status is Closed");
                    }
                } else {
                    atc.InfoSteps("Skipping task as it is a sub-task");
                }
            }
        }

        atc.InfoSteps("Resetting search result dropdown to 100");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");

        tu.waitFor(5);
    }


    public void searchTask(String taskId) {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        extentTest.log(Status.INFO, "Search the required Task");
        Allure.step("Search the required Task");
        log.info("Search the required Task");
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult, 120);
        tu.waitFor(5);
        tu.waitFor(10);
        WebElement task = null;
        try {
            task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));

        } catch (Exception e) {
            try {
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(10);
            } catch (Exception ex) {
            }
        }
        elementDisplay(task, "Searched Task:" + taskId);
    }

    public void openTask(String taskId) {
        testSearchByTaskIDInFindTasksScreen(taskId);
        tu.waitFor(2);
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 45);
        atc.InfoSteps("User successfully opened the Task :" + taskId);
    }

    public boolean testAddCommentFunctionality() {
        try {
            getRequiredTask();
            tu.waitFor(2);
            openTask(task);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 30);
            atc.PassSteps("User successfully navigated to Task summary screen");
            try {
                TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
            } catch (Exception e) {
                TestUtility.setPropertyFileData("Client Email", " ");
            }
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
            tu.waitFor(2);
            List<WebElement> rows1 = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            atc.InfoSteps("Total number of comments before edit:" + rows1.size());
            atc.InfoSteps("Click on Edit Icon");
            TestUtility.scrollTo(taskSummaryPageobject.pageSummary, driver);
            tu.waitFor(2);
           // Click(taskSummaryPageobject.btnEditTask);
            clickOnJS(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            isDisplayed(taskSummaryPageobject.textAddComment);
            atc.PassSteps("User navigated to Add Comment screen");
            isDisplayed(taskSummaryPageobject.textNotifyClient);
            atc.PassSteps("Notify client label is displayed");
            isDisplayed(taskSummaryPageobject.checkboxNotifyClient);
            atc.PassSteps("Notify Client checkbox is displayed");
            return isDisplayed(taskSummaryPageobject.checkboxNotifyClient);
        } catch (Exception e) {
            atc.FailSteps("Add Comment Functionality failed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAddComment(String to, String cc, String comments, String msg) {
        try {
            try {
                Click(taskSummaryPageobject.textNotifyClient);
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
            } catch (Exception e) {
                Click(taskSummaryPageobject.textNotifyClient);
            }
            try {
                if (!(taskSummaryPageobject.textTo.getText().contains("@"))) {
                    atc.InfoSteps("Enter To");
                    Input(taskSummaryPageobject.textTo, to);
                }
            } catch (Exception e) {
                atc.InfoSteps("Enter To");
                Input(taskSummaryPageobject.textTo, to);
            }
            atc.InfoSteps("Enter CC");
            Input(taskSummaryPageobject.textCC, cc);
            atc.InfoSteps("Enter Comments");
            Input(taskSummaryPageobject.editComments, comments);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(8);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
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
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            atc.InfoSteps("Total number of comments after edit:" + rows.size());
            atc.PassSteps("Comments section is updated");
            return true;
        } catch (Exception e) {
            atc.FailSteps("User is unable to add comment");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByTaskIDInFindTasksScreen(String taskId) {
        try {
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);

            if (isDisplayed(findTaskPageobject.btnCollapseTaskAttribute)) {
                Click(findTaskPageobject.btnCollapseTaskAttribute);
            }
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Enter Task ID");
            Input(findTaskPageobject.textTaskID, taskId);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilClickable(findTaskPageobject.btnSearch, 30);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            tu.waitUntilVisible(findTaskPageobject.getsearchResult, 30);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by task ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testToFieldEmpty(String cc, String comments) {
        try {
            getRequiredTask();
            tu.waitFor(2);
            openTask(task);
            atc.PassSteps("User successfully navigated to Task summary screen");
            try {
                TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
            } catch (Exception e) {
                TestUtility.setPropertyFileData("Client Email", " ");
            }
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
            tu.waitFor(8);
           // Click(taskSummaryPageobject.btnEditTask);
            clickOnJS(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            isDisplayed(taskSummaryPageobject.textAddComment);
            try {
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
                atc.PassSteps("Notify Client checkbox is checked by default");
            } catch (Exception e) {
                Click(taskSummaryPageobject.textNotifyClient);
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
            }
            tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
            tu.waitFor(2);
            taskSummaryPageobject.textTo.clear();
            atc.InfoSteps("Enter CC");
            Input(taskSummaryPageobject.textCC, cc);
            atc.InfoSteps("Enter Comments");
            Input(taskSummaryPageobject.editComments, comments);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            TestUtility.scrollTo(taskSummaryPageobject.textTo, driver);
            tu.waitUntilVisible(taskSummaryPageobject.textMandatoryEmailError, 30);
            isDisplayed(taskSummaryPageobject.textMandatoryEmailError);
            atc.PassSteps("Please enter valid Email ID error message is displayed");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Mandatory field empty error message is not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testMandatoryFields() {
        try {
            getRequiredTask();
            tu.waitFor(2);
            openTask(task);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 30);
            atc.PassSteps("User successfully navigated to Task summary screen");
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
            tu.waitFor(8);
            tu.waitUntilClickable(taskSummaryPageobject.btnEditTask, 45);
           // Click(taskSummaryPageobject.btnEditTask);
            clickOnJS(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            isDisplayed(taskSummaryPageobject.textAddComment);
            try {
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
                atc.PassSteps("Notify Client checkbox is checked by default");
            } catch (Exception e) {
                Click(taskSummaryPageobject.textNotifyClient);
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
            }
            tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
            tu.waitFor(2);
            taskSummaryPageobject.textTo.clear();
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            TestUtility.scrollTo(taskSummaryPageobject.textTo, driver);
            tu.waitUntilVisible(taskSummaryPageobject.textMandatoryEmailError, 30);
            isDisplayed(taskSummaryPageobject.textMandatoryEmailError);
            atc.PassSteps("Please enter valid Email ID error message is displayed");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Mandatory field empty error message is not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAddCommentWithoutEmail(String msg) {
        try {
            getRequiredTask();
            tu.waitFor(2);
            openTask(task);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 30);
            atc.PassSteps("User successfully navigated to Task summary screen");
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            atc.InfoSteps("Total number of comments before edit:" + rows.size());
            atc.PassSteps("User successfully navigated to Task summary screen");
            try {
                TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
            } catch (Exception e) {
                TestUtility.setPropertyFileData("Client Email", " ");
            }
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
            tu.waitFor(2);
           // Click(taskSummaryPageobject.btnEditTask);
            clickOnJS(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            isDisplayed(taskSummaryPageobject.textAddComment);
            try {
                Click(taskSummaryPageobject.notifyClientChecked);
                atc.PassSteps("Notify Client checkbox is unchecked by default");
            } catch (Exception e) {
            }
            if (!(taskSummaryPageobject.textClientEmail.getText().contains("@"))) {
                Input(taskSummaryPageobject.textClientEmail, "");
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            List<WebElement> rowsAfterEdit = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            atc.InfoSteps("Total number of comments after edit:" + rowsAfterEdit.size());
            atc.PassSteps("Comments section is updated");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Comments are not updated");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAddCommentWithoutNotifyingClient(String to, String cc, String comments, String msg) {
        try {
            getRequiredTask();
            tu.waitFor(2);
            openTask(task);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 30);
            atc.PassSteps("User successfully navigated to Task summary screen");
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
            tu.waitFor(2);
            //Click(taskSummaryPageobject.btnEditTask);
            clickOnJS(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            isDisplayed(taskSummaryPageobject.textAddComment);
            try {
                atc.PassSteps("Notify Client checkbox is checked by default");
                Click(taskSummaryPageobject.notifyClientChecked);
            } catch (Exception e) {
            }
            atc.InfoSteps("Enter To");
            Input(taskSummaryPageobject.textTo, to);
            atc.InfoSteps("Enter CC");
            Input(taskSummaryPageobject.textCC, cc);
            atc.InfoSteps("Enter Comments");
            Input(taskSummaryPageobject.editComments, comments);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            List<WebElement> rowsAfterEdit = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
            atc.InfoSteps("Total number of comments after edit:" + rowsAfterEdit.size());
            atc.PassSteps("Comments section is updated");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Comments are not updated");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }
}