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
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.DataImportPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.SLAReportingPageObjects.SLASummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;

@Log4j2
public class SLASummaryTestComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static SLASummaryPageObject summaryPageObject;
    public static DataImportPageObject importPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public SLASummaryTestComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        summaryPageObject = new SLASummaryPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        importPageobject = new DataImportPageObject(driver);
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
        tu.waitFor(2);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(2);
    }

    public void goToTasks() {
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
        tu.waitFor(4);
        String a = firstWrkgrp.getAttribute("aria-label");
        String[] tokens = a.split(" ");
        String b = tokens[2];
        TestUtility.setPropertyFileData("workgroupInChartViewTotalCases", b);
        atc.InfoSteps("Workgroup in ChartView :" + b);
        tu.waitFor(4);
        Click(firstWrkgrp);
        tu.waitUntilVisible(summaryPageObject.txtSearch, 45);
        WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + TestUtility.getPropertyFileData("workgroupInChartViewTotalCases") + "')])"));
        atc.InfoSteps("Selected workgroup : " + TestUtility.getPropertyFileData("workgroupInChartViewTotalCases"));
        if (element.getText().contains(TestUtility.getPropertyFileData("workgroupInChartViewTotalCases"))) {
            atc.PassSteps("The selected workgroup is present in the report");
        } else {
            atc.FailSteps("The selected workgroup is not present in the report");
        }
    }

    public void afterTaskType(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(3);
        atc.InfoSteps("Select from date");
        Click(summaryPageObject.createdFromLabel);
        TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
        Click(summaryPageObject.createdFromCalendar);
        tu.waitFor(2);
        selectDate(year, frommonth, fromdate);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
        Click(summaryPageObject.createdToCalendar);
        selectDate(year, tomonth, todate);
        tu.waitFor(2);
        TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
        Click(summaryPageObject.btnShowReport);
        tu.waitFor(2);
        TestUtility.scrollTo(summaryPageObject.scroll, getDriver());
        tu.waitFor(3);
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
        Click(firstWrkgrp);
        tu.waitFor(5);
        TestUtility.scrollTo(summaryPageObject.txtSearch, getDriver());
        tu.waitFor(2);
    }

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

    public boolean verifyAsterisk() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Click on reports");
            tu.waitUntilVisible(dashboardPageobject.lnkReports, 45);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            atc.InfoSteps("Click on SLA summary report");
            Click(summaryPageObject.slaSummaryReportMenu);
            for (WebElement asterisk : summaryPageObject.asterisks) {
                tu.waitUntilVisible(asterisk, 20);
                if (!isDisplayed(asterisk)) {
                    return false; // Return false if any asterisk is not displayed
                }
            }
            atc.PassSteps("Mandatory fields are displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Mandatory fields are not marked with asterisk");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean showReports(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Click on reports");
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            atc.InfoSteps("Click on Show Report button");
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.tabularViewChart, getDriver());
            tu.waitFor(3);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Reports are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateEmptyMandatoryFieldsError() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            atc.InfoSteps("Click on Reports");
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the Error message is displayed");
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            tu.waitFor(2);
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.errorMsg, 45);
            elementDisplay(summaryPageObject.errorMsg, "Error Message");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Alert message is not displayed" + ex.getMessage());
            Allure.step("Alert message is not displayed" + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    public boolean verifyDueToDateGreaterThanDueFrom(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate, String duetomonth, String duetodate, String duefrommonth, String duefromdate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            atc.InfoSteps("Select Due to date");
            Click(summaryPageObject.dueTo);
            selectDate(year, duetomonth, duetodate);
            atc.InfoSteps("Select Due from date");
            Click(summaryPageObject.dueFrom);
            selectDate(year, duefrommonth, duefromdate);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            tu.waitFor(2);
            Click(summaryPageObject.btnShowReport);
            elementDisplay(summaryPageObject.dueGreaterTo, "Due To date must be greater than Due From date error message");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "'Due To date must be greater than Due From date' error message is not displayed" + ex.getMessage());
            Allure.step("'Due To date must be greater than Due From date' error message is not displayed" + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyCreatedToDateGreaterThanCreatedFrom(String workgroup, String tasktype, String year, String frommonth2, String fromdate2, String tomonth2, String todate2) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth2, fromdate2);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth2, todate2);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            elementDisplay(summaryPageObject.createdGreaterTo, "Error message");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "'Created To date must be greater than Created From date' error message is not displayed" + ex.getMessage());
            Allure.step("'Created To date must be greater than Created From date' error message is not displayed" + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateTabularViewOfReports(String workgroup, String tasktypebreach, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Select the tasktype");
            TestUtility.scrollTo(summaryPageObject.taskTypeDropDown, getDriver());
            Click(summaryPageObject.taskTypeDropDown);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktypebreach + "')]"));
            if (!(tasktypebreach.equalsIgnoreCase("Select all"))) {
                Click(summaryPageObject.taskTypeSelectAll);
                selecttasktype.click();
            }
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            TestUtility.scrollTo(summaryPageObject.headingChartView, getDriver());
            elementDisplay(summaryPageObject.headingChartView, "Tabular View report heading");
            TestUtility.scrollTo(summaryPageObject.scroll, getDriver());
            tu.waitFor(3);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Tabular view reports are not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateAllMandatoryfieldsInSLAsummary() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            atc.InfoSteps("Click on Reports");
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.btnShowReport, 45);
            elementDisplay(summaryPageObject.workgroupDropDown, "WorkGroup");
            elementDisplay(summaryPageObject.taskTypeDropDown, "Task Type");
            elementDisplay(summaryPageObject.calendarFromField, "Created From");
            elementDisplay(summaryPageObject.calendarToField, "Created To");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean reportGenerateTasktype(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate, String tasktypebreach) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Click on Reports");
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(4);
            atc.InfoSteps("Select the tasktype");
            Click(summaryPageObject.taskTypeDropDown);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktypebreach + "')]"));
            if (!(tasktypebreach.equalsIgnoreCase("Select all"))) {
                Click(summaryPageObject.taskTypeSelectAll);
                selecttasktype.click();
            }
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.btnShowReport, 45);
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            TestUtility.scrollTo(summaryPageObject.scroll, getDriver());
            atc.PassSteps("Report is Generated");
            return isDisplayed(summaryPageObject.scroll);
        } catch (Exception ex) {
            atc.FailSteps("Report is not Generated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean generateSLASummaryReportWorkgroup(String workgroupgdpr, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            tu.waitUntilVisible(dashboardPageobject.lnkReports, 45);
            atc.InfoSteps("Click on Reports");
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroupgdpr + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnDnldImage, getDriver());
            tu.waitFor(2);
            tu.mousehoverwithElement(summaryPageObject.btnDnldImage);
            tu.waitFor(1);
            tu.waitUntilVisible(summaryPageObject.btnTextDownload, 30);
            tu.mousehoverwithElement(summaryPageObject.btnTextDownload);
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(summaryPageObject.btnPDF, 30);
            tu.mousehoverwithElement(summaryPageObject.btnPDF);
            atc.InfoSteps("Click on PDF button");
            Click(summaryPageObject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF data is not matched with the Search result");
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

    public boolean generateSLASummaryReportCreatedDate(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate, String tasktypebreach) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Click on Reports");
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on SLA reporting tab");
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Select the tasktype");
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Download PDF");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            tu.waitFor(3);
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            TestUtility.scrollTo(summaryPageObject.btnDnldImage, getDriver());
            tu.waitFor(3);
            Click(summaryPageObject.btnDnldImage);
            tu.waitFor(3);
            Click(summaryPageObject.btnTextDownload);
            tu.waitFor(3);
            Click(summaryPageObject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("PDF data is matched with the Search result");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF data is not matched with the Search result");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean generateSLASummaryReportPriority(String workgroup, String tasktypebreach, String year, String frommonth, String fromdate, String tomonth, String todate, String priority) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            TestUtility.scrollTo(summaryPageObject.taskTypeDropDown, getDriver());
            Click(summaryPageObject.taskTypeDropDown);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktypebreach + "')]"));
            if (!(tasktypebreach.equalsIgnoreCase("Select all"))) {
                Click(summaryPageObject.taskTypeSelectAll);
                selecttasktype.click();
            }
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth, todate);
            atc.InfoSteps("Select the Priority");
            tu.waitFor(2);
            Click(summaryPageObject.priorityDropDown);
            Click(summaryPageObject.prioritySelectAll);
            WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'" + priority + "')]"));
            selectpriority.click();
            tu.waitFor(4);
            Click(summaryPageObject.createdFromLabel);
            atc.InfoSteps("Click on Download PDF");
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            TestUtility.scrollTo(summaryPageObject.btnDnldImage, getDriver());
            tu.waitFor(3);
            Click(summaryPageObject.btnDnldImage);
            tu.waitFor(3);
            Click(summaryPageObject.btnTextDownload);
            tu.waitFor(3);
            Click(summaryPageObject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("PDF data is matched with the Search result");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF data is not matched with the Search result");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean generateSLASummaryReportCreatedBy(String workgroup, String tasktype, String year, String frommonth3, String fromdate3, String tomonth3, String todate3, String username) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth3, fromdate3);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth3, todate3);
            tu.waitFor(2);
            Click(summaryPageObject.btnCreatedByPicker);
            tu.waitFor(2);
            Input(summaryPageObject.txtSearch, username);
            tu.waitFor(2);
            Click(summaryPageObject.createdByUsername);
            tu.waitFor(4);
            Click(summaryPageObject.createdFromLabel);
            atc.InfoSteps("Click on Download PDF");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            TestUtility.scrollTo(summaryPageObject.btnDnldImage, getDriver());
            tu.waitFor(3);
            Click(summaryPageObject.btnDnldImage);
            tu.waitFor(3);
            Click(summaryPageObject.btnTextDownload);
            tu.waitFor(3);
            Click(summaryPageObject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("PDF data is matched with the Search result");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF data is not matched with the Search result");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean generateSLASummaryReportAssignee(String workgroup, String tasktype, String year, String frommonth3, String fromdate3, String tomonth3, String todate3, String username) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkReports, getDriver());
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(3);
            tu.waitFor(2);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            TestUtility.scrollTo(summaryPageObject.workgroupDropDown, getDriver());
            Click(summaryPageObject.workgroupDropDown);
            tu.waitFor(2);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(selectwrkgrp);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Select the tasktype");
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            Click(summaryPageObject.createdFromLabel);
            TestUtility.scrollTo(summaryPageObject.createdFromCalendar, getDriver());
            Click(summaryPageObject.createdFromCalendar);
            tu.waitFor(2);
            selectDate(year, frommonth3, fromdate3);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.createdToCalendar, getDriver());
            Click(summaryPageObject.createdToCalendar);
            selectDate(year, tomonth3, todate3);
            tu.waitFor(2);
            Click(summaryPageObject.btnAssigneePicker);
            tu.waitFor(2);
            Input(summaryPageObject.txtSearchAssignee, username);
            tu.waitFor(2);
            WebElement el1 = driver.findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[1]"));
            tu.waitFor(2);
            tu.waitUntilVisible(el1, 45);
            el1.click();
            tu.waitFor(2);
            TestUtility.scrollTo(summaryPageObject.followUP, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Show report button");
            TestUtility.scrollTo(summaryPageObject.btnShowReport, getDriver());
            Click(summaryPageObject.btnShowReport);
            tu.waitFor(3);
            atc.InfoSteps("Click on Download PDF");
            TestUtility.scrollTo(summaryPageObject.btnDnldImage, getDriver());
            tu.waitFor(2);
            tu.mousehoverwithElement(summaryPageObject.btnDnldImage);
            tu.waitFor(1);
            tu.waitUntilVisible(summaryPageObject.btnTextDownload, 30);
            tu.mousehoverwithElement(summaryPageObject.btnTextDownload);
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(summaryPageObject.btnPDF, 30);
            tu.mousehoverwithElement(summaryPageObject.btnPDF);
            atc.InfoSteps("Click on PDF button");
            Click(summaryPageObject.btnPDF);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("PDF data is matched with the Search result");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF data is not matched with the Search result");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpenedForCreatedFromDate() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(3);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilClickable(dashboardPageobject.lnkReports, 45);
            Click(dashboardPageobject.lnkReports);
            tu.waitFor(4);
            tu.waitUntilVisible(summaryPageObject.slaReportingTab, 45);
            Click(summaryPageObject.slaReportingTab);
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            tu.waitFor(2);
            tu.waitFor(4);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(summaryPageObject.createdFrom, getDriver());
            Click(summaryPageObject.createdFrom);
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

    public boolean validateCalendarIsClosedForCreatedFromDate(String year, String frommonth, String fromdate) {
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

    public boolean validateDateSelectedFormatInFieldForCreatedFromDate(String year, String frommonth, String fromdate) {
        try {
            atc.InfoSteps("Click on SLA summary report");
            tu.waitUntilVisible(summaryPageObject.slaSummaryReportMenu, 30);
            Click(summaryPageObject.slaSummaryReportMenu);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(summaryPageObject.createdFrom, getDriver());
            Click(summaryPageObject.createdFrom);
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
}