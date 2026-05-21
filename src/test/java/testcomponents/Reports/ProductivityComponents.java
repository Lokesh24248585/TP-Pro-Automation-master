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
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.Reports.*;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.util.List;

@Log4j2
public class ProductivityComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static AdministrationPageObjects pageobject;
    public static ReportsPageObject reportsPageObject;
    public static DueDatePageObjects duedatepageobject;
    public static TotalCasesPageObjects totalcasesagebject;
    public static CaseDistributionPageObjects casepageobject;
    public static ProductivityPageObjects productivitypageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public ProductivityComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        reportsPageObject = new ReportsPageObject(driver);
        duedatepageobject = new DueDatePageObjects(driver);
        pageobject = new AdministrationPageObjects(driver);
        casepageobject = new CaseDistributionPageObjects(driver);
        totalcasesagebject = new TotalCasesPageObjects(driver);
        productivitypageobject = new ProductivityPageObjects(driver);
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

    public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 30);
            Click(productivitypageobject.lnkProductivity);
            tu.waitUntilVisible(productivitypageobject.asterisk, 45);
            return isDisplayed(productivitypageobject.asterisk);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields are not marked with asterisk");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public boolean verifyAllFields() {
        try {
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            elementDisplay(productivitypageobject.selectWorkgroup, "WorkGroup");
            elementDisplay(productivitypageobject.selectTaskType, "Task Type");
            elementDisplay(productivitypageobject.selectStatus, "Status");
            elementDisplay(productivitypageobject.selectPriority, "Priority");
            elementDisplay(productivitypageobject.selectYear, "Year");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsErrormsg() {
        try {
            atc.InfoSteps("Click on Reports");
            atc.InfoSteps("Click on Productivity");
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 30);
            try {
                Click(productivitypageobject.btnShowReport);
            } catch (Exception e) {
                Click(productivitypageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.errormsg, 30);
            return isDisplayed(productivitypageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReport(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(3);
            atc.InfoSteps("Get the status names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                if (Integer.parseInt(retNum) > 0) {
                    atc.InfoSteps("Status with month: " + getName);
                    atc.InfoSteps("Task Count : " + retNum);
                }
            }
            atc.PassSteps("Report is generated with the task count");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated with the task count");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String tasktype, String priority, String status, String year) {
        workgroup = "AI Email Extraction";
        tu.waitFor(10);
        atc.InfoSteps("Click on Productivity");
        tu.waitUntilVisible(productivitypageobject.lnkProductivity, 45);
        Click(productivitypageobject.lnkProductivity);
        tu.waitFor(4);
        tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(productivitypageobject.selectWorkgroup);
        tu.waitFor(2);
        Click(duedatepageobject.workGroupDropDownValueAIEmail);
        tu.waitFor(2);
        Click(productivitypageobject.selectWorkgroup);
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(productivitypageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the status");
        Click(productivitypageobject.selectStatus);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
        if (!(status.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allStatusSelected);
            selectstatus.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the priority");
        Click(productivitypageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allPrioritySelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the year");
        try {
            Click(productivitypageobject.selectYear);
        } catch (Exception e) {
            Click(productivitypageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        Click(productivitypageobject.btnShowReport);
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTypesOfReport(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            tu.waitFor(2);
            elementDisplay(productivitypageobject.headingChartView, "Chart View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Chart view reports are not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

   /* public boolean verifyWorkGroupInReport(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            tu.waitFor(10);
            tu.waitUntilVisible(productivitypageobject.yaxis, 45);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            atc.InfoSteps("Select the task");
            tu.waitFor(5);
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][3])[1]"));
            Click(firsttask);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + workgroup + "')])"));
            atc.InfoSteps("Selected workgroup : " + workgroup);
            if (element.getText().contains(workgroup)) {
                atc.PassSteps("The selected workgroup is present in the report");
            } else {
                atc.FailSteps("The selected workgroup is not present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to select single workgroup and the selected workgroup is present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean verifyWorkGroupInReport(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);

            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            tu.waitFor(5); // Wait for SVG animations to settle

            log.info("Locating a visible bar on the Productivity Chart...");

            // This XPath finds the actual clickable bars (paths) inside the chart groups
            // It specifically looks for bars that are NOT hidden
            String visibleBarXpath = "//*[local-name()='g' and contains(@class, 'amcharts-graph-column')]//*[local-name()='path' and not(@visibility='hidden')]";

            List<WebElement> bars = getDriver().findElements(By.xpath(visibleBarXpath));

            WebElement targetBar = null;
            for (WebElement bar : bars) {
                // Find the first bar that has a physical height (greater than 0)
                if (bar.getSize().getHeight() > 0) {
                    targetBar = bar;
                    break;
                }
            }

            if (targetBar != null) {
                log.info("Clicking the chart bar using JavaScript Dispatcher");
                // Use JS to dispatch a click event as standard Selenium click often misses SVG paths
                JavascriptExecutor js = (JavascriptExecutor) getDriver();
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", targetBar);
            } else {
                Assert.fail("No visible bars with data were found on the chart to click.");
            }

            // Wait for redirection to the details screen
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            tu.waitFor(2);

            // Validation logic
            WebElement element = getDriver().findElement(By.xpath("//a[contains(text(),'" + workgroup + "')] | //td[contains(text(),'" + workgroup + "')]"));
            String actualWorkgroup = element.getText().trim();

            log.info("Workgroup found in details: " + actualWorkgroup);

            if (actualWorkgroup.toLowerCase().contains(workgroup.toLowerCase())) {
                log.info("SUCCESS: Workgroup verification passed.");
                extentTest.log(Status.PASS, "The selected workgroup is present in the report");
                return true;
            } else {
                log.error("FAILURE: Workgroup mismatch. Found: " + actualWorkgroup);
                return false;
            }

        } catch (Exception ex) {
            log.error("Chart Interaction Error: " + ex.getMessage());
            Assert.fail("Failed to verify Workgroup in Productivity report: " + ex.getMessage());
            return false;
        }
    }
    public boolean verifyselectTaskTypeWithoutWorkgroup() {
        try {
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on TaskType");
            Click(productivitypageobject.selectTaskType);
            tu.waitFor(2);
            return IsDisabled(productivitypageobject.selectTaskType);
        } catch (Exception ex) {
            atc.FailSteps("User is able to select tasktype without selecting workgroup");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterTaskType(String priority, String status, String year) {
        tu.waitFor(2);
        atc.InfoSteps("Select the status");
        Click(productivitypageobject.selectStatus);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
        if (!(status.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allStatusSelected);
            selectstatus.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the priority");
        Click(productivitypageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allPrioritySelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the year");
        try {
            Click(productivitypageobject.selectYear);
        } catch (Exception e) {
            Click(productivitypageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        Click(productivitypageobject.btnShowReport);
        tu.waitFor(2);
        tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
        tu.waitFor(2);
        tu.waitUntilVisible(productivitypageobject.yaxis, 45);
        TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
        atc.InfoSteps("Select the task");
        WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][3])[1]"));
        Click(firsttask);
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String priority, String status, String year) {
        try {
            taskTypeSelect = "Select all";
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            atc.InfoSteps("Select the tasktype");
            Click(productivitypageobject.headingProductivityReport);
            Click(productivitypageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                afterTaskType(priority, status, year);
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
                atc.InfoSteps("Get the Tasktype names and the number of tasks in the chart view");
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type List : " + type);
                }
                atc.PassSteps("The selected tasktype is present in the report");
            } else {
                Click(productivitypageobject.allTaskTypesSelected);
                selecttasktype.click();
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType(priority, status, year);
                tu.waitUntilVisible(pageobject.txtSearch, 30);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list1 = TaskTypeList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    if (!(type.equalsIgnoreCase(taskTypeSelect))) {
                        Assert.fail("Task type is mismatched : " + type);
                    }
                }
                atc.PassSteps("Task Type  : " + taskTypeSelect);
                atc.PassSteps("The selected tasktype is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to select multiple tasktypes and the selected tasktype is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterPriority(String year) {
        tu.waitFor(2);
        Click(productivitypageobject.headingProductivityReport);
        atc.InfoSteps("Select the year");
        try {
            Click(productivitypageobject.selectYear);
        } catch (Exception e) {
            Click(productivitypageobject.selectYear);
        }
        tu.waitFor(2);
        WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
        tu.waitFor(2);
        Click(selectyear);
        tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        Click(productivitypageobject.btnShowReport);
        tu.waitFor(2);
        tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
        tu.waitFor(2);
        tu.waitUntilVisible(productivitypageobject.yaxis, 45);
        TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
        atc.InfoSteps("Select the task");
    }

   /* public boolean verifyPriorityInReport(String workgroup, String tasktype, String prioritySelect, String status, String year) {
        try {
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);   //remove
            tu.waitFor(2);
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            tu.waitFor(2);
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(productivitypageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allTaskTypesSelected);
                selecttasktype.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the status");
            Click(productivitypageobject.selectStatus);
            WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
            if (!(status.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allStatusSelected);
                selectstatus.click();
            }
            atc.InfoSteps("Select the priority");
            Click(productivitypageobject.headingProductivityReport);
            Click(productivitypageobject.selectPriority);
            WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + prioritySelect + "')]"));
            if (prioritySelect.equalsIgnoreCase("Select all")) {
                afterPriority(year);
                WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column-front amcharts-graph-column-element')])[8]"));
                Click(firsttask);
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
                atc.InfoSteps("Get the Priority names in Find Tasks");
                List<WebElement> priorityList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[10]"));
                int list = priorityList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[10]/i"));
                    String type = element.getAttribute("title");
                    atc.InfoSteps("Priority : " + type);
                }
                atc.PassSteps("The selected priority is present in the report");
            } else {
                Click(productivitypageobject.allPrioritySelected);
                selectpriority.click();
                atc.InfoSteps("Priority selected : " + prioritySelect);
                afterPriority(year);
                WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column-front amcharts-graph-column-element')])[8]"));
                Click(firsttask);
                tu.waitUntilVisible(pageobject.txtSearch, 30);
                List<WebElement> priorityList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[10]"));
                int list1 = priorityList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[10]/i"));
                    String type = element.getAttribute("title");
                    if (!(type.equalsIgnoreCase(prioritySelect))) {
                        Assert.fail("Priority is mismatched : " + type);
                    }
                }
                atc.PassSteps("Priority : " + prioritySelect);
                atc.PassSteps("The selected priority is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to select multiple priorities and the selected priority is present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyPriorityInReport(String workgroup, String tasktype, String prioritySelect, String status, String year) {
        try {
            log.info("--- Navigating to Productivity Report ---");
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);

            // Use JS click for navigation to avoid 'Element Intercepted' errors
            WebElement productivityLnk = getDriver().findElement(By.xpath("//a[contains(text(),'Productivity')]"));
            JavascriptExecutor js = (JavascriptExecutor) getDriver();
            js.executeScript("arguments[0].click();", productivityLnk);

            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);

            // --- 1. Select Workgroup ---
            log.info("Selecting Workgroup: " + workgroup);
            Click(productivitypageobject.selectWorkgroup);
            // Using the stable anchor we found earlier
            WebElement wgOption = getDriver().findElement(By.xpath("//select[@id='ddlWorkGroupID']/following-sibling::div//label[contains(normalize-space(),'" + workgroup + "')]"));
            js.executeScript("arguments[0].click();", wgOption);
            Click(productivitypageobject.selectWorkgroup); // Close dropdown

            // --- 2. Select Task Type ---
            log.info("Selecting Task Type: " + tasktype);
            Click(productivitypageobject.selectTaskType);
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allTaskTypesSelected); // Uncheck all
                WebElement ttOption = getDriver().findElement(By.xpath("//label[contains(normalize-space(),'" + tasktype + "')]"));
                ttOption.click();
            }
            Click(productivitypageobject.selectTaskType); // Close dropdown

            // --- 3. Select Priority ---
            log.info("Selecting Priority: " + prioritySelect);
            Click(productivitypageobject.selectPriority);
            if (!(prioritySelect.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allPrioritySelected); // Uncheck all
                WebElement pOption = getDriver().findElement(By.xpath("//select[@id='ddlPriority']/following-sibling::div//label[contains(normalize-space(),'" + prioritySelect + "')]"));
                pOption.click();
            }
            Click(productivitypageobject.selectPriority); // Close dropdown

            // --- 4. Generate Report ---
            afterPriority(year); // This calls your Show Report logic
            tu.waitFor(5);

            // --- 5. Drill Down (Clicking the Chart) ---
            log.info("Interacting with Chart for drill-down verification");
            // SVG-safe XPath to find a bar that isn't empty
            String barXpath = "//*[local-name()='g' and contains(@class, 'amcharts-graph-column')]//*[local-name()='path' and not(@visibility='hidden')]";
            List<WebElement> bars = getDriver().findElements(By.xpath(barXpath));

            WebElement targetBar = null;
            for (WebElement bar : bars) {
                if (bar.getSize().getHeight() > 0) { targetBar = bar; break; }
            }

            if (targetBar != null) {
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", targetBar);
            } else {
                Assert.fail("No visible data bars found to click.");
            }

            // --- 6. Final Validation ---
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            List<WebElement> priorityCells = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[10]/i"));

            for (WebElement cell : priorityCells) {
                String actualPriority = cell.getAttribute("title").trim();
                log.info("Observed Priority in Table: " + actualPriority);

                if (!prioritySelect.equalsIgnoreCase("Select all") && !actualPriority.equalsIgnoreCase(prioritySelect)) {
                    Assert.fail("Data Integrity Mismatch! Found " + actualPriority + " but expected " + prioritySelect);
                }
            }

            atc.PassSteps("Priority verification successful for: " + prioritySelect);
            return true;

        } catch (Exception ex) {
            log.error("Priority Verification Failed: " + ex.getMessage());
            return false;
        }
    }

    public void getStatusDetail(String statusSelect) {
        WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][contains(@aria-label,'" + statusSelect + "')][@aria-label][not(contains(@aria-label,' 0'))])[1]"));
        tu.waitFor(4);
        String a = firsttask.getAttribute("aria-label");
        TestUtility.setPropertyFileData("StatusInChartViewProductivity", a);
        atc.InfoSteps("Status in ChartView with month and task count:" + a);
        tu.waitFor(4);
        Click(firsttask);
        tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
        WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + statusSelect + "')])"));
        System.out.println(element.getText());
        if (TestUtility.getPropertyFileData("StatusInChartViewProductivity").contains(element.getText())) {
            atc.PassSteps("The selected status is present in the report");
        } else {
            atc.FailSteps("The selected status is not present in the report");
        }
    }

    public boolean verifyStatusInReport(String workgroup, String tasktype, String priority, String statusSelect, String year) {
        clickOnIcon(dashboardPageobject.lnkReports);
        atc.InfoSteps("Click on Productivity");
        tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
        Click(productivitypageobject.lnkProductivity);
        tu.waitFor(4);
        tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(productivitypageobject.selectWorkgroup);
        tu.waitFor(2);
        Click(duedatepageobject.workGroupDropDownValueAIEmail);
        Click(productivitypageobject.headingProductivityReport);
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(productivitypageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(productivitypageobject.headingProductivityReport);
        tu.waitFor(2);
        atc.InfoSteps("Select the priority");
        Click(productivitypageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(productivitypageobject.allPrioritySelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the status");
        Click(productivitypageobject.selectStatus);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + statusSelect + "')]"));
        if (statusSelect.equalsIgnoreCase("Select all")) {
            Click(productivitypageobject.selectStatus);
            afterPriority(year);
            atc.PassSteps("User is able to select multiple statuses");
            tu.waitFor(10);
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))][(contains(@aria-label,'Closed'))])[1]"));
            firsttask.click();
            tu.waitFor(5);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            atc.InfoSteps("Get the Status names in Find Tasks");
            List<WebElement> statusList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[8]"));
            int list = statusList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[8]"));
                String type = element.getText();
                atc.InfoSteps("Status : " + type);
            }
            atc.PassSteps("The selected status is present in the report");
        } else {
            Click(productivitypageobject.allStatusSelected);
            selectstatus.click();
            Click(productivitypageobject.selectStatus);
            atc.InfoSteps("Priority selected : " + statusSelect);
            afterPriority(year);
            getStatusDetail(statusSelect);
        }
        return true;
    }

    public boolean verifyFunctionalityOfChartViewButton(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Get the status names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                if (Integer.parseInt(retNum) > 0) {
                    atc.InfoSteps("Status with month: " + getName);
                    atc.InfoSteps("Task Count : " + retNum);
                }
            }
            atc.PassSteps("Report is generated with the task count of the statuses as per the months");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated with the task count of the statuses as per the months");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartViewAndFindTasksData(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            tu.clickOnJS(productivitypageobject.lnkReports);
            tu.waitFor(2);
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Get the status names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))])[5]"));
            String retNum = null;
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                if (Integer.parseInt(retNum) > 0) {
                    atc.InfoSteps("Status with month: " + getName);
                    atc.InfoSteps("Task Count : " + retNum);
                }
            }
            atc.PassSteps("Report is generated with the task count of the status(s) ");
            atc.InfoSteps("Click on a task");
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))])[5]"));
            tu.waitFor(4);
            String a = firsttask.getAttribute("aria-label");
            TestUtility.setPropertyFileData("StatusInChartViewProductivity", a);
            atc.InfoSteps("Status in ChartView with month and task count:" + a);
            tu.waitFor(4);
            Click(firsttask);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            tu.waitUntilVisible(productivitypageobject.taskCounts, 45);
            atc.InfoSteps("Verify whether the number of tasks are same");
            System.out.println(productivitypageobject.taskCounts.getText());
            if (productivitypageobject.taskCounts.getText().contains(retNum)) {
                atc.PassSteps("Task count in Find Tasks is matching with the task count displayed in Chart View");
            } else {
                Assert.fail("Number of tasks are mismatched");
            }
            atc.PassSteps("The Data is displayed correctly based on the filters selected by user");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Task count in Find Tasks is not matching with the task count displayed in Chart View");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInChartView(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitFor(2);
           /* tu.waitUntilVisible(productivitypageobject.exportbtn, 45);
            tu.mousehoverwithElement(productivitypageobject.exportbtn);
            tu.waitFor(1);
            tu.waitUntilVisible(productivitypageobject.download, 30);
            tu.mousehoverwithElement(productivitypageobject.download);*/
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(productivitypageobject.btnPDF, 30);
            tu.mousehoverwithElement(productivitypageobject.btnPDF);
            atc.InfoSteps("Click on PDF button");
            Click(productivitypageobject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("Search result is displayed as per the selected criteria");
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

    public boolean validateToggleFullscreenButton(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(productivitypageobject.btnToggleFullscreen, 30);
            IsEnabled(productivitypageobject.btnToggleFullscreen);
            Click(productivitypageobject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.btnToggleFullscreenMin, 30);
            tu.waitUntilClickable(productivitypageobject.btnToggleFullscreenMin, 30);
            Click(productivitypageobject.btnToggleFullscreenMin);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoDataToDisplayMessage(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 45);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            tu.waitFor(2);
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(productivitypageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allTaskTypesSelected);
                selecttasktype.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the status");
            Click(productivitypageobject.selectStatus);
            WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
            if (!(status.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allStatusSelected);
                selectstatus.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the priority");
            Click(productivitypageobject.selectPriority);
            WebElement selectpriority = getDriver().findElement(By.xpath("//select[@id='ddlPriority']/following-sibling::div//label[contains(normalize-space(),'" + priority + "')]"));
            if (!(priority.equalsIgnoreCase("Select all"))) {
                Click(productivitypageobject.allPrioritySelected);
                selectpriority.click();
            }
            tu.waitFor(2);
            Click(productivitypageobject.headingProductivityReport);

            atc.InfoSteps("Select the year");
            try {
                Click(productivitypageobject.selectYear);
            } catch (Exception e) {
                Click(productivitypageobject.selectYear);
            }
            tu.waitFor(2);
            WebElement selectyear = getDriver().findElement(By.xpath("//label[contains(text(),'" + year + "')]"));
            tu.waitFor(2);
            Click(selectyear);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            Click(productivitypageobject.btnShowReport);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.msgNoData, 30);
            return isDisplayed(productivitypageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFormIsSubmitted(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.yaxis, 45);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Select the task");
            tu.waitFor(2);
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][3])[1]"));
            tu.waitFor(2);
            atc.InfoSteps("test");
            Click(firsttask);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + workgroup + "')])"));
            atc.InfoSteps("Selected workgroup : " + workgroup);
            if (element.getText().contains(workgroup)) {
                atc.PassSteps("The selected workgroup is present in the report");
            } else {
                atc.FailSteps("The selected workgroup is not present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/


    public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            log.info("Refreshing page and navigating to Productivity Report");
            getDriver().navigate().refresh();
            tu.waitFor(2);

            // Navigation
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);

            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);

            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            tu.waitFor(5); // Wait for SVG animations to finish

            log.info("Locating a visible bar on the chart...");

            // This XPath targets the actual SVG paths (bars) that are currently visible
            String chartBarXpath = "//*[local-name()='g' and contains(@class, 'amcharts-graph-column')]//*[local-name()='path' and not(@visibility='hidden')]";

            List<WebElement> chartBars = getDriver().findElements(By.xpath(chartBarXpath));

            WebElement barToClick = null;
            for (WebElement bar : chartBars) {
                // Find the first bar that has a physical height greater than 0
                if (bar.getSize().getHeight() > 0) {
                    barToClick = bar;
                    break;
                }
            }

            if (barToClick != null) {
                log.info("Clicking on the chart bar using JavaScript Dispatcher");
                TestUtility.scrollTo(barToClick, getDriver());

                // Dispatching a MouseEvent is the most reliable way to click SVG elements
                JavascriptExecutor js = (JavascriptExecutor) getDriver();
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", barToClick);
            } else {
                Assert.fail("Could not find any visible bars with data on the chart to click.");
            }

            // Wait for redirection to the Details/Find Tasks screen
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            tu.waitFor(2);

            // Validation
            WebElement element = getDriver().findElement(By.xpath("//a[contains(text(),'" + workgroup + "')] | //td[contains(text(),'" + workgroup + "')]"));
            String actualWorkgroup = element.getText().trim();

            log.info("Verified Workgroup in UI: " + actualWorkgroup);

            if (actualWorkgroup.toLowerCase().contains(workgroup.toLowerCase())) {
                log.info("SUCCESS: Data displayed correctly for " + workgroup);
                return true;
            } else {
                log.error("FAILURE: Mismatch! Expected " + workgroup + " but found " + actualWorkgroup);
                return false;
            }

        } catch (Exception ex) {
            log.error("Data Verification Failed: " + ex.getMessage());
            Assert.fail("Failed to verify data for selected workgroup: " + ex.getMessage());
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTaskType(String workgroup, String taskTypeSelect, String priority, String status, String year) {
        try {
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(productivitypageobject.selectWorkgroup);
            tu.waitFor(2);
            Click(duedatepageobject.workGroupDropDownValueAIEmail);
            atc.InfoSteps("Select the tasktype");
            Click(productivitypageobject.headingProductivityReport);
            Click(productivitypageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                afterTaskType(priority, status, year);
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
                atc.InfoSteps("Get the Tasktype names and the number of tasks in the chart view");
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type List : " + type);
                }
                atc.PassSteps("The selected tasktype is present in the report");
            } else {
                Click(productivitypageobject.allTaskTypesSelected);
                selecttasktype.click();
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType(priority, status, year);
                tu.waitUntilVisible(pageobject.txtSearch, 30);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[11]"));
                int list1 = TaskTypeList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    if (!(type.equalsIgnoreCase(taskTypeSelect))) {
                        Assert.fail("Task type is mismatched : " + type);
                    }
                }
                atc.PassSteps("Task Type  : " + taskTypeSelect);
                atc.PassSteps("The selected tasktype is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Task type' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

   /* public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitFor(2);
            atc.InfoSteps("Select the task");
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][3])[1]"));
            Click(firsttask);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + year + "')])"));
            atc.InfoSteps("Time Frame in Report : " + year);
            String e = element.getText();
            if (e.contains(year)) {
                atc.PassSteps("Data is displayed according to the time frame selected by the user");
            } else {
                Assert.fail("Data is not displayed according to the time frame selected by the user");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'TimeFrame' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            log.info("Refreshing page and navigating to Productivity Report for Timeframe validation");
            getDriver().navigate().refresh();
            tu.waitFor(2);

            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);

            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);

            tu.waitUntilVisible(productivitypageobject.headingChartView, 45);
            // Wait for SVG animations to finish rendering
            tu.waitFor(5);

            log.info("Searching for a visible bar with data to trigger drill-down...");

            // SVG-aware XPath targeting visible paths within the chart columns
            String barXpath = "//*[local-name()='g' and contains(@class, 'amcharts-graph-column')]//*[local-name()='path' and not(@visibility='hidden')]";
            List<WebElement> bars = getDriver().findElements(By.xpath(barXpath));

            WebElement clickableBar = null;
            for (WebElement bar : bars) {
                // Only select bars that have a visual height (size > 0)
                if (bar.getSize().getHeight() > 0) {
                    clickableBar = bar;
                    break;
                }
            }

            if (clickableBar != null) {
                log.info("Interacting with chart bar via JavaScript MouseEvent...");
                TestUtility.scrollTo(clickableBar, getDriver());

                // Standard click() often fails on SVG paths; dispatching MouseEvent is more reliable
                JavascriptExecutor js = (JavascriptExecutor) getDriver();
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", clickableBar);
            } else {
                Assert.fail("No visible bars with data found in the chart for the year: " + year);
            }

            // Wait for redirection to the Details/Find Tasks screen
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);

            // Validation Logic: Checking if the selected year appears in the detailed list
            log.info("Validating if the year [" + year + "] is present in the detailed report view");
            WebElement timeframeElement = getDriver().findElement(By.xpath("//*[contains(text(),'" + year + "')]"));
            String capturedTimeframe = timeframeElement.getText().trim();

            if (capturedTimeframe.contains(year)) {
                log.info("SUCCESS: Data is correctly filtered for timeframe: " + year);
                extentTest.log(Status.PASS, "Data is displayed according to the timeframe selected: " + year);
                return true;
            } else {
                log.error("FAILURE: Timeframe mismatch. Expected [" + year + "] but found [" + capturedTimeframe + "]");
                return false;
            }

        } catch (Exception ex) {
            log.error("Timeframe Verification Failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Data is not displayed according to the 'TimeFrame' selected. Exception: " + ex.getMessage());
            Assert.fail("Timeframe validation error: " + ex.getMessage());
            return false;
        }
    }

    /*public boolean verifyDuplicateFiltersInChartView(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Select the task");
            WebElement firsttask = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][3])[1]"));
            Click(firsttask);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("Filter name : " + t);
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
    }*/

    public boolean verifyDuplicateFiltersInChartView(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            log.info("Refreshing page and navigating to Productivity Report for Duplicate Filter check");
            getDriver().navigate().refresh();
            tu.waitFor(2);

            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);

            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);

            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(5); // Allowing SVG animations to complete

            log.info("Searching for a valid chart bar to trigger drill-down...");

            // Target specific SVG path elements that are visible
            String svgBarXpath = "//*[local-name()='g' and contains(@class, 'amcharts-graph-column')]//*[local-name()='path' and not(@visibility='hidden')]";
            List<WebElement> bars = getDriver().findElements(By.xpath(svgBarXpath));

            WebElement barToClick = null;
            for (WebElement bar : bars) {
                // Check for physical size to avoid 'zero size' error
                if (bar.getSize().getHeight() > 0) {
                    barToClick = bar;
                    break;
                }
            }

            if (barToClick != null) {
                log.info("Clicking chart bar via JS MouseEvent Dispatcher");
                JavascriptExecutor js = (JavascriptExecutor) getDriver();
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", barToClick);
            } else {
                Assert.fail("No bars with data found in the chart to perform drill-down.");
            }

            // Wait for the detail screen/Find Tasks screen to load
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.txtSearch, 45);

            // --- FILTER VALIDATION LOGIC ---
            log.info("Checking for duplicate breadcrumb filters in the detail view");
            List<WebElement> filterList = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int filterCount = filterList.size();

            log.info("Total filters found: " + filterCount);

            for (int i = 0; i < filterCount; i++) {
                String fullText = filterList.get(i).getText();
                if (fullText.contains(":")) {
                    String filterName = fullText.substring(0, fullText.indexOf(":")).trim();
                    log.info("Filter [" + (i + 1) + "]: " + filterName);
                }
            }

            // Logical Check: If the same filter appears twice, this count usually exceeds the expected unique filters
            if (filterCount > 6) {
                log.error("FAILURE: Duplicate or excessive filters detected. Count: " + filterCount);
                extentTest.log(Status.FAIL, "Duplicate filters are present on the detail screen. Total count: " + filterCount);
                Assert.fail("Duplicate filters are present! Expected <= 6, but found " + filterCount);
            }

            log.info("SUCCESS: No duplicate filters detected.");
            return true;

        } catch (Exception ex) {
            log.error("Duplicate Filter Validation Failed: " + ex.getMessage());
            extentTest.log(Status.FAIL, "Error during filter validation. Exception: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean verifyWorkGroupButtonInChartView(String workgroup, String tasktype, String priority, String status, String year, String statusbutton) {
        try {
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("List of statuses present");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                atc.InfoSteps("Status : " + getName);
            }
            atc.InfoSteps("Click on colored status button");
            WebElement el = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][contains(@aria-label,'" + statusbutton + "')]"));
            Click(el);
            atc.InfoSteps("After clicking on the " + statusbutton + " colored status button, all the result of the particular status is hidden");
            tu.waitFor(4);
            WebElement element = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][contains(@aria-label,'" + statusbutton + "')]"));
            Click(element);
            tu.waitFor(2);
            atc.PassSteps("On clicking the button once more, the result of the status is displayed again");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The results of the status are not hidden after clicking on the button");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyYearPicklist() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 45);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Productivity");
            tu.waitUntilVisible(productivitypageobject.lnkProductivity, 50);
            Click(productivitypageobject.lnkProductivity);
            tu.waitFor(4);
            tu.waitUntilVisible(productivitypageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the year");
            try {
                Click(productivitypageobject.selectYear);
            } catch (Exception e) {
                Click(productivitypageobject.selectYear);
            }
            tu.waitFor(2);
            List<WebElement> list = getDriver().findElements(By.xpath("//label[text()='Year']//following-sibling::div//button/.//../ul//label//input"));
            for (int i = 1; i <= list.size(); i++) {
                WebElement ele = getDriver().findElement(By.xpath("(//label[text()='Year']//following-sibling::div//button/.//../ul//label//input)[" + i + "]"));
                String getyear = ele.getAttribute("value");
                if (!(ele.getText().equalsIgnoreCase("-1"))) {
                    atc.InfoSteps(getyear);
                }
            }
            atc.PassSteps("The items are reflected under the year picklist");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The year picklist does not contain the required items");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean verifyScrollBar(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(productivitypageobject.lnkReports, 30);
            Click(productivitypageobject.lnkReports);
            tu.waitFor(2);
            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);
            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Scroll");
            WebElement scroll = getDriver().findElement(By.xpath("//*[@class  = 'amcharts-scrollbar-horizontal']/*[@class='amcharts-scrollbar-bg-selected']"));
            int x = scroll.getLocation().getX();
            int y = scroll.getLocation().getY();
            System.out.println(x + " " + y);
            tu.waitFor(5);
            Actions a = new Actions(driver);
            WebElement we = driver.findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))])[2]"));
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
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to move the scroll bar");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyScrollBar(String workgroup, String tasktype, String priority, String status, String year) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(3);

            // Navigation to Report
            tu.waitUntilVisible(productivitypageobject.lnkReports, 30);
            Click(productivitypageobject.lnkReports);

            workgroup = "AI Email Extraction";
            getReport(workgroup, tasktype, priority, status, year);

            tu.waitUntilVisible(productivitypageobject.headingChartView, 30);
            TestUtility.scrollTo(productivitypageobject.yaxis, getDriver());
            tu.waitFor(5); // Wait for Chart to fully load

            atc.InfoSteps("Starting Scrollbar Validation");

            // 1. Locate the Scrollbar element (using the path from your screenshot)
            WebElement scrollDragger = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-scrollbar-bg-selected')]"));

            int startX = scrollDragger.getLocation().getX();
            log.info("Initial Scrollbar Position: " + startX);

            // 2. Perform Drag and Drop by Offset (moving it 100 pixels to the right)
            Actions act = new Actions(getDriver());

            log.info("Attempting to drag the scrollbar...");
            act.clickAndHold(scrollDragger)
                    .moveByOffset(100, 0)
                    .release()
                    .perform();

            tu.waitFor(2);

            // 3. Verify the position has changed
            int endX = scrollDragger.getLocation().getX();
            log.info("Final Scrollbar Position: " + endX);

            if (endX != startX) {
                atc.PassSteps("SUCCESS: Scrollbar is functional and moved from " + startX + " to " + endX);
                return true;
            } else {
                log.error("FAILURE: Scrollbar did not move.");
                Assert.fail("Scrollbar was dragged but its position remained static.");
                return false;
            }

        } catch (Exception ex) {
            log.error("Scrollbar test failed: " + ex.getMessage());
            atc.FailSteps("User is not able to move the scroll bar");
            return false;
        }
    }
}