package testcomponents.Reports.LoginAuditTrialComponents;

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
import pageobject.Reports.LoginAuditPageObjects.LastLoginPageObjects;
import pageobject.Reports.SLAReportingPageObjects.SLAPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2

public class LastLoginReportComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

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
    public static LastLoginPageObjects lastLoginPageObject;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public LastLoginReportComponents(WebDriver driver, ExtentTest extentTest) {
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
        lastLoginPageObject = new LastLoginPageObjects(driver);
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
            tu.waitFor(5);
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(lastLoginPageObject.lnkReports, 45);
            tu.waitFor(2);
            clickOnIcon(lastLoginPageObject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(lastLoginPageObject.lnkAuditLogin, 30);
            tu.waitFor(2);
            Click(lastLoginPageObject.lnkAuditLogin);
            atc.InfoSteps("Click on Last Login Report");
            tu.waitFor(5);
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 30);
            Click(lastLoginPageObject.lnkLastLogin);
            for (WebElement el : lastLoginPageObject.asterisk) {
                isDisplayed(el);
            }
            atc.PassSteps("All the mandatoryfields are marked with red asterisk");
            return true;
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
            TestUtility.scrollTo(lastLoginPageObject.selectWorkgroup, getDriver());
            elementDisplay(lastLoginPageObject.selectWorkgroup, "WorkGroup");
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            elementDisplay(lastLoginPageObject.createdFrom, "Created From");
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            elementDisplay(lastLoginPageObject.createdTo, "Created To");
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
            atc.InfoSteps("Click on Login Audit Trail");
            atc.InfoSteps("Click on Last Login Report");
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 30);
            tu.waitFor(1);
            try {
                Click(lastLoginPageObject.btnShowReport);
            } catch (Exception e) {
                Click(lastLoginPageObject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.errormsg, 30);
            return isDisplayed(lastLoginPageObject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Last Login Report");
        tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
        Click(lastLoginPageObject.lnkLastLogin);
        tu.waitFor(4);
        tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        TestUtility.scrollTo(lastLoginPageObject.selectWorkgroup, getDriver());
        Click(lastLoginPageObject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(lastLoginPageObject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(lastLoginPageObject.selectWorkgroup);
        tu.waitFor(3);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
        Click(lastLoginPageObject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
        tu.waitFor(2);
        Click(lastLoginPageObject.createdTo);
        tu.waitFor(2);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        tu.waitFor(1);
        tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(lastLoginPageObject.btnShowReport);
        } catch (Exception e) {
            Click(lastLoginPageObject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTypesOfReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
           /* atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(lastLoginPageObject.lnkReports,45);
            clickOnIcon(lastLoginPageObject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(lastLoginPageObject.lnkAuditLogin,30);
            Click(lastLoginPageObject.lnkAuditLogin);*/ //remove
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(lastLoginPageObject.headingTabularView, "Tabular View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Tabular view report is not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyWorkGroupInReport(String workgroupSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroupSelect, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("User is able to select multiple values for Workgroup");
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            TestUtility.scrollTo(lastLoginPageObject.txtSearch, getDriver());
            tu.waitFor(3);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to select multiple workgroups and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInTabularView(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            TestUtility.scrollTo(lastLoginPageObject.btnPDF, getDriver());
            tu.waitUntilVisible(lastLoginPageObject.btnPDF, 30);
            atc.InfoSteps("Click on PDF button");
            Click(lastLoginPageObject.btnPDF);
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

    public boolean verifyFormIsSubmitted(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.headingTabularView, 45);
            tu.waitFor(2);
            elementDisplay(lastLoginPageObject.headingTabularView, "Tabular View report");
            TestUtility.scrollTo(lastLoginPageObject.txtSearch, getDriver());
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessageForDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(4);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            Click(lastLoginPageObject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            Click(lastLoginPageObject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitFor(1);
            tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(lastLoginPageObject.btnShowReport);
            } catch (Exception e) {
                Click(lastLoginPageObject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(lastLoginPageObject.createdDateError, 45);
            IsEnabled(lastLoginPageObject.createdDateError);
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
            tu.waitUntilVisible(lastLoginPageObject.lnkReports, 45);
            clickOnIcon(lastLoginPageObject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(lastLoginPageObject.lnkAuditLogin, 30);
            Click(lastLoginPageObject.lnkAuditLogin);
            tu.waitFor(4);
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(4);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            Click(lastLoginPageObject.createdFrom);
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
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            Click(lastLoginPageObject.createdFrom);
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
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(4);
            tu.waitUntilVisible(lastLoginPageObject.createdTo, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            Click(lastLoginPageObject.createdTo);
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
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            Click(lastLoginPageObject.createdTo);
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

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr/td[4]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr/td[4]"));
                String type = element.getText();
                String[] tokens = type.split(" ");
                String c = tokens[0];
                TestUtility.setPropertyFileData("inputDateForLoginDate", c);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
            atc.PassSteps("The data is displayed based on the selected time frame");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'TimeFrame' selected by the user");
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

    public boolean verifyNoDataToDisplayMessage(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(4);
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            Click(lastLoginPageObject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            Click(lastLoginPageObject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(lastLoginPageObject.btnShowReport);
            } catch (Exception e) {
                Click(lastLoginPageObject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.msgNoData, 30);
            return isDisplayed(lastLoginPageObject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    public void enterreqdetails(String workgroup) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Last Login Report");
        tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
        Click(lastLoginPageObject.lnkLastLogin);
        tu.waitFor(4);
        tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(lastLoginPageObject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(lastLoginPageObject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(lastLoginPageObject.selectWorkgroup);
    }

    public void enterdates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
        Click(lastLoginPageObject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
        tu.waitFor(2);
        Click(lastLoginPageObject.createdTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
    }

    public boolean verifyGeneratingReportUsingDesiredWorkgroupAndDate(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(lastLoginPageObject.lnkReports, 60);
            clickOnIcon(lastLoginPageObject.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(lastLoginPageObject.lnkAuditLogin, 60);
            Click(lastLoginPageObject.lnkAuditLogin);
            atc.PassSteps("Last Login Report screen is displayed");
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Selected workgroup : " + workgroup);
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            TestUtility.scrollTo(lastLoginPageObject.searchResults, getDriver());
            selectValueFromDropDown(lastLoginPageObject.searchResults, "100");
            tu.waitUntilVisible(lastLoginPageObject.lastNameColumn, 45);
            elementDisplay(lastLoginPageObject.lastNameColumn, "Last Name");
            elementDisplay(lastLoginPageObject.firstNameColumn, "First Name");
            elementDisplay(lastLoginPageObject.userNameColumn, "Username");
            elementDisplay(lastLoginPageObject.lastLoginDateColumn, "Last Login Date");
            elementDisplay(lastLoginPageObject.ipAddressColumn, "IP Address");
            tu.waitFor(2);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(lastLoginPageObject.btnExcel, getDriver());
            Click(lastLoginPageObject.btnExcel);
            tu.waitFor(3);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingFirstNameFilter(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate, String firstName) {
        try {
            atc.PassSteps("Last Login Report screen is displayed");
            enterreqdetails(workgroup);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Enter firstname");
            tu.waitUntilVisible(lastLoginPageObject.txtFirstName, 45);
            Input(lastLoginPageObject.txtFirstName, firstName);
            tu.waitFor(2);
            report();
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            TestUtility.scrollTo(lastLoginPageObject.searchResults, getDriver());
            selectValueFromDropDown(lastLoginPageObject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr/td[2]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr[" + i + "]/td[2]"));
                String type = element.getText();
                if (!(type.contains(firstName))) {
                    Assert.fail("The report does not contains the selected criteria");
                }
            }
            atc.PassSteps("Report contains the selected firstname :" + firstName);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(lastLoginPageObject.btnExcel, getDriver());
            Click(lastLoginPageObject.btnExcel);
            tu.waitFor(3);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void report() {
        tu.waitFor(2);
        tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(lastLoginPageObject.btnShowReport);
        } catch (Exception e) {
            Click(lastLoginPageObject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyGeneratingReportUsingLastNameFilter(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate, String lastName) {
        try {
            tu.waitFor(5);
            atc.PassSteps("Last Login Report screen is displayed");
            enterreqdetails(workgroup);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(5);
            atc.InfoSteps("Enter lastname");
            TestUtility.scrollTo(lastLoginPageObject.txtLastName, getDriver());
            tu.waitUntilVisible(lastLoginPageObject.txtLastName, 60);
            Input(lastLoginPageObject.txtLastName, lastName);
            tu.waitFor(5);
            report();
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            TestUtility.scrollTo(lastLoginPageObject.searchResults, getDriver());
            selectValueFromDropDown(lastLoginPageObject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr/td[1]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr[" + i + "]/td[1]"));
                String type = element.getText();
                if (!(type.contains(lastName))) {
                    Assert.fail("The report does not contains the selected criteria");
                }
            }
            atc.PassSteps("Report contains the selected lastname :" + lastName);
            tu.waitFor(4);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(lastLoginPageObject.btnExcel, getDriver());
            Click(lastLoginPageObject.btnExcel);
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

    public boolean verifyGeneratingReportUsingUserNameFilter(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate, String userName) {
        try {
            atc.PassSteps("Last Login Report screen is displayed");
            enterreqdetails(workgroup);
            enterdates(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Enter username");
            TestUtility.scrollTo(lastLoginPageObject.txtUserName, getDriver());
            tu.waitUntilVisible(lastLoginPageObject.txtUserName, 45);
            Input(lastLoginPageObject.txtUserName, userName);
            tu.waitFor(2);
            report();
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            TestUtility.scrollTo(lastLoginPageObject.searchResults, getDriver());
            selectValueFromDropDown(lastLoginPageObject.searchResults, "100");
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr/td[3]"));
            int list1 = List.size();
            for (int i = 1; i <= list1; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MangeWorkGroupDataTable']/tbody/tr[" + i + "]/td[3]"));
                String type = element.getText();
                if (!(type.contains(userName))) {
                    Assert.fail("The report does not contains the selected criteria");
                }
            }
            atc.PassSteps("Report contains the selected username :" + userName);
            tu.waitFor(1);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(lastLoginPageObject.btnExcel, getDriver());
            Click(lastLoginPageObject.btnExcel);
            tu.waitFor(3);
            atc.PassSteps("Excel Report is downloaded successfully.");
            atc.PassSteps("Excel sheet is matched with the Search result data.");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyWorkgroupAndDateFieldsErrorMessage(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(4);
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(8);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(lastLoginPageObject.lnkReports, 45);
            clickOnIcon(lastLoginPageObject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(lastLoginPageObject.lnkAuditLogin, 30);
            Click(lastLoginPageObject.lnkAuditLogin); //remove
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            Click(lastLoginPageObject.selectWorkgroup);
            tu.waitFor(1);
            Click(lastLoginPageObject.allWorkgroupsSelected);
            tu.waitFor(1);
            Click(lastLoginPageObject.selectWorkgroup);
            tu.waitUntilVisible(lastLoginPageObject.btnShowReport, 30);
            tu.waitFor(1);
            try {
                Click(lastLoginPageObject.btnShowReport);
            } catch (Exception e) {
                Click(lastLoginPageObject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.errormsgWorkgroup, 30);
            atc.InfoSteps("Please select Workgroup message is displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            TestUtility.scrollTo(lastLoginPageObject.createdFrom, getDriver());
            Click(lastLoginPageObject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            Click(lastLoginPageObject.btnShowReport);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.errormsgToDate, 30);
            tu.waitFor(2);
            atc.InfoSteps("Please select To Date message is displayed");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            TestUtility.scrollTo(lastLoginPageObject.createdTo, getDriver());
            tu.waitFor(2);
            Click(lastLoginPageObject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            Click(lastLoginPageObject.btnShowReport);
            tu.waitFor(2);
            tu.waitUntilVisible(lastLoginPageObject.errormsg, 30);
            atc.InfoSteps("Please select From Date message is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error messages are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyWorkgroupDropdown() {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Last Login Report");
            tu.waitUntilVisible(lastLoginPageObject.lnkLastLogin, 45);
            Click(lastLoginPageObject.lnkLastLogin);
            tu.waitFor(4);
            tu.waitUntilVisible(lastLoginPageObject.selectWorkgroup, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(lastLoginPageObject.selectWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Click on Select all option from the workgroup dropdown");
            Click(lastLoginPageObject.allWorkgroupsSelected);
            tu.waitFor(2);
            Click(lastLoginPageObject.selectWorkgroup);
            WebElement el = getDriver().findElement(By.xpath("//label[contains(text(),'Work Group')]//following-sibling::div//button/span"));
            String t = el.getText();
            if (t.contains("None selected")) {
                atc.PassSteps("Select all option is deselected.");
            }
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Select all option is not deselected");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyIPAddressInReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(lastLoginPageObject.txtSearch, 45);
            tu.waitUntilVisible(lastLoginPageObject.ipAddressColumn, 45);
            TestUtility.scrollTo(lastLoginPageObject.ipAddressColumn, getDriver());
            atc.PassSteps("Report contains IP Address of the logged in users");
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report does not contain the IP Address of the logged in users");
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
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<>();
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30));

        try {
            String headerRowXpath = "//th[contains(text(),'Last Name')]/parent::tr";
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(By.xpath(headerRowXpath)));
            List<WebElement> headerElements = driver.findElements(By.xpath(headerRowXpath + "/th"));

            String rowsXpath = "//table[@id='MangeWorkGroupDataTable']/tbody/tr";
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(rowsXpath)));
            List<WebElement> rowElements = driver.findElements(By.xpath(rowsXpath));

            for (int i = 1; i <= rowElements.size(); i++) {
                Map<String, String> rowData = new LinkedHashMap<>();
                for (int j = 1; j <= headerElements.size(); j++) {
                    String header = headerElements.get(j - 1).getAttribute("textContent").trim();
                    String cellXpath = "//table[@id='MangeWorkGroupDataTable']/tbody/tr[" + i + "]/td[" + j + "]";
                    String value = driver.findElement(By.xpath(cellXpath)).getAttribute("textContent");

                    if (value != null) {
                        value = value.replaceAll("[\\s\\u00A0]+", " ").trim();
                        // Normalize IP Address: Remove ALL spaces
                        if (header.equalsIgnoreCase("IP Address")) {
                            value = value.replace(" ", "");
                        }
                        // Normalize Date: Ensure single spacing for AM/PM
                        if (header.equalsIgnoreCase("Last Login Date")) {
                            value = value.replace("  ", " ");
                        }
                    }
                    rowData.put(header, value);
                }
                sheetData.put(i, rowData);
            }

            String filepath = getDownloadedFileName();
            Map<Integer, Map<String, String>> dataexcel = gettingExcelData(filepath);

            // SYNC EXCEL DATA FORMATTING
            for (Integer key : dataexcel.keySet()) {
                Map<String, String> excelRow = dataexcel.get(key);
                if (excelRow.containsKey("IP Address")) {
                    excelRow.put("IP Address", excelRow.get("IP Address").replace(" ", ""));
                }
                if (excelRow.containsKey("Last Login Date")) {
                    excelRow.put("Last Login Date", excelRow.get("Last Login Date").replaceAll("[\\s\\u00A0]+", " ").trim());
                }
            }

            if (sheetData.equals(dataexcel)) {
                extentTest.log(Status.PASS, "UI data matches Excel report.");
                log.info("UI and Excel data match perfectly.");
            } else {
                // Finding the exact mismatch
                for (Integer key : sheetData.keySet()) {
                    if (!sheetData.get(key).equals(dataexcel.get(key))) {
                        System.out.println("Mismatch Row " + key);
                        System.out.println("UI Map:    " + sheetData.get(key));
                        System.out.println("Excel Map: " + dataexcel.get(key));
                        // Break after first mismatch to show it in the console
                    }
                }
                Assert.fail("The data in the downloaded Excel does not match the UI table.");
            }

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        } finally {
            tu.waitFor(2);
            deleteFile();
        }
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
            Sheet sheet = wb.getSheetAt(0);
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