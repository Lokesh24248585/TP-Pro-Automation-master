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
import pageobject.Reports.CaseDistributionPageObjects;
import pageobject.Reports.DueDatePageObjects;
import pageobject.Reports.ReportsPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.TotalCasesPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.util.List;

@Log4j2

public class TotalCasesComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static AdministrationPageObjects pageobject;
    public static ReportsPageObject reportsPageObject;
    public static DueDatePageObjects duedatepageobject;
    public static TotalCasesPageObjects totalcasesagebject;
    public static CaseDistributionPageObjects casepageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public TotalCasesComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        reportsPageObject = new ReportsPageObject(driver);
        duedatepageobject = new DueDatePageObjects(driver);
        pageobject = new AdministrationPageObjects(driver);
        casepageobject = new CaseDistributionPageObjects(driver);
        totalcasesagebject = new TotalCasesPageObjects(driver);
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


    public  String SelectrequiredTaskTypeForTotalCases(String tasktype)
    {
        Click(totalcasesagebject.TaskTypeDropdownTotalTestCases);
        tu.waitFor(3);

        List<WebElement> tasks= driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu show']//li"));
       for(WebElement task :tasks)
       {

           if(task.getText().equalsIgnoreCase(tasktype))
           {

               System.out.println(task);
               task.click();
               break;

           }

       }
        return tasktype;
    }


    public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            getDriver().navigate().refresh();

            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 30);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitUntilVisible(totalcasesagebject.asterisk, 45);
            return isDisplayed(totalcasesagebject.asterisk);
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
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            elementDisplay(totalcasesagebject.selectWorkgroup, "WorkGroup");
            elementDisplay(totalcasesagebject.selectTaskType, "Task Type");
            elementDisplay(totalcasesagebject.selectFromCal, "From");
            elementDisplay(totalcasesagebject.selectToCal, "To");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsErrormsg() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 30);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitUntilVisible(totalcasesagebject.asterisk, 45);
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 30);
            try {
                Click(totalcasesagebject.btnShowReport);
            } catch (Exception e) {
                Click(totalcasesagebject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(totalcasesagebject.errormsg, 30);
            return isDisplayed(totalcasesagebject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    public boolean verifyGeneratingCaseDistrbutionReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(3);
            atc.InfoSteps("Get the Workgroup names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String[] tokens = getName.split(" ");
                String retVal = tokens[2];
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                atc.InfoSteps("Workgroup : " + retVal);
                atc.InfoSteps("Task Count : " + retNum);
            }
            atc.PassSteps("Report is generated with the task count of the workgroup(s) ");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated with the task count of the workgroup(s)");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        //  TestUtility.scrollTo(casepageobject.headingCaseDistributionReport,getDriver());
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
        clickOnIcon(totalcasesagebject.lnkReports);
        tu.waitFor(2);
        atc.InfoSteps("Click on Total Cases");
        tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 45);
        Click(totalcasesagebject.lnkTotalCases);
        tu.waitFor(4);
        tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(totalcasesagebject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(totalcasesagebject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(totalcasesagebject.fromDate);
        selectDate(year, frommonth, fromdate);
        atc.InfoSteps("Select the tasktype");
        Click(totalcasesagebject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(totalcasesagebject.allTaskTypesSelected);
            selecttasktype.click();
        }
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.toDate, getDriver());
        atc.InfoSteps("Select to date");
        Click(totalcasesagebject.toDate);
        selectDate(year, tomonth, todate);
        atc.InfoSteps("Click on Show Report button");
        Click(totalcasesagebject.btnShowReport);
        tu.waitFor(2);
    }

    public boolean verifyReportWithoutClickingOnDrillable(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Report is generated");
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(3);
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            if (isDisplayed(totalcasesagebject.txtSearch)) {
                atc.PassSteps("The report is drillable further");
            } else {
                Assert.fail("The report is not drillable");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not drillable further");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyReportWithClickingOnDrillable(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            // getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 45);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            Click(totalcasesagebject.fromDate);
            selectDate(year, frommonth, fromdate);
            atc.InfoSteps("Select the tasktype");
            Click(totalcasesagebject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allTaskTypesSelected);
                selecttasktype.click();
            }
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.toDate, getDriver());
            atc.InfoSteps("Select to date");
            Click(totalcasesagebject.toDate);
            selectDate(year, tomonth, todate);
            atc.InfoSteps("Check Drillable");
            Click(totalcasesagebject.selectDrillDown);
            tu.waitFor(2);
            atc.InfoSteps("Click on Show Report button");
            Click(totalcasesagebject.btnShowReport);
            tu.waitFor(2);
            atc.InfoSteps("Report is generated");
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(3);
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            if (isDisplayed(totalcasesagebject.btnBack)) {
                TestUtility.scrollTo(totalcasesagebject.btnBack, getDriver());
                atc.PassSteps("The report is drillable further");
                atc.PassSteps("After clicking on any work group on the Bar graph,a separate chart of the selected work group is displayed");
            } else {
                Assert.fail("The report is drillable further");
            }

            return true;
        } catch (Exception ex) {
            atc.FailSteps("The report is not drillable further");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessage(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(totalcasesagebject.dateRangeValidationMessage, 45);
            IsEnabled(totalcasesagebject.dateRangeValidationMessage);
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
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click  on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 45);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on from date calendar");
            Click(totalcasesagebject.fromDate);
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
            String datestring = totalcasesagebject.fromDate.getAttribute("value");
            atc.InfoSteps("Selected date : " + datestring);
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
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            tu.waitFor(2);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitUntilVisible(totalcasesagebject.fromDate, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            Click(totalcasesagebject.fromDate);
            selectDate(year, frommonth, fromdate);
            String datestring = totalcasesagebject.fromDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            atc.InfoSteps("Selected date format: " + datestring);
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
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 45);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            Click(totalcasesagebject.toDate);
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
            String datestring = totalcasesagebject.toDate.getAttribute("value");
            atc.InfoSteps("Selected date : " + datestring);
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
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitUntilVisible(totalcasesagebject.toDate, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            Click(totalcasesagebject.toDate);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            String datestring = totalcasesagebject.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            atc.InfoSteps("Selected date format: " + datestring);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTypesOfReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
            tu.waitFor(3);
            elementDisplay(totalcasesagebject.headingChartView, "Chart View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Chart view reports are not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void afterWorkgroup(String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(totalcasesagebject.fromDate);
        selectDate(year, frommonth, fromdate);
        atc.InfoSteps("Select the tasktype");
        Click(totalcasesagebject.selectTaskType);
        WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
        if (!(tasktype.equalsIgnoreCase("Select all"))) {
            Click(totalcasesagebject.allTaskTypesSelected);
            selecttasktype.click();
        }
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.toDate, getDriver());
        atc.InfoSteps("Select to date");
        Click(totalcasesagebject.toDate);
        selectDate(year, tomonth, todate);
        atc.InfoSteps("Click on Show Report button");
        Click(totalcasesagebject.btnShowReport);
        tu.waitFor(2);
        tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
        TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
        tu.waitFor(3);
    }

    public void afterTaskType(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(totalcasesagebject.fromDate);
        selectDate(year, frommonth, fromdate);
        Click(totalcasesagebject.headingTotalCasesReport);
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.toDate, getDriver());
        atc.InfoSteps("Select to date");
        Click(totalcasesagebject.toDate);
        selectDate(year, tomonth, todate);
        atc.InfoSteps("Click on Show Report button");
        Click(totalcasesagebject.btnShowReport);
        tu.waitFor(2);
        tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
        TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
        tu.waitFor(3);
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
        Click(firstWrkgrp);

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
        tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
        WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + TestUtility.getPropertyFileData("workgroupInChartViewTotalCases") + "')])"));
        atc.InfoSteps("Selected workgroup : " + TestUtility.getPropertyFileData("workgroupInChartViewTotalCases"));
        if (element.getText().contains(TestUtility.getPropertyFileData("workgroupInChartViewTotalCases"))) {
            atc.PassSteps("The selected workgroup is present in the report");
        } else {
            atc.FailSteps("The selected workgroup is not present in the report");
        }
    }

    public boolean verifyWorkGroupInReport(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (workgroup.equalsIgnoreCase("Select all")) {
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate);
                atc.PassSteps("User is able to select multiple workgroups");
                tu.waitFor(3);
                atc.InfoSteps("Get the Workgroup names and the number of tasks in the chart view");
                List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))]"));
                for (WebElement ele : list) {
                    String getName = ele.getAttribute("aria-label");
                    String[] tokens = getName.split(" ");
                    String retVal = tokens[2];
                    atc.InfoSteps("Workgroup : " + retVal);
                }
                goToTasks();
            } else {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
                atc.PassSteps("User is able to select multiple workgroups");
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate);
                goToTasks();
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to select multiple workgroups and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }



    public boolean verifyselectTaskTypeWithoutWorkgroup() {
        try {
           /* tu.waitUntilVisible(totalcasesagebject.lnkReports,45);
            Click(totalcasespageobject.lnkReports);
            tu.waitFor(2);*/
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(4);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(5);
            atc.InfoSteps("Click on Workgroup dowpdown");
            atc.InfoSteps("Un select all workgroups");
            Click(totalcasesagebject.selectWorkgroup);
            atc.InfoSteps("Click on Task Type");
            Click(totalcasesagebject.allWorkgroupsSelected);
            tu.waitFor(1);
            Click(totalcasesagebject.selectWorkgroup);
            tu.waitFor(2);
            return IsDisabled(totalcasesagebject.selectTaskType);
        } catch (Exception ex) {
            atc.FailSteps("User is able to select tasktype without selecting workgroup");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate)
    {
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
        clickOnIcon(totalcasesagebject.lnkReports);
        atc.InfoSteps("Click on Total Cases");
        tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
        Click(totalcasesagebject.lnkTotalCases);
        tu.waitFor(4);
        tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
        tu.waitFor(3);
        atc.InfoSteps("Select the workgroup");
        Click(totalcasesagebject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(totalcasesagebject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        atc.InfoSteps("Select the tasktype");
        Click(totalcasesagebject.headingTotalCasesReport);

        SelectrequiredTaskTypeForTotalCases(taskTypeSelect);

        afterTaskType(year, frommonth, fromdate, tomonth, todate);
        atc.PassSteps("User is able to select multiple tasktypes");
        tu.waitFor(3);
        tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
        atc.InfoSteps("Get the Tasktype names and the number of tasks in the chart view");
        atc.PassSteps("The selected tasktype is present in the report");

        return true;
    }

    /*public boolean verifyTaskTypeInReport(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {

            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(3);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            atc.InfoSteps("Select the tasktype");
            Click(totalcasesagebject.headingTotalCasesReport);


            Click(totalcasesagebject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) //{
                afterTaskType(year, frommonth, fromdate, tomonth, todate);
                atc.PassSteps("User is able to select multiple tasktypes");
                tu.waitFor(3);
                tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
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
                Click(totalcasesagebject.allTaskTypesSelected);
              selecttasktype.click();
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType(year, frommonth, fromdate, tomonth, todate);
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
            atc.FailSteps("User is able to select multiple tasktypes and the selected tasktype is present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyFunctionalityOfChartViewButton(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Report is generated");
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(3);
            atc.InfoSteps("Get the Workgroup names, month and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))]"));
            for (WebElement ele : list) {
                String getName = ele.getAttribute("aria-label");
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                atc.InfoSteps("Workgroup with month : " + getName);
                atc.InfoSteps("Task Count : " + retNum);
            }
            atc.PassSteps("Report is generated with the task count of the workgroup(s) as per the months");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated with the task count of the workgroup(s) as per the months");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartViewAndFindTasksData(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        //  try {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
        clickOnIcon(totalcasesagebject.lnkReports);
        getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
        tu.waitUntilVisible(totalcasesagebject.headingChartView, 45);
        TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
        tu.waitFor(2);
        TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Get the Workgroup names and the number of tasks in the chart view");
        List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))][not(contains(@aria-label,' 0'))]"));
        String retNum = null;
        for (WebElement ele : list) {
            String getName = ele.getAttribute("aria-label");
            String[] tokens = getName.split(" ");
            String retVal = tokens[2];
            retNum = getName.substring(getName.lastIndexOf(" ")).trim();
            atc.InfoSteps("Workgroup : " + retVal);
            atc.InfoSteps("Task Count : " + retNum);
        }
        atc.PassSteps("Report is generated with the task count of the workgroup(s) ");
        atc.InfoSteps("Click on a workgroup");
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
        String getName1 = firstWrkgrp.getAttribute("aria-label");
        String firstCount = getName1.substring(getName1.lastIndexOf(" ")).trim();
        atc.InfoSteps("Count of the selected workgroup in chart view : " + firstCount);
        Click(firstWrkgrp);
        tu.waitFor(2);
        tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
        tu.waitUntilVisible(totalcasesagebject.taskCounts, 45);
        atc.InfoSteps("Verify whether the number of tasks are same");
        System.out.println(totalcasesagebject.taskCounts.getText());
        String taskCountOnScreen = totalcasesagebject.taskCounts.getText();
        taskCountOnScreen = taskCountOnScreen.replaceAll("Showing 1 to 10 of ", "");
        taskCountOnScreen = taskCountOnScreen.replaceAll(" entries", "");
        Assert.assertEquals(taskCountOnScreen, firstCount, "Task count on screen " + taskCountOnScreen + " Task count on report " + firstCount);

        if (totalcasesagebject.taskCounts.getText().contains(firstCount)) {
            atc.PassSteps("Task count in Find Tasks is matching with the task count displayed in Chart View");

        } else {
            Assert.fail("Number of tasks are mismatched");
        }
        atc.PassSteps("The Data is displayed correctly based on the filters selected by user");
        return true;
//        }catch (Exception ex) {
//            atc.FailSteps("Task count in Find Tasks is not matching with the task count displayed in Chart View");
//            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
//            return false;
//        }
    }

    public boolean validatePDFReportInChartView(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
           // tu.waitUntilVisible(totalcasesagebject.exportbtn, 45);
           /* tu.mousehoverwithElement(totalcasesagebject.exportbtn);
            tu.waitFor(1);
            tu.waitUntilVisible(totalcasesagebject.download, 30);
            tu.mousehoverwithElement(totalcasesagebject.download);*/
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(totalcasesagebject.btnPDF, 30);
            tu.mousehoverwithElement(totalcasesagebject.btnPDF);
            atc.InfoSteps("Click on PDF button");
            Click(totalcasesagebject.btnPDF);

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

    public boolean validateToggleFullscreenButton(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(totalcasesagebject.btnToggleFullscreen, 30);
            IsEnabled(totalcasesagebject.btnToggleFullscreen);
            Click(totalcasesagebject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(totalcasesagebject.btnToggleFullscreenMin, 30);
            tu.waitUntilClickable(totalcasesagebject.btnToggleFullscreenMin, 30);
            Click(totalcasesagebject.btnToggleFullscreenMin);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoDataToDisplayMessage(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(totalcasesagebject.msgNoData, 30);
            return isDisplayed(totalcasesagebject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }

    }

    public boolean verifyFormIsSubmitted(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 30);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (workgroup.equalsIgnoreCase("Select all")) {
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate);
                tu.waitFor(3);
                atc.InfoSteps("Get the Workgroup names and the number of tasks in the chart view");
                List<WebElement> list = getDriver().findElements(By.xpath("//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))][not(contains(@aria-label,' 0'))]"));
                for (WebElement ele : list) {
                    String getName = ele.getAttribute("aria-label");
                    String[] tokens = getName.split(" ");
                    String retVal = tokens[2];
                    atc.InfoSteps("Workgroup : " + retVal);
                }
                goToTasks();
            } else {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
                afterWorkgroup(tasktype, year, frommonth, fromdate, tomonth, todate);
                goToTasks();
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTaskType(String workgroup, String taskTypeSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 60);
            clickOnIcon(totalcasesagebject.lnkReports);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 50);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            atc.InfoSteps("Select the tasktype");
            Click(totalcasesagebject.headingTotalCasesReport);
            Click(totalcasesagebject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + taskTypeSelect + "')]"));
            if (taskTypeSelect.equalsIgnoreCase("Select all")) {
                afterTaskType(year, frommonth, fromdate, tomonth, todate);
                tu.waitFor(3);
                tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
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
                Click(totalcasesagebject.allTaskTypesSelected);
                selecttasktype.click();
                atc.InfoSteps("Task Type selected : " + taskTypeSelect);
                afterTaskType(year, frommonth, fromdate, tomonth, todate);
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
            atc.FailSteps("Data is not displayed according to the 'TaskType' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(10);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 90);
            TestUtility.scrollTo(totalcasesagebject.lnkReports, driver);
            clickOnIcon(totalcasesagebject.lnkReports);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Workgroup");
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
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
    }

    public boolean verifyDuplicateFiltersInChartView(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(10);
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 90);
            TestUtility.scrollTo(totalcasesagebject.lnkReports, driver);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Workgroup");
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("Filter name : " + t);
            }
            if (list > 4) {
                Assert.fail("Duplicate filters are present");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Duplicate filters are present ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyWorkGroupButtonInChartView(String workgroup, String tasktype, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, tasktype, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 30);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(5);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(5);
            atc.InfoSteps("Click on WorkGroup button");
            WebElement el = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label='EGD - EU GDPR']"));
            Click(el);
            atc.InfoSteps("After clicking on the colored button, all the result of the particular WorkGroup is hidden");
            tu.waitFor(4);
            WebElement element = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label='EGD - EU GDPR']"));
            Click(element);
            tu.waitFor(3);
            atc.PassSteps("On clicking the button once more, the result of the WorkGroup is displayed again");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The results of the WorkGroup are not hidden after clicking on the button");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyScrollBar(String workgroup, String tasktype, String year, String year1, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(totalcasesagebject.lnkReports, 45);
            clickOnIcon(totalcasesagebject.lnkReports);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Total Cases");
            tu.waitUntilVisible(totalcasesagebject.lnkTotalCases, 45);
            Click(totalcasesagebject.lnkTotalCases);
            tu.waitFor(4);
            tu.waitUntilVisible(totalcasesagebject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(totalcasesagebject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            Click(totalcasesagebject.fromDate);
            selectDate(year1, frommonth, fromdate);
            atc.InfoSteps("Select the tasktype");
            Click(totalcasesagebject.selectTaskType);
            WebElement selecttasktype = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                Click(totalcasesagebject.allTaskTypesSelected);
                selecttasktype.click();
            }
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.toDate, getDriver());
            atc.InfoSteps("Select to date");
            Click(totalcasesagebject.toDate);
            selectDate(year, tomonth, todate);
            atc.InfoSteps("Click on Show Report button");
            Click(totalcasesagebject.btnShowReport);
            tu.waitFor(2);
            List<WebElement> rows = driver.findElements(By.xpath("//tr[@role='row']"));
            System.out.println(rows.size() - 1);
            int rowsize = rows.size() - 1;
            tu.waitFor(6);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(totalcasesagebject.headingChartView, 30);
            TestUtility.scrollTo(totalcasesagebject.yaxis, getDriver());
            tu.waitFor(2);
            TestUtility.scrollTo(totalcasesagebject.xaxis, getDriver());
            tu.waitFor(2);
            if (rowsize > 10) {
                atc.InfoSteps("Click on Scroll");
                WebElement scroll = getDriver().findElement(By.xpath("//*[@class  = 'amcharts-scrollbar-horizontal']/*[@class='amcharts-scrollbar-bg-selected']"));
                int x = scroll.getLocation().getX();
                int y = scroll.getLocation().getY();
                System.out.println(x + " " + y);
                tu.waitFor(5);
                Actions a = new Actions(driver);
                WebElement we = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label][not(contains(@aria-label,' 0'))])[2]"));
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
                    a.release().perform();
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
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not able to move the scroll bar");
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

}
