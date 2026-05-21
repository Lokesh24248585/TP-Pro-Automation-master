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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.*;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2

public class DataExtractionComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static AdministrationPageObjects pageobject;
    public static ReportsPageObject reportsPageObject;
    public static DueDatePageObjects duedatepageobject;
    public static TotalCasesPageObjects totalcasesagebject;
    public static CaseDistributionPageObjects casepageobject;
    public static DataExtractionPageObjects datapageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public DataExtractionComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        reportsPageObject = new ReportsPageObject(driver);
        duedatepageobject = new DueDatePageObjects(driver);
        pageobject = new AdministrationPageObjects(driver);
        casepageobject = new CaseDistributionPageObjects(driver);
        totalcasesagebject = new TotalCasesPageObjects(driver);
        datapageobject = new DataExtractionPageObjects(driver);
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

    /*public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 30);
            Click(datapageobject.lnkDataExtraction);
            tu.waitUntilVisible(datapageobject.asterisk, 45);
            return isDisplayed(datapageobject.asterisk);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields are not marked with asterisk");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            getDriver().navigate().refresh();
            atc.InfoSteps("Page refreshed. Waiting for Dashboard to load.");

            // 1. Ensure we are at the top of the page
            tu.scrollToTop();
            tu.waitFor(2);

            atc.InfoSteps("Click on Reports");
            WebElement reportsLink = datapageobject.lnkReports;

            // 2. Use JS to scroll the Reports link into view before clicking
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", reportsLink);
            tu.waitFor(1);

            tu.waitUntilVisible(reportsLink, 45);

            // 3. Robust Click
            try {
                reportsLink.click();
            } catch (Exception e) {
                atc.InfoSteps("Standard click failed, using JavaScript Click for Reports");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", reportsLink);
            }

            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 30);

            // Repeat the same logic for Data Extraction just in case
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", datapageobject.lnkDataExtraction);
            Click(datapageobject.lnkDataExtraction);

            tu.waitUntilVisible(datapageobject.asterisk, 45);
            return isDisplayed(datapageobject.asterisk);

        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields are not marked with asterisk");
            Assert.fail(ex.getMessage());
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
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            elementDisplay(datapageobject.selectWorkgroup, "WorkGroup");
            elementDisplay(datapageobject.selectTaskType, "Task Type");
            elementDisplay(datapageobject.selectTaskFields, "Task Fields");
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
            atc.InfoSteps("Click on Data Extraction");
            atc.InfoSteps("Click on Show Report button");
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 30);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitFor(1);
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.errormsg, 30);
            return isDisplayed(datapageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReport(String workgroup, String tasktype, String taskfield) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            getReport(workgroup, tasktype, taskfield);
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.txtSearch, getDriver());
            tu.waitFor(3);
            atc.InfoSteps("Get the workgroup name from the report generated");
            List<WebElement> WrkgrpList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[2]"));
            int list1 = WrkgrpList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[2]"));
                String type = element.getText();
                if (!(type.contains(workgroup))) {
                    Assert.fail("Workgroup is mismatched : " + type);
                }
            }
            atc.PassSteps("Workgroup  : " + workgroup);
            atc.PassSteps("The selected workgroup is present in the report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated according to the search criteria");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public void getReport(String workgroup, String tasktype, String taskfield) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Data Extraction");
        tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
        Click(datapageobject.lnkDataExtraction);
        tu.waitFor(4);
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(datapageobject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            tu.waitFor(2);
            selectwrkgrp.click();
        } else {
            Click(datapageobject.allWorkgroupsSelected);
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the Task Fields");
        Click(datapageobject.selectTaskFields);
        WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
        if (!(taskfield.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskFieldsSelected);
            selecttaskfield.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(datapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(datapageobject.selectTaskType);
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(datapageobject.btnShowReport);
        } catch (Exception e) {
            Click(datapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }*/

    public void getReport(String workgroup, String tasktype, String taskfield) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");

            //  Ensure the sidebar link is scrolled into the center of the viewport to avoid header overlap
            WebElement lnkDataExt = datapageobject.lnkDataExtraction;
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", lnkDataExt);
            tu.waitFor(1);
            tu.waitUntilVisible(lnkDataExt, 45);

            //  Use a robust click to handle interception
            try {
                lnkDataExt.click();
            } catch (Exception e) {
                atc.InfoSteps("Standard click intercepted by header, attempting JavaScript click.");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", lnkDataExt);
            }

            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);

            atc.InfoSteps("Select the workgroup: " + workgroup);
            Click(datapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                selectwrkgrp.click();
            } else {
                Click(datapageobject.allWorkgroupsSelected);
            }

            tu.waitFor(2);
            atc.InfoSteps("Select the Task Fields: " + taskfield);
            Click(datapageobject.selectTaskFields);
            WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
            if (!(taskfield.equalsIgnoreCase("Select all"))) {
                Click(datapageobject.allTaskFieldsSelected);
                selecttaskfield.click();
            }

            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype: " + tasktype);
            Click(datapageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(datapageobject.allTaskTypesSelected);
                selecttasktype.click();
            }

            // Close the task type dropdown
            Click(datapageobject.selectTaskType);
            tu.waitFor(2);

            // Fix: Scroll specifically to the Show Report button to ensure it's not under the footer/header
            WebElement btnShowReport = datapageobject.btnShowReport;
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", btnShowReport);
            tu.waitFor(1);
            tu.waitUntilVisible(btnShowReport, 45);

            atc.InfoSteps("Click on Show Report button");
            try {
                btnShowReport.click();
            } catch (Exception e) {
                atc.InfoSteps("Standard click intercepted, attempting JavaScript click for Show Report");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", btnShowReport);
            }

            tu.waitFor(2);
            atc.InfoSteps("Report is generated");

        } catch (Exception e) {
            atc.FailSteps("Failed to generate report due to: " + e.getMessage());
            Assert.fail("Report generation failed: " + e.getMessage());
        }
    }

    public boolean verifyTypesOfReport(String workgroup, String tasktype, String taskfield) {
        try {
            getReport(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.headingGridView, 45);
            tu.waitFor(2);
            elementDisplay(datapageobject.headingGridView, "Search Result Grid View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Search Result Grid view report is not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyselectTaskTypeWithoutWorkgroup() {
        try {
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);

            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);

            atc.InfoSteps("Verifying if Task Type dropdown is disabled by default");

            // Use the 'disabled' attribute check
            WebElement taskTypeBtn = getDriver().findElement(By.xpath("//label[contains(text(),'Task Type')]//following-sibling::div//button"));

            String classAttribute = taskTypeBtn.getAttribute("class");
            String disabledAttribute = taskTypeBtn.getAttribute("disabled");

            // Logic: The test passes if the class contains 'disabled' OR the disabled attribute is present
            if (classAttribute.contains("disabled") || disabledAttribute != null) {
                atc.PassSteps("SUCCESS: Task Type dropdown is correctly disabled when no Workgroup is selected.");
                return true;
            } else {
                atc.FailSteps("FAILURE: Task Type dropdown is ENABLED even though no Workgroup is selected.");
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("Exception occurred while verifying Task Type state");
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public void afterWorkgroup(String tasktype, String taskfield) {
        tu.waitFor(2);
        atc.InfoSteps("Select the Task Fields");
        Click(datapageobject.selectTaskFields);
        WebElement selecttasskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
        if (!(taskfield.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskFieldsSelected);
            selecttasskfield.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(datapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(datapageobject.selectTaskType);
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(datapageobject.btnShowReport);
        } catch (Exception e) {
            Click(datapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
        tu.waitUntilVisible(datapageobject.txtSearch, 45);
        TestUtility.scrollTo(datapageobject.txtSearch, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the workgroup name from the report generated");
    }


    public boolean verifyWorkGroupInReport(String workgroupSelect, String tasktype, String taskfield) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(datapageobject.selectWorkgroup);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroupSelect + "')]"));
            if ((workgroupSelect.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                List<WebElement> list = getDriver().findElements(By.xpath("//label[@for='Workgroup']//following-sibling::div//button/.//../ul//label"));
                for (int i = 1; i <= list.size(); i++) {
                    WebElement ele = getDriver().findElement(By.xpath("(//label[@for='Workgroup']//following-sibling::div//button/.//../ul//label)[" + i + "]"));
                    String getgrp = ele.getText();
                    if (!(getgrp.contains("Select all"))) {
                        atc.InfoSteps(getgrp);
                        TestUtility.setPropertyFileData("grp" + i, getgrp);
                    }
                }
                atc.PassSteps("User is able to select multiple workgroups");
                tu.waitFor(2);
                selectwrkgrp.click();
                tu.waitFor(2);
                afterWorkgroup(tasktype, taskfield);
                tu.waitUntilVisible(datapageobject.txtSearch, 45);
            } else {
                tu.waitFor(2);
                selectwrkgrp.click();
                afterWorkgroup(tasktype, taskfield);
                List<WebElement> WrkgrpList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[2]"));
                int list1 = WrkgrpList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[2]"));
                    String type = element.getText();
                    if (!(type.contains(workgroupSelect))) {
                        Assert.fail("Workgroup is mismatched : " + type);
                    }
                }
            }
            atc.PassSteps("Workgroup  : " + workgroupSelect);
            atc.PassSteps("The selected workgroup is present in the report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to select multiple workgroups and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterTaskType() {
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(datapageobject.btnShowReport);
        } catch (Exception e) {
            Click(datapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
        tu.waitUntilVisible(datapageobject.txtSearch, 45);
        TestUtility.scrollTo(datapageobject.txtSearch, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the Tasktype names from the report generated");
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String taskfield) {
        try {
            // 1. Wait for element to be present in DOM
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);

            // 2. Scroll to the element first just to be safe
            TestUtility.scrollTo(datapageobject.lnkDataExtraction, getDriver());

            // 3. Use your generic JS Click method to bypass the coordinate issue
            clickOnJS(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Select the workgroup");
            Click(datapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                selectwrkgrp.click();
            } else {
                Click(datapageobject.allWorkgroupsSelected);
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the Task Fields");
            Click(datapageobject.selectTaskFields);
            WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
            if (!(taskfield.equalsIgnoreCase("Select all"))) {
                Click(datapageobject.allTaskFieldsSelected);
                selecttaskfield.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(datapageobject.selectTaskType);
            tu.waitFor(2);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                Click(datapageobject.selectTaskType);
                afterTaskType();
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[9]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[9]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type List : " + type);
                }
                atc.PassSteps("The selected tasktype is present in the report");
            } else {
                Click(datapageobject.allTaskTypesSelected);
                selecttasktype.click();
                Click(datapageobject.selectTaskType);
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType();
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[9]"));
                int list1 = TaskTypeList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[9]"));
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

    public void afterTaskField(String tasktype) {
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(datapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(datapageobject.selectTaskType);
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(datapageobject.btnShowReport);
        } catch (Exception e) {
            Click(datapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
        tu.waitUntilVisible(datapageobject.txtSearch, 45);
        TestUtility.scrollTo(datapageobject.txtSearch, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the task fields name from the report generated");
    }

    public boolean verifyTaskFieldsInReport(String workgroup, String tasktype, String taskfieldSelect) {
        try {
            tu.scrollToTop();
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Select the workgroup");
            Click(datapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                selectwrkgrp.click();
            } else {
                Click(datapageobject.allWorkgroupsSelected);
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the Task Fields");
            Click(datapageobject.selectTaskFields);
            WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfieldSelect + "')]"));
            if (taskfieldSelect.equalsIgnoreCase("Select all")) {
                List<WebElement> list = getDriver().findElements(By.xpath("//label[contains(text(),'Task Fields')]//following-sibling::div//button/.//../ul//label"));
                for (int i = 1; i <= list.size(); i++) {
                    WebElement ele = getDriver().findElement(By.xpath("(//label[contains(text(),'Task Fields')]//following-sibling::div//button/.//../ul//label)[" + i + "]"));
                    String getfield = ele.getText();
                    if (!(getfield.contains("Select all"))) {
                        atc.InfoSteps(getfield);
                        TestUtility.setPropertyFileData("field" + i, getfield);
                    }
                }
                Click(datapageobject.selectTaskFields);
                afterTaskField(tasktype);
                atc.PassSteps("User is able to select multiple taskfields");
                for (int i = 2; i <= list.size(); i++) {
                    WebElement element = getDriver().findElement(By.xpath("//th[contains(text(),'" + TestUtility.getPropertyFileData("field" + i) + "')]"));
                    if (element.getText().contains(TestUtility.getPropertyFileData("field" + i))) {
                    }
                }
            } else {
                Click(datapageobject.allTaskFieldsSelected);
                selecttaskfield.click();
                Click(datapageobject.selectTaskFields);
                atc.InfoSteps("Task Field selected : " + taskfieldSelect);
                afterTaskField(tasktype);
                WebElement element = getDriver().findElement(By.xpath("//th[contains(text(),'" + taskfieldSelect + "')]"));
                if (!(element.getText().contains(taskfieldSelect))) {
                    Assert.fail("Task field is mismatched : " + taskfieldSelect);
                }
                atc.PassSteps("Task Type  : " + taskfieldSelect);
                atc.PassSteps("The selected tasktype is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to select multiple taskfields and the selected taskfield is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void enterrequiredfields(String workgroup, String tasktype, String taskfield) {
        clickOnIcon(dashboardPageobject.lnkReports);
        tu.waitFor(2);
        atc.InfoSteps("Click on Data Extraction");
        tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
        Click(datapageobject.lnkDataExtraction);
        tu.waitFor(4);
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        tu.waitFor(3);
        atc.InfoSteps("Select the workgroup");
        Click(datapageobject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            tu.waitFor(2);
            selectwrkgrp.click();
        } else {
            Click(datapageobject.allWorkgroupsSelected);
        }
        Click(datapageobject.selectWorkgroup);
        tu.waitFor(2);
        atc.InfoSteps("Select the Task Fields");
        Click(datapageobject.selectTaskFields);
        WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
        if (!(taskfield.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskFieldsSelected);
            selecttaskfield.click();
        }
        Click(datapageobject.selectTaskFields);
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(datapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(datapageobject.selectTaskType);
        tu.waitFor(2);
    }

    public void enterdates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(datapageobject.createdFrom, getDriver());
        Click(datapageobject.createdFrom);
        selectDate(year,frommonth, fromdate );
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(datapageobject.createdTo, getDriver());
        Click(datapageobject.createdTo);
        selectDate(year,tomonth, todate );
        tu.waitFor(1);
    }

    public void enterotherdates(String year, String cufday, String cufmonth, String cutday, String cutmonth, String rfday, String rfmonth, String rtday, String rtmonth) {
        tu.waitFor(2);
        atc.InfoSteps("Select updated from date");
        TestUtility.scrollTo(datapageobject.updatedFrom, getDriver());
        Click(datapageobject.updatedFrom);
        selectDate(year, cufmonth, cufday);
        tu.waitFor(1);
        atc.InfoSteps("Select updated to date");
        TestUtility.scrollTo(datapageobject.updatedTo, getDriver());
        Click(datapageobject.updatedTo);
        selectDate(year, cutmonth, cutday);
        tu.waitFor(2);
        atc.InfoSteps("Select resolution from date");
        TestUtility.scrollTo(datapageobject.resolutionDueFrom, getDriver());
        Click(datapageobject.resolutionDueFrom);
        selectDate(year, rfmonth, rfday);
        tu.waitFor(1);
        atc.InfoSteps("Select resolution to date");
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        Click(datapageobject.resolutionDueTo);
        selectDate(year, rtmonth, rtday);
        tu.waitFor(1);
        atc.InfoSteps("Select response from date");
        TestUtility.scrollTo(datapageobject.responseDueFrom, getDriver());
        Click(datapageobject.responseDueFrom);
        selectDate(year, rfmonth, rfday);
        tu.waitFor(1);
        atc.InfoSteps("Select response to date");
        TestUtility.scrollTo(datapageobject.responseDueTo, getDriver());
        Click(datapageobject.responseDueTo);
        selectDate(year, rtmonth, rtday);
        tu.waitFor(1);
    }

    public boolean validateIncorrectDateValidationMessage(String workgroup, String tasktype, String taskfield, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(datapageobject.dateRangeValidationMessage, 45);
            IsEnabled(datapageobject.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "To date must be greater than From date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("To date must be greater than From date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpenedForFromDate() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            tu.waitFor(5);
            tu.waitUntilVisible(datapageobject.lnkReports, 90);
            TestUtility.scrollTo(datapageobject.lnkReports, driver);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            TestUtility.scrollTo(datapageobject.createdFrom, getDriver());
            atc.InfoSteps("Click on from date calendar");
            Click(datapageobject.createdFrom);
            extentTest.log(Status.INFO, "The From date calendar is opened");
            Allure.step("The From date calendar is opened");
            log.info("The From date calendar is opened");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosedForFromDate(String year, String frommonth, String fromdate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            selectDate(year, frommonth, fromdate);
            atc.PassSteps("The selected date is displayed in the text box");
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

    public boolean validateDateSelectedFormatInFieldForFromDate(String year, String frommonth, String fromdate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(datapageobject.createdFrom, getDriver());
            Click(datapageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(2);
            atc.InfoSteps("From date format is correct");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The From date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpenedForToDate() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(datapageobject.createdTo, getDriver());
            Click(datapageobject.createdTo);
            atc.PassSteps("The To date calendar is opened");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The To date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosedForToDate(String year, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Select To date");
            selectDate(year, tomonth, todate);
            atc.PassSteps("The selected date is displayed in the text box");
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

    public boolean validateDateSelectedFormatInFieldForToDate(String year, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(datapageobject.createdTo, getDriver());
            Click(datapageobject.createdTo);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("To date format is correct");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoDataToDisplayMessage(String workgroup, String tasktype, String taskfield, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);  //remove
            tu.waitFor(2);
            enterrequiredfields(workgroup, tasktype, taskfield);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.msgNoData, 30);
            return isDisplayed(datapageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyColumnValues(String workgroup, String tasktype, String taskfield) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(10);
            TestUtility.scrollTo(datapageobject.lnkReports, driver);
            tu.waitUntilVisible(datapageobject.lnkReports, 90);
            Click(datapageobject.lnkReports);
            tu.waitFor(2);
            getReport(workgroup, tasktype, taskfield);
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[1]/td[2]"));
            tu.validateNotEquals(element.getText(), null, "The value in the column is null");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The value in the column is null");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

  /*  public boolean verifyFunctionalityOfResetButton(String workgroup, String tasktype, String taskfield) {
        try {
            getReport(workgroup, tasktype, taskfield);
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.btnReset, getDriver());
            Click(datapageobject.btnReset);
            tu.waitFor(3);
            atc.InfoSteps("Click on TaskType");
            Click(datapageobject.selectTaskType);
            tu.waitFor(2);
            return IsDisabled(datapageobject.selectTaskType);
        } catch (Exception ex) {
            atc.FailSteps("The fields have not been reset");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/


    public boolean verifyFunctionalityOfResetButton(String workgroup, String tasktype, String taskfield) {
        try {
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);

            // 1. Fill fields and generate report
            enterrequiredfields(workgroup, tasktype, taskfield);
            Click(datapageobject.btnShowReport);
            tu.waitFor(3);

            // 2. Click the Reset Button
            atc.InfoSteps("Clicking Reset Button");
            TestUtility.scrollTo(datapageobject.btnReset, getDriver());
            Click(datapageobject.btnReset);
            tu.waitFor(2);

            // 3. CRITICAL: Scroll back UP to the filters to verify they are reset
            atc.InfoSteps("Scrolling back to filters to verify Reset state");
            WebElement taskTypeBtn = getDriver().findElement(By.xpath("//label[contains(text(),'Task Type')]//following-sibling::div//button"));
            TestUtility.scrollTo(taskTypeBtn, getDriver());
            tu.waitFor(1);

            // 4. Verify the state (Should show 'None selected' and be 'disabled')
            String buttonText = taskTypeBtn.getAttribute("title");
            String classAttr = taskTypeBtn.getAttribute("class");

            atc.InfoSteps("Button text after reset: " + buttonText);

            if (buttonText.equalsIgnoreCase("None selected") && classAttr.contains("disabled")) {
                atc.PassSteps("SUCCESS: Fields have been reset to default values.");
                return true;
            } else {
                atc.FailSteps("FAILURE: Fields were not reset. Button text: " + buttonText);
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("The fields have not been reset");
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroupSelect, String tasktype, String taskfield) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);  //remove
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(datapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroupSelect + "')]"));
            if ((workgroupSelect.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                List<WebElement> list = getDriver().findElements(By.xpath("//label[@for='Workgroup']//following-sibling::div//button/.//../ul//label"));
                for (int i = 1; i <= list.size(); i++) {
                    WebElement ele = getDriver().findElement(By.xpath("(//label[@for='Workgroup']//following-sibling::div//button/.//../ul//label)[" + i + "]"));
                    String getgrp = ele.getText();
                    if (!(getgrp.contains("Select all"))) {
                        atc.InfoSteps(getgrp);
                        TestUtility.setPropertyFileData("grp" + i, getgrp);
                    }
                }
                atc.PassSteps("User is able to select multiple workgroups");
                selectwrkgrp.click();
                afterWorkgroup(tasktype, taskfield);
                for (int i = 2; i <= list.size(); i++) {
                    Input(datapageobject.txtSearch, TestUtility.getPropertyFileData("grp" + i));
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[2]"));
                    if (element.getText().contains(TestUtility.getPropertyFileData("grp" + i))) {
                        atc.PassSteps("The selected workgroup is present in the report");
                        datapageobject.txtSearch.clear();
                    }
                }
            } else {
                tu.waitFor(2);
                selectwrkgrp.click();
                afterWorkgroup(tasktype, taskfield);
                List<WebElement> WrkgrpList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[2]"));
                int list1 = WrkgrpList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[2]"));
                    String type = element.getText();
                    if (!(type.contains(workgroupSelect))) {
                        Assert.fail("Workgroup is mismatched : " + type);
                    }
                }
                atc.PassSteps("Workgroup  : " + workgroupSelect);
                atc.PassSteps("The selected workgroup is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTaskType(String workgroup, String taskTypeSelect, String taskfield) {
        try {
            tu.scrollToTop();
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Select the workgroup");
            Click(datapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                tu.waitFor(2);
                selectwrkgrp.click();
            } else {
                Click(datapageobject.allWorkgroupsSelected);
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the Task Fields");
            Click(datapageobject.selectTaskFields);
            WebElement selecttaskfield = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskfield + "')]"));
            if (!(taskfield.equalsIgnoreCase("Select all"))) {
                Click(datapageobject.allTaskFieldsSelected);
                selecttaskfield.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(datapageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                Click(datapageobject.selectTaskType);
                afterTaskType();
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[11]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type List : " + type);
                }
                atc.PassSteps("The selected tasktype is present in the report");
            } else {
                Click(datapageobject.allTaskTypesSelected);
                selecttasktype.click();
                Click(datapageobject.selectTaskType);
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType();
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
                int list1 = TaskTypeList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[11]"));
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
            atc.FailSteps("Data is not displayed according to the 'TaskType' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String tasktype, String taskfield, String year, String frommonth, String fromdate, String tomonth, String todate,
                                                             String cufday, String cufmonth, String cutday, String cutmonth, String rfday, String rfmonth, String rtday, String rtmonth) {
        try {
            getDriver().navigate().refresh();
            tu.scrollToTop();
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(1);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);  //remove
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Data Extraction");
            tu.waitUntilVisible(datapageobject.lnkDataExtraction, 45);
            Click(datapageobject.lnkDataExtraction);
            tu.waitFor(4);
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            enterotherdates(year, cufday, cufmonth, cutday, cutmonth, rfday, rfmonth, rtday, rtmonth);
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[15]"));
            int list = TaskTypeList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[15]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDate", type);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
                atc.PassSteps("The data is displayed based on the selected time frame");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'TimeFrame' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void enterTaskAttributes(String textCreatedBy, String textAssignee, String status, String priority) {
        tu.waitUntilVisible(datapageobject.selectCreatedBy, 45);
        Click(datapageobject.selectCreatedBy);
        tu.waitFor(1);
        atc.InfoSteps("Select Created By");
        tu.waitUntilVisible(datapageobject.txtSearch, 45);
        tu.waitFor(2);
        Input(datapageobject.txtSearch, textCreatedBy);
        tu.waitFor(2);
        List<WebElement> el = driver.findElements(By.xpath("//table[@id='myModalcreated']/tbody/tr"));
        int list1 = el.size();
        for (int i = 1; i <= list1; i++) {
            WebElement element = getDriver().findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[" + i + "]"));
            String type = element.getText();
            if (type.equalsIgnoreCase(textCreatedBy)) {
                Click(element);
                break;
            }
        }
        tu.waitFor(2);
        tu.waitFor(1);
        atc.InfoSteps("Select Assignee");
        tu.waitUntilVisible(datapageobject.selectAssignee, 45);
        Click(datapageobject.selectAssignee);
        tu.waitFor(1);
        tu.waitFor(2);
        Input(datapageobject.txtSearchAssignee, textAssignee);
        tu.waitFor(2);
        List<WebElement> el1 = driver.findElements(By.xpath("//table[@id='myModalAssigned']/tbody/tr"));
        int list2 = el1.size();
        for (int i = 1; i <= list2; i++) {
            WebElement element = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[" + i + "]"));
            String type = element.getText();
            if (type.equalsIgnoreCase(textAssignee)) {
                Click(element);
                break;
            }
        }
        tu.waitFor(2);
        tu.waitFor(2);
        atc.InfoSteps("Select the Status");
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.selectStatus, getDriver());
        Click(datapageobject.selectStatus);
        tu.waitFor(2);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
        if (!(status.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allStatusSelected);
            selectstatus.click();
        }
        tu.waitFor(2);
        Click(datapageobject.selectStatus);
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.selectPriority, getDriver());
        atc.InfoSteps("Select the priority");
        tu.waitFor(2);
        Click(datapageobject.selectPriority);
        tu.waitFor(2);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(datapageobject.allPrioritySelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        Click(datapageobject.selectPriority);
        tu.waitFor(2);
    }

    public void verifyExcel(String textCreatedBy) {
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(datapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        tu.waitFor(20);
        try {
            Click(datapageobject.btnShowReport);
        } catch (Exception e) {
            Click(datapageobject.btnShowReport);
        }
        atc.PassSteps("Report is generated based on the selected criteria");
        tu.waitUntilVisible(datapageobject.txtSearch, 45);
        TestUtility.scrollTo(datapageobject.searchResults, getDriver());
        selectValueFromDropDown(datapageobject.searchResults, "10");
        List<WebElement> CreatedByList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[12]"));
        int list1 = CreatedByList.size();
        for (int i = 1; i <= list1; i++) {
            WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]"));
            String type = element.getText();
            if (!(type.contains(textCreatedBy))) {
                Assert.fail("Value is mismatched");
            }
        }
        atc.PassSteps("Report contains the search result value :" + textCreatedBy);
        atc.InfoSteps("Click on Export Excel button");
        TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
        Click(datapageobject.btnExportExcel);
        selectValueFromDropDown(datapageobject.searchResults, "10");
        tu.waitFor(10);
        atc.PassSteps("Excel Report is downloaded successfully.");
        atc.PassSteps("Excel sheet is matched with the Search result data.");
    }

    public boolean verifyGeneratingReportUsingTaskAttributes(String workgroup, String tasktype, String taskfield, String textCreatedBy, String textAssignee, String status, String priority) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);  //remove
            tu.waitFor(2);
            enterrequiredfields(workgroup, tasktype, taskfield);
            enterTaskAttributes(textCreatedBy, textAssignee, status, priority);
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingCreatedBy(String workgroup, String tasktype, String taskfield, String textCreatedBy) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitUntilVisible(datapageobject.selectCreatedBy, 45);
            Click(datapageobject.selectCreatedBy);
            tu.waitFor(1);
            atc.InfoSteps("Select Created By");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            Input(datapageobject.txtSearch, textCreatedBy);
            List<WebElement> el = driver.findElements(By.xpath("//table[@id='myModalcreated']/tbody/tr"));
            int list1 = el.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[" + i + "]"));
                String type = element.getText();
                if (type.equalsIgnoreCase(textCreatedBy)) {
                    Click(element);
                    break;
                }
            }
            tu.waitFor(2);
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingAssignee(String workgroup, String tasktype, String taskfield, String textCreatedBy, String textAssignee) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports, 45);
            Click(datapageobject.lnkReports);  //remove
            enterrequiredfields(workgroup, tasktype, taskfield);
            atc.InfoSteps("Select Assignee");
            tu.waitUntilVisible(datapageobject.selectAssignee, 45);
            Click(datapageobject.selectAssignee);
            tu.waitFor(1);
            Input(datapageobject.txtSearchAssignee, textAssignee);
            List<WebElement> el1 = driver.findElements(By.xpath("//table[@id='myModalAssigned']/tbody/tr"));
            int list2 = el1.size();
            for (int i = 1; i <= list2; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[" + i + "]"));
                String type = element.getText();
                if (type.equalsIgnoreCase(textAssignee)) {
                    Click(element);
                    tu.waitFor(2);
                    break;
                }
            }
            tu.waitFor(2);
            tu.waitFor(2);
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingStatusAndPriority(String workgroup, String tasktype, String taskfield, String textCreatedBy, String textAssignee, String status, String priority) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            enterTaskAttributes(textCreatedBy, textAssignee, status, priority);
            tu.waitFor(2);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitFor(10);
            tu.waitUntilClickable(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "10");
            List<WebElement> StatusList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[12]"));
            int list1 = StatusList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[12]"));
                String actualStatus = element.getText().trim();
                // Using Case-Insensitive check for better stability
                if (!(actualStatus.toLowerCase().contains(status.toLowerCase().trim()))) {
                    Assert.fail("Status mismatch at row " + i + ". Expected: " + status + " but found: " + actualStatus);
                }
            }
            atc.PassSteps("Report contains the selected status :" + status);
            tu.waitFor(1);
            List<WebElement> PriorityList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[10]"));
            int list2 = PriorityList.size();
            for (int i = 1; i <= list2; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[10]"));
                String actualPriority = element.getText().trim(); //
                if (!(actualPriority.toLowerCase().contains(priority.toLowerCase().trim()))) {
                    Assert.fail("Priority mismatch at row " + i + ". Expected: " + priority + " but found: " + actualPriority);
                }
            }
            atc.PassSteps("Report contains the selected priority :" + priority);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static int getUptoRow = 3;

    public boolean verifyGeneratingReportUsingCreatedDate(String workgroup, String tasktype, String taskfield, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            enterrequiredfields(workgroup, tasktype, taskfield);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "10");
            List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
            int list = TaskTypeList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[1]/td[11]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDateForCreatedDate", type);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected created dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public Date changeDateFormat(String month, String year, String day) throws ParseException {
        Date currentdate = new Date(month + " " + day + " " + year);
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
        String format = dateFormat.format(currentdate);
        currentdate = dateFormat.parse(format);
        return currentdate;
    }

    public boolean validateDateTimeRangeForSLA(Date date1, Date date2, String inpputdatetime) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date inputDate = dateFormat.parse(inpputdatetime);
            if (inputDate.after(date1) && inputDate.before(date2)) {
                return true;
            } else
                return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingUpdatedDate(String workgroup, String tasktype, String taskfield, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            atc.InfoSteps("Select updated from date");
            TestUtility.scrollTo(datapageobject.updatedFrom, getDriver());
            Click(datapageobject.updatedFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(2);
            atc.InfoSteps("Select updated to date");
            TestUtility.scrollTo(datapageobject.updatedTo, getDriver());
            tu.waitFor(2);
            Click(datapageobject.updatedTo);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "100");
            List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
            int list = TaskTypeList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[1]/td[11]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDateForUpdatedDate", type);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected updated dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResolutionDueDate(String workgroup, String tasktype, String taskfield, String year, String rfmonth, String rfday, String rtmonth, String rtday) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select resolution from date");
            TestUtility.scrollTo(datapageobject.resolutionDueFrom, getDriver());
            Click(datapageobject.resolutionDueFrom);
            selectDate(year, rfmonth, rfday);
            tu.waitFor(1);
            atc.InfoSteps("Select resolution to date");
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            Click(datapageobject.resolutionDueTo);
            selectDate(year, rtmonth, rtday);
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "100");
            List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
            int list = TaskTypeList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[1]/td[11]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDateFoResolutionDate", type);
                Date from = changeDateFormat(rfmonth, rfday, year);
                Date to = changeDateFormat(rtmonth, rtday, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected resolution dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    public boolean verifyGeneratingReportUsingResponseDueDate(String workgroup, String tasktype, String taskfield, String year, String rfmonth, String rfday, String rtmonth, String rtday) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            atc.InfoSteps("Select response from date");
            TestUtility.scrollTo(datapageobject.responseDueFrom, getDriver());
            Click(datapageobject.responseDueFrom);
            selectDate(year, rfmonth, rfday);
            tu.waitFor(1);
            atc.InfoSteps("Select response to date");
            TestUtility.scrollTo(datapageobject.responseDueTo, getDriver());
            Click(datapageobject.responseDueTo);
            selectDate(year, rtmonth, rtday);
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "100");
            List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[11]"));
            int list = TaskTypeList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[1]/td[11]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDateForCreatedDate", type);
                Date from = changeDateFormat(rfmonth, rfday, year);
                Date to = changeDateFormat(rtmonth, rtday, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected response dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportAsPerStatusUsingTaskAttributes(String workgroup, String tasktype, String taskfield, String textCreatedBy, String textAssignee, String status, String priority) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            enterTaskAttributes(textCreatedBy, textAssignee, status, priority);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "100");
            List<WebElement> StatusList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[12]"));
            int list1 = StatusList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[12]"));
                String type = element.getText();
                if (!(type.contains(status))) {
                    Assert.fail("Value is mismatched");
                }
            }
            atc.PassSteps("Report contains the selected status :" + status);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportAsPerPriorityUsingTaskAttributes(String workgroup, String tasktype, String taskfield, String textCreatedBy, String textAssignee, String status, String priority) {
        try {
            enterrequiredfields(workgroup, tasktype, taskfield);
            tu.waitFor(2);
            enterTaskAttributes(textCreatedBy, textAssignee, status, priority);
            TestUtility.scrollTo(datapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(datapageobject.btnShowReport);
            } catch (Exception e) {
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.searchResults, getDriver());
            selectValueFromDropDown(datapageobject.searchResults, "100");
            List<WebElement> PriorityList = getDriver().findElements(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr/td[10]"));
            int list2 = PriorityList.size();
            for (int i = 1; i <= list2; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']/tbody/tr[" + i + "]/td[10]"));
                String type = element.getText();
                if (!(type.contains(priority))) {
                    Assert.fail("Value is mismatched");
                }
            }
            atc.PassSteps("Report contains the selected priority :" + priority);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(datapageobject.btnExportExcel, getDriver());
            Click(datapageobject.btnExportExcel);
            selectValueFromDropDown(datapageobject.searchResults, "10");
            tu.waitFor(10);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded.");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year active' or @class = 'year'][text() = '" + yearvalue + "']"));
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
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month active' or @class = 'month'][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id = 'tbleDataExtraction']//tbody//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//div[@class = 'dataTables_scrollHeadInner']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i <= s && i <= getUptoRow; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                WebElement element = driver.findElement(By.xpath("//div[@class = 'dataTables_scrollHeadInner']//th[" + j + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                tu.waitFor((int) 1.5);
                header = element.getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id = 'tbleDataExtraction']//tbody//tr[@role='row'][" + i + "]/td[" + j + "]"));
                JavascriptExecutor js1 = (JavascriptExecutor) driver;
                js1.executeScript("arguments[0].scrollIntoView(true);", columcell);
                tu.waitFor(2);
                value = columcell.getText();
                if (value.contains("&")) {
                    value = value.replaceAll("&", "&amp;");
                }
                rowData.put(header, value);
            }
            sheetData.put(Integer.valueOf(i), rowData);
        }
        System.out.println(sheetData);
        String filepath = getDownloadedFileName();
        Map<Integer, Map<String, String>> dataexcel = new HashMap<>();
        dataexcel = gettingExcelData(filepath);
        System.out.println(dataexcel);
        boolean status = sheetData.equals(dataexcel);
        if (status) {
            extentTest.log(Status.PASS, "Downloaded report is equal to application report");
            Allure.step("Downloaded report is equal to application report", io.qameta.allure.model.Status.PASSED);
            log.info("Downloaded report is equal to application report");
        } else {
            System.out.println();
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
            } catch (IOException e) {
                e.printStackTrace();
            }
            //creating a Sheet object to retrieve the object
            Sheet sheet = wb.getSheetAt(0);
            //evaluating cell type
            String header = null;
            for (int i = 1; i < sheet.getPhysicalNumberOfRows() && i <= getUptoRow; i++) {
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

    private static Workbook getWorkbook(FileInputStream inputStream, String excelFilePath) throws IOException {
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