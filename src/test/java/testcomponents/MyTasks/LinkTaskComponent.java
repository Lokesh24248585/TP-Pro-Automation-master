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
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;

@Log4j2
public class LinkTaskComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public LinkTaskComponent(WebDriver driver, ExtentTest extentTest) {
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

    public boolean testInvalidLinkTask(String newTask, String taskID, String updateAssignee, String linkAssignee, String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnLinkTask, 30);
            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            log.info("Click on Link Task Icon in summary page");
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Link Tasks");
            Allure.step("Click on Link Tasks");
            log.info("Click on Link Tasks");
            elementDisplay(taskSummaryPageobject.btnLinkTasks, "Link Tasks");
            Click(taskSummaryPageobject.btnLinkTasks);
            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageLinkTask, 30);
            extentTest.log(Status.INFO, "Enter Task ID");
            Allure.step("Enter Task ID");
            log.info("Enter Task ID");
            Input(taskSummaryPageobject.textTaskName, taskID);
            if (updateAssignee.equalsIgnoreCase("TRUE")) {
                CreateComponent assignee = new CreateComponent(getDriver(), extentTest);
                assignee.validateAssignee(linkAssignee);
            }
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateLinkTask, "Update");
            Click(taskSummaryPageobject.btnUpdateLinkTask);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task ID does not exist error message is displayed");
            Allure.step("Task ID does not exist error message is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task ID does not exist error message is displayed");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to link the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to link the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testCancelLinkTask(String taskID) {
        try {
            extentTest.log(Status.INFO, "Click on Cancel");
            Allure.step("Click on Cancel");
            log.info("Click on Cancel");
            tu.waitUntilClickable(taskSummaryPageobject.btnCancelLinkTask, 30);
            elementDisplay(taskSummaryPageobject.btnCancelLinkTask, "Cancel");
            Click(taskSummaryPageobject.btnCancelLinkTask);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            extentTest.log(Status.PASS, "User navigated to Task Summary screen when clicked on cancel");
            Allure.step("User navigated to Task Summary screen when clicked on cancel");
            log.info("User navigated to Task Summary screen when clicked on cancel");
            isDisplayed(taskSummaryPageobject.pageTaskSummary);
            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            log.info("Click on Link Task Icon in summary page");
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);
            WebElement linkedTasksList = null;
            Boolean linkedTasks = null;
            try {
                linkedTasksList = getDriver().findElement(By.xpath("//span[contains(text(),'" + taskID + "')]"));
                linkedTasks = true;
            } catch (NoSuchElementException e) {
                linkedTasks = false;
            }
            if (linkedTasks.equals(false)) {
                extentTest.log(Status.PASS, "Task is not linked");
                Allure.step("Task is not linked", io.qameta.allure.model.Status.PASSED);
                log.info("Task is not linked");
                status = true;
            } else {
                extentTest.log(Status.INFO, "Task is linked");
                Allure.step("Task is linked");
                log.info("Task is linked");
                status = false;
            }
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);
            return status;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task is linked even the user clicked on cancel. Exception : " + ex.getMessage());
            Allure.step("Task is linked even the user clicked on cancel. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean testLinkTask(String updateAssignee, String linkAssignee, String msg) {
        try {
            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            log.info("Click on Link Task Icon in summary page");
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Link Tasks");
            Allure.step("Click on Link Tasks");
            log.info("Click on Link Tasks");
            elementDisplay(taskSummaryPageobject.btnLinkTasks, "Link Tasks");
            Click(taskSummaryPageobject.btnLinkTasks);
            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageLinkTask, 30);
            extentTest.log(Status.INFO, "Enter Task ID");
            Allure.step("Enter Task ID");
            log.info("Enter Task ID");
            Input(taskSummaryPageobject.textTaskName, TestUtility.getPropertyFileData("FirstTask"));
            if (updateAssignee.equalsIgnoreCase("TRUE")) {
                CreateComponent assignee = new CreateComponent(getDriver(), extentTest);
                assignee.validateAssignee(linkAssignee);
            }
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateLinkTask, "Update");
            Click(taskSummaryPageobject.btnUpdateLinkTask);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task linked successfully message is displayed");
            Allure.step("Task linked successfully message is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task linked successfully message is displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary");
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            isDisplayed(taskSummaryPageobject.textTaskLinked);
            elementDisplay(taskSummaryPageobject.textTaskLinked, "Task Details");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to link the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to link the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    /*public boolean testLinkTask(String updateAssignee, String linkAssignee, String msg) {
        try {
            // --- Smart Search Logic: Executes only if Sanity run or task is not open ---
            if (!isDisplayed(taskSummaryPageobject.btnLinkTask)) {
                extentTest.log(Status.INFO, "Link Task icon not visible. Searching for the task to initialize state...");
                Allure.step("Link Task icon not visible. Searching for the task to initialize state...");
                log.info("Link Task icon not visible. Initializing Search.");

                FindTasksComponent findTaskComponent = new FindTasksComponent(getDriver(), extentTest);
                boolean isSearchSuccessful = findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("TaskID"), TestUtility.getPropertyFileData("TaskIDtolink"));

                if (!isSearchSuccessful) {
                    extentTest.log(Status.FAIL, "Unable to find the task to perform linking.");
                    return false;
                }

                tu.waitUntilVisible(taskSummaryPageobject.btnLinkTask, 20);
            }
            // -------------------------------------------------------------------------

            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            log.info("Click on Link Task Icon in summary page");
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);

            extentTest.log(Status.INFO, "Click on Link Tasks");
            Allure.step("Click on Link Tasks");
            log.info("Click on Link Tasks");
            elementDisplay(taskSummaryPageobject.btnLinkTasks, "Link Tasks");
            Click(taskSummaryPageobject.btnLinkTasks);
            tu.waitFor(2);

            tu.waitUntilVisible(taskSummaryPageobject.pageLinkTask, 30);
            extentTest.log(Status.INFO, "Enter Task ID");
            Allure.step("Enter Task ID");
            log.info("Enter Task ID");
            Input(taskSummaryPageobject.textTaskName, TestUtility.getPropertyFileData("TaskIDtolink"));

            if (updateAssignee.equalsIgnoreCase("TRUE")) {
                CreateComponent assignee = new CreateComponent(getDriver(), extentTest);
                assignee.validateAssignee(linkAssignee);
            }

            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateLinkTask, "Update");
            Click(taskSummaryPageobject.btnUpdateLinkTask);

            tu.waitFor(3);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);

            extentTest.log(Status.PASS, "Task linked successfully message is displayed");
            Allure.step("Task linked successfully message is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Task linked successfully message is displayed");

            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary");

            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            isDisplayed(taskSummaryPageobject.textTaskLinked);
            elementDisplay(taskSummaryPageobject.textTaskLinked, "Task Details");

            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to link the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to link the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Link Task failed: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace() + "\n");
            return false;
        }
    }*/

    public String createNewTaskAndGetID(String workgroup, String taskType, String clientEmail, String summary, String description) {
        try {
            log.info("--- Navigating to Create New Task Page ---");
            extentTest.log(Status.INFO, "Navigating to Create New Task Page");
            Allure.step("Navigating to Create New Task Page");

            // 1. Navigation Flow
            WebElement myTasksMenu = getDriver().findElement(By.xpath("//a[contains(text(),'My Tasks')]"));
            Click(myTasksMenu);
            tu.waitFor(1);

            WebElement taskMgmtSidebar = getDriver().findElement(By.xpath("//span[contains(text(),'Task Management')]"));
            Click(taskMgmtSidebar);
            tu.waitFor(1);

            WebElement createNewTaskLink = getDriver().findElement(By.xpath("//a[contains(text(),'Create New Task')]"));
            Click(createNewTaskLink);

            // Wait for the form to be ready
            WebElement createBtn = getDriver().findElement(By.id("txtCreateTask"));
            tu.waitUntilVisible(createBtn, 20);


            log.info("Selecting Workgroup: " + workgroup);
            extentTest.log(Status.INFO, "Selecting Workgroup: " + workgroup);

// Target the button that triggers the dropdown
            WebElement workgroupDropdown = getDriver().findElement(By.xpath("//label[contains(@for,'ddlTaskWorkGroupID')]/following-sibling::div//button"));
            Click(workgroupDropdown);
            tu.waitFor(1); // Brief wait for the animation to complete

// Target the actual clickable text inside the dropdown list
// We use normalize-space() because these lists often contain hidden newlines
            String workgroupOptionXpath = "//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + workgroup + "')]";

            try {
                WebElement workgroupOption = getDriver().findElement(By.xpath(workgroupOptionXpath));
                TestUtility.scrollTo(workgroupOption, getDriver()); // Ensure it's in view
                Click(workgroupOption);
            } catch (Exception e) {
                log.error("Workgroup option '" + workgroup + "' not found in list. Re-trying with anchor tag...");
                // Fallback locator if the label click fails
                WebElement fallbackOption = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//a[contains(.,'" + workgroup + "')]"));
                Click(fallbackOption);
            }

            tu.waitFor(1);

            // 2. Select Task Type (Updated for Bootstrap Multi-select)
            log.info("Selecting Task Type: " + taskType);
            extentTest.log(Status.INFO, "Selecting Task Type: " + taskType);

// Step A: Click the dropdown button to open the list
// We target the button that is a child of the div next to the ddlTaskType select
            WebElement typeDropdown = getDriver().findElement(By.xpath("//select[@id='ddlTaskType']/following-sibling::div//button"));
            Click(typeDropdown);
            tu.waitFor(1);

// Step B: Select the option from the dynamic list
// Using normalize-space() to ensure we match the text "Emails" correctly regardless of hidden spaces
            String typeOptionXpath = "//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + taskType + "')]";

            try {
                WebElement typeOption = getDriver().findElement(By.xpath(typeOptionXpath));
                // Scroll in case the dropdown has many options
                TestUtility.scrollTo(typeOption, getDriver());
                Click(typeOption);
                log.info("Successfully clicked Task Type: " + taskType);
            } catch (Exception e) {
                log.error("Failed to click Task Type option: " + taskType + ". Trying fallback anchor XPath.");
                // Fallback: Some versions of this dropdown use <a> tags directly
                WebElement fallbackOption = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//a[contains(.,'" + taskType + "')]"));
                Click(fallbackOption);
            }

            tu.waitFor(3);

            log.info("Entering Client Email: " + clientEmail);
            WebElement emailField = getDriver().findElement(By.xpath("//label[contains(., 'Client Email')]/following-sibling::div//input"));
            Input(emailField, clientEmail);

            log.info("Entering Summary and Description...");
            WebElement summaryField = getDriver().findElement(By.xpath("//label[contains(., 'Summary')]/following-sibling::div//input"));
            Input(summaryField, summary);

            WebElement descField = getDriver().findElement(By.xpath("//div[@class='Editor-editor']"));
            Input(descField, description);

            // 3. Click Create Button
            log.info("Scrolling and clicking 'Create Task' button");
            TestUtility.scrollTo(createBtn, getDriver());
            tu.waitFor(1);
            Click(createBtn);

            // 4. Extract ID from Summary Page (Updated for image_1fc29e.png)
            log.info("Waiting for Task Summary page to load...");
            tu.waitFor(3);
            tu.scrollToTop();
            tu.waitFor(1);

            // Target the <strong> tag that contains the ID (AIE-00001698)
            By taskIdLocator = By.xpath("//div[contains(@class,'col-md-4')]//strong[contains(text(),'AIE-')]");

            // Wait for the ID to appear on the summary page
            tu.waitUntilVisible(getDriver().findElement(taskIdLocator), 30);

            String taskIdRaw = getDriver().findElement(taskIdLocator).getText().trim();

            // Use regex to ensure we only get the ID format
            String taskId = TestUtility.extractRegex(taskIdRaw, "[A-Z]+-\\d+");

            if (!taskId.isEmpty()) {
                // Save the ID for the next test step
                TestUtility.setPropertyFileData("TaskID", taskId);

                log.info("Successfully created and saved Task ID from Summary: " + taskId);
                extentTest.log(Status.PASS, "Successfully created and saved Task ID: " + taskId);
                Allure.step("Created Task ID: " + taskId, io.qameta.allure.model.Status.PASSED);

                return taskId;
            } else {
                log.error("Redirected to summary page but Task ID could not be parsed.");
                extentTest.log(Status.FAIL, "Task ID extraction failed on Summary page.");
                return null;
            }

        } catch (Exception e) {
            log.error("Failed to create task: " + e.getMessage());
            extentTest.log(Status.FAIL, "Failed to create task and update properties: " + e.getMessage());
            Assert.fail("Task creation prerequisite failed: " + e.getMessage());
            return null;
        }
    }

    public boolean testLinkTask(String workgroup, String taskType, String clientEmail, String updateAssignee, String linkAssignee, String msg) {
        try {
            // --- STEP 0: DYNAMIC PRE-REQUISITE DATA CREATION ---
            log.info("--- Generating Dynamic Test Data for Linking ---");
            extentTest.log(Status.INFO, "Generating Dynamic Test Data for Linking");
            Allure.step("Generating Dynamic Test Data for Linking");

            // 1. Create Target Task (Task B)
            String taskB = createNewTaskAndGetID("AIE - AI Email Extraction", "Emails", "abc@wns.com", "Target Task for Linking", "Description for Task B");
            if (taskB == null) {
                log.error("Failed to create Target Task B");
                return false;
            }
            TestUtility.setPropertyFileData("TaskIDtolink", taskB);

            // 2. Create Primary Task (Task A)
            driver.navigate().refresh();
            tu.waitFor(3);
            tu.scrollToTop();
            tu.waitFor(2);
            String taskA = createNewTaskAndGetID("AIE - AI Email Extraction", "Emails", "abc@wns.com", "Primary Task for Linking", "Description for Task A");
            if (taskA == null) {
                log.error("Failed to create Primary Task A");
                return false;
            }
            TestUtility.setPropertyFileData("TaskID", taskA);

            log.info("Data Setup Complete: Primary [" + taskA + "] and Target [" + taskB + "]");
            extentTest.log(Status.PASS, "Data Setup Complete: Primary [" + taskA + "] and Target [" + taskB + "]");

            // --- STEP 1: SMART SEARCH LOGIC ---
            if (!isDisplayed(taskSummaryPageobject.btnLinkTask)) {
                log.info("Link Task icon not visible. Searching for the task to initialize state...");
                extentTest.log(Status.INFO, "Link Task icon not visible. Searching for the task to initialize state...");
                Allure.step("Link Task icon not visible. Searching for the task to initialize state...");

                FindTasksComponent findTaskComponent = new FindTasksComponent(getDriver(), extentTest);
                boolean isSearchSuccessful = findTaskComponent.testSearchTaskInFindTasks(taskType, taskA);

                if (!isSearchSuccessful) {
                    extentTest.log(Status.FAIL, "Unable to find the task to perform linking.");
                    return false;
                }
                tu.waitUntilVisible(taskSummaryPageobject.btnLinkTask, 20);
            }

            // --- STEP 2: OPEN LINKING DIALOG ---
            log.info("Click on Link Task Icon in summary page");
            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);

            log.info("Click on Link Tasks button");
            extentTest.log(Status.INFO, "Click on Link Tasks button");
            elementDisplay(taskSummaryPageobject.btnLinkTasks, "Link Tasks");
            Click(taskSummaryPageobject.btnLinkTasks);
            tu.waitFor(2);

            tu.waitUntilVisible(taskSummaryPageobject.pageLinkTask, 30);

            // --- STEP 3: INPUT DYNAMIC TARGET ID ---
            log.info("Entering Target Task ID: " + taskB);
            extentTest.log(Status.INFO, "Entering Target Task ID: " + taskB);
            Allure.step("Entering Target Task ID: " + taskB);
            Input(taskSummaryPageobject.textTaskName, taskB);

            // --- STEP 4: OPTIONAL ASSIGNEE UPDATE ---
            if (updateAssignee.equalsIgnoreCase("TRUE")) {
                CreateComponent assignee = new CreateComponent(getDriver(), extentTest);
                assignee.validateAssignee(linkAssignee);
            }

            // --- STEP 5: UPDATE AND ALERT HANDLING ---
            log.info("Click on Update button");
            extentTest.log(Status.INFO, "Click on Update button");
            elementDisplay(taskSummaryPageobject.btnUpdateLinkTask, "Update");
            Click(taskSummaryPageobject.btnUpdateLinkTask);

            tu.waitFor(3);
            log.info("Check for the alert pop up");
            extentTest.log(Status.INFO, "Check for the alert pop up");
            tu.handlingAlert(msg);

            // --- STEP 6: VERIFICATION ---
            log.info("Verifying Task Linked message and UI visibility");
            extentTest.log(Status.PASS, "Task linked successfully message is displayed");
            Allure.step("Task linked successfully message is displayed", io.qameta.allure.model.Status.PASSED);

            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
            elementDisplay(taskSummaryPageobject.pageSummary, "Task Summary");

            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());

            if(isDisplayed(taskSummaryPageobject.textTaskLinked)) {
                log.info("Task linking verified in UI for: " + taskA);
                elementDisplay(taskSummaryPageobject.textTaskLinked, "Task Details");
                return true;
            } else {
                log.error("Task linking verification failed in UI");
                extentTest.log(Status.FAIL, "Task linked details not found in UI");
                return false;
            }

        } catch (Exception ex) {
            log.error("Link Task failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "User is unable to link the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to link the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace() + "\n");
            return false;
        }
    }



    public boolean testUpdatedLinkActionInComments() {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, getDriver());
            WebElement description = getDriver().findElement(By.xpath("//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + " linked task')]"));
            elementDisplay(description, "Task Details - Description");
            isDisplayed(taskSummaryPageobject.textTaskLinked);
            elementDisplay(taskSummaryPageobject.textTaskLinked, "Task Details - Action Taken");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Comments section is not updated related to the linked action. Exception : " + ex.getMessage());
            Allure.step("Comments section is not updated related to the linked action. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testLinkedTaskDetails() {
        try {
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnLinkTask, 30);
            TestUtility.scrollTo(taskSummaryPageobject.btnLinkTask, getDriver());
            extentTest.log(Status.INFO, "Click on Link Task Icon in summary page");
            Allure.step("Click on Link Task Icon in summary page");
            log.info("Click on Link Task Icon in summary page");
            tu.waitFor(2);
            Click(taskSummaryPageobject.btnLinkTask);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Linked Tasks");
            Allure.step("Click on Linked Tasks");
            log.info("Click on Linked Tasks");
            TestUtility.getPropertyFileData("FirstTask");
            WebElement linkedTasks = getDriver().findElement(By.xpath("//span[contains(text(),'" + TestUtility.getPropertyFileData("FirstTask") + "')]"));
            elementDisplay(linkedTasks, "Linked Task");
            tu.waitFor(4);
            Click(linkedTasks);
            tu.waitFor(4);
            tu.waitUntilVisible(taskSummaryPageobject.taskId, 30);
            extentTest.log(Status.INFO, "Task ID:" + taskSummaryPageobject.taskId.getText());
            Allure.step("Task ID:" + taskSummaryPageobject.taskId.getText());
            log.info("Task ID:" + taskSummaryPageobject.taskId.getText());
            getDriver().navigate().refresh();
            tu.waitFor(10);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 40);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the linked task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the linked task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}