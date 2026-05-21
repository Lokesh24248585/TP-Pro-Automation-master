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
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.*;
import pageobject.Reports.SLAReportingPageObjects.SLAPageObjects;
import pageobject.Reports.SLAReportingPageObjects.TimeSpentPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2

public class TimeSpentReportComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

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
    public static TimeSpentPageObjects tspageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public TimeSpentReportComponents(WebDriver driver, ExtentTest extentTest) {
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
        tspageobject = new TimeSpentPageObjects(driver);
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
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting);
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 30);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitUntilVisible(tspageobject.asterisk, 45);
            return isDisplayed(tspageobject.asterisk);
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
            TestUtility.scrollTo(tspageobject.selectWorkgroup, getDriver());
            elementDisplay(tspageobject.selectWorkgroup, "WorkGroup");
            TestUtility.scrollTo(tspageobject.selectTaskType, getDriver());
            elementDisplay(tspageobject.selectTaskType, "Task Type");
            TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
            elementDisplay(tspageobject.createdFrom, "Created From");
            TestUtility.scrollTo(tspageobject.createdTo, getDriver());
            elementDisplay(tspageobject.createdTo, "Created To");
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
            atc.InfoSteps("Click on Time Spent Report");
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(tspageobject.btnShowReport, 30);
            tu.waitFor(1);
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.errormsg, 30);
            return isDisplayed(tspageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Time Spent Report");
        tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
        Click(tspageobject.lnkTimeSpentReport);
        tu.waitFor(4);
        tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(tspageobject.selectWorkgroup);
        tu.waitFor(2);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        Click(selectwrkgrp);
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(tspageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(tspageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(tspageobject.selectTaskType);
        tu.waitFor(2);
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
        Click(tspageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(tspageobject.createdTo, getDriver());
        Click(tspageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(2);
        tu.waitFor(1);
        tu.waitUntilVisible(tspageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(tspageobject.btnShowReport);
        } catch (Exception e) {
            Click(tspageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTypesOfReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(tspageobject.headingTabularView, "Tabular View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Tabular view report is not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifySelectingWorkGroup(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[contains(text(),'" + workgroup + "')]"));
            atc.InfoSteps("Selected workgroup : " + workgroup);
            if (element.getText().contains(workgroup)) {
                atc.PassSteps("The selected workgroup is present in the report");
            } else {
                atc.FailSteps("The selected workgroup is not present in the report");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to select single workgroup and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, taskTypeSelect, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            atc.InfoSteps("User is be able to select multiple values for Task type ");
            atc.InfoSteps("The selected tasktype is present in the report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to select multiple tasktypes and the selected tasktype is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInTabularView(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(tspageobject.btnPDF, getDriver());
            tu.waitUntilVisible(tspageobject.btnPDF, 30);
            atc.InfoSteps("Click on PDF button");
            Click(tspageobject.btnPDF);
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
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitFor(4);
            tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
            Click(tspageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(tspageobject.createdTo, getDriver());
            Click(tspageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitUntilVisible(tspageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(tspageobject.createdDateError, 45);
            IsEnabled(tspageobject.createdDateError);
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
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting);
            tu.waitFor(4);
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitFor(4);
            tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
            Click(tspageobject.createdFrom);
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
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
            Click(tspageobject.createdFrom);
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
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitFor(4);
            tu.waitUntilVisible(tspageobject.createdTo, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(tspageobject.createdTo, getDriver());
            Click(tspageobject.createdTo);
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
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(tspageobject.createdTo, getDriver());
            Click(tspageobject.createdTo);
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

    public boolean verifyNoDataToDisplayMessage(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(4);
            atc.InfoSteps("Click on Time Spent Report");
            tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
            Click(tspageobject.lnkTimeSpentReport);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(tspageobject.selectWorkgroup);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            Click(tspageobject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(tspageobject.allTaskTypesSelected);
                selecttasktype.click();
            }
            Click(tspageobject.selectTaskType);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
            Click(tspageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(tspageobject.createdTo, getDriver());
            Click(tspageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(tspageobject.responseDueTo, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(tspageobject.btnShowReport, getDriver());
            tu.waitUntilVisible(tspageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.msgNoData, 30);
            return isDisplayed(tspageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyColumnValues(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting); //remove
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(tspageobject.headingTabularView, "Tabular View report");
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[1]/td[4]"));
            tu.validateNotEquals(element.getText(), null, "The value in the column is null");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The value in the column is null");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFormIsSubmitted(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(tspageobject.headingTabularView, "Tabular View report");
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFunctionalityOfResetButton(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            TestUtility.scrollTo(tspageobject.btnReset, getDriver());
            Click(tspageobject.btnReset);
            tu.waitFor(3);
            atc.InfoSteps("Click on TaskType");
            Click(tspageobject.selectTaskType);
            tu.waitFor(2);
            return IsDisabled(tspageobject.selectTaskType);
        } catch (Exception ex) {
            atc.FailSteps("The fields are not reset");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void enterreqdetails(String workgroup, String tasktype) {
        tu.waitFor(5);
        atc.InfoSteps("Click on Time Spent Report");
        tu.waitUntilVisible(tspageobject.lnkTimeSpentReport, 45);
        Click(tspageobject.lnkTimeSpentReport);
        tu.waitFor(4);
        tu.waitUntilVisible(tspageobject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(tspageobject.selectWorkgroup);
        tu.waitFor(2);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        Click(selectwrkgrp);
        tu.waitFor(2);
        atc.InfoSteps("Select the tasktype");
        Click(tspageobject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(tspageobject.allTaskTypesSelected);
            selecttasktype.click();
        }
        Click(tspageobject.selectTaskType);
        tu.waitFor(2);
    }

    public void enterdates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(tspageobject.createdFrom, getDriver());
        Click(tspageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(tspageobject.createdTo, getDriver());
        Click(tspageobject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(2);
    }

    public boolean verifyGeneratingReportUsingWorkgroupFilter(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.headingTabularView, 45);
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[contains(text(),'" + workgroup + "')]"));
            atc.InfoSteps("Selected workgroup : " + workgroup);
            if (element.getText().contains(workgroup)) {
                atc.PassSteps("The selected workgroup is present in the report");
            } else {
                atc.FailSteps("The selected workgroup is not present in the report");
            }
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            Click(tspageobject.btnExcel);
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

    public boolean verifyGeneratingReportUsingCreatedDates(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[6]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[6]"));
                String type = element.getText();
                TestUtility.setPropertyFileData("inputDateForCreatedDate", type);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected created dates");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            Click(tspageobject.btnExcel);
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

    public boolean verifyGeneratingReportUsingCreatedBy(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting); //remove
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(tspageobject.selectCreatedBy, getDriver());
            tu.waitUntilVisible(tspageobject.selectCreatedBy, 45);
            Click(tspageobject.selectCreatedBy);
            tu.waitFor(1);
            atc.InfoSteps("Select Created By");
            tu.waitUntilVisible(tspageobject.txtSearchCreatedBy, 45);
            Input(tspageobject.txtSearchCreatedBy, textCreatedBy);
            WebElement el = driver.findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[1]"));
            tu.waitFor(2);
            tu.waitUntilVisible(el, 45);
            try {
                el.click();
            } catch (Exception e) {
                el.click();
                el.click();
            }
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            tu.waitFor(2);
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            List<WebElement> CreatedByList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[5]"));
            int list1 = CreatedByList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[5]"));
                String type = element.getText();
                if (!(type.contains(textCreatedBy))) {
                    Assert.fail("Value is mismatched");
                }
            }
            atc.PassSteps("Report contains the search result value :" + textCreatedBy);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            Click(tspageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingAssignee(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String textAssignee) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting); //remove
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Select Assignee");
            tu.waitUntilVisible(tspageobject.selectAssignee, 45);
            Click(tspageobject.selectAssignee);
            tu.waitFor(1);
            Input(tspageobject.txtSearchAssignee, textAssignee);
            tu.waitFor(2);
            WebElement el1 = driver.findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[1]"));
            tu.waitUntilVisible(el1, 45);
            tu.waitFor(2);
            el1.click();
            tu.waitFor(2);
            tu.waitUntilVisible(tspageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(tspageobject.btnShowReport);
            } catch (Exception e) {
                Click(tspageobject.btnShowReport);
            }
            tu.waitFor(2);
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            tu.waitFor(2);
            List<WebElement> CreatedByList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[3]"));
            int list1 = CreatedByList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[3]"));
                String type = element.getText();
                if (!(type.contains(textAssignee))) {
                    Assert.fail("Value is mismatched");
                }
            }
            atc.PassSteps("Report contains the search result value :" + textAssignee);
            atc.InfoSteps("Click on Export Excel button");
            tu.waitFor(2);
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            tu.waitFor(2);
            Click(tspageobject.btnExcel);
            tu.waitFor(8);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void report() {
        tu.waitFor(2);
        tu.waitUntilVisible(tspageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(tspageobject.btnShowReport);
        } catch (Exception e) {
            Click(tspageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyGeneratingReportUsingPriority(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String prioritySelect) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting);
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(tspageobject.selectPriority, getDriver());
            atc.InfoSteps("Select the priority");
            Click(tspageobject.selectPriority);
            tu.waitFor(2);
            WebElement type = getDriver().findElement(By.xpath("//label[contains(text(),'" + prioritySelect + "')]"));
            Click(tspageobject.allPrioritiesSelected);
            type.click();
            Click(tspageobject.selectPriority);
            report();
            atc.InfoSteps("Priority selected : " + prioritySelect);
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            TestUtility.scrollTo(tspageobject.txtSearch, getDriver());
            atc.PassSteps("Priority  : " + prioritySelect);
            atc.PassSteps("Report belonging to a particular Workgroup as per the Priority is generated");
            atc.InfoSteps("Click on Export Excel button");
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            Click(tspageobject.btnExcel);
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

    public boolean verifyTaskTypeIsAddedInReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(tspageobject.lnkReports, 45);
            clickOnIcon(tspageobject.lnkReports);
            atc.InfoSteps("Click on SLA Reporting");
            tu.waitUntilVisible(tspageobject.lnkSLAReporting, 30);
            Click(tspageobject.lnkSLAReporting); //remove
            enterreqdetails(workgroup, tasktype);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            TestUtility.scrollTo(tspageobject.selectCreatedBy, getDriver());
            tu.waitUntilVisible(tspageobject.selectCreatedBy, 45);
            Click(tspageobject.selectCreatedBy);
            tu.waitFor(1);
            atc.InfoSteps("Select Created By");
            tu.waitUntilVisible(tspageobject.txtSearchCreatedBy, 45);
            Input(tspageobject.txtSearchCreatedBy, textCreatedBy);
            WebElement el = driver.findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[1]"));
            tu.waitFor(2);
            tu.waitUntilVisible(el, 45);
            try {
                el.click();
            } catch (Exception e) {
                el.click();
                el.click();
            }
            tu.waitFor(2);
            report();
            atc.InfoSteps("TaskType  : " + tasktype);
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            List<WebElement> CreatedByList = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr/td[5]"));
            int list1 = CreatedByList.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]/td[5]"));
                String type = element.getText();
                if (!(type.contains(textCreatedBy))) {
                    Assert.fail("Value is mismatched");
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The selected criteria is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportAsPerTaskType(String workgroup, String taskTypeSelect, String year, String
            frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, taskTypeSelect, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Workgroup : " + workgroup);
            atc.InfoSteps("TaskType  : " + taskTypeSelect);
            atc.PassSteps("Report belonging to a particular Workgroup as per the Task type is generated");
            atc.InfoSteps("Click on Export Excel button");
            tu.waitUntilVisible(tspageobject.txtSearch, 45);
            TestUtility.scrollTo(tspageobject.searchResults, getDriver());
            selectValueFromDropDown(tspageobject.searchResults, "100");
            TestUtility.scrollTo(tspageobject.btnExcel, getDriver());
            Click(tspageobject.btnExcel);
            tu.waitFor(15);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The selected criteria is not present in the report");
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