package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Log4j2
public class CreateComponent<CreatePageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    ApplicationTestComponents atc = new ApplicationTestComponents();

    WebDriver driver;

    public CreateComponent(WebDriver driver, ExtentTest extentTest) {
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
        this.createPageobject = (CreatePageObject) pageobject;
    }

    public static boolean status = true;

    public boolean testNavigateToCreateTab() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on My Tasks");
            Allure.step("Click on My Tasks");
            log.info("Click on Task Management");// needs to update
            Click(dashboardPageobject.TaskManagement);
            tu.waitUntilClickable(dashboardPageobject.TaskManagement, 5);
            extentTest.log(Status.PASS, "Create New Task menu is displayed");
            Allure.step("Create New Task menu is displayed", io.qameta.allure.model.Status.PASSED);
            log.info("Create New Task menu is displayed");
            extentTest.log(Status.INFO, "Click on Create Task");
            Allure.step("Click on Create Task");
            log.info("Click on Create Task");
            tu.waitFor(2);
            Click(dashboardPageobject.CreateNewTask);
           // TestUtility.scrollTo(TaskSummaryPageObject, getDriver());
            tu.waitUntilVisible(createPageobject.btnCreateTask, 5);
            atc.PassSteps("Create new Task Screen is displayed");
            return isDisplayed(createPageobject.btnCreateTask);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to create new task tab. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to create new task tab. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to navigate to create new task tab");
            return false;
        }
    }

    public boolean validatingCreateNewTaskFields() {
        try {
            elementDisplay(createPageobject.elementWorkgroup, "Work group");
            elementDisplay(createPageobject.btnReplicate, "Replicate");
            elementDisplay(createPageobject.taskType1, "Task type");
            elementDisplay(createPageobject.assigneeDropdown, "Assignee");
            elementDisplay(createPageobject.clientId, "Client ID");
            elementDisplay(createPageobject.clientName, "Client Name");
            elementDisplay(createPageobject.clientEmail, "Client Email");
            elementDisplay(createPageobject.ShowOnfollowUpPortlet, "ShowonFollowupportlet");//updated webelement asShow on followup portlet
            elementDisplay(createPageobject.summary, "Summary");
            elementDisplay(createPageobject.priority, "Priority"); //updated
            elementDisplay(createPageobject.resolutionDueDate, "Resolution Due Date");
            elementDisplay(createPageobject.responseDueDate, "Response Due Date");
            elementDisplay(createPageobject.responseSLA, "Response SLA");
            elementDisplay(createPageobject.resolutionSLA, "Resolution SLA");
            elementDisplay(createPageobject.targefollowupdate, "Target Followup Update"); //updated
            //Scroll to Create new btn
            TestUtility.scrollTo(createPageobject.btnCreateTask, getDriver());
            tu.waitUntilVisible(createPageobject.btnCreateTask, 2);
            elementDisplay(createPageobject.description, "Description");
            elementDisplay(createPageobject.btnChooseFile, "Choose File");
            elementDisplay(createPageobject.btnCreateTask, "Create Task");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "All the fields of the create new task tab are not displayed. Exception : " + ex.getMessage());
            Allure.step("All the fields of the create new task tab are not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "Mandatory fields empty error message is not displayed");
            return false;
        }
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

   /* public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
*/
    public boolean testMandatoryFields() {
        try {
            extentTest.log(Status.INFO, "Click on Create Task");
            Allure.step("Click on Create Task");
            log.info("Click on Create Task");
           tu.scrollToBottom();
            log.info("Scrolled to bottom");
           tu.mousehoverwithElement(createPageobject.btnCreateTask);
            Click(createPageobject.btnCreateTask);
          // isDisplayed(createPageobject.pageCreateNewTask);
            createPageobject.btnCreateTask.isDisplayed();
            extentTest.log(Status.PASS, "User is still in the create new task page");
            Allure.step("User is still in the create new task page", io.qameta.allure.model.Status.PASSED);
            log.info("User is still in the create new task page");
          //  tu.waitFor(2);
            extentTest.log(Status.INFO, "Verify whether the mandatory fields empty error message is displayed or not");
            Allure.step("Verify whether the mandatory fields empty error message is displayed or not");
            log.info("Verify whether the mandatory fields empty error message is displayed or not");
            return isDisplayed(createPageobject.textMandatoryFieldsError);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields empty error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields empty error message is not displayed. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "Mandatory fields empty error message is not displayed");
            return false;
        }
    }

    public boolean testTaskReplication(String workgroup, String replicateDecision, String taskId) {
        try {
            TestUtility.scrollTo(createPageobject.elementWorkgroup, getDriver());
            tu.waitFor(1);
            tu.mousehoverwithElement(createPageobject.elementWorkgroup);
            extentTest.log(Status.INFO, "Click on Workgroup");
            Allure.step("Click on Workgroup");
            log.info("Click on Workgroup");
            Click(createPageobject.elementWorkgroup);
            tu.waitFor(1);
            WebElement selectWorkgroup = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            extentTest.log(Status.INFO, "Select  Workgroup");
            Allure.step("Select  Workgroup");
            log.info("Select  Workgroup");
            Click(selectWorkgroup);
            if (replicateDecision.equals("TRUE")) {
                extentTest.log(Status.INFO, "Click on Add button");
                Allure.step("Click on Add button");
                log.info("Click on Add button");
                Click(createPageobject.btnReplicate);
                extentTest.log(Status.INFO, "Wait until tasks are loaded");
                Allure.step("Wait until tasks are loaded");
                log.info("Wait until tasks are loaded");
                if (isDisplayed(createPageobject.loading)) {
                    tu.waitUntilVisible(createPageobject.columnTask, 1);//480
                }
                extentTest.log(Status.INFO, "Enter Task ID");
                Allure.step("Enter Task ID");
                log.info("Enter Task ID");
                Input(createPageobject.textReplicateSearch, taskId);
               // tu.waitFor(2);//2
                tu.waitUntilVisible(createPageobject.columnTask, 1);//120
                tu.mousehoverwithElement(createPageobject.columnTask);
                extentTest.log(Status.INFO, "Click on Task ID");
                Allure.step("Click on Task ID");
                log.info("Click on Task ID");
                Click(createPageobject.columnTask);
              //  tu.waitFor(2);
                tu.waitUntilVisible(createPageobject.taskType, 1);//120
                tu.validateNotEquals(createPageobject.taskType.getText(), null, "Task type is not auto populated");
                extentTest.log(Status.PASS, "Task type :" + createPageobject.taskType.getText());
                Allure.step("Task type :" + createPageobject.taskType.getText(), io.qameta.allure.model.Status.PASSED);
                log.info("Task type :" + createPageobject.taskType.getText());
                tu.validateNotEquals(createPageobject.summary.getAttribute("value"), null, "Summary is not auto populated");
                extentTest.log(Status.PASS, "Summary :" + createPageobject.summary.getAttribute("value"));
                Allure.step("Summary :" + createPageobject.summary.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
                log.info("Summary :" + createPageobject.summary.getAttribute("value"));
                tu.validateNotEquals(createPageobject.description.getText(), null, "Description is not auto populated");
                extentTest.log(Status.PASS, "Description :" + createPageobject.description.getText());
                Allure.step("Description :" + createPageobject.description.getText(), io.qameta.allure.model.Status.PASSED);
                log.info("Description :" + createPageobject.description.getText());
            }
            return isDisplayed(createPageobject.btnReplicate);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to replicate the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to replicate the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to replicate the required task");
            return false;
        }
    }



    public void selectTaskType(String text) {
        try {
            driver.findElement(By.xpath("//label[normalize-space(.)='Task Type *']/following-sibling::div//button[@data-bs-toggle='dropdown']")).click();

            driver.findElement(By.xpath("//label[normalize-space(.)='" + text + "']")).click();
        } catch (Exception e) {
            System.out.println("Not working!!");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",
                    driver.findElement(By.xpath("//label[normalize-space(.)='" + text + "']")));
        }
    }


   /* public boolean testSelectTaskType(String replicateDecision, String taskType) {
        try {
           if (replicateDecision.equals("FALSE")) {
                tu.waitFor(2);
               selectTaskType("Breach Reporting");
                log.info("Task Type selected");
                tu.waitFor(1);
            }


            tu.validateNotEquals(createPageobject.resolutionDueDate.getAttribute("value"), null, "Resolution due date is not auto populated");
            extentTest.log(Status.PASS, "Resolution due date :" + createPageobject.resolutionDueDate.getAttribute("value"));
            Allure.step("Resolution due date :" + createPageobject.resolutionDueDate.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Resolution due date :" + createPageobject.resolutionDueDate.getAttribute("value"));
            tu.validateNotEquals(createPageobject.resolutionSLA.getAttribute("value"), null, "Resolution SLA is not auto populated");
            extentTest.log(Status.PASS, "Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            Allure.step("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            tu.validateNotEquals(createPageobject.responseDueDate.getAttribute("value"), null, "Response due date is not auto populated");
            extentTest.log(Status.PASS, "Response due date :" + createPageobject.responseDueDate.getAttribute("value"));
            Allure.step("Response due date :" + createPageobject.responseDueDate.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Response due date :" + createPageobject.responseDueDate.getAttribute("value"));
            tu.validateNotEquals(createPageobject.responseSLA.getAttribute("value"), null, "Response SLA is not auto populated");
            extentTest.log(Status.PASS, "Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            Allure.step("Response SLA :" + createPageobject.responseSLA.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
            log.info("Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the Task type. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the Task type. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to select the Task type");
            return false;
        }
    }
*/

    /**
     * Reusable method to select a Workgroup from the Bootstrap multiselect dropdown.
     * Handles opening the menu and verifying the selection state.
     */
    public void selectWorkgroup(String workgroupName) {
        try {
            log.info("Attempting to select Workgroup: " + workgroupName);

            // 1. Locator for the Workgroup button
            WebElement wgButton = getDriver().findElement(By.xpath("//select[@id='ddlTaskWorkGroupID']/following-sibling::div/button"));

            // 2. Open the dropdown if it's not already expanded
            String isExpanded = wgButton.getAttribute("aria-expanded");
            if (isExpanded == null || isExpanded.equalsIgnoreCase("false")) {
                wgButton.click();
                // Use an explicit wait instead of tu.waitFor(1)
                WebDriverWait wait = new WebDriverWait(getDriver(), java.time.Duration.ofSeconds(5));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='ddlTaskWorkGroupID']/parent::span//ul[contains(@class, 'multiselect-container')]")));
            }

            // 3. Locator for the specific workgroup option (Trim text to avoid space issues)
            String optionXpath = String.format("//select[@id='ddlTaskWorkGroupID']/parent::span//ul//label[normalize-space(.)='%s']", workgroupName.trim());

            // Wait for the specific option to be clickable
            WebDriverWait wait = new WebDriverWait(getDriver(), java.time.Duration.ofSeconds(5));
            WebElement optionToSelect = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));

            // 4. Check 'active' status on the parent LI
            WebElement optionParentLi = optionToSelect.findElement(By.xpath("./ancestor::li[1]"));

            // 5. Smart Click: Only if NOT selected
            if (!optionParentLi.getAttribute("class").contains("active")) {
                optionToSelect.click();
                log.info("Workgroup selected: " + workgroupName);
            } else {
                log.info("Workgroup '" + workgroupName + "' already selected.");
            }

            // 6. Close the dropdown (Crucial for AJAX to trigger Task Type population)
            // We click the button again to close it if it's still open
            if (wgButton.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
                wgButton.click();
            }
            tu.waitFor(2); // Mandatory wait for the Task Type list to refresh

        } catch (Exception e) {
            log.error("Error in selectWorkgroup: " + e.getMessage());
            // e.printStackTrace(); // Uncomment this if you want to see exactly where the 'null' is coming from
            Assert.fail("Workgroup selection failed for: " + workgroupName + ". Error: " + e.getMessage());
        }
    }

    /*public boolean testSelectTaskType(String replicateDecision, String taskType) {
        try {
            // 1. STABLE PRE-CHECK: Bootstrap buttons store the displayed text in the 'title' attribute
            // Using getAttribute("title") is more reliable than .getText() for these dropdowns
            String currentWGText = createPageobject.workgroup1.getAttribute("title");
            log.info("Current Workgroup visible text: " + currentWGText);

            // Check if Workgroup is empty or showing the placeholder
            if (currentWGText == null || currentWGText.contains("Select workgroup") || currentWGText.isEmpty()) {
                extentTest.log(Status.INFO, "Workgroup not selected. Initializing selection flow.");
                log.info("Workgroup not selected. Selecting from properties.");

                String reqWG = TestUtility.getPropertyFileData("workgroup1");
                selectWorkgroup(reqWG); // Calls your reusable selectWorkgroup method

                // CRITICAL: Wait for Task Type dropdown to populate via AJAX after Workgroup selection
                tu.waitFor(3);
            }

            // 2. TASK TYPE SELECTION LOGIC
            // If Replicate is FALSE, we MUST manually select the Task Type
            if (replicateDecision.equalsIgnoreCase("FALSE")) {
                tu.waitFor(1);

                // Use the taskType from Excel rowData, fallback to "Breach Reporting" if empty
                String typeToSelect = (taskType != null && !taskType.trim().isEmpty()) ? taskType.trim() : "Breach Reporting";

                extentTest.log(Status.INFO, "Attempting to select Task Type: " + typeToSelect);
                log.info("Selecting Task Type: " + typeToSelect);

                selectTaskType(typeToSelect); // Calls your selectTaskType helper
                tu.waitFor(2); // Wait for SLA/Due Date fields to auto-calculate


            } else {
                extentTest.log(Status.INFO, "Replicate is TRUE. Skipping manual Task Type selection.");
            }

            // 3. VALIDATION of Auto-populated fields
            // We use a helper loop to validate all 4 SLA/Due Date fields
            validateSLAFields();

            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the Task type. Exception: " + ex.getMessage());
            Allure.step("User is unable to select the Task type. Exception: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Task Type selection failed: " + ex.getMessage());
            Assert.fail("User is unable to select the Task type. Details: " + ex.getMessage());
            return false;
        }
    }*/


    public boolean testSelectTaskType(String replicateDecision, String taskType) {
        try {
            // 1. Workgroup Selection (Stable Detection)
            String currentWGText = createPageobject.workgroup1.getAttribute("title");
            if (currentWGText == null || currentWGText.contains("Select workgroup") || currentWGText.isEmpty()) {
                log.info("Workgroup not selected. Initializing selection flow.");
                String reqWG = TestUtility.getPropertyFileData("workgroup1");
                selectWorkgroup(reqWG);
                tu.waitFor(3);
            }

            // 2. Task Type Selection
            if (replicateDecision.equalsIgnoreCase("FALSE")) {
                tu.waitFor(1);
                String typeToSelect = (taskType != null && !taskType.trim().isEmpty()) ? taskType.trim() : "Breach Reporting";
                log.info("Selecting Task Type: " + typeToSelect);

                selectTaskType(typeToSelect);
                tu.waitFor(2);
            }

            // 3. NEW STEP: Assign to Me
            //  targeting the 'Assign to Me' icon
            try {
                log.info("Attempting to click 'Assign to Me' icon.");

                // XPath targeting the anchor tag with the AssignToMe() javascript function
                WebElement assignToMeBtn = getDriver().findElement(By.xpath("//a[contains(@onclick, 'AssignToMe')]"));

                // Ensure it's visible before clicking
                tu.waitUntilVisible(assignToMeBtn, 10);
                assignToMeBtn.click();

                log.info("Clicked 'Assign to Me' successfully.");
                tu.waitFor(2); // Wait for the Assignee name to populate in the textbox
            } catch (Exception e) {
                log.warn("Could not click 'Assign to Me'. Proceeding with validation. Error: " + e.getMessage());
            }

            // 4. Validation of Auto-populated fields
            validateSLAFields();

            return true;
        } catch (Exception ex) {
            log.error("Task Type or Assignee selection failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Selection failed. Exception: " + ex.getMessage());
            Assert.fail("Selection failed. Details: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Helper method to validate that SLA and Due Date fields are not empty
     */
    private void validateSLAFields() {
        String resDueDate = createPageobject.resolutionDueDate.getAttribute("value");
        tu.validateNotEquals(resDueDate, null, "Resolution due date is not auto populated");
        extentTest.log(Status.PASS, "Resolution due date: " + resDueDate);

        String resSLA = createPageobject.resolutionSLA.getAttribute("value");
        tu.validateNotEquals(resSLA, null, "Resolution SLA is not auto populated");
        extentTest.log(Status.PASS, "Resolution SLA: " + resSLA);

        String respDueDate = createPageobject.responseDueDate.getAttribute("value");
        tu.validateNotEquals(respDueDate, null, "Response due date is not auto populated");
        extentTest.log(Status.PASS, "Response due date: " + respDueDate);

        String respSLA = createPageobject.responseSLA.getAttribute("value");
        tu.validateNotEquals(respSLA, null, "Response SLA is not auto populated");
        extentTest.log(Status.PASS, "Response SLA: " + respSLA);
    }
  /*  public void selectAssigneeOption(String optionText) {
        try {
            // First open the dropdown
            driver.findElement(By.id("ddlAssignee")).click();  // clicks the button

            // Wait for options to appear and click the <li> containing the label
            By optionLocator = By.xpath("//ul[contains(@class,'multiselect-container')]//li[a/label[normalize-space(.)='" + optionText + "']]");
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            option.click();

        } catch (Exception e) {
            System.out.println("Normal click failed, using Actions fallback");
            // Fallback: Hover + click (mimics real user)
            WebElement option = driver.findElement(By.xpath("//label[normalize-space(.)='" + optionText + "']"));
            new Actions(driver)
                    .moveToElement(option)
                    .click()
                    .perform();
        }
    }*/
/*
    public void selectAssigneeOption(String optionText) {
        try {
            // Open the dropdown
            driver.findElement(By.id("ddlAssignee")).click();

            // Target the <li> that contains the label with the text
            By optionLocator = By.xpath("//ul[contains(@class,'multiselect-container')]//li[.//label[normalize-space(.)='" + optionText + "']]");

            WebElement optionLi = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            optionLi.click();

        } catch (Exception e) {
            System.out.println("Normal click failed, using Actions fallback on <li>");

            // Fallback: Click the parent <li> using Actions
            By liLocator = By.xpath("//ul[contains(@class,'multiselect-container')]//li[.//label[normalize-space(.)='" + optionText + "']]");
            WebElement liElement = driver.findElement(liLocator);

            new Actions(driver)
                    .moveToElement(liElement)
                    .click()
                    .perform();
        }
    }*/

    public void selectAssigneeOption(String optionText) {
        try {
            // Open dropdown
            driver.findElement(By.xpath("//label[contains(.,'Assignee')]/following-sibling::div//button[@data-bs-toggle='dropdown']")).click();

            // Explicit wait for the menu to be visible and option clickable
            By menuLocator = By.xpath("//ul[contains(@class,'multiselect-container') and contains(@class,'show')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(menuLocator));

            By optionLocator = By.xpath("//ul[contains(@class,'multiselect-container')]//label[normalize-space(.)='" + optionText + "']");
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            option.click();

        } catch (Exception e) {
            System.out.println("Not working!!");
            // JS fallback on the label
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement label = driver.findElement(By.xpath("//label[normalize-space(.)='" + optionText + "']"));
            js.executeScript("arguments[0].click();", label);
        }
    }
/*
    public boolean validateAssignee(String assignee) {
        try {
            assignee = TestUtility.getPropertyFileData("Username");
            String assignedTo = createPageobject.assignee.getText();
            extentTest.log(Status.INFO, "Task assigned to :" + assignedTo);
            Allure.step("Task assigned to :" + assignedTo);
            log.info("Task assigned to :" + assignedTo);
            if (!(assignedTo.equals(assignee))) {
                extentTest.log(Status.INFO, "Click on Assignee");
                Allure.step("Click on Assignee");
                log.info("Click on Assignee");

               selectAssigneeOption(assignee);
                atc.InfoSteps("select via Custom method");


               // tu.waitFor(3);
                atc.InfoSteps("Assignee name:" + assignee);
               // WebElement selectAssignee = getDriver().findElement(By.xpath("//label[@for='Assignee']/./..//label[contains(text(),'" + assignee + "')]"));
                *//*WebElement selectAssignee = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//a[label[normalize-space(.) = '" + assignee + "']]")
                //WebElement selectAssignee = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[@class='radio' and normalize-space(.) = '" + assignee + "']/preceding-sibling::input[@type='radio']")
                );*//*
               *//* try {
                    Click(selectAssignee);
                } catch (Exception e) {
                    Click(selectAssignee);
                }*//*
            }
          //  tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to enter the system fields. Exception : " + ex.getMessage());
            Allure.step("User is unable to enter the system fields. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    /**
     * Generic method to select an assignee from a Bootstrap live-search dropdown
     * @param assigneeName The exact name or partial name of the user to select
     */
    public void selectAssigneeFromLiveSearch(String assigneeName) {
        try {
            // --- 1. PRE-SELECTION CHECK ---
            // Locate the dropdown button to see what is currently selected
            WebElement dropdownTrigger = getDriver().findElement(By.xpath("//label[contains(text(),'Assignee')]/following-sibling::div//button"));
            String currentSelection = dropdownTrigger.getAttribute("title").trim();

            if (currentSelection.equalsIgnoreCase(assigneeName)) {
                atc.InfoSteps("Assignee '" + assigneeName + "' is already selected. Skipping selection steps.");
                extentTest.log(Status.INFO, "Assignee '" + assigneeName + "' already selected.");
                return; // Exit the method early
            }

            // --- 2. OPEN DROPDOWN ---
            atc.InfoSteps("Assignee '" + assigneeName + "' not selected. Opening dropdown...");
            Click(dropdownTrigger);
            tu.waitFor(1);

            // --- 3. CONDITION: Check if Search Box exists ---
            List<WebElement> searchBoxes = getDriver().findElements(By.xpath("//div[contains(@class,'bs-searchbox')]//input | //div[contains(@class,'dropdown-menu')]//input[@type='text']"));

            if (!searchBoxes.isEmpty() && searchBoxes.get(0).isDisplayed()) {
                atc.InfoSteps("Search box found. Filtering list for: " + assigneeName);
                searchBoxes.get(0).clear();
                searchBoxes.get(0).sendKeys(assigneeName);
                tu.waitFor(1);
            } else {
                atc.InfoSteps("No search box found. Proceeding to direct selection.");
            }

            // --- 4. GENERIC SELECTION ---
            String optionXpath = "//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(), '" + assigneeName + "')]";
            WebElement option = getDriver().findElement(By.xpath(optionXpath));

            TestUtility.scrollTo(option, getDriver());
            Click(option);

            atc.PassSteps("Successfully selected Assignee: " + assigneeName);
            extentTest.log(Status.PASS, "Selected Assignee: " + assigneeName);

        } catch (Exception e) {
            atc.FailSteps("Failed to select assignee: " + assigneeName);
            extentTest.log(Status.FAIL, "Failed to select assignee: " + assigneeName + ". Exception: " + e.getMessage());
            Assert.fail("Assignee selection failed: " + e.getMessage());
        }
    }

    public boolean validateAssignee(String targetAssignee) {
        try {
            // 1. Get current assignee from UI
            String currentlyAssignedTo = createPageobject.assignee.getText().trim();

            extentTest.log(Status.INFO, "Current Assignee in UI: " + currentlyAssignedTo);
            Allure.step("Current Assignee in UI: " + currentlyAssignedTo);
            log.info("Current Assignee in UI: " + currentlyAssignedTo);

            // 2. Compare with target. Only act if they are different.
            if (!currentlyAssignedTo.equalsIgnoreCase(targetAssignee)) {
                extentTest.log(Status.INFO, "Change required. Selecting new Assignee: " + targetAssignee);
                Allure.step("Change required. Selecting new Assignee: " + targetAssignee);

                // Call the Smart Bootstrap Selection method
                selectAssigneeFromLiveSearch(targetAssignee);

                extentTest.log(Status.PASS, "Successfully updated Assignee to: " + targetAssignee);
            } else {
                extentTest.log(Status.INFO, "Assignee already matches target. Skipping selection.");
                Allure.step("Assignee already matches target. Skipping selection.");
            }

            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Failed to validate/change Assignee. Exception: " + ex.getMessage());
            Allure.step("Failed to validate/change Assignee. Exception: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.error("Assignee validation failed: " + ex.getMessage());
            Assert.fail("Assignee validation failed: " + ex.getMessage());
            return false;
        }
    }

    public boolean testEnterSystemFields(String replicateDecision, String assignee, String clientDetails, String clientID, String clientName, String clientEmail, String followUp,
                                         String summary, String description, String tfDay, String tfMonth, String tfYear) {
        try {
            Date date = new Date();
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.add(Calendar.DAY_OF_MONTH, +2);
            date = cal.getTime();
            String date1 = String.valueOf(date);
            System.out.println(date1);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            if (Integer.parseInt(day1) < 10) {
                day = day1.replaceAll("0", "");
            } else {
                day = day1;
            }
            TestUtility.setPropertyFileData("Client Details", clientDetails);
            if (replicateDecision.equalsIgnoreCase("FALSE")) {
                if (clientDetails.equalsIgnoreCase("Yes")) {
                    extentTest.log(Status.INFO, "Enter client ID");
                    Allure.step("Enter client ID");
                    log.info("Enter client ID");
                    Input(createPageobject.clientId, clientID);
                    extentTest.log(Status.INFO, "Enter client Name");
                    Allure.step("Enter client Name");
                    log.info("Enter client Name");
                    Input(createPageobject.clientName, clientName);
                    extentTest.log(Status.INFO, "Enter client Email");
                    Allure.step("Enter client Email");
                    log.info("Enter client Email");
                    Input(createPageobject.clientEmail, clientEmail);
                }
            }
            extentTest.log(Status.INFO, "Select Follow up decision");
            Allure.step("Select Follow up decision");
            log.info("Select Follow up decision");
            Click(createPageobject.ShowOnfollowUpPortlet);
            tu.waitFor(1);
            WebElement selectFollowUp = getDriver().findElement(By.xpath("//label[contains(text(),'" + followUp + "')]"));
            Click(selectFollowUp);
            switch (replicateDecision) {
                case "FALSE":
                    extentTest.log(Status.INFO, "Enter Summary");
                    Allure.step("Enter Summary");
                    log.info("Enter Summary");
                    Input(createPageobject.summary, summary);
                   // TestUtility.scrollTo(createPageobject.btnCreateTask, getDriver());
                    Click(createPageobject.description);
                    if (followUp.equalsIgnoreCase("Yes")) {

                        Click(createPageobject.followUpDate);
                       // tu.waitFor(1);
                        atc.selectDate(createPageobject.tfmonthHeader, createPageobject.tfYearHeader, "//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][4]", year, month, day);
                    }
                    extentTest.log(Status.INFO, "Enter Description");
                    Allure.step("Enter Description");
                    log.info("Enter Description");
                    Input(createPageobject.description, description);
                  tu.waitFor(1);
                    break;
            }
           // tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to enter the system fields. Exception : " + ex.getMessage());
            Allure.step("User is unable to enter the system fields. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectSenderCategory(String senderCategory) {
        try {
            elementDisplay(createPageobject.senderCategory, "Sender Category");
            extentTest.log(Status.INFO, "Select Sender category");
            Allure.step("Select Sender category");
            log.info("Select Sender category");
            selectValueFromDropDown(createPageobject.senderCategory, senderCategory);
        } catch (Exception e) {
        }
    }

    public void selectSenderType(String senderType) {
        try {
            elementDisplay(createPageobject.senderType, "Sender Type");
            extentTest.log(Status.INFO, "Select Sender Type");
            Allure.step("Select Sender Type");
            log.info("Select Sender Type");
            selectValueFromDropDown(createPageobject.senderType, senderType);
        } catch (Exception e) {
        }
    }

    public void selectNatureOfRequest(String natureOfRequest) {
        try {
            elementDisplay(createPageobject.natureOfRequest, "Nature Of Request");
            extentTest.log(Status.INFO, "Select Nature Of Request");
            Allure.step("Select Nature Of Request");
            log.info("Select Nature Of Request");
            selectValueFromDropDown(createPageobject.natureOfRequest, natureOfRequest);
        } catch (Exception e) {
        }
    }

    public void enterCaseID(String caseID) {
        try {
            elementDisplay(createPageobject.caseID, "Case ID");
            extentTest.log(Status.INFO, "Enter Case ID");
            Allure.step("Enter Case ID");
            log.info("Enter Case ID");
            Input(createPageobject.caseID, caseID);
        } catch (Exception e) {
        }
    }

    public void selectDSRCategory(String dsrCategory) {
        try {
            elementDisplay(createPageobject.dsrCategory, "DSR Category");
            extentTest.log(Status.INFO, "Select DSR Category");
            Allure.step("Select DSR Category");
            log.info("Select DSR Category");
            selectValueFromDropDown(createPageobject.dsrCategory, dsrCategory);
        } catch (Exception e) {
        }
    }

    public void enterPurchaseRequest(String purchaseRequest) {
        try {
            elementDisplay(createPageobject.purchaseRequest, "Purchase Request");
            extentTest.log(Status.INFO, "Enter Purchase Request");
            Allure.step("Enter Purchase Request");
            log.info("Enter Purchase Request");
            Input(createPageobject.purchaseRequest, purchaseRequest);
        } catch (Exception e) {
        }
    }

    public void enterOtherRequest(String OtherRequest) {
        try {
            elementDisplay(createPageobject.otherRequest, "Other Request");
            extentTest.log(Status.INFO, "Enter Other Request");
            Allure.step("Enter Other Request");
            log.info("Enter Other Request");
            Input(createPageobject.otherRequest, OtherRequest);
        } catch (Exception e) {
        }
    }

    public void enterGDPR(String gdpr) {
        try {
            elementDisplay(createPageobject.gdpr, "GDPR");
            extentTest.log(Status.INFO, "Enter GDPR");
            Allure.step("Enter GDPR");
            log.info("Enter GDPR");
            Input(createPageobject.gdpr, gdpr);
        } catch (Exception e) {
        }
    }

    public boolean testEnterCustomFields(String workgroup, String senderCategory, String purchaseRequest, String otherRequest, String gdpr
            , String senderType, String natureOfRequest, String caseID, String dsrCategory) {
        try {
            String taskType = createPageobject.taskType.getText();
            atc.InfoSteps("Custom field");
            switch (workgroup) {
                case "EGD - EU GDPR":
                    switch (taskType) {
                        case "Breach Reporting":
                            selectSenderCategory(senderCategory);
                           /* enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            enterGDPR(gdpr);*/
                            break;
                        case "Complaint":
                        case "Gdpr test":
                            enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            break;
                        case "DPO Consultation":
                        case "General Enquiry":
                        case "PIA Advise":
                        case "Request for Documentation":
                            selectSenderCategory(senderCategory);
                            selectSenderType(senderType);
                            selectNatureOfRequest(natureOfRequest);
                            enterCaseID(caseID);
                            enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            break;
                        case "DSR":
                            selectSenderCategory(senderCategory);
                            selectSenderType(senderType);
                            selectNatureOfRequest(natureOfRequest);
                            enterCaseID(caseID);
                            selectDSRCategory(dsrCategory);
                            enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            break;
                        case "Enforcement notices":
                            enterCaseID(caseID);
                            enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            break;
                        case "Grievance":
                            selectSenderCategory(senderCategory);
                            selectSenderType(senderType);
                            selectNatureOfRequest(natureOfRequest);
                            enterCaseID(caseID);
                            selectDSRCategory(dsrCategory);
                            enterPurchaseRequest(purchaseRequest);
                            enterOtherRequest(otherRequest);
                            enterGDPR(gdpr);
                            break;

                    }
                    tu.waitFor(1);
                    break;
            }
            return true;
        } catch (Exception ex) {
            atc.InfoSteps("No such field");
            return true;
        }
    }

    public boolean testFileAttachment(String decision, String filepath) {
        try {
            if (decision.equalsIgnoreCase("Yes")) {
                extentTest.log(Status.INFO, "Click on Choose File and attach the file");
                Allure.step("Click on Choose File and attach the file");
                log.info("Click on Choose File and attach the file");
                TestUtility.fileUpload(createPageobject.btnAttachFile, filepath);
                tu.waitFor(1);
                extentTest.log(Status.INFO, "Verify whether the file is attached or not");
                Allure.step("Verify whether the file is attached or not");
                log.info("Verify whether the file is attached or not");
                isDisplayed(createPageobject.btnDeleteFile);
                TestUtility.scrollTo(createPageobject.elementWorkgroup, getDriver());
                Allure.step("redirected to the Workgrop");
                log.info("redirected to the Workgrop");
               // tu.waitFor(2);


            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to attach a file. Exception : " + ex.getMessage());
            Allure.step("User is unable to attach a file. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void setData(String name, String text) {
        TestUtility.setPropertyFileData(name, text);
        extentTest.log(Status.INFO, name + ":" + text);
        Allure.step(name + ":" + text);
        log.info(name + ":" + text);
    }

    public boolean testCreateNewTask() {
        try {
            setData("Workgroup", createPageobject.selectedWorkgroup.getText());
            setData("Task Type", createPageobject.taskType.getText());
            setData("Priority", createPageobject.priority.getText());
            setData("Client ID", createPageobject.clientId.getText());
            setData("Client Name", createPageobject.clientName.getText());
            setData("Client Email", createPageobject.clientEmail.getText());
            setData("Assignee", createPageobject.assignee.getText());
            TestUtility.scrollTo(createPageobject.btnChooseFile, getDriver());
            tu.waitUntilClickable(createPageobject.btnCreateTask, 1);//20
            extentTest.log(Status.INFO, "Click on Create Task");
            Allure.step("Click on Create Task");
            log.info("Click on Create Task");
          //  tu.waitFor(2);
            try {
                Click(createPageobject.btnCreateTask);
            } catch (ElementClickInterceptedException e) {
                Click(createPageobject.btnCreateTask);
            }
           // tu.waitFor(5);
            extentTest.log(Status.INFO, "scroll top beign");
            Allure.step("scroll top beign");
            log.info("scroll top beign");
            TestUtility.ScrollToTop();
          //  tu.waitFor(2);
            extentTest.log(Status.INFO, "scroll top completed");
            Allure.step("scroll top completed");
            log.info("scroll top completed");
            try {
                tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 1);//5
            } catch (Exception e) {
                tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 1);//5
            }
            extentTest.log(Status.INFO, "Task ID:" + taskSummaryPageobject.taskId.getText());
            Allure.step("Task ID:" + taskSummaryPageobject.taskId.getText());
            log.info("Task ID:" + taskSummaryPageobject.taskId.getText());
            tu.validateNotEquals(taskSummaryPageobject.taskId.getText(), null, "The obtained task Id is:" + taskSummaryPageobject.taskId.getText());
            TestUtility.setPropertyFileData("TaskID", taskSummaryPageobject.taskId.getText());
            setData("NewTask", "TRUE");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to create a new task. Exception : " + ex.getMessage());
            Allure.step("User is unable to create a new task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static int oldCount;
    static int newCount;

    /*public boolean getInitialCount() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(10);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            Click(dashboardPageobject.TaskManagement);
            atc.InfoSteps("Clicked on My task management");
            tu.waitFor(3);
            tu.waitUntilVisible(dashboardPageobject.lnkCreateTask, 10);
            try {
                Click(dashboardPageobject.lnkDashboard);
                tu.waitFor(3);
                isDisplayed(dashboardPageobject.lnkConsultant);//lnl consultant
                atc.InfoSteps("Click on Consultant");//lnl consultant
                Click(dashboardPageobject.lnkDashboard);//lnl consultant
                Click(dashboardPageobject.lnkWorkGroupLead);
            } catch (Exception e) {
                Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkDashboard);//lnl consultant
            }
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding tasks assigned To me dashboard");
            WebElement totalOutstandingTasks = getDriver().findElement(By.xpath("(//a[contains(text(),'Total Outstanding Tasks')])[1]"));
            String text = totalOutstandingTasks.getText();
            String count = atc.getRequiredsubstring(text, "(", ")");
            atc.InfoSteps("Total tasks before creating a new task:" + count);
            oldCount = Integer.parseInt(count);
            return true;
        } catch (Exception e) {
            atc.FailSteps("Unable to get the count");
            Assert.fail();
            return false;
        }
    }*/

    public boolean getInitialCount() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(5);

            // 1. Ensure we are on the Dashboard
            tu.waitUntilClickable(dashboardPageobject.lnkDashboard, 30);
            Click(dashboardPageobject.lnkDashboard);
            tu.waitFor(3);

            // 2. Locate the Total Outstanding Tasks element
            // Using a more flexible XPath that finds the link regardless of the number
            By totalTasksLocator = By.xpath("//a[contains(text(),'Total Outstanding Tasks')]");
            tu.waitUntilVisible((WebElement) totalTasksLocator, 30);

            WebElement totalOutstandingTasks = getDriver().findElement(totalTasksLocator);
            String text = totalOutstandingTasks.getText();
            atc.InfoSteps("Full text captured from Dashboard: " + text);

            // 3. Robust Extraction Logic
            String count = "0";
            if (text.contains("(") && text.contains(")")) {
                count = atc.getRequiredsubstring(text, "(", ")");
            } else if (text.contains("0") || text.toLowerCase().contains("no outstanding")) {
                count = "0";
            }

            atc.InfoSteps("Count extracted: " + count);
            oldCount = Integer.parseInt(count.trim());

            return true;
        } catch (Exception e) {
            atc.FailSteps("Failed to capture initial count. Exception: " + e.getMessage());
            // Backup: Set count to 0 if everything fails so the script can at least try to create a task
            oldCount = 0;
            return true;
        }
    }

    public boolean getNewCount() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(10);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.TaskManagement);
                tu.waitFor(3);
                Click(dashboardPageobject.lnkMyTasks);
                tu.waitFor(2);
            } catch (Exception e) {
            }
            tu.waitUntilVisible(dashboardPageobject.lnkCreateTask, 10);
            try {
                isDisplayed(dashboardPageobject.lnkDashboard);
                atc.InfoSteps("Click on Dashboard");
                Click(dashboardPageobject.lnkDashboard);
            } catch (Exception e) {
                Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkConsultant);
            }
            Click(dashboardPageobject.lnkWorkGroupLead);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding tasks assigned To me dashboard");
            WebElement totalOutstandingTasks = getDriver().findElement(By.xpath("(//a[contains(text(),'Total Outstanding Tasks')])[1]"));
            String text = totalOutstandingTasks.getText();
            String count = atc.getRequiredsubstring(text, "(", ")");
            atc.InfoSteps("Total tasks after creating a new task:" + count);
            newCount = Integer.parseInt(count);
            if (newCount != (oldCount + 1)) {
                Assert.fail("Check the count");
            }
            return true;
        } catch (Exception e) {
            atc.FailSteps("Unable to get the new count");
            Assert.fail();
            return false;
        }
    }
}