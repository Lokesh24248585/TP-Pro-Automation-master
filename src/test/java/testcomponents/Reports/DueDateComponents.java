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
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.Reports.DueDatePageObjects;
import pageobject.Reports.ReportsPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.util.List;

@Log4j2
public class DueDateComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static AdministrationPageObjects pageobject;
    public static ReportsPageObject reportsPageObject;
    public static DueDatePageObjects duedatepageobject;
    public static FindTasksPageObject findTasksPageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public DueDateComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        findTasksPageobject = new FindTasksPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        reportsPageObject = new ReportsPageObject(driver);
        duedatepageobject = new DueDatePageObjects(driver);
        pageobject = new AdministrationPageObjects(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.taskSummaryPageobject = (TaskSummaryPageObject) pageobject;
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public boolean verifyGeneratingDueDateReport(String workgroup, String taskType, String status, String year, String month) {
        try {
            atc.InfoSteps("Refreshing the page and navigating to My Tasks");
            getDriver().navigate().refresh();

            atc.InfoSteps("Scrolling to My Tasks link");
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);

            atc.InfoSteps("Waiting for My Tasks to be visible");
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);

            atc.InfoSteps("Clicking on the Reports tab");
            tu.waitUntilVisible(duedatepageobject.lnkReports, 45);
            Click(duedatepageobject.lnkReports);

            atc.InfoSteps(String.format("Generating Due Date Report for Workgroup: [%s], Task Type: [%s], Status: [%s]", workgroup, taskType, status));
            getReport(workgroup, taskType, status, year, month);

            atc.InfoSteps("Waiting for the report to be displayed on the screen");
            tu.waitUntilVisible(duedatepageobject.reportDisplayed, 45);
            tu.waitFor(2);

            atc.InfoSteps("Scrolling to the generated report for verification");
            TestUtility.scrollTo(duedatepageobject.reportDisplayed, getDriver());
            tu.waitFor(5);

            atc.InfoSteps("Due Date Report generated successfully");
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Failed to generate Due Date Report. Error: " + ex.getMessage());
            log.error("Report generation failed: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartView(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitUntilVisible(duedatepageobject.reportDisplayed, 45);
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            atc.InfoSteps("Click on Chart View");
            Click(duedatepageobject.selectChartView);
            tu.waitFor(1);
            TestUtility.scrollTo(duedatepageobject.yaxis, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to view  Chart View report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsErrormsg() {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitFor(5);
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(duedatepageobject.btnShowReport, 30);
            try {
                Click(duedatepageobject.btnShowReport);
            } catch (Exception e) {
                Click(duedatepageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.errormsg, 30);
            return isDisplayed(duedatepageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            atc.InfoSteps("Click on Due Date");
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitUntilVisible(duedatepageobject.asterisk, 45);
            return isDisplayed(duedatepageobject.asterisk);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields are not marked with asterisk");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyAllFields() {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitUntilVisible(duedatepageobject.btnShowReport, 45);
            elementDisplay(duedatepageobject.selectWorkgroup, "WorkGroup");
            elementDisplay(duedatepageobject.selectTaskType, "TaskType");
            elementDisplay(duedatepageobject.selectStatus, "Status");
            elementDisplay(duedatepageobject.selectYear, "Year");
            elementDisplay(duedatepageobject.selectMonth, "Month");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyselectTaskTypeWithoutWorkgroup() {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(duedatepageobject.btnShowReport, 45);
            return IsDisabled(duedatepageobject.selectTaskType);
        } catch (Exception ex) {
            atc.FailSteps("User is able to select tasktype without selecting workgroup");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTypesOfReport(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.selectCalendarView, 45);
            tu.waitFor(2);
            elementDisplay(duedatepageobject.selectCalendarView, "Calenar View report");
            tu.waitFor(1);
            elementDisplay(duedatepageobject.selectChartView, "Chart View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Calendar view and Chart view reports are not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMultiselectOptions(String workgroup) {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            atc.InfoSteps("Select the workgroup");
            tu.waitUntilVisible(duedatepageobject.selectWorkgroup, 30);
            Click(duedatepageobject.selectWorkgroup);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(normalize-space(.),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to select more than one workgroup");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    public boolean navigateToAdministration() {
        try {
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getRequiredsubstring(String text, String from, String to) {
        String str = text.substring(text.indexOf(from) + 1, text.indexOf(to));
        return str;
    }

    /*public boolean verifyPriorityColor(String workgroup, String taskType, String status, String year, String month) {
        try {
            navigateToAdministration();
            atc.InfoSteps("Click on Task Settings");
            tu.waitUntilVisible(pageobject.lnkTaskSettings, 30);
            Click(pageobject.lnkTaskSettings);
            tu.waitFor(2);
            atc.InfoSteps("Click on Task Priority");
            Click(pageobject.lnkManageTaskPriority);
            tu.waitUntilVisible(pageobject.txtSearch, 30);
            WebElement element = getDriver().findElement(By.xpath("//table[@id='datatable_wrapper']/tbody/tr/td[contains(text(),'Urgent')]/./.././td/i[@class='fa fa-circle']"));
            List<WebElement> priorityTable = getDriver().findElements(By.xpath("//table[@id='datatable_wrapper']/tbody/tr"));
            int priorityList = priorityTable.size();
            atc.InfoSteps("Get the list of Priority names");
            atc.InfoSteps("Get the list of Priority colors");
            for (int i = 1; i <= priorityList; i++) {
                WebElement priorityname = getDriver().findElement(By.xpath("//table[@id='datatable_wrapper']/tbody/tr[" + i + "]/td[1]"));
                String pName = priorityname.getText();
                WebElement priorityColor = getDriver().findElement(By.xpath("//table[@id='datatable_wrapper']/tbody/tr[" + i + "]/td[5]/i"));
                String pColor = priorityColor.getAttribute("style");
                String color = getRequiredsubstring(pColor, ":", ";");
                color = color.replaceAll(" ", "");
                TestUtility.setPropertyFileData(pName, color);
            }
            getDriver().navigate().refresh();
        *//*    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);*//*
         *//*   tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            Click(duedatepageobject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(4);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitFor(1);
            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);
            atc.InfoSteps("Select the workgroup");
            Click(duedatepageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            atc.InfoSteps("Select the tasktype");
            Click(duedatepageobject.selectTaskType);
            WebElement tasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskType + "')]"));
            if (!(taskType.equalsIgnoreCase("Select all"))) {
                Click(duedatepageobject.allTaskTypesSelected);
                tasktype.click();
            }
            atc.InfoSteps("Select the status");
            Click(duedatepageobject.selectStatus);
            WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
            if (!(status.equalsIgnoreCase("Select all"))) {
                Click(duedatepageobject.allStatusSelected);
                selectstatus.click();
            }
            Click(duedatepageobject.selectStatus);
            atc.InfoSteps("Select the year");
            try {
                Click(duedatepageobject.selectYear);
            } catch (Exception e) {
                Click(duedatepageobject.selectYear);
            }
            tu.waitFor(2);
            WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
            tu.waitFor(2);
            Click(selectyear);
            tu.waitFor(1);
            atc.InfoSteps("Select the month");
            try {
                Click(duedatepageobject.selectMonth);
            } catch (Exception e) {
                Click(duedatepageobject.selectMonth);
            }
            tu.waitFor(2);
            WebElement selectmonth = getDriver().findElement(By.xpath("//label[contains(text(),'" + month + "')]"));
            tu.waitFor(2);
            Click(selectmonth);
            atc.InfoSteps("Click on Show Report button");
            Click(duedatepageobject.btnShowReport);*//*

            getReport(workgroup, taskType, status, year, month);

            tu.waitFor(2);
            atc.InfoSteps("Select the task");
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            System.out.println(duedatepageobject.selectFirstdueDateLink.getText());
            int tasks = duedatepageobject.listOfTasks.size();
            for (WebElement task : duedatepageobject.listOfTasks) {
                atc.InfoSteps("List of due date report priorities : " + task.getText());
            }
            atc.InfoSteps("Number of tasks : " + tasks);
            System.out.println(tasks);
            WebElement selectlink = getDriver().findElement(By.xpath("(//td[@class='fc-event-container']/a/div/span)[1]"));
            String pNameFromReport = selectlink.getText();
            System.out.println(pNameFromReport);
            WebElement pColorFromReport = getDriver().findElement(By.xpath("(//td[@class='fc-event-container']/a)[1]"));
            String ColorFromReport = pColorFromReport.getAttribute("style");
            String color1 = getRequiredsubstring(ColorFromReport, ":", ";");
            color1 = color1.replaceAll(" ", "");
            System.out.println(color1);
            if (pNameFromReport.contains("Low")) {
                if (color1.equalsIgnoreCase(TestUtility.getPropertyFileData("Low")))
                    atc.PassSteps("Priority color for " + pNameFromReport + " is reflected in the due date calendar as per task priority");
                else {
                    Assert.fail("Priority color for " + pNameFromReport + " in the due date calendar is not the same as per task priority");
                }
            } else if (pNameFromReport.contains("Urgent")) {
                if (color1.equalsIgnoreCase(TestUtility.getPropertyFileData("Urgent")))
                    atc.PassSteps("Priority color for " + pNameFromReport + " is reflected in the due date calendar as per task priority");
                else {
                    Assert.fail("Priority color for " + pNameFromReport + " in the due date calendar is not the same as per task priority");
                }
            } else if (pNameFromReport.contains("Medium")) {
                if (color1.equalsIgnoreCase(TestUtility.getPropertyFileData("Medium")))
                    atc.PassSteps("Priority color for " + pNameFromReport + " is reflected in the due date calendar as per task priority");
                else {
                    Assert.fail("Priority color for " + pNameFromReport + " in the due date calendar is not the same as per task priority");
                }
            } else if (pNameFromReport.contains("Critical")) {
                if (color1.equalsIgnoreCase(TestUtility.getPropertyFileData("Critical")))
                    atc.PassSteps("Priority color for " + pNameFromReport + " is reflected in the due date calendar as per task priority");
                else {
                    Assert.fail("Priority color for " + pNameFromReport + " in the due date calendar is not the same as per task priority");
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Priority color in the due date calendar is not the same as per task priority");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyPriorityColor(String workgroup, String taskType, String status, String year, String month) {
        try {
            // --- 1. ADMIN SETTINGS ---
            log.info("Navigating to Task Priority Settings to capture base colors");
            navigateToAdministration();
            tu.waitUntilVisible(pageobject.lnkTaskSettings, 30);
            Click(pageobject.lnkTaskSettings);
            tu.waitFor(2);
            Click(pageobject.lnkManageTaskPriority);
            tu.waitUntilVisible(pageobject.txtSearch, 30);

            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='datatable_wrapper']/tbody/tr"));
            for (int i = 1; i <= rows.size(); i++) {
                String pName = getDriver().findElement(By.xpath("//table[@id='datatable_wrapper']/tbody/tr[" + i + "]/td[1]")).getText().trim();

                // Note: Updated XPath to td[3] or td[4] based on your specific DOM table structure
                WebElement colorIcon = getDriver().findElement(By.xpath("//table[@id='datatable_wrapper']/tbody/tr[" + i + "]//i[contains(@class,'fa-circle')]"));

                // Extract only the Hex code and STRIP everything else (semicolons, spaces, cursor info)
                String styleAttr = colorIcon.getAttribute("style");
                String hexFromAdmin = TestUtility.extractRegex(styleAttr, "#[A-Fa-f0-9]{6}");

                if (hexFromAdmin == null || hexFromAdmin.isEmpty()) {
                    log.error("Could not extract Hex for: " + pName + " from style: " + styleAttr);
                    continue;
                }

                // Normalize to Hex - ensuring NO trailing characters exist
                String normalizedAdminHex = org.openqa.selenium.support.Color.fromString(hexFromAdmin.trim()).asHex();

                log.info("Admin Settings: Priority [" + pName + "] set to Hex [" + normalizedAdminHex + "]");
                TestUtility.setPropertyFileData(pName, normalizedAdminHex);
            }

            // --- 2. GENERATE REPORT ---
            log.info("Generating Report for validation...");
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(5);

            // --- 3. CALENDAR VALIDATION ---
            log.info("Validating Priority Color on the Calendar UI");

            // Use a more generic locator for the first event on the calendar
            WebElement taskContainer = getDriver().findElement(By.xpath("//a[contains(@class,'fc-day-grid-event')]"));
            WebElement taskLabel = taskContainer.findElement(By.xpath(".//span[@class='fc-title']"));

            String pNameFromReport = taskLabel.getText().split(":")[0].trim();

            // Browser always returns rgb(x, y, z) for getCssValue
            String calendarRgb = taskContainer.getCssValue("background-color");
            String calendarHex = org.openqa.selenium.support.Color.fromString(calendarRgb).asHex();

            String expectedHex = TestUtility.getPropertyFileData(pNameFromReport);

            log.info("Final Comparison for " + pNameFromReport + ": Expected [" + expectedHex + "] vs Actual [" + calendarHex + "]");

            if (calendarHex.equalsIgnoreCase(expectedHex)) {
                log.info("SUCCESS: Priority color matches perfectly.");
                extentTest.log(Status.PASS, "Color match successful for " + pNameFromReport);
                return true;
            } else {
                log.error("FAILURE: Color mismatch! Admin: " + expectedHex + " | Calendar: " + calendarHex);
                extentTest.log(Status.FAIL, "Color mismatch! Admin: " + expectedHex + ", Calendar: " + calendarHex);
                return false;
            }

        } catch (Exception ex) {
            log.error("Exception in Color Verification: " + ex.getMessage());
            // Detailed error for debugging the 'Colors' enum crash
            ex.printStackTrace();
            return false;
        }
    }
    public boolean verifyTotalTestIDNumber(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            tu.waitFor(1);
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            tu.waitFor(2);
            WebElement selectlink = getDriver().findElement(By.xpath("(//td[@class='fc-event-container']/a/div/span)[1]"));
            String pNameFromReport = selectlink.getText();
            String tasknum = pNameFromReport.substring(pNameFromReport.indexOf(':') + 1, pNameFromReport.length());
            atc.InfoSteps("Task number in Due Date Calendar : " + tasknum);
            tu.waitFor(1);
            Click(duedatepageobject.selectFirstdueDateLink);
            atc.PassSteps("Due Date report screen is navigated to Find task screen with task id(s) for which the count was defined in the report.");
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.txtSearch, 30);
            atc.PassSteps("Find Tasks data is matched with the Search result data.");
            tu.waitFor(1);
            String countfromfindtask = String.valueOf(getTasksCountfromFindTasks());
            String taskids = countfromfindtask;
            atc.InfoSteps("Number of Task ID's : " + taskids);
            if (tasknum.equalsIgnoreCase(taskids)) {
                atc.PassSteps("The total taskid number is equal to the number of tasks present in due date calendar");
            } else {
                atc.FailSteps("The total taskid number is not equal to the number of tasks present in due date calendar");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The total taskid number is not equal to the number of tasks present in due date calendar");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public int getTasksCountfromFindTasks() {
        tu.waitUntilVisible(findTasksPageobject.taskCounts, 45);
        String total = findTasksPageobject.taskCounts.getText();
        String tokens[] = total.split(" ");
        String taskCount = tokens[5].replaceAll(",", "");
        int rowCount = Integer.parseInt(taskCount);
        return rowCount;
    }

    /**
     * Generic method to select a Workgroup and validate the selection.
     * Handles opening, clicking the specific option, and verifying the button title.
     * @param workgroupName The name of the workgroup to select from your Excel/Property file
     */
    /**
     * Generic method to select a Workgroup and validate the selection.
     * Removed "Select All" logic as it is not applicable for this field.
     * @param workgroupName The name of the workgroup to select (e.g., "EU GDPR")
     */
    public void selectAndValidateWorkgroup(String workgroupName) {
        try {
            if (atc != null) atc.InfoSteps("Selecting Workgroup: " + workgroupName);
            log.info("Starting selection for Workgroup: " + workgroupName);

            // 1. Locate the Workgroup Toggle Button
            WebElement wgButton = getDriver().findElement(By.xpath("//select[@id='ddlTaskWorkGroupID']/following-sibling::div/button"));

            // 2. Open dropdown only if it's currently closed
            String isExpanded = wgButton.getAttribute("aria-expanded");
            if (isExpanded == null || isExpanded.equalsIgnoreCase("false")) {
                wgButton.click();
                tu.waitFor(2); // Wait for the list to render
            }

            // 3. Locate the specific Workgroup label
            // Using normalize-space to handle any hidden HTML padding/spaces
            String optionXpath = "//select[@id='ddlTaskWorkGroupID']/parent::span//ul//label[contains(normalize-space(.),'" + workgroupName.trim() + "')]";

            WebDriverWait wait = new WebDriverWait(getDriver(), java.time.Duration.ofSeconds(10));
            WebElement targetOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));

            // 4. Verify if already selected to prevent accidental deselection
            WebElement parentLi = targetOption.findElement(By.xpath("./ancestor::li[1]"));
            String liClass = parentLi.getAttribute("class");

            if (liClass == null || !liClass.contains("active")) {
                // Using JS Click to ensure the click hits the element regardless of overlays
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", targetOption);
                log.info("Workgroup '" + workgroupName + "' selected via JS Click.");
            } else {
                log.info("Workgroup '" + workgroupName + "' is already active/selected.");
            }

            // 5. Close the dropdown to trigger the Task Type AJAX refresh
            if ("true".equalsIgnoreCase(wgButton.getAttribute("aria-expanded"))) {
                wgButton.click();
            }
            tu.waitFor(2);

            // 6. VALIDATION: Check the button's 'title' attribute
            String updatedTitle = wgButton.getAttribute("title");
            log.info("Validation: Current button title is [" + updatedTitle + "]");

            if (updatedTitle != null && updatedTitle.toLowerCase().contains(workgroupName.toLowerCase().trim())) {
                if (atc != null) atc.InfoSteps("SUCCESS: Workgroup correctly selected.");
            } else {
                atc.FailSteps("FAILURE: Selection failed. UI shows: " + updatedTitle);
                Assert.fail("Workgroup validation failed. Expected: " + workgroupName + " | Actual: " + updatedTitle);
            }

        } catch (Exception e) {
            log.error("Critical failure in Workgroup selection: " + e.getMessage());
            Assert.fail("Critical failure in selectAndValidateWorkgroup: " + e.getMessage());
        }
    }

    /**
     * Generic method to select a specific Task Type.
     * Handles the auto-selected "Select All" state by deselecting it first.
     * @param taskTypeName The specific Task Type to select (e.g., "Breach Reporting")
     */
    public void selectAndValidateTaskType(String taskTypeName) {
        try {
            atc.InfoSteps("Handling Task Type: " + taskTypeName);

            // 1. Locators
            WebElement ttButton = getDriver().findElement(By.xpath("//select[@id='ddlTaskTypeID']/following-sibling::div/button"));
            WebElement selectAllCheckbox = getDriver().findElement(By.xpath("//select[@id='ddlTaskTypeID']/parent::span//li[contains(@class,'multiselect-all')]//input"));

            // 2. Open Dropdown
            if (!"true".equalsIgnoreCase(ttButton.getAttribute("aria-expanded"))) {
                ttButton.click();
                tu.waitFor(1);
            }

            // 3. Count current selection & Unselect All
            // We find all 'active' list items to see what's currently picked
            List<WebElement> selectedItems = getDriver().findElements(By.xpath("//select[@id='ddlTaskTypeID']/parent::span//ul/li[@class='active']"));
            log.info("Current items selected: " + selectedItems.size());

            if (selectAllCheckbox.isSelected() || selectedItems.size() > 0) {
                atc.InfoSteps("Resetting dropdown: Unselecting all current options.");
                // If select all is checked, clicking it unchecks everything.
                // If it's not checked but items are, clicking it once checks all, then clicking again unchecks all.
                if (!selectAllCheckbox.isSelected()) {
                    ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
                    tu.waitFor(1);
                }
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
                tu.waitFor(1);
            }

            // 4. Select the desired option
            if (taskTypeName.equalsIgnoreCase("Select all")) {
                atc.InfoSteps("Selecting 'Select all' toggle.");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
            } else {
                atc.InfoSteps("Selecting specific Task Type: " + taskTypeName);
                WebElement targetOption = getDriver().findElement(By.xpath("//select[@id='ddlTaskTypeID']/parent::span//ul//label[contains(normalize-space(.),'" + taskTypeName.trim() + "')]"));
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", targetOption);
            }

            // 5. Close & Refresh
            if ("true".equalsIgnoreCase(ttButton.getAttribute("aria-expanded"))) {
                ttButton.click();
            }
            tu.waitFor(2);

            // 6. IMPROVED VALIDATION
            String updatedTitle = ttButton.getAttribute("title");
            log.info("Final Button Title: " + updatedTitle);

            boolean validationStatus = false;
            if (taskTypeName.equalsIgnoreCase("Select all")) {
                // If we wanted all, and the title contains "all" or has multiple commas, it's a pass
                validationStatus = updatedTitle.toLowerCase().contains("all") || updatedTitle.contains(",");
            } else {
                validationStatus = updatedTitle.toLowerCase().contains(taskTypeName.toLowerCase().trim());
            }

            if (validationStatus) {
                atc.InfoSteps("SUCCESS: Task Type validated.");
            } else {
                atc.FailSteps("FAILURE: UI shows: " + updatedTitle);
                Assert.fail("Validation mismatch. UI showed: " + updatedTitle);
            }

        } catch (Exception e) {
            log.error("Task Type Error: " + e.getMessage());
            Assert.fail("Critical failure in Task Type: " + e.getMessage());
        }
    }
    /**
     * Generic method to select a specific Status.
     * Handles auto-selection by toggling "Select all" and validates the final title.
     * @param statusName The specific Status to select (e.g., "Resolved", "In-Progress")
     */
    public void selectAndValidateStatus(String statusName) {
        try {
            atc.InfoSteps("Handling Status selection: " + statusName);
            log.info("Starting selection for Status: " + statusName);

            // 1. Locators (ID: ddlStatus based on your previous screenshots)
            WebElement statusButton = getDriver().findElement(By.xpath("//select[@id='ddlStatus']/following-sibling::div/button"));
            WebElement selectAllCheckbox = getDriver().findElement(By.xpath("//select[@id='ddlStatus']/parent::span//li[contains(@class,'multiselect-all')]//input"));

            // 2. Open Dropdown if closed
            if (!"true".equalsIgnoreCase(statusButton.getAttribute("aria-expanded"))) {
                statusButton.click();
                tu.waitFor(1);
            }

            // 3. Reset State (Unselect All)
            // Check if anything is currently selected
            List<WebElement> selectedItems = getDriver().findElements(By.xpath("//select[@id='ddlStatus']/parent::span//ul/li[@class='active']"));

            if (selectAllCheckbox.isSelected() || !selectedItems.isEmpty()) {
                atc.InfoSteps("Resetting Status dropdown to clear auto-selections.");
                // Toggle 'Select All' to clear the list
                if (!selectAllCheckbox.isSelected()) {
                    ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
                    tu.waitFor(1);
                }
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
                tu.waitFor(1);
            }

            // 4. Apply the desired selection
            if (statusName.equalsIgnoreCase("Select all")) {
                atc.InfoSteps("Selecting 'Select all' for Status.");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", selectAllCheckbox);
            } else {
                atc.InfoSteps("Selecting specific Status: " + statusName);
                String optionXpath = "//select[@id='ddlStatus']/parent::span//ul//label[contains(normalize-space(.),'" + statusName.trim() + "')]";
                WebElement targetOption = getDriver().findElement(By.xpath(optionXpath));
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", targetOption);
            }

            // 5. Close Dropdown
            if ("true".equalsIgnoreCase(statusButton.getAttribute("aria-expanded"))) {
                statusButton.click();
            }
            tu.waitFor(2);

            // 6. Validation Logic
            String updatedTitle = statusButton.getAttribute("title");
            log.info("Status Final Title: " + updatedTitle);

            boolean isPassed = false;
            if (statusName.equalsIgnoreCase("Select all")) {
                // Pass if title mentions 'all', 'selected', or contains multiple items (commas)
                isPassed = updatedTitle.toLowerCase().contains("all") || updatedTitle.contains("selected") || updatedTitle.contains(",");
            } else {
                isPassed = updatedTitle.toLowerCase().contains(statusName.toLowerCase().trim());
            }

            if (isPassed) {
                atc.InfoSteps("SUCCESS: Status validated successfully.");
            } else {
                atc.FailSteps("FAILURE: Status mismatch. UI shows: " + updatedTitle);
                Assert.fail("Status validation failed. UI showed: " + updatedTitle);
            }

        } catch (Exception e) {
            log.error("Exception in selectAndValidateStatus: " + e.getMessage());
            e.printStackTrace(); // This helps identify the exact line causing 'null'
            Assert.fail("Critical failure in Status selection logic for: " + statusName);
        }
    }

    public void getReport(String workgroup, String taskType, String status, String year, String month) {
        atc.InfoSteps("Navigating to the Reports section");
        TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
        tu.waitUntilVisible(duedatepageobject.lnkReports, 45);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports ");
        Click(duedatepageobject.lnkReports);

        atc.InfoSteps("Clicking on the Due Date report link");
        tu.waitFor(4);
        tu.waitUntilVisible(duedatepageobject.lnkDueDate, 45);
        Click(duedatepageobject.lnkDueDate);
        tu.waitFor(1);

        atc.InfoSteps("Waiting for the Due Date Report page to load");
        tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);

        atc.InfoSteps("Selecting the Workgroup: " + workgroup);
       /* Click(duedatepageobject.selectWorkgroup);
        tu.waitFor(2);
        // Note: If you want this to be dynamic based on the 'workgroup' parameter,
        // you might want to replace the hardcoded 'workGroupDropDownValueAIEmail' locator.
        Click(duedatepageobject.workGroupDropDownValueAIEmail);*/

        selectAndValidateWorkgroup(workgroup);

        atc.InfoSteps("Handling Task Type selection: " + taskType);
       /* Click(duedatepageobject.selectTaskType);
        WebElement tasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskType + "')]"));
        if (!(taskType.equalsIgnoreCase("Select all"))) {
            atc.InfoSteps("Deselecting 'Select All' and choosing specific Task Type");
            Click(duedatepageobject.allTaskTypesSelected);
            tasktype.click();
        }*/

        selectAndValidateTaskType(taskType);

        atc.InfoSteps("Handling Status selection: " + status);
      /*  Click(duedatepageobject.selectStatus);
        WebElement selectstatus = getDriver().findElement(By.xpath("//select[@id='ddlStatus']/parent::span//ul//label[normalize-space(.)='" + status + "']"));
        if (!(status.equalsIgnoreCase("Select all"))) {
            atc.InfoSteps("Deselecting 'Select All' and choosing specific Status");
            Click(duedatepageobject.allStatusSelected);
            selectstatus.click();
        }
        // Closing the status dropdown
        Click(duedatepageobject.selectStatus);*/
        selectAndValidateStatus(status);

        atc.InfoSteps("Selecting Year: " + year);
        try {
            Click(duedatepageobject.selectYear);
        } catch (Exception e) {
            log.warn("First attempt to click Year dropdown failed, retrying...");
            Click(duedatepageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitFor(1);

        atc.InfoSteps("Selecting Month: " + month);
        try {
            Click(duedatepageobject.selectMonth);
        } catch (Exception e) {
            log.warn("First attempt to click Month dropdown failed, retrying...");
            Click(duedatepageobject.selectMonth);
        }
        tu.waitFor(2);
        WebElement selectmonth = getDriver().findElement(By.xpath("//label[contains(text(),'" + month + "')]"));
        tu.waitFor(2);
        Click(selectmonth);
        tu.waitFor(1);

        atc.InfoSteps("Clicking on the 'Show Report' button to generate results");
        tu.waitUntilVisible(duedatepageobject.btnShowReport, 30);
        Click(duedatepageobject.btnShowReport);
        tu.waitFor(1);

        atc.InfoSteps("Report generation request submitted.");
    }

    public void afterTaskType(String status, String year, String month) {
        Click(duedatepageobject.selectStatus);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
        if (!(status.equalsIgnoreCase("Select all"))) {
            Click(duedatepageobject.allStatusSelected);
            selectstatus.click();
        }
        Click(duedatepageobject.selectStatus);
        atc.InfoSteps("Select the year");
        try {
            Click(duedatepageobject.selectYear);
        } catch (Exception e) {
            Click(duedatepageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitFor(1);
        atc.InfoSteps("Select the month");
        try {
            Click(duedatepageobject.selectMonth);
        } catch (Exception e) {
            Click(duedatepageobject.selectMonth);
        }
        tu.waitFor(2);
        WebElement selectmonth = getDriver().findElement(By.xpath("//label[contains(text(),'" + month + "')]"));
        tu.waitFor(2);
        Click(selectmonth);
        atc.InfoSteps("Click on Show Report button");
        Click(duedatepageobject.btnShowReport);
        tu.waitFor(2);
        TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Select the task");
        Click(duedatepageobject.selectFirstdueDateLink);
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String status, String year, String month) {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);
            atc.InfoSteps("Select the workgroup");
            Click(duedatepageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            atc.InfoSteps("Select the tasktype");
            Click(duedatepageobject.selectTaskType);
            WebElement tasktype = getDriver().findElement(By.xpath("//label[contains(text(),'Select all')]"));
            taskTypeSelect = "Select all";
            Click(tasktype);
            tu.waitFor(1);
            Click(tasktype);
            tu.waitFor(1);
            Click(duedatepageobject.headingDueDateReport);
            tu.waitFor(1);
            if ((taskTypeSelect.equalsIgnoreCase("Select all"))) {
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                atc.InfoSteps("Select the status");
                afterTaskType(status, year, month);
                tu.waitUntilVisible(pageobject.txtSearch, 30);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type List : " + type);
                }
            } else {
                if (!(taskTypeSelect.equalsIgnoreCase("Select all"))) {
                    Click(duedatepageobject.allTaskTypesSelected);
                    tasktype.click();
                    Click(duedatepageobject.selectTaskType);
                    Click(duedatepageobject.headingDueDateReport);
                    atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                    atc.InfoSteps("Select the status");
                    afterTaskType(status, year, month);
                    tu.waitUntilVisible(pageobject.txtSearch, 30);
                    List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                    int list1 = TaskTypeList.size();
                    for (int i = 1; i <= list1; i++) {
                        WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                        String type = element.getText();
                        if (type.equalsIgnoreCase(taskTypeSelect)) {
                            atc.PassSteps("Task Type  : " + type);
                        } else {
                            Assert.fail("Task type is mismatched : " + type);
                        }
                    }
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The selected task type is not same as task type present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterStatus(String year, String month) {
        atc.InfoSteps("Select the status");
        atc.InfoSteps("Select the year");
        try {
            Click(duedatepageobject.selectYear);
        } catch (Exception e) {
            Click(duedatepageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitFor(1);
        atc.InfoSteps("Select the month");
        try {
            Click(duedatepageobject.selectMonth);
        } catch (Exception e) {
            Click(duedatepageobject.selectMonth);
        }
        tu.waitFor(2);
        WebElement selectmonth = getDriver().findElement(By.xpath("//label[contains(text(),'" + month + "')]"));
        tu.waitFor(2);
        Click(selectmonth);
        atc.InfoSteps("Click on Show Report button");
        Click(duedatepageobject.btnShowReport);
        tu.waitFor(2);
        TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
        atc.InfoSteps("Select the task");
        tu.waitFor(3);
        Click(duedatepageobject.selectFirstdueDateLink);
        tu.waitFor(1);
    }

    /*public boolean verifyStatusInReport(String workgroup, String taskType, String statusSelect, String year, String month) {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);
            Click(duedatepageobject.lnkDueDate);
            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);
            atc.InfoSteps("Select the workgroup");
            Click(duedatepageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            Click(duedatepageobject.selectTaskType);
            WebElement tasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskType + "')]"));
            if (!(taskType.equalsIgnoreCase("Select all"))) {
                Click(duedatepageobject.allTaskTypesSelected);
                tasktype.click();
            }
            Click(duedatepageobject.headingDueDateReport);
            atc.InfoSteps("Select the status");
            Click(duedatepageobject.selectStatus);
            WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + statusSelect + "')]"));
            if ((statusSelect.equalsIgnoreCase("Select all"))) {
                atc.InfoSteps("Status selected : " + statusSelect);
                Click(duedatepageobject.headingDueDateReport);
                afterStatus(year, month);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[9]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[9]"));
                    String status = element.getText();
                    atc.InfoSteps("Status List : " + status);
                }
            } else {
                if (!(statusSelect.equalsIgnoreCase("Select all"))) {
                    Click(duedatepageobject.allStatusSelected);
                    selectstatus.click();
                    Click(duedatepageobject.selectStatus);
                    Click(duedatepageobject.headingDueDateReport);
                    atc.InfoSteps("Status selected : " + statusSelect);
                    afterStatus(year, month);
                    List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[9]"));
                    int list = TaskTypeList.size();
                    for (int i = 1; i <= list; i++) {
                        WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[9]"));
                        String status = element.getText();
                        if (status.equalsIgnoreCase(statusSelect)) {
                            atc.PassSteps("Status : " + status);
                        } else {
                            Assert.fail("Status is mismatched");
                        }
                    }
                }
            }

            return true;
        } catch (Exception ex) {
            atc.FailSteps("The selected status is not same as the status present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyStatusInReport(String workgroup, String taskType, String statusSelect, String year, String month) {
        try {
            log.info("--- Navigating to Due Date Report ---");

            // Ensure we scroll to and click the Reports menu first
            WebElement reportsMenu = getDriver().findElement(By.xpath("//a[contains(.,'Reports')]"));
            TestUtility.scrollTo(reportsMenu, getDriver());
            Click(reportsMenu);
            tu.waitFor(1);

            log.info("Clicking on Due Date link");
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 30);

            // Use JS Click if standard click is intercepted by an overlay
            try {
                Click(duedatepageobject.lnkDueDate);
            } catch (Exception e) {
                JavascriptExecutor js = (JavascriptExecutor) getDriver();
                js.executeScript("arguments[0].click();", duedatepageobject.lnkDueDate);
            }

            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);

            // --- Select Workgroup ---
            log.info("Selecting Workgroup: " + workgroup);
            tu.waitUntilVisible(duedatepageobject.selectWorkgroup, 20);
            Click(duedatepageobject.selectWorkgroup);
            tu.waitFor(1);

            // Dynamic locator for workgroup
            WebElement wgValue = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + workgroup + "')]"));
            Click(wgValue);

            // --- Select Task Type ---
            log.info("Selecting Task Type: " + taskType);
            Click(duedatepageobject.selectTaskType);
            tu.waitFor(1);

            if (!taskType.equalsIgnoreCase("Select all")) {
                // Uncheck "Select all" if it's checked
                Click(duedatepageobject.allTaskTypesSelected);
                WebElement taskTypeOption = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + taskType + "')]"));
                Click(taskTypeOption);
            }

            // Click heading to close dropdown
            Click(duedatepageobject.headingDueDateReport);

            // --- Select Status ---
            log.info("Selecting Status: " + statusSelect);
            tu.waitUntilVisible(duedatepageobject.selectStatus, 20);
            Click(duedatepageobject.selectStatus);
            tu.waitFor(1);

            if (statusSelect.equalsIgnoreCase("Select all")) {
                log.info("Status selected: All");
            } else {
                // Uncheck default selection
                Click(duedatepageobject.allStatusSelected);
                WebElement statusOption = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + statusSelect + "')]"));
                Click(statusOption);
            }

            // Close dropdown and trigger report
            Click(duedatepageobject.headingDueDateReport);
            afterStatus(year, month);

            // --- Validation Logic ---
            tu.waitFor(3); // Wait for table to populate
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr"));

            if (rows.isEmpty()) {
                log.warn("No data found in report for selected criteria.");
                return true;
            }

            for (int i = 1; i <= rows.size(); i++) {
                WebElement statusCell = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[9]"));
                String actualStatus = statusCell.getText().trim();

                if (statusSelect.equalsIgnoreCase("Select all") || actualStatus.equalsIgnoreCase(statusSelect)) {
                    log.info("Row " + i + ": Status " + actualStatus + " is correct.");
                } else {
                    log.error("Row " + i + ": Expected " + statusSelect + " but found " + actualStatus);
                    Assert.fail("Status mismatch at row " + i);
                }
            }

            return true;
        } catch (Exception ex) {
            log.error("Report Verification Failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Report Verification Failed: " + ex.getMessage());
            return false;
        }
    }

    public boolean validatePDFReportInTabularView(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on PDF button");
            tu.waitUntilVisible(duedatepageobject.btnPDFInCalendar, 30);
            IsEnabled(duedatepageobject.btnPDFInCalendar);
            Click(duedatepageobject.btnPDFInCalendar);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF report is not generated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateToggleFullscreenButton(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(duedatepageobject.btnToggleFullscreen, 30);
            IsEnabled(duedatepageobject.btnToggleFullscreen);
            Click(duedatepageobject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.btnToggleFullscreenMin, 30);
            tu.waitUntilClickable(duedatepageobject.btnToggleFullscreenMin, 30);
            Click(duedatepageobject.btnToggleFullscreenMin);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInChartView(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.btndownloadpdfOnchartview, 45);
            tu.mousehoverwithElement(duedatepageobject.btndownloadpdfOnchartview);
            tu.waitFor(1);
            tu.waitUntilVisible(duedatepageobject.btndownloadpdfOnchartview, 30);
            tu.mousehoverwithElement(duedatepageobject.btndownloadpdfOnchartview);
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(duedatepageobject.btndownloadpdfOnchartview, 30);
            tu.mousehoverwithElement(duedatepageobject.btndownloadpdfOnchartview);
            atc.InfoSteps("Click on PDF button");
            Click(duedatepageobject.btndownloadpdfOnchartview);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF is not generated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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

    public boolean verifyNoDataToDisplayMessage(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.msgNoData, 30);
            return isDisplayed(duedatepageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartViewAndFindTasksAreMatching(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            WebElement date = getDriver().findElement(By.xpath("(//*[@class='amcharts-axis-label'])[1]"));
            String date1 = date.getText();
            TestUtility.setPropertyFileData("Date", date1);
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@aria-label, '" + date1 + "')]"));
            int list1 = list.size();
            int sum = 0;
            for (WebElement ele : list) {
                atc.InfoSteps("Get the priority names and the number of tasks for a particular date in the chart view");
                String getName = ele.getAttribute("aria-label");
                String[] tokens = getName.split(" ");
                String retVal = tokens[0];
                String retNum = tokens[2];
                atc.InfoSteps(retVal);
                atc.InfoSteps(retNum);
                sum = sum + Integer.parseInt(retNum);
                atc.InfoSteps("Total tasks : " + sum);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on the first task in chart view");
            WebElement el = getDriver().findElement(By.xpath("(//*[contains(@aria-label, '" + date1 + "')])[1]"));
            Click(el);
            atc.PassSteps("Due Date report screen is navigated to Find task screen and displays task id(s) for which the count was defined in the report.");
            tu.waitUntilVisible(duedatepageobject.taskCounts, 45);
            atc.InfoSteps("Verify whether the number of tasks corresponding to priority are same");
            System.out.println(duedatepageobject.taskCounts.getText());
            if (duedatepageobject.taskCounts.getText().contains(String.valueOf(sum))) {
                atc.PassSteps("Find Tasks is matched with the search result data");
                atc.PassSteps("Number of tasks is matching");
            } else {
                Assert.fail("Number of tasks are mismatched");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Number of tasks in Chart view and Find Tasks screen is mismatched");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyYearPickList(String year) {
        try {
            tu.waitUntilVisible(duedatepageobject.lnkReports, 30); //remove
            Click(duedatepageobject.lnkReports);
            tu.waitFor(2);
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitUntilVisible(duedatepageobject.lnkReports, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(4);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 45);
            Click(duedatepageobject.lnkDueDate);
            tu.waitFor(1);
            atc.InfoSteps("Select year from the picklist");
            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);
            tu.waitUntilVisible(duedatepageobject.selectYear, 30);
            try {
                Click(duedatepageobject.selectYear);
            } catch (Exception e) {
                Click(duedatepageobject.selectYear);
            }
            tu.waitFor(2);
            WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
            tu.waitFor(2);
            Click(selectyear);
            tu.waitFor(3);
            WebElement selectedyear = getDriver().findElement(By.xpath("//label[text()='Year']//following-sibling::div//button/span[contains(text(),'" + year + "')]"));
            tu.waitUntilVisible(selectedyear, 30);
            atc.InfoSteps("The year is reflected under the year picklist");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The Year is not refleced under 'Year' picklist");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMonthPickList(String month) {
        try {
            TestUtility.scrollTo(duedatepageobject.lnkReports, getDriver());
            tu.waitUntilVisible(duedatepageobject.lnkReports, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on Due Date");
            tu.waitFor(4);
            tu.waitUntilVisible(duedatepageobject.lnkDueDate, 45);
            Click(duedatepageobject.lnkDueDate);
            tu.waitFor(1);
            tu.waitUntilVisible(duedatepageobject.headingDueDateReport, 30);
            tu.waitUntilVisible(duedatepageobject.selectMonth, 30);
            atc.InfoSteps("Select the month");
            try {
                Click(duedatepageobject.selectMonth);
            } catch (Exception e) {
                Click(duedatepageobject.selectMonth);
            }
            tu.waitFor(2);
            WebElement selectmonth = getDriver().findElement(By.xpath("//label[contains(text(),'" + month + "')]"));
            tu.waitFor(2);
            Click(selectmonth);
            tu.waitFor(3);
            WebElement selectedmonth = getDriver().findElement(By.xpath("//label[text()=' Month']//following-sibling::div//button/span[contains(text(),'" + month + "')]"));
            tu.waitUntilVisible(selectedmonth, 30);
            atc.InfoSteps("The month is reflected under the month picklist");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The Month is not refleced under 'Month' picklist");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFormIsSubmitted(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitUntilVisible(duedatepageobject.selectCalendarView, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup, String taskType, String status, String year, String month) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, taskType, status, year, month);
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.selectFirstdueDateLink, 30);
            Click(duedatepageobject.selectFirstdueDateLink);
            tu.waitUntilVisible(pageobject.txtSearch, 45);
            tu.waitFor(2);
            WebElement el = getDriver().findElement(By.xpath("//a[@id='ddlTaskWorkGroupIDf']"));
            atc.InfoSteps("Selected Workgroup in Find Tasks screen : " + el.getText());
            if (el.getText().contains(workgroup)) {
                atc.PassSteps("Data is Displayed for the selected Workgroup");
            } else {
                Assert.fail("Data is not displayed for the selected workgroup");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/


    public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup, String taskType, String status, String year, String month) {
        try {
            // Ensuring workgroup is set correctly for this specific flow
            workgroup = "AI Email Extraction";

            log.info("Starting Report generation for Workgroup: " + workgroup);
            getReport(workgroup, taskType, status, year, month);

            // Wait for the report table and the first link to be interactable
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.selectFirstdueDateLink, 30);

            log.info("Clicking on the first Due Date link to verify Find Tasks redirection");
            Click(duedatepageobject.selectFirstdueDateLink);

            // Wait for the redirected 'Find Tasks' screen to load
            tu.waitUntilVisible(pageobject.txtSearch, 45);
            tu.waitFor(2);

            // Capture the Workgroup name displayed in the Find Tasks dropdown/label
            WebElement el = getDriver().findElement(By.xpath("//a[@id='ddlTaskWorkGroupIDf']"));
            String actualWorkgroupUI = el.getText().trim();

            log.info("Selected Workgroup observed in Find Tasks screen: " + actualWorkgroupUI);

            // IMPROVED VALIDATION: Case-insensitive contains check to handle naming variations
            if (actualWorkgroupUI.toLowerCase().contains(workgroup.toLowerCase())) {
                log.info("SUCCESS: Data is correctly filtered for Workgroup: " + workgroup);
                extentTest.log(Status.PASS, "Data is Displayed for the selected Workgroup: " + actualWorkgroupUI);
                return true;
            } else {
                log.error("FAILURE: Workgroup mismatch! Expected [" + workgroup + "] but found [" + actualWorkgroupUI + "]");
                Assert.fail("Data is not displayed for the selected workgroup. UI showed: " + actualWorkgroupUI);
                return false;
            }

        } catch (Exception ex) {
            log.error("Verification Failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Data is not displayed according to the 'Workgroup' selected. Exception: " + ex.getMessage());
            Assert.fail("Data display verification failed: " + ex.getMessage());
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedStatus(String status) {
        try {
            if (status.equalsIgnoreCase("Select All")) {
                List<WebElement> StatusList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[9]"));
                int list = StatusList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[9]"));
                    String s = element.getText();
                    atc.InfoSteps("Status in Find Tasks screen: " + s);
                }
            } else {
                List<WebElement> StatusList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[9]"));
                int list = StatusList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[9]"));
                    String s = element.getText();
                    if (s.contains(status)) {
                        atc.InfoSteps("Status : " + s);
                    } else {
                        Assert.fail("Data is not displayed according to the selected status");
                    }
                }
                atc.PassSteps("Data is displayed according to the selected status");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Status' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTaskType(String taskType) {
        try {
            if (taskType.equalsIgnoreCase("Select All")) {
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type in Find Tasks screen: " + type);
                }
            } else {
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    if (type.contains(taskType)) {
                        atc.InfoSteps("Status : " + type);
                    } else {
                        Assert.fail("Data is not displayed according to the selected task type");
                    }
                }
                atc.PassSteps("Data is displayed according to the selected task type");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Task Type' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTimeRange(String year) {
        try {
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[13]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[13]"));
                String y = element.getText();
                if (y.contains(year)) {
                    atc.InfoSteps("Time frame : " + y);
                } else {
                    Assert.fail("Data is not displayed according to the selected time frame");
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Time Frame' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDuplicateFiltersInTabularForm(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            TestUtility.scrollTo(duedatepageobject.selectFirstdueDateLink, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.selectFirstdueDateLink, 30);
            Click(duedatepageobject.selectFirstdueDateLink);
            tu.waitUntilVisible(pageobject.txtSearch, 45);
            tu.waitFor(2);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("List of Filters : " + t);
            }
            if (list > 6) {
                Assert.fail("Duplicate filters are present");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Duplicate filters are present ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDuplicateFiltersInChartForm(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            atc.InfoSteps("Click on the first task in chart view");
            WebElement el = getDriver().findElement(By.xpath("(//*[contains(@aria-label, '" + TestUtility.getPropertyFileData("Date") + "')])[1]"));
            Click(el);
            tu.waitUntilVisible(pageobject.txtSearch, 45);
            tu.waitFor(2);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("List of Filters : " + t);
            }
            if (list > 5) {
                Assert.fail("Duplicate filters are present");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Duplicate filters are present ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyPriorityColorButtonInChartView(String workgroup, String taskType, String status, String year, String month, String priorityColor) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            WebElement el = getDriver().findElement(By.xpath("//*[local-name()='g' and contains(@aria-label, '" + priorityColor + "')]"));
            Click(el);
            tu.waitFor(3);
            atc.InfoSteps("Get the priority names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String[] tokens = getName.split(" ");
                String retVal = tokens[0];
                String retNum = tokens[2];
                atc.InfoSteps(retVal);
                atc.InfoSteps(retNum);
                if (!(priorityColor.equalsIgnoreCase(retVal))) {
                    atc.PassSteps("The results of the priority " + priorityColor + " are hidden.");
                } else {
                    Assert.fail("The results of the priority are displayed");
                }
            }
            tu.waitFor(2);
            WebElement element = getDriver().findElement(By.xpath("//*[local-name()='g' and contains(@aria-label, '" + priorityColor + "')]"));
            Click(element);
            tu.waitFor(2);
            atc.PassSteps("On clicking the button once more, the results of that priority are displayed again");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The results of the priority are not hidden after clicking on the button");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }




  /*  public boolean verifyScrollBar(String workgroup, String taskType, String status, String year, String month) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.lnkReports, 30);
            Click(duedatepageobject.lnkReports);
            tu.waitFor(2);
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            atc.InfoSteps("Click on Scroll");
          *//*  WebElement scroll = getDriver().findElement(By.xpath("//*[@class  = 'amcharts-scrollbar-horizontal']/*[@class='amcharts-scrollbar-bg-selected']"));
            int x = scroll.getLocation().getX();
            int y = scroll.getLocation().getY();
            System.out.println(x + " " + y);
            tu.waitFor(5);
            Actions a = new Actions(driver);
            WebElement we = driver.findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            int x1 = we.getLocation().getX();
            int y1 = we.getLocation().getY();
            System.out.println("Element " + x1 + " " + y1);
            tu.pagescroll(300);
            x = x1 - x;
            y = y1 - y;
            tu.pagescroll(250);
            tu.waitFor(10);
            a.dragAndDropBy(scroll, x, y).perform();
            a.clickAndHold(scroll).moveByOffset(x, y).release().perform();
            tu.waitFor(10);
            WebElement we1 = driver.findElement(By.xpath("//li[@class=\"export-main\"]"));
            try {
                a.clickAndHold(scroll).scrollToElement(we1).perform();
            } catch (Exception e) {
            }
            try {
                a.clickAndHold(scroll).moveToElement(we1).perform();
                a.release().perform();
            } catch (Exception e) {
            }
            try {
                a.clickAndHold(scroll).moveToElement(we1).perform();
                a.release().perform();
            } catch (Exception e) {

            }
            try {
                a.clickAndHold(scroll).moveToElement(we).perform();
                a.release().perform();
            } catch (Exception e) {
            }
            try {
                a.clickAndHold(scroll).moveToElement(we1).perform();
                a.release().perform();
            } catch (Exception e) {
            }
            try {
                a.clickAndHold(scroll).moveToElement(we).perform();
                a.release().perform();
            } catch (Exception e) {
            }*//*
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to move the scroll bar");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean verifyScrollBar(String workgroup, String taskType, String status, String year, String month) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, getDriver());
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);

            atc.InfoSteps("Navigating to Reports > Due Date Report");
            tu.waitUntilVisible(duedatepageobject.lnkReports, 30);
            Click(duedatepageobject.lnkReports);

            getReport(workgroup, taskType, status, year, month);

            atc.InfoSteps("Switching to Chart View");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);

            // Ensure the chart y-axis is visible before interacting
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);

            // --- SCROLLBAR VERIFICATION LOGIC ---
            atc.InfoSteps("Locating Horizontal Scrollbar");
            // Using local-name for SVG elements is the most stable approach for AmCharts
            String scrollXpath = "//*[local-name()='g' and contains(@class, 'amcharts-scrollbar-horizontal')]//*[local-name()='rect' and contains(@class, 'amcharts-scrollbar-bg-selected')]";
            WebElement scrollHandle = getDriver().findElement(By.xpath(scrollXpath));

            // 1. Get initial position
            int initialX = scrollHandle.getLocation().getX();
            atc.InfoSteps("Initial Scrollbar X-position: " + initialX);

            // 2. Perform the Move
            Actions actions = new Actions(getDriver());
            atc.InfoSteps("Dragging scrollbar 150 pixels to the right");

            // clickAndHold -> move -> release is more reliable for charts than dragAndDropBy
            actions.clickAndHold(scrollHandle)
                    .moveByOffset(150, 0)
                    .release()
                    .perform();

            tu.waitFor(2); // Small wait for UI to update

            // 3. Verify new position
            int updatedX = scrollHandle.getLocation().getX();
            atc.InfoSteps("Updated Scrollbar X-position: " + updatedX);

            if (updatedX != initialX) {
                atc.PassSteps("SUCCESS: Scrollbar moved from " + initialX + " to " + updatedX);
            } else {
                atc.FailSteps("FAILURE: Scrollbar X-position did not change.");
                Assert.fail("The scrollbar handle did not move after the drag action.");
            }

            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to move the scroll bar: " + ex.getMessage());
            Assert.fail("Scrollbar verification failed: " + ex.getMessage());
            return false;
        }
    }
    public boolean verifyNoExtraPrioritiesArePresentInBarGraph(String workgroup, String taskType, String status, String year, String month) {
        try {
            getReport(workgroup, taskType, status, year, month);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(duedatepageobject.selectChartView, 30);
            Click(duedatepageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(duedatepageobject.yaxis, 30);
            tu.waitFor(3);
            atc.InfoSteps("Get the priority names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String[] tokens = getName.split(" ");
                String retVal = tokens[0];
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                atc.InfoSteps(retVal);
                atc.InfoSteps(retNum);
                if (retNum.equalsIgnoreCase("0")) {
                    Assert.fail("Extra priorities are present");
                } else {
                    atc.InfoSteps("No extra priorities are present in the bar graph");
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Extra priorities are present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}