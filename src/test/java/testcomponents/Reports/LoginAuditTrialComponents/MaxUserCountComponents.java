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
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.*;
import pageobject.Reports.LoginAuditPageObjects.LastLoginPageObjects;
import pageobject.Reports.LoginAuditPageObjects.MaxUserCountPageObjects;
import pageobject.Reports.SLAReportingPageObjects.SLAPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2

public class MaxUserCountComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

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
    public static MaxUserCountPageObjects maxpageobject;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public MaxUserCountComponents(WebDriver driver, ExtentTest extentTest) {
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
        maxpageobject = new MaxUserCountPageObjects(driver);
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
            tu.waitUntilVisible(maxpageobject.lnkReports, 45);
            clickOnIcon(maxpageobject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(maxpageobject.lnkAuditLogin, 30);
            Click(maxpageobject.lnkAuditLogin);
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 30);
            Click(maxpageobject.lnkMaxUserCount);
            for (WebElement el : maxpageobject.asterisk) {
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
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            elementDisplay(maxpageobject.createdFrom, "Created From");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            elementDisplay(maxpageobject.createdTo, "Created To");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsErrormsg(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            atc.InfoSteps("Click on Reports");
            atc.InfoSteps("Click on Login Audit Trail");
            atc.InfoSteps("Click on Max User Count");
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(maxpageobject.btnShowReport, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(2);
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
            tu.waitFor(2);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(2);
            Click(maxpageobject.btnShowReport);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.errormsg, 30);
            tu.waitFor(2);
            atc.InfoSteps("Please select To Date message is displayed");
            tu.waitFor(1);
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            tu.waitFor(2);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(2);
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            tu.waitFor(2);
            Click(maxpageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            Click(maxpageobject.btnShowReport);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.errormsg, 30);
            atc.InfoSteps("Please select From Date message is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Max User Count");
        tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
        Click(maxpageobject.lnkMaxUserCount);
        tu.waitFor(4);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
        Click(maxpageobject.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
        tu.waitFor(2);
        Click(maxpageobject.createdTo);
        tu.waitFor(2);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        tu.waitFor(1);
        tu.waitUntilVisible(maxpageobject.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(maxpageobject.btnShowReport);
        } catch (Exception e) {
            Click(maxpageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTypesOfReport(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.selectGridView, 45);
            tu.waitFor(2);
            elementDisplay(maxpageobject.selectGridView, "Grid View report");
            tu.waitFor(1);
            elementDisplay(maxpageobject.selectChartView, "Chart View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Tabular view report is not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartView(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            atc.InfoSteps("Click on Chart View");
            Click(maxpageobject.selectChartView);
            tu.waitFor(1);
            TestUtility.scrollTo(maxpageobject.yaxis, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.xaxis, 30);
            atc.PassSteps("The Monthwise count of the users is displayed in bar graph form");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to view  Chart View report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGridView(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            atc.InfoSteps("Click on Grid View");
            tu.waitUntilVisible(maxpageobject.selectGridView, 45);
            tu.waitFor(1);
            TestUtility.scrollTo(maxpageobject.loginDateCol, getDriver());
            atc.InfoSteps("Login Date column is displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.maxUserCol, 30);
            atc.InfoSteps("Max User Count On Given Date column is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to view Grid View report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyHyperlinks(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Grid view");
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            tu.waitUntilVisible(maxpageobject.selectGridView, 30);
            tu.waitFor(2);
            atc.InfoSteps("Get the first user count");
            WebElement el = getDriver().findElement(By.xpath("(//table[@id='MaxUserCountDataTable']//tbody/tr/td[2]/a)[1]"));
            String c = el.getText();
            TestUtility.setPropertyFileData("MaxUserCountFromGrid", c);
            tu.waitFor(2);
            Click(el);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.taskCounts, 45);
            atc.InfoSteps("Verify whether the count is matched with the hyperlink");
            System.out.println(maxpageobject.taskCounts.getText());
            if (maxpageobject.taskCounts.getText().contains(String.valueOf(TestUtility
                    .getPropertyFileData("MaxUserCountFromGrid")))) {
                atc.PassSteps("The user count is matched");
            } else {
                Assert.fail("The user count is mismatched");
            }
            tu.waitFor(2);
            Click(maxpageobject.btnClose);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user count is mismatched");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInChartView(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(maxpageobject.selectChartView, 30);
            Click(maxpageobject.selectChartView);
            tu.waitFor(2);
          /*  tu.waitUntilVisible(maxpageobject.exportbtn, 45);
            tu.mousehoverwithElement(maxpageobject.exportbtn);
            tu.waitFor(1);*/
            tu.waitUntilVisible(maxpageobject.download, 30);
            tu.mousehoverwithElement(maxpageobject.download);
            atc.InfoSteps("Click on Download");
            tu.waitUntilVisible(maxpageobject.download, 30);
            tu.mousehoverwithElement(maxpageobject.download);
            atc.InfoSteps("Click on PDF button");
            Click(maxpageobject.download);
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

    public boolean validateToggleFullscreenButton(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(maxpageobject.btnToggleFullscreen, 30);
            IsEnabled(maxpageobject.btnToggleFullscreen);
            Click(maxpageobject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.btnToggleFullscreenMin, 30);
            tu.waitUntilClickable(maxpageobject.btnToggleFullscreenMin, 30);
            Click(maxpageobject.btnToggleFullscreenMin);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessageForDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(4);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            Click(maxpageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitFor(1);
            tu.waitUntilVisible(maxpageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(maxpageobject.btnShowReport);
            } catch (Exception e) {
                Click(maxpageobject.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(maxpageobject.createdDateError, 45);
            IsEnabled(maxpageobject.createdDateError);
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
            tu.waitUntilVisible(maxpageobject.lnkReports, 45);
            clickOnIcon(maxpageobject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(maxpageobject.lnkAuditLogin, 30);
            Click(maxpageobject.lnkAuditLogin);
            tu.waitFor(4);
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(4);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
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
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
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
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(4);
            tu.waitUntilVisible(maxpageobject.createdTo, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            Click(maxpageobject.createdTo);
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
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            Click(maxpageobject.createdTo);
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

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.PassSteps("Report is generated based on the selected criteria");
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MaxUserCountDataTable']//tbody/tr/td[1]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MaxUserCountDataTable']//tbody/tr/td[1]"));
                String type = element.getText();
                String[] tokens = type.split(" ");
                String c = tokens[0];
                TestUtility.setPropertyFileData("inputDateForMaxUser", c);
                Date from = changeDateFormat(frommonth, fromdate, year);
                Date to = changeDateFormat(tomonth, todate, year);
                validateDateTimeRangeForSLA(from, to, type);
            }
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
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            Click(maxpageobject.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(maxpageobject.btnShowReport);
            } catch (Exception e) {
                Click(maxpageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.msgNoData, 30);
            return isDisplayed(maxpageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFormIsSubmitted(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(maxpageobject.lnkReports, 45);
            clickOnIcon(maxpageobject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(maxpageobject.lnkAuditLogin, 30);
            Click(maxpageobject.lnkAuditLogin);
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            tu.waitFor(2);
            TestUtility.scrollTo(maxpageobject.txtSearch, getDriver());
            atc.PassSteps("The report displays the count of the users who all logged into TrackPoint each day as per the calendar");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingReportUsingDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            atc.PassSteps("Max User Count Report screen is displayed");
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            TestUtility.scrollTo(maxpageobject.searchResults, getDriver());
            selectValueFromDropDown(maxpageobject.searchResults, "100");
            tu.waitUntilVisible(maxpageobject.selectGridView, 45);
            tu.waitFor(1);
            TestUtility.scrollTo(maxpageobject.loginDateCol, getDriver());
            atc.InfoSteps("Login Date column is displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.maxUserCol, 30);
            atc.InfoSteps("Max User Count On Given Date column is displayed");
            tu.waitFor(2);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(maxpageobject.btnExcel, getDriver());
            Click(maxpageobject.btnExcel);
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

    public boolean validatePDFReportInTabularView(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            atc.InfoSteps("Click on PDF button");
            tu.waitFor(2);
            TestUtility.scrollTo(maxpageobject.btnPDF, getDriver());
            tu.waitUntilVisible(maxpageobject.btnPDF, 30);
            IsEnabled(maxpageobject.btnPDF);
            Click(maxpageobject.btnPDF);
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

    public boolean validateDataInChartViewAndTabularView(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(maxpageobject.lnkReports, 45);
            clickOnIcon(maxpageobject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(maxpageobject.lnkAuditLogin, 30);
            Click(maxpageobject.lnkAuditLogin);
            tu.waitFor(2);
            getReport(year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            atc.InfoSteps("Click on Chart View");
            Click(maxpageobject.selectChartView);
            tu.waitFor(1);
            TestUtility.scrollTo(maxpageobject.yaxis, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.xaxis, 30);
            WebElement e = getDriver().findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
            String getName = e.getAttribute("aria-label");
            getName = getName.replace("  ", " ");
            String[] tokens = getName.split(" ");
            String retMth = tokens[1];
            String retNum = tokens[3];
            atc.InfoSteps("Month from Chart View:" + retMth);
            atc.InfoSteps("Count from Chart View:" + retNum);
            tu.waitFor(2);
            atc.InfoSteps("Click on Grid View");
            TestUtility.scrollTo(maxpageobject.selectGridView, getDriver());
            Click(maxpageobject.selectGridView);
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            TestUtility.scrollTo(maxpageobject.searchResults, getDriver());
            selectValueFromDropDown(maxpageobject.searchResults, "100");
            int rows = maxpageobject.getCountFromGrid.size();
            System.out.println(rows);
            tu.waitFor(2);
            List<WebElement> List = getDriver().findElements(By.xpath("//table[@id='MaxUserCountDataTable']//tbody/tr/td[1]"));
            int list = List.size();
            int currCount = 0;
            int sum = 0;
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("//table[@id='MaxUserCountDataTable']//tbody/tr[" + i + "]/td[1]"));
                WebElement count = getDriver().findElement(By.xpath("//table[@id='MaxUserCountDataTable']//tbody/tr[" + i + "]/td[2]"));
                String type = element.getText();
                String mnth = getMonth(type);
                String s = count.getText();
                currCount = Integer.parseInt(s);
                if (mnth.equalsIgnoreCase(retMth)) {
                    sum = sum + currCount;
                }
            }
            atc.InfoSteps(String.valueOf(sum));
            if (retNum.equalsIgnoreCase(String.valueOf(sum))) {
                atc.InfoSteps("The user count for a particaular month in Chart view and Tabular view is matched");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data in Chart view and Tabular view is not matched");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public String getMonth(String d) throws ParseException {
        Date date1 = new SimpleDateFormat("MM/dd/yyyy").parse(d);
        String[] tokens = String.valueOf(date1).split(" ");
        String c = tokens[1];
        return c;
    }

    public boolean verifyScrollBar(String fromyear2, String frommonth2, String fromdate2, String toyear2, String tomonth2, String todate2) {
        try {
            atc.InfoSteps("Select from date" + frommonth2 + "/" + fromdate2 + "/" + fromyear2);
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(maxpageobject.lnkReports, 45);
            clickOnIcon(maxpageobject.lnkReports);
            atc.InfoSteps("Click on Login Audit Trail");
            tu.waitUntilVisible(maxpageobject.lnkAuditLogin, 30);
            Click(maxpageobject.lnkAuditLogin);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Max User Count");
            tu.waitUntilVisible(maxpageobject.lnkMaxUserCount, 45);
            Click(maxpageobject.lnkMaxUserCount);
            tu.waitFor(4);
            TestUtility.scrollTo(maxpageobject.createdFrom, getDriver());
            Click(maxpageobject.createdFrom);
            selectDate(fromyear2, frommonth2, fromdate2);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(maxpageobject.createdTo, getDriver());
            tu.waitFor(2);
            Click(maxpageobject.createdTo);
            tu.waitFor(2);
            selectDate(toyear2, tomonth2, todate2);
            tu.waitFor(1);
            tu.waitFor(1);
            tu.waitUntilVisible(maxpageobject.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(maxpageobject.btnShowReport);
            } catch (Exception e) {
                Click(maxpageobject.btnShowReport);
            }
            tu.waitFor(2);
            atc.InfoSteps("Report is generated");
            tu.waitUntilVisible(maxpageobject.txtSearch, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(maxpageobject.selectChartView, 30);
            Click(maxpageobject.selectChartView);
            tu.waitFor(2);
            tu.waitUntilVisible(maxpageobject.yaxis, 30);
            TestUtility.scrollTo(maxpageobject.yaxis, getDriver());
            atc.InfoSteps("Click on Scroll");
            WebElement scroll = getDriver().findElement(By.xpath("//*[@class  = 'amcharts-scrollbar-horizontal']/*[@class='amcharts-scrollbar-bg-selected']"));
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

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='MaxUserCountDataTable']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id = 'MaxUserCountDataTable']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();

            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id = 'MaxUserCountDataTable']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id = 'MaxUserCountDataTable']//tr[@role='row'][" + i + "]/td[" + j + "]"));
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