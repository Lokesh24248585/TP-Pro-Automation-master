package testcomponents.Reports;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.AgeingReportPageObjects;
import pageobject.Reports.ReportsPageObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class AgeingReportComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static AgeingReportPageObjects ageingReportPageObjects;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    ReportsPageObject reportsPageObject;
    WebDriver driver;

    public AgeingReportComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        reportsPageObject = new ReportsPageObject(driver);
        ageingReportPageObjects = new AgeingReportPageObjects(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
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

    public void clickOnReportHeaderLink() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        tu.waitFor(4);
        Click(reportsPageObject.reportHeaderLink);
        tu.waitFor(4);
    }

    public void clickOnAgeingReport() {
        Click(reportsPageObject.leftMenu_AgeingReport);
        tu.waitFor(4);
    }

    public boolean validateUserOnAgeingReportPage() {
        extentTest.log(Status.INFO, "User is on Ageing Report Page");
        Allure.step("User is on Ageing Report Page");
        log.info("User is on Ageing Report Page");
        IsEnabled(reportsPageObject.showReportButton);
        IsEnabled(ageingReportPageObjects.headerAgeingReport);
        return true;
    }

    public boolean validateUserOnFieldsOnTheScreen() {
        try {
            extentTest.log(Status.INFO, "Show Report Button is displayed");
            Allure.step("Show Report Button is displayed");
            log.info("Show Report Button is displayed");
            IsEnabled(ageingReportPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "WorkGroup DropDown is displayed");
            Allure.step("WorkGroup DropDown is displayed");
            log.info("WorkGroup DropDown is displayed");
            IsEnabled(ageingReportPageObjects.workGroupDropDown);
            extentTest.log(Status.INFO, "Task Type DropDown is displayed");
            Allure.step("Task Type DropDown is displayed");
            log.info("Task Type DropDown is displayed");
            IsEnabled(ageingReportPageObjects.selectTaskType);
            extentTest.log(Status.INFO, "From date and To date fields are displayed");
            Allure.step("From date and To date fields are displayed");
            log.info("From date and To date fields are displayed");
            IsEnabled(ageingReportPageObjects.fromDate);
            IsEnabled(ageingReportPageObjects.toDate);
            extentTest.log(Status.INFO, "Status DropDown is displayed");
            Allure.step("Status DropDown is displayed");
            log.info("Status DropDown is displayed");
            IsEnabled(ageingReportPageObjects.selectPriority);
            IsEnabled(ageingReportPageObjects.btnCreatedBy);
            IsEnabled(ageingReportPageObjects.btnAssignee);
            return true;
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Ageing Report fields are not displayed. Exception : " + e.getMessage());
            Allure.step("Ageing Report fields are not displayed : " + e.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(e.getMessage());
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateEmptyFieldsValidationMessage() {
        try {
            extentTest.log(Status.INFO, "Click on Show Report Button");
            Allure.step("Click on Show Report Button");
            log.info("Click on Show Report Button");
            Click(ageingReportPageObjects.btnShowReport);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Mandatory fields error message is displayed");
            Allure.step("Mandatory fields error message is displayed");
            log.info("Mandatory fields error message is displayed");
            IsEnabled(ageingReportPageObjects.toDateValidationMessage);
            IsEnabled(ageingReportPageObjects.fromDateValidationMessage);
            IsEnabled(ageingReportPageObjects.workGroupValidationMessage);
            IsEnabled(ageingReportPageObjects.taskTypeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessage() {
        try {
            Click(ageingReportPageObjects.fromDate);
            selectDate("2023", "Jan", "15");
            TestUtility.scrollTo(ageingReportPageObjects.toDate, getDriver());
            TestUtility.scrollTo(ageingReportPageObjects.toDate, getDriver());
            Click(ageingReportPageObjects.toDate);
            selectDate("2022", "Jan", "15");
            Click(ageingReportPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            IsEnabled(ageingReportPageObjects.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Incorrect date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Incorrect date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateUserNoTaskType() {
        try {
            extentTest.log(Status.INFO, "Verify Task Type is in disabled state");
            Allure.step("Verify Task Type is in disabled state");
            log.info("Verify Task Type is in disabled state");
            IsEnabled(ageingReportPageObjects.taskTypeDropDownDisabled);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task Type is not in disabled state. Exception : " + ex.getMessage());
            Allure.step("Task Type is not in disabled state : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /**
     * Generic method to select an option from a Bootstrap Multiselect dropdown.
     * @param dropdownButton The WebElement of the button that opens the menu
     * @param workGroupName The exact text of the option you want to select
     */
    public void selectOptionFromMultiSelect(WebElement dropdownButton, String workGroupName) {
        try {
            log.info("Attempting to select option: " + workGroupName);

            // 1. Click the dropdown button to expand the list
            Click(dropdownButton);

            // 2. Verified XPath to find and click the option
            // Uses your stable structure: //select[@id='ddlWorkGroupList']/parent::span//ul//label
            String optionXpath = String.format(
                    "//select[@id='ddlWorkGroupList']/parent::span//ul//label[contains(., '%s')]",
                    workGroupName
            );
            WebElement optionToSelect = driver.findElement(By.xpath(optionXpath));

            // 3. Validate visibility and Click
            Assert.assertTrue(optionToSelect.isDisplayed(), "WorkGroup option '" + workGroupName + "' not visible.");
            optionToSelect.click();

            // 4. Verify Highlight using your exact active class XPath
            String highlightXpath = String.format(
                    "//select[@id='ddlWorkGroupList']/parent::span//ul//li[contains(@class, 'active')]//label[contains(., '%s')]",
                    workGroupName
            );

            boolean isHighlighted = driver.findElements(By.xpath(highlightXpath)).size() > 0;
            Assert.assertTrue(isHighlighted, "Selection failed: '" + workGroupName + "' is not active/highlighted.");

            log.info("Successfully selected and verified: " + workGroupName);

            // 5. Close the dropdown
            Click(ageingReportPageObjects.headerAgeingReport);

        } catch (Exception e) {
            log.error("Failed to select '" + workGroupName + "'. Exception: " + e.getMessage());
            Assert.fail("Dropdown selection failed for: " + workGroupName);
        }
    }
    public boolean validateListOfWorkGroups() {
        try {
            extentTest.log(Status.INFO, "Click and Select the WorkGroups from the WorkGroup dropdown");
            Allure.step("Click and Select the WorkGroups from the WorkGroup dropdown");
            log.info("Click and Select the WorkGroups from the WorkGroup dropdown");
            /*Click(ageingReportPageObjects.workGroupDropDown);
            IsEnabled(ageingReportPageObjects.workGroupDropDownValueAutomation);
            IsEnabled(ageingReportPageObjects.workGroupDropDownValueAIEmail);
            Click(ageingReportPageObjects.workGroupDropDownValueAIEmail);
            Click(ageingReportPageObjects.headerAgeingReport);*/

            selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AIE - AI Email Extraction");
            selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AUT - Automation");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the WorkGroups. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the WorkGroups : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateMultipleValuesWorkgroup() {
        extentTest.log(Status.INFO, "Verify that user is unable to select mutiple Workgroup value");
        Allure.step("Verify that user is unable to select mutiple Workgroup value");
        log.info("Verify that user is unable to select mutiple Workgroup value");
        /*Click(ageingReportPageObjects.workGroupDropDown);
        Click(ageingReportPageObjects.workGroupDropDownValueAutomation);
        Click(ageingReportPageObjects.headerAgeingReport);
        Assert.assertTrue(ageingReportPageObjects.workGroupDropDown.getText().equalsIgnoreCase("AUT - Automation"), "Both values are getting selected");
        Click(ageingReportPageObjects.workGroupDropDown);
        Click(ageingReportPageObjects.workGroupDropDownValueAIEmail);
        Click(ageingReportPageObjects.headerAgeingReport);*/
        selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AUT - Automation");
        Assert.assertTrue(ageingReportPageObjects.workGroupDropDown.getText().equalsIgnoreCase("AUT - Automation"), "Both values are getting selected");
        selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AIE - AI Email Extraction");
        Assert.assertTrue(ageingReportPageObjects.workGroupDropDown.getText().equalsIgnoreCase("AIE - AI Email Extraction"), "Both values are getting selected");
        return true;
    }

    public void clickReset() {
        ageingReportPageObjects.btnReset.click();
        tu.waitFor(2);
    }


    /**
     * Generic method to select an option from the Task Type dropdown.
     * @param taskTypeButton The WebElement for the Task Type dropdown button
     * @param taskTypeName The name of the task type to select (e.g., "Emails")
     */
    /*public void selectTaskTypeOption(WebElement taskTypeButton, String taskTypeName) {
        try {
            log.info("Attempting to select Task Type: " + taskTypeName);

            // 1. Open the Task Type dropdown
            Click(taskTypeButton);
            tu.waitFor(1); // Brief wait for Bootstrap animation

            // 2. Verified XPath using the stable ddlTaskType structure
            String optionXpath = String.format(
                    "//select[@id='ddlTaskType']/parent::span//ul//label[contains(., '%s')]",
                    taskTypeName
            );
            WebElement optionToSelect = getDriver().findElement(By.xpath(optionXpath));

            // 3. Click the option
            Assert.assertTrue(optionToSelect.isDisplayed(), "Task Type '" + taskTypeName + "' not found.");
            optionToSelect.click();

            // 4. Verify Highlight/Active state using the active class path
            String highlightXpath = String.format(
                    "//select[@id='ddlTaskType']/parent::span//ul//li[contains(@class, 'active')]//label[contains(., '%s')]",
                    taskTypeName
            );

            boolean isHighlighted = getDriver().findElements(By.xpath(highlightXpath)).size() > 0;
            Assert.assertTrue(isHighlighted, "Task Type selection failed: '" + taskTypeName + "' is not active.");

            log.info("Successfully selected and verified Task Type: " + taskTypeName);

            // 5. Close the dropdown
            Click(ageingReportPageObjects.headerAgeingReport);

        } catch (Exception e) {
            log.error("Failed to select Task Type '" + taskTypeName + "'. Exception: " + e.getMessage());
            Assert.fail("Task Type selection failed for: " + taskTypeName);
        }
    }*/

    public void selectTaskTypeOption(WebElement taskTypeButton, String taskTypeName) {
        try {
            log.info("Attempting to select Task Type: " + taskTypeName);

            // 1. Open the Task Type dropdown
            Click(taskTypeButton);
            tu.waitFor(1);

            // 2. Identify the "Select all" option to clear existing selections
            // In Bootstrap Multiselect, the first LI usually contains the 'Select all' checkbox
            WebElement selectAllCheckbox = getDriver().findElement(By.xpath("//select[@id='ddlTaskType']/parent::span//ul//li[contains(@class, 'multiselect-all')]//input"));
            WebElement selectAllParent = getDriver().findElement(By.xpath("//select[@id='ddlTaskType']/parent::span//ul//li[contains(@class, 'multiselect-all')]"));

            // Logic: If 'Select all' is already checked (active), click it once to deselect EVERYTHING
            if (selectAllParent.getAttribute("class").contains("active")) {
                log.info("Task Types were auto-selected. Deselecting all first.");
                selectAllCheckbox.click();
                tu.waitFor(1);
            }

            // 3. Find the specific option to select
            String optionXpath = String.format(
                    "//select[@id='ddlTaskType']/parent::span//ul//label[contains(., '%s')]",
                    taskTypeName
            );
            WebElement optionToSelect = getDriver().findElement(By.xpath(optionXpath));
            WebElement optionParentLi = getDriver().findElement(By.xpath(optionXpath + "/ancestor::li"));

            // 4. Safety Check: Only click if it's NOT already selected
            if (!optionParentLi.getAttribute("class").contains("active")) {
                optionToSelect.click();
                log.info("Selected: " + taskTypeName);
            } else {
                log.info(taskTypeName + " was already selected.");
            }

            // 5. Final Verification
            String highlightXpath = String.format(
                    "//select[@id='ddlTaskType']/parent::span//ul//li[contains(@class, 'active')]//label[contains(., '%s')]",
                    taskTypeName
            );
            Assert.assertTrue(getDriver().findElements(By.xpath(highlightXpath)).size() > 0,
                    "Task Type selection failed: '" + taskTypeName + "' is not active.");

            // 6. Close the dropdown
            Click(ageingReportPageObjects.headerAgeingReport);

        } catch (Exception e) {
            log.error("Failed to select Task Type '" + taskTypeName + "'. Exception: " + e.getMessage());
            Assert.fail("Task Type selection failed for: " + taskTypeName);
        }
    }

    public boolean validateListOfTaskType() {
        extentTest.log(Status.INFO, "Click and Select the TaskTypes from the TaskTypes dropdown");
        Allure.step("Click and Select the TaskTypes from the TaskTypes dropdown");
        log.info("Click and Select the TaskTypes from the TaskTypes dropdown");
      /*  Click(ageingReportPageObjects.selectTaskType);
        tu.waitFor(1);
        IsEnabled(ageingReportPageObjects.selectAllTaskType);
        Click(ageingReportPageObjects.selectAllTaskType);
        List<WebElement> listTaskType = getDriver().findElements(By.xpath("//ul[@class=\"multiselect-container dropdown-menu show\"]/li[@class!=\"multiselect-item multiselect-all\"]//input"));
        tu.clickOnAlloptionIterator(listTaskType);
        Assert.assertTrue(ageingReportPageObjects.selectTaskType.getText().contains("All selected"), "Task Type is selected");
        Click(ageingReportPageObjects.headerAgeingReport);*/

        selectTaskTypeOption(ageingReportPageObjects.selectTaskType," Bug Reporting");

        return true;
    }


    /**
     * Generic method to select an option from the Priority dropdown.
     * @param priorityButton The WebElement for the Priority dropdown button
     * @param priorityName The name of the priority to select (e.g., "Critical", "Low")
     */
    /*public void selectPriorityOption(WebElement priorityButton, String priorityName) {
        try {
            log.info("Attempting to select Priority: " + priorityName);

            // 1. Open the Priority dropdown
            Click(priorityButton);
            tu.waitFor(1); // Wait for the Bootstrap menu to expand

            // 2. Verified XPath using the stable ddlPriority structure
            String optionXpath = String.format(
                    "//select[@id='ddlPriority']/parent::span//ul//label[contains(., '%s')]",
                    priorityName
            );
            WebElement optionToSelect = getDriver().findElement(By.xpath(optionXpath));

            // 3. Validate visibility and Click
            Assert.assertTrue(optionToSelect.isDisplayed(), "Priority '" + priorityName + "' not found in dropdown.");
            optionToSelect.click();

            // 4. Verify Highlight/Active state using the active class path
            String highlightXpath = String.format(
                    "//select[@id='ddlPriority']/parent::span//ul//li[contains(@class, 'active')]//label[contains(., '%s')]",
                    priorityName
            );

            boolean isHighlighted = getDriver().findElements(By.xpath(highlightXpath)).size() > 0;
            Assert.assertTrue(isHighlighted, "Priority selection failed: '" + priorityName + "' is not active.");

            log.info("Successfully selected and verified Priority: " + priorityName);

            // 5. Close the dropdown
            Click(ageingReportPageObjects.headerAgeingReport);

        } catch (Exception e) {
            log.error("Failed to select Priority '" + priorityName + "'. Exception: " + e.getMessage());
            Assert.fail("Priority selection failed for: " + priorityName);
        }
    }*/

    public void selectPriorityOption(WebElement priorityButton, String priorityName) {
        try {
            log.info("Attempting to select Priority: " + priorityName);

            // 1. Open the Priority dropdown
            Click(priorityButton);
            tu.waitFor(1); // Wait for Bootstrap menu to expand

            // 2. Identify the 'Select all' parent LI and the checkbox
            // This targets the specific 'Select all' option for the Priority dropdown
            WebElement selectAllParent = getDriver().findElement(By.xpath("//select[@id='ddlPriority']/parent::span//ul//li[contains(@class, 'multiselect-all')]"));
            WebElement selectAllCheckbox = getDriver().findElement(By.xpath("//select[@id='ddlPriority']/parent::span//ul//li[contains(@class, 'multiselect-all')]//input"));

            // 3. Handle Auto-Selection: If 'Select all' is active, click it to clear the list
            if (selectAllParent.getAttribute("class").contains("active")) {
                log.info("Priority was auto-selected by Workgroup. Clearing all selections.");
                selectAllCheckbox.click();
                tu.waitFor(1); // Allow UI to process the deselect-all action
            }

            // 4. Locate the specific Priority option
            String optionXpath = String.format(
                    "//select[@id='ddlPriority']/parent::span//ul//label[contains(., '%s')]",
                    priorityName
            );
            WebElement optionToSelect = getDriver().findElement(By.xpath(optionXpath));
            WebElement optionParentLi = getDriver().findElement(By.xpath(optionXpath + "/ancestor::li"));

            // 5. Smart Click: Only click if it's not already selected (prevents accidental toggling)
            if (!optionParentLi.getAttribute("class").contains("active")) {
                optionToSelect.click();
                log.info("Selected Priority: " + priorityName);
            } else {
                log.info("Priority '" + priorityName + "' was already selected.");
            }

            // 6. Verify selection success via the 'active' class
            String highlightXpath = String.format(
                    "//select[@id='ddlPriority']/parent::span//ul//li[contains(@class, 'active')]//label[contains(., '%s')]",
                    priorityName
            );
            Assert.assertTrue(getDriver().findElements(By.xpath(highlightXpath)).size() > 0,
                    "Priority selection failed: '" + priorityName + "' is not active.");

            // 7. Close the dropdown to save the state
            Click(ageingReportPageObjects.headerAgeingReport);

        } catch (Exception e) {
            log.error("Failed to select Priority '" + priorityName + "'. Exception: " + e.getMessage());
            Assert.fail("Priority selection failed for: " + priorityName);
        }
    }
    public boolean validateListOfPriority() {
        extentTest.log(Status.INFO, "Click and Select the Status from the Status dropdown");
        Allure.step("Click and Select the Status from the Status dropdown");
        log.info("Click and Select the Status from the Status dropdown");
       /* Click(ageingReportPageObjects.selectPriority);
        tu.waitFor(2);
        IsEnabled(ageingReportPageObjects.selectAllPriority);
        tu.waitFor(1);
        List<WebElement> listTaskType = getDriver().findElements(By.xpath("//ul[@class=\"multiselect-container dropdown-menu show\"]/li//input"));
        tu.clickOnAlloptionIterator(listTaskType);
        Assert.assertTrue(ageingReportPageObjects.selectPriority.getText().contains("All selected"), "Status is selected");
        Click(ageingReportPageObjects.headerAgeingReport);*/

        selectPriorityOption(ageingReportPageObjects.selectPriority,"Select all");
        return true;
    }

    public boolean validateDateSelectedField() {
        try {
            extentTest.log(Status.INFO, "Date field is empty");
            Allure.step("Date field is empty");
            log.info("Date field is empty");
            String datestring = ageingReportPageObjects.fromDate.getAttribute("value");
            Assert.assertTrue(datestring.isEmpty(), "Date field is empty");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Date field is not empty. Exception : " + ex.getMessage());
            Allure.step("Date field is not empty : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedFormatInField() {
        try {
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            Click(ageingReportPageObjects.fromDate);
            String datestring = ageingReportPageObjects.fromDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The From date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpened() {
        try {
            extentTest.log(Status.INFO, "The From date calendar is opened");
            Allure.step("The From date calendar is opened");
            log.info("The From date calendar is opened");
            Click(ageingReportPageObjects.fromDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(ageingReportPageObjects.headerAgeingReport);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosed() {
        try {
            extentTest.log(Status.INFO, "The calendar is closed");
            Allure.step("The calendar is closed");
            log.info("The calendar is closed");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertFalse(monthYearHeader.isDisplayed(), "Calendar is still opened");
            return false;
        } catch (Exception ex) {
            extentTest.log(Status.PASS, "The calendar is closed." + ex.getMessage());
            Allure.step("The calendar is closed: " + ex.getMessage(), io.qameta.allure.model.Status.PASSED);
            log.info(ex.getMessage());
            return true;
        }
    }

    public boolean validateToCalendarIsOpened() {
        try {
            extentTest.log(Status.INFO, "The To date calendar is opened");
            Allure.step("The To date calendar is opened");
            log.info("The To date calendar is opened");
            Click(ageingReportPageObjects.toDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(ageingReportPageObjects.headerAgeingReport);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedFormatInFieldToDate() {
        try {
            extentTest.log(Status.INFO, "Verify whether the To date format is correct");
            Allure.step("Verify whether the To date format is correct");
            log.info("Verify whether the To date format is correct");
            Click(ageingReportPageObjects.toDate);
            String datestring = ageingReportPageObjects.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is not correct");
            Click(ageingReportPageObjects.headerAgeingReport);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportGenerated(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            clickOnReportHeaderLink();
            clickOnAgeingReport();
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");

            log.info("Select the WorkGroup from the dropdown");
           // Click(ageingReportPageObjects.workGroupDropDownValueAutomation);
            selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AIE - AI Email Extraction");
            log.info("Select the Tasktype from the dropdown");
            selectTaskTypeOption(ageingReportPageObjects.selectTaskType,"Emails");
            Allure.step("Select From Date");
            Click(ageingReportPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            extentTest.log(Status.INFO, "Select To Date");
            Click(ageingReportPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            Click(ageingReportPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            Assert.assertTrue(ageingReportPageObjects.noDataMsg.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportGeneratedWithData(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            driver.navigate().refresh();
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnAgeingReport();
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");

            log.info("Select the WorkGroup from the dropdown");
            // Click(ageingReportPageObjects.workGroupDropDownValueAutomation);
            selectOptionFromMultiSelect(ageingReportPageObjects.workGroupDropDown,"AIE - AI Email Extraction");
            log.info("Select the Tasktype from the dropdown");
            selectTaskTypeOption(ageingReportPageObjects.selectTaskType,"Emails");
            Allure.step("Select From Date");
            Click(ageingReportPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            extentTest.log(Status.INFO, "Select To Date");
            Click(ageingReportPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            Click(ageingReportPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitFor(10);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateExportToPDF() {
        TestUtility.pagescroll(250);
        Click(ageingReportPageObjects.exportReportPDF);
        return isDisplayed(ageingReportPageObjects.exportReportPDF);
    }

    public boolean validateExportToExcel() {
        Click(ageingReportPageObjects.exportReportExcel);
        return isDisplayed(ageingReportPageObjects.exportReportExcel);
    }

    public boolean validateExportToPrint() {
        return isDisplayed(ageingReportPageObjects.printReport);
    }

    public boolean validateSearchFieldInTable() {
        return isDisplayed(ageingReportPageObjects.reportTableSearch);
    }

    public boolean searchResultInTable(String taskId) {
        Input(ageingReportPageObjects.reportTableSearch, taskId);
        int size = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//tr[@class=\"odd\"]")).size();
        boolean status = false;
        if (size == 1) {
            status = true;
        }
        return status;
    }

    public boolean searchResultDateTableTaskId(String taskId) {
        boolean status = false;
        if (ageingReportPageObjects.tableDateTaskID.getText().equalsIgnoreCase(taskId)) {
            status = true;
        }
        return status;
    }

    public boolean searchResultDateTableAgeing(String count) {
        boolean status = false;
        if (Integer.parseInt(ageingReportPageObjects.tableDateTaskAgeing.getText()) > 0) {
            status = true;
        }
        return status;
    }

    public boolean searchResultDateTablePriority(String priority) {
        boolean status = false;
        if (ageingReportPageObjects.tableDateTaskPriority.getText().equalsIgnoreCase(priority)) {
            status = true;
        }
        return status;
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
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year' or @class = 'year active'][text() = '" + yearvalue + "']"));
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
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month' or @class=\"month active\"][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day' or @class=\"active day\"][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        tu.waitFor(5);
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id = 'TaskPicker']//th"));
        for (int i = 1; i < rows.size(); i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id = 'TaskPicker']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id = 'TaskPicker']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                value = columcell.getText();
                rowData.put(header, value);
            }
            sheetData.put(Integer.valueOf(i), rowData);
        }
        System.out.println(sheetData);
        String filepath = getDownloadedFileName();
        Map<Integer, Map<String, String>> dataexcel = new HashMap<>();
        dataexcel = gettingExcelData(filepath);
        System.out.println("Excel " + dataexcel);
        boolean status = sheetData.equals(dataexcel);
        if (status) {
            extentTest.log(Status.PASS, "Downloaded report is equal to application report");
            Allure.step("Downloaded report is equal to application report", io.qameta.allure.model.Status.PASSED);
            log.info("Downloaded report is equal to application report");
        } else {
            extentTest.log(Status.FAIL, "Downloaded report is not matching with application report");
            Allure.step("Downloaded report is not matching with application report ", io.qameta.allure.model.Status.FAILED);
            log.info("Downloaded report is not matching with application report");
            Assert.fail("Downloaded report is not matching with application report");
        }
        tu.waitFor(3);
        deleteFile();
        return sheetData;
    }

    public Map<Integer, Map<String, String>> gettingExcelData(String path) {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(new File(path));
            Workbook wb = null;
            try {
                wb = getWorkbook(fis, path);
                ;
            } catch (IOException e) {
                e.printStackTrace();
            }
            //creating a Sheet object to retrieve the object
            Sheet sheet = wb.getSheetAt(0);
            //evaluating cell type
            String header = null;
            for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
                Map<String, String> rowData = new LinkedHashMap<String, String>();
                Row currRow = sheet.getRow(i);  //iteration over row using for each loop
                int columnCount = sheet.getRow(0).getLastCellNum();
                for (int j = 0; j < columnCount; j++) {
                    header = sheet.getRow(0).getCell(j).getStringCellValue();
                    String value = "";
                    Cell cell = currRow.getCell(j);
                    //iteration over cell using for each loop
                    if (cell.getCellType().toString().equalsIgnoreCase("String")) {
                        value = cell.getStringCellValue();
                    } else if (cell.getCellType().toString().equalsIgnoreCase("NUMERIC")) {
                        int number = (int) cell.getNumericCellValue();
                        value = String.valueOf(number);
                    }
                    rowData.put(header, value);
                }
                sheetData.put(Integer.valueOf(i), rowData);
            }
            fis.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sheetData;
    }

    private static Workbook getWorkbook(FileInputStream inputStream, String excelFilePath)
            throws IOException {
        Workbook workbook = null;
        if (excelFilePath.endsWith("xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        } else if (excelFilePath.endsWith("xls")) {
            workbook = new HSSFWorkbook(inputStream);
        } else {
            throw new IllegalArgumentException("The specified file is not Excel file");
        }
        return workbook;
    }

    public String getDownloadedFileName() {
        String filepath = "";
        String path = System.getProperty("user.dir") + "/Download";
        path = path.replace("/", "\\");
        System.out.println(path);
        File dir = new File(path);
        String[] filenames = dir.list();
        if (filenames != null) {
            for (String filenam : filenames) {
                System.out.println(filenam);
                filepath = path + "\\" + filenam;
            }
        }
        return filepath;
    }

    public void deleteFile() {
        try {
            tu.waitFor(5);
            File directory = new File(System.getProperty("user.dir") + "\\Download");
            FileUtils.cleanDirectory(directory);
            tu.waitFor(5);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
    }
}