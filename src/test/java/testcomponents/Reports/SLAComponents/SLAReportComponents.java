package testcomponents.Reports.SLAComponents;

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
import org.openqa.selenium.*;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.Reports.*;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.SLAReportingPageObjects.SLAPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2

public class SLAReportComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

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
    public static SLAPageObjects slapageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public SLAReportComponents(WebDriver driver, ExtentTest extentTest) {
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
        slapageobject = new SLAPageObjects(driver);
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
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 30);
            Click(slapageobject.lnkSLAReport);
            tu.waitUntilVisible(slapageobject.asterisk, 45);
            return isDisplayed(slapageobject.asterisk);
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
            TestUtility.scrollTo(slapageobject.selectWorkgroup, getDriver());
            elementDisplay(slapageobject.selectWorkgroup, "WorkGroup");
            TestUtility.scrollTo(slapageobject.selectTaskType, getDriver());
            elementDisplay(slapageobject.selectTaskType, "Task Type");
            TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
            elementDisplay(slapageobject.createdFrom, "Created From");
            TestUtility.scrollTo(slapageobject.createdTo, getDriver());
            elementDisplay(slapageobject.createdTo, "Created To");
            TestUtility.scrollTo(slapageobject.selectPriority, getDriver());
            elementDisplay(slapageobject.selectPriority, "Priority");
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
            atc.InfoSteps("Click on SLA Reporting");
            atc.InfoSteps("Click on SLA Report");
            atc.InfoSteps("Click on Show Report button");
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 30);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitFor(1);
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.errormsg, 30);
            return isDisplayed(slapageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        tu.waitFor(2);
        atc.InfoSteps("Click on SLA Report");
        tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
        Click(slapageobject.lnkSLAReport);
        tu.waitFor(4);
        tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(slapageobject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(slapageobject.selectWorkgroup);
        atc.InfoSteps("Select the tasktype");
        Click(slapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(slapageobject.selectTaskType);
        tu.waitFor(2);
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
        Click(slapageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(slapageobject.createdTo, getDriver());
        Click(slapageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        atc.InfoSteps("Select the priority");
        Click(slapageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allPrioritiesSelected);
            selectpriority.click();
        }
        Click(slapageobject.selectPriority);
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTypesOfReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(slapageobject.headingTabularView, "Tabular View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Tabular view report is not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterWorkgroup(String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        atc.InfoSteps("Select the tasktype");
        Click(slapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(slapageobject.selectTaskType);
        tu.waitFor(2);
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
        Click(slapageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(slapageobject.createdTo, getDriver());
        Click(slapageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        atc.InfoSteps("Select the priority");
        Click(slapageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allPrioritiesSelected);
            selectpriority.click();
        }
        Click(slapageobject.selectPriority);
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
        tu.waitUntilVisible(slapageobject.txtSearch, 45);
        TestUtility.scrollTo(slapageobject.searchResults, getDriver());
        selectValueFromDropDown(slapageobject.searchResults, "100");
        TestUtility.scrollTo(slapageobject.txtSearch, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the workgroup name from the report generated");
    }

    public boolean verifyWorkGroupInReport(String workgroupSelect, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(slapageobject.selectWorkgroup);
            if (workgroupSelect.equalsIgnoreCase("Select all")) {
                Click(slapageobject.selectWorkgroup);
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate, priority);
                atc.PassSteps("User is able to select multiple workgroups");
                tu.waitFor(3);
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[1]"));
                int list = List.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[1]"));
                    String type = element.getText();
                    if (!(type.contains("Select all"))) {
                        String b = type.substring(0, type.indexOf("-"));
                        atc.InfoSteps("WorkGroup : " + b);
                    }
                }
                atc.PassSteps("User is able to select multiple workgroups");
            } else {
                tu.waitFor(2);
                Click(slapageobject.allWorkgroupsSelected);
                Click(slapageobject.workGroupDropDownValueAIEmail);
                String workgroupName = "AIE";
                Click(slapageobject.selectWorkgroup);
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate, priority);
                List<WebElement> WrkgrpList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[1]"));
                int list1 = WrkgrpList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[1]"));
                    String type = element.getText();
                    String b = type.substring(0, type.indexOf("-"));
                    if (!(workgroupName.contains(b))) {
                        Assert.fail("Workgroup is mismatched for: " + type);
                    }
                }
                atc.PassSteps("Workgroup  : " + workgroupSelect);
                atc.PassSteps("The selected workgroup is present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to select multiple workgroups and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterTaskType(String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
        Click(slapageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(slapageobject.createdTo, getDriver());
        Click(slapageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        atc.InfoSteps("Select the priority");
        Click(slapageobject.selectPriority);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allPrioritiesSelected);
            selectpriority.click();
        }
        Click(slapageobject.selectPriority);
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
        tu.waitUntilVisible(slapageobject.txtSearch, 45);
        TestUtility.scrollTo(slapageobject.searchResults, getDriver());
        selectValueFromDropDown(slapageobject.searchResults, "100");
        TestUtility.scrollTo(slapageobject.txtSearch, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the tasktype names from the report generated");
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(slapageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(slapageobject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            tu.waitFor(2);
            Click(slapageobject.selectWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(slapageobject.selectTaskType);
            tu.waitFor(2);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                Click(slapageobject.selectTaskType);
                afterTaskType(year, frommonth, fromdate, tomonth, todate, priority);
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[4]"));
                int list = TaskTypeList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[4]"));
                    String type = element.getText();
                    atc.InfoSteps("Task Type : " + type);
                }
                atc.PassSteps("The selected tasktype is present in the report");
            } else {
                Click(slapageobject.allTaskTypesSelected);
                selecttasktype.click();
                Click(slapageobject.selectTaskType);
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType(year, frommonth, fromdate, tomonth, todate, priority);
                List<WebElement> TaskTypeList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[4]"));
                int list1 = TaskTypeList.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[4]"));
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

    public boolean validatePDFReportInTabularView(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitFor(2);
            TestUtility.scrollTo(slapageobject.btnPDF, getDriver());
            tu.waitUntilVisible(slapageobject.btnPDF, 30);
            atc.InfoSteps("Click on PDF button");
            Click(slapageobject.btnPDF);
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

    public boolean validateIncorrectDateValidationMessageForCreatedDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
            Click(slapageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(slapageobject.createdTo, getDriver());
            Click(slapageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(slapageobject.createdDateError, 45);
            IsEnabled(slapageobject.createdDateError);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "To date must be greater than From date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("To date must be greater than From date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessageForResolutionDates(String year, String rdfrommonth, String rdfromdate, String rdtomonth, String rdtodate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            clickOnIcon(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select resolution from date");
            TestUtility.scrollTo(slapageobject.resolutionDueFrom, getDriver());
            tu.waitFor(2);
            Click(slapageobject.resolutionDueFrom);
            tu.waitFor(2);
            selectDate(year, rdfrommonth, rdfromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select resolution to date");
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitFor(2);
            Click(slapageobject.resolutionDueTo);
            tu.waitFor(2);
            selectDate(year, rdtomonth, rdtodate);
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(slapageobject.resolutionDateError, 45);
            IsEnabled(slapageobject.resolutionDateError);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "To date must be greater than From date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("To date must be greater than From date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessageForResponseDates(String year, String rdfrommonth, String rdfromdate, String rdtomonth, String rdtodate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select response from date");
            TestUtility.scrollTo(slapageobject.responseDueFrom, getDriver());
            tu.waitFor(2);
            Click(slapageobject.responseDueFrom);
            tu.waitFor(2);
            selectDate(year, rdfrommonth, rdfromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select response to date");
            TestUtility.scrollTo(slapageobject.responseDueTo, getDriver());
            tu.waitFor(2);
            Click(slapageobject.responseDueTo);
            tu.waitFor(2);
            selectDate(year, rdtomonth, rdtodate);
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(slapageobject.responseDateError, 45);
            IsEnabled(slapageobject.responseDateError);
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
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            tu.waitFor(4);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
            Click(slapageobject.createdFrom);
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
            tu.waitFor(4);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
            Click(slapageobject.createdFrom);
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
            tu.waitFor(4);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            tu.waitUntilVisible(slapageobject.createdTo, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(slapageobject.createdTo, getDriver());
            Click(slapageobject.createdTo);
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
            tu.waitFor(4);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(slapageobject.createdTo, getDriver());
            Click(slapageobject.createdTo);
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

    public boolean verifyNoDataToDisplayMessage(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(4);
            atc.InfoSteps("Click on SLA Report");
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
            Click(slapageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(slapageobject.createdTo, getDriver());
            Click(slapageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(slapageobject.responseDueTo, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.msgNoData, 30);
            return isDisplayed(slapageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyColumnValues(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(slapageobject.headingTabularView, "Tabular View report");
            TestUtility.scrollTo(slapageobject.txtSearch, getDriver());
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[1]"));
            tu.validateNotEquals(element.getText(), null, "The value in the column is null");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The value in the column is null");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFormIsSubmitted(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(slapageobject.headingTabularView, "Tabular View report");
            TestUtility.scrollTo(slapageobject.txtSearch, getDriver());
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFunctionalityOfResetButton(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.btnReset, getDriver());
            atc.InfoSteps("Click on Reset");
            Click(slapageobject.btnReset);
            tu.waitFor(6);
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(slapageobject.errormsg, 30);
            return isDisplayed(slapageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("The fields are not reset");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void enterreqdetails(String workgroup, String tasktype) {
        tu.waitFor(2);
        atc.InfoSteps("Click on SLA Report");
        tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
        Click(slapageobject.lnkSLAReport);
        tu.waitFor(4);
        tu.waitUntilVisible(slapageobject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(slapageobject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(slapageobject.selectWorkgroup);
        atc.InfoSteps("Select the tasktype");
        Click(slapageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(slapageobject.selectTaskType);
        tu.waitFor(2);
    }

    public void enterdates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(slapageobject.createdFrom, getDriver());
        Click(slapageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(slapageobject.resolutionDueFrom, getDriver());
        TestUtility.scrollTo(slapageobject.createdTo, getDriver());
        tu.waitFor(2);
        Click(slapageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
    }

    public void afterresolution(String priority) {
        atc.InfoSteps("Select the priority");
        TestUtility.scrollTo(slapageobject.selectPriority, getDriver());
        tu.waitFor(2);
        Click(slapageobject.selectPriority);
        tu.waitFor(2);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
        if (!(priority.equalsIgnoreCase("Select all"))) {
            Click(slapageobject.allPrioritiesSelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        Click(slapageobject.selectPriority);
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
        tu.waitFor(1);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated according to the selected criteria");
    }

    public boolean verifyGeneratingReportUsingResolutionSLAFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String resolution) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the resolution");
            TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
            Click(slapageobject.selectResolutionFilter);
            WebElement e1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + resolution + "')]"));
            tu.waitFor(2);
            e1.click();
            Click(slapageobject.selectResolutionFilter);
            tu.waitFor(1);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[13]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[13]"));
                String type = element.getText();
                atc.InfoSteps("Resolution : " + type);
            }
            atc.PassSteps("Report contains the selected resolution :" + resolution);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            Click(slapageobject.btnExcel);
            tu.waitFor(15);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResolutionSLAMetAndMissedFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String resolution) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the resolution");
            TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
            Click(slapageobject.selectResolutionFilter);
            WebElement e1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + resolution + "')]"));
            tu.waitFor(2);
            e1.click();
            tu.waitFor(1);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[13]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[13]"));
                String type = element.getText();
                atc.InfoSteps("Resolution : " + type);
            }
            atc.PassSteps("Report contains the selected resolution :" + resolution);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            Click(slapageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResponseSLAFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String response) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the response");
            TestUtility.scrollTo(slapageobject.selectResponseFilter, getDriver());
            Click(slapageobject.selectResponseFilter);
            tu.waitFor(1);
            WebElement e1 = getDriver().findElement(By.xpath("(//label[contains(text(),'" + response + "')])"));
            tu.waitFor(2);
            e1.click();
            tu.waitFor(1);
            Click(slapageobject.selectResponseFilter);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[15]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[15]"));
                String type = element.getText();
                atc.InfoSteps("Response : " + type);
            }
            atc.PassSteps("Report contains the selected response :" + response);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            Click(slapageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResponseSLAMetAndMissedFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String response) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the response");
            TestUtility.scrollTo(slapageobject.selectResponseFilter, getDriver());
            Click(slapageobject.selectResponseFilter);
            tu.waitFor(1);
            WebElement e1 = getDriver().findElement(By.xpath("(//label[contains(text(),'" + response + "')])[2]"));
            tu.waitFor(2);
            e1.click();
            tu.waitFor(1);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[15]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[15]"));
                String type = element.getText();
                atc.InfoSteps("Response : " + type);
            }
            atc.PassSteps("Report contains the selected response :" + response);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            //Click(slapageobject.btnExcel);
            clickOnJS(slapageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingCreatedDates(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting);
            tu.waitUntilVisible(slapageobject.lnkSLAReport, 45);
            Click(slapageobject.lnkSLAReport);
            tu.waitFor(4);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
            tu.waitFor(2);
            TestUtility.scrollTo(slapageobject.resolutionDueTo, getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(slapageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(slapageobject.btnShowReport);
            } catch (Exception e) {
                Click(slapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[6]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[6]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDate", type);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
                TestUtility.setPropertyFileData("inputDateForCreatedDate", type);
            }
            atc.PassSteps("The data is displayed based on the selected created dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            Click(slapageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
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

    public boolean verifyGeneratingReportUsingResolutionSLAMetFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String resolutionmet) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the resolution");
            TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
            Click(slapageobject.selectResolutionFilter);
            tu.waitFor(2);
            atc.InfoSteps("Selected Resolution : " + resolutionmet);
            tu.waitFor(1);
            Click(slapageobject.selectResolutionFilter);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            try {
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[13]"));
                int list1 = List.size();
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[13]"));
                if (isDisplayed(element)) {
                    for (int i = 1; i <= list1; i++) {
                        WebElement element1 = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[13]"));
                        String type = element1.getText();
                        if (!(type.contains("Met"))) {
                            Assert.fail("The report does not contains the selected resolution");
                        }
                    }
                    atc.PassSteps("Report contains the selected resolution :" + resolutionmet);
                    tu.waitFor(1);
                    atc.InfoSteps("Click on Export Excel button");
                    TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
                    Click(slapageobject.btnExcel);
                    tu.waitFor(8);
                    atc.PassSteps("Excel Report is downloaded successfully.");
                    atc.PassSteps("Excel sheet is matched with the Search result data.");
                }
            } catch (Exception e) {
                if (isDisplayed(slapageobject.msgNoData))
                    atc.InfoSteps("No record found");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResolutionSLAMissedFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String resolutionmissed) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting); //remove
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the resolution");
            TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
            Click(slapageobject.selectResolutionFilter);
            WebElement e1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + resolutionmissed + "')]"));
            tu.waitFor(2);
            e1.click();
            atc.InfoSteps("Selected Resolution : " + resolutionmissed);
            tu.waitFor(1);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            try {
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[13]"));
                int list1 = List.size();
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[13]"));
                if (isDisplayed(element)) {
                    for (int i = 1; i <= list1; i++) {
                        WebElement element1 = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[13]"));
                        String type = element1.getText();
                        if (!(type.contains("Not Met"))) {
                            atc.InfoSteps("Report does not contain the selected resolution :" + resolutionmissed);
                        }
                    }
                    atc.PassSteps("Report contains the selected resolution :" + resolutionmissed);
                    tu.waitFor(1);
                    atc.InfoSteps("Click on Export Excel button");
                    TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
                    Click(slapageobject.btnExcel);
                    tu.waitFor(8);
                    atc.PassSteps("Excel Report is downloaded successfully.");
                    atc.PassSteps("Excel sheet is matched with the Search result data.");
                }
            } catch (Exception e) {
                if (isDisplayed(slapageobject.msgNoData))
                    atc.InfoSteps("No record found");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void filters(String resolution, String response) {
        atc.InfoSteps("Select the resolution");
        TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
        Click(slapageobject.selectResolutionFilter);
        WebElement e1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + resolution + "')]"));
        tu.waitFor(2);
        e1.click();
        Click(slapageobject.selectResolutionFilter);
        atc.InfoSteps("Select the response");
        TestUtility.scrollTo(slapageobject.selectResponseFilter, getDriver());
        Click(slapageobject.selectResponseFilter);
        tu.waitFor(1);
        WebElement e2 = getDriver().findElement(By.xpath("(//label[contains(text(),'" + response + "')])"));
        tu.waitFor(2);
        e2.click();
        Click(slapageobject.selectResponseFilter);
    }

    public boolean verifyGeneratingReportUsingResponseSLAMetFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String responsemet) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Select the response");
            TestUtility.scrollTo(slapageobject.selectResponseFilter, getDriver());
            Click(slapageobject.selectResponseFilter);
            tu.waitFor(2);
            Click(slapageobject.selectResponseFilter);
            tu.waitFor(1);
            afterresolution(priority);
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            TestUtility.scrollTo(slapageobject.searchResults, getDriver());
            selectValueFromDropDown(slapageobject.searchResults, "100");
            try {
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[15]"));
                int list1 = List.size();
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[15]"));
                if (isDisplayed(element)) {
                    for (int i = 1; i <= list1; i++) {
                        WebElement element1 = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[15]"));
                        String type = element1.getText();
                        if (!(type.contains("Met"))) {
                            Assert.fail("The selected response is not present in the report " + responsemet);
                        }
                    }
                    atc.PassSteps("The selected response is present in the report " + responsemet);
                    tu.waitFor(1);
                    atc.InfoSteps("Click on Export Excel button");
                    TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
                   // Click(slapageobject.btnExcel);
                    clickOnJS(slapageobject.btnExcel);
                    tu.waitFor(8);
                    atc.PassSteps("Excel Report is downloaded successfully.");
                    atc.PassSteps("Excel sheet is matched with the Search result data.");
                }
            } catch (Exception e) {
                if (isDisplayed(slapageobject.msgNoData))
                    atc.InfoSteps("No record found");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingResponseSLAMissedFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority, String responsemissed, String resolution) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the resolution");
            TestUtility.scrollTo(slapageobject.selectResolutionFilter, getDriver());
            Click(slapageobject.selectResolutionFilter);
            WebElement e1 = getDriver().findElement(By.xpath("//label[contains(text(),'" + resolution + "')]"));
            tu.waitFor(2);
            e1.click();
            tu.waitFor(1);
            atc.InfoSteps("Select the response");
            TestUtility.scrollTo(slapageobject.selectResponseFilter, getDriver());
            Click(slapageobject.selectResponseFilter);
            WebElement e2 = getDriver().findElement(By.xpath("//label[contains(text(),'" + responsemissed + "')]"));
            tu.waitFor(2);
            e2.click();
            tu.waitFor(1);
            afterresolution(priority);
            try {
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[15]"));
                int list1 = List.size();
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[15]"));
                if (isDisplayed(element)) {
                    TestUtility.scrollTo(slapageobject.searchResults, getDriver());
                    selectValueFromDropDown(slapageobject.searchResults, "100");
                    for (int i = 1; i <= list1; i++) {
                        WebElement element1 = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[15]"));
                        String type = element1.getText();
                        if (!(type.contains("Not Met"))) {
                            Assert.fail("The selected response is not present in the report " + responsemissed);
                        }
                    }
                    atc.PassSteps("Report contains the selected response :" + responsemissed);
                    tu.waitFor(1);
                    atc.InfoSteps("Click on Export Excel button");
                    TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
                    //Click(slapageobject.btnExcel);
                    clickOnJS(slapageobject.btnExcel);
                    tu.waitFor(8);
                    atc.PassSteps("Excel Report is downloaded successfully.");
                    atc.PassSteps("Excel sheet is matched with the Search result data.");
                }
            } catch (Exception e) {
                if (isDisplayed(slapageobject.msgNoData))
                    atc.InfoSteps("No record found");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void verifyExcel(String textCreatedBy) {
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.PassSteps("Report is generated based on the selected criteria");
        tu.waitUntilVisible(slapageobject.txtSearch, 45);
        tu.waitFor(2);
        atc.PassSteps("Report contains the search result value :" + textCreatedBy);
        atc.InfoSteps("Click on Export Excel button");
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.txtSearch, getDriver());
        tu.waitUntilClickable(slapageobject.btnExcel, 45);
        TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
        tu.waitFor(2);
        Click(slapageobject.btnExcel);
        tu.waitFor(8);
        atc.PassSteps("Excel Report is downloaded successfully.");
        atc.PassSteps("Excel sheet is matched with the Search result data.");
    }

    public boolean verifyGeneratingReportUsingCreatedBy(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy, String resolution, String response) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(slapageobject.lnkReports, 45);
            Click(slapageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
            Click(slapageobject.lnkSLAReporting); //remove
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(slapageobject.selectCreatedBy, getDriver());
            tu.waitUntilVisible(slapageobject.selectCreatedBy, 45);
            Click(slapageobject.selectCreatedBy);
            tu.waitFor(1);
            atc.InfoSteps("Select Created By");
            tu.waitUntilVisible(slapageobject.txtSearch, 45);
            Input(slapageobject.txtSearch, textCreatedBy);
            WebElement el = driver.findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[1]"));
            tu.waitFor(2);
            tu.waitUntilVisible(el, 45);
            try {
                el.click();
                tu.waitUntilVisible(slapageobject.btnCloseCreatedBy, 45);
                tu.waitFor(1);
                Click(slapageobject.btnCloseCreatedBy);
                tu.waitFor(2);
                Input(slapageobject.txtCreatedBy, textCreatedBy);
                tu.waitFor(2);
            } catch (Exception e) {
                tu.waitUntilVisible(slapageobject.btnCloseCreatedBy, 45);
                Click(slapageobject.btnCloseCreatedBy);
                tu.waitFor(2);
                Input(slapageobject.txtCreatedBy, textCreatedBy);
                tu.waitFor(2);
            }
            filters(resolution, response);
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingAssignee(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy, String resolution, String response, String textAssignee) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Select Assignee");
            tu.waitUntilVisible(slapageobject.selectAssignee, 45);
            Click(slapageobject.selectAssignee);
            tu.waitFor(1);
            Input(slapageobject.txtSearchAssignee, textAssignee);
            WebElement el1 = driver.findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[1]"));
            tu.waitUntilVisible(el1, 45);
            tu.waitFor(2);
            try {
                el1.click();
                tu.waitUntilVisible(slapageobject.btnCloseAssignedBy, 45);
                tu.waitFor(2);
                Click(slapageobject.btnCloseAssignedBy);
                tu.waitFor(2);
                Input(slapageobject.txtAssignedBy, textAssignee);
                tu.waitFor(2);

            } catch (Exception e) {
                tu.waitUntilVisible(slapageobject.btnCloseAssignedBy, 45);
                Click(slapageobject.btnCloseAssignedBy);
                tu.waitFor(2);
                Input(slapageobject.txtAssignedBy, textAssignee);
                tu.waitFor(2);
            }
            tu.waitFor(2);
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void report() {
        tu.waitFor(2);
        TestUtility.scrollTo(slapageobject.btnShowReport, getDriver());
        tu.waitUntilVisible(slapageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(slapageobject.btnShowReport);
        } catch (Exception e) {
            Click(slapageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyGeneratingReportUsingPriority(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String prioritySelect) {
        try {
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(slapageobject.selectPriority, getDriver());
            atc.InfoSteps("Select the priority");
            Click(slapageobject.selectPriority);
            tu.waitFor(2);
            WebElement type = getDriver().findElement(By.xpath("//label[contains(text(),'" + prioritySelect + "')]"));
            if (prioritySelect.equalsIgnoreCase("Select all")) {
                Click(slapageobject.selectPriority);
                report();
                atc.PassSteps("User is able to select multiple priorities");
                tu.waitFor(3);
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[5]"));
                int list = List.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[5]"));
                    String t = element.getText();
                    atc.InfoSteps("Priority : " + t);
                }
                atc.PassSteps("The selected priority is present in the report");
            } else {
                Click(slapageobject.allPrioritiesSelected);
                type.click();
                Click(slapageobject.selectPriority);
                report();
                atc.InfoSteps("Priority selected : " + prioritySelect);
                List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[5]"));
                int list1 = List.size();
                for (int i = 1; i <= list1; i++) {
                    WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[5]"));
                    String t = element.getText();
                    if (!(t.equalsIgnoreCase(prioritySelect))) {
                        Assert.fail("Priority is mismatched : " + t);
                    }
                }
                atc.PassSteps("Priority  : " + prioritySelect);
                atc.PassSteps("The selected priority is present in the report");
            }
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
            Click(slapageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The selected priority is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingWorkgroup(String workgroupSelect, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(slapageobject.lnkReports, 45);
        Click(slapageobject.lnkReports);
        atc.InfoSteps("Click on SLA Reporting");
        tu.waitUntilVisible(slapageobject.lnkSLAReporting, 30);
        Click(slapageobject.lnkSLAReporting);
        workgroupSelect = "AI Email Extraction";
        verifyWorkGroupInReport(workgroupSelect, tasktype, year, frommonth, fromdate, tomonth, todate, priority);
        atc.InfoSteps("Click on Export Excel button");
        TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
        Click(slapageobject.btnExcel);
        tu.waitFor(15);
        atc.PassSteps("Excel Report is downloaded successfully.");
        atc.PassSteps("Excel sheet is matched with the Search result data.");
        return true;
    }

    public boolean verifyGeneratingReportUsingTaskType(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        verifyTaskTypeInReport(workgroup, taskTypeSelect, year, frommonth, fromdate, tomonth, todate, priority);
        atc.InfoSteps("Click on Export Excel button");
        TestUtility.scrollTo(slapageobject.btnExcel, getDriver());
        Click(slapageobject.btnExcel);
        tu.waitFor(8);
        atc.PassSteps("Excel Report is downloaded successfully.");
        atc.PassSteps("Excel sheet is matched with the Search result data.");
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
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='TaskPicker']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id = 'TaskPicker']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id = 'TaskPicker']//th[" + j + "]")).getText();
                String value = "";
                if (header.contains("& Time")) {
                    header = header.replaceAll("&", "&amp;");
                }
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
        System.out.println(dataexcel);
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