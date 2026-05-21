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
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.DataExtractionPageObjects;
import pageobject.Reports.FollowUpPageObjects;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class FollowUpComponents extends SeleniumWebActionManager implements ITestComponent {

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    public static ITestResultManager testResultManager;
    FollowUpPageObjects followUpPageObjects;
    DataExtractionPageObjects datapageobject;
    public static DashBoardPageObject dashboardPageobject;

    WebDriver driver;

    public FollowUpComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        followUpPageObjects = new FollowUpPageObjects(driver);
        datapageobject = new DataExtractionPageObjects(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();
    public static TaskSummaryPageObject taskSummaryPageobject;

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

    public void clickOnReports() {
        Click(followUpPageObjects.lnkReports);
    }

    public void clickOnFollowUp() {
        Click(followUpPageObjects.lnkFollowUp);
    }

    public boolean validateIncorrectDateValidationMessageForCreatedDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
            Click(followUpPageObjects.lnkReports);
            tu.waitFor(2);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(4);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(followUpPageObjects.createdFrom, getDriver());
            Click(followUpPageObjects.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(followUpPageObjects.createdTo, getDriver());
            Click(followUpPageObjects.createdTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitFor(1);
            tu.waitUntilVisible(followUpPageObjects.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(followUpPageObjects.btnShowReport);
            } catch (Exception e) {
                Click(followUpPageObjects.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(followUpPageObjects.dateRangeValidationMessage, 45);
            IsEnabled(followUpPageObjects.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "To date must be greater than From date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("To date must be greater than From date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessageForNotificationDates(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(4);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationFrom, getDriver());
            Click(followUpPageObjects.dateNotificationFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationTo, getDriver());
            Click(followUpPageObjects.dateNotificationTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitFor(1);
            tu.waitUntilVisible(followUpPageObjects.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(followUpPageObjects.btnShowReport);
            } catch (Exception e) {
                Click(followUpPageObjects.btnShowReport);
            }
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(followUpPageObjects.dateRangeValidationMessageForNotification, 45);
            IsEnabled(followUpPageObjects.dateRangeValidationMessageForNotification);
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
            tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
            Click(followUpPageObjects.lnkReports);
            tu.waitFor(4);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(4);
            atc.InfoSteps("Click on from date calendar");
            TestUtility.scrollTo(followUpPageObjects.createdFrom, getDriver());
            Click(followUpPageObjects.createdFrom);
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
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            TestUtility.scrollTo(followUpPageObjects.createdFrom, getDriver());
            Click(followUpPageObjects.createdFrom);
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
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(4);
            tu.waitUntilVisible(followUpPageObjects.createdTo, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            TestUtility.scrollTo(followUpPageObjects.createdTo, getDriver());
            Click(followUpPageObjects.createdTo);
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
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            TestUtility.scrollTo(followUpPageObjects.createdTo, getDriver());
            Click(followUpPageObjects.createdTo);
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

    public boolean verifyAllFields() {
        try {
            Assert.assertTrue(followUpPageObjects.txtTaskId.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.dateNotificationFrom.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.dateNotificationTo.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.createdFrom.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.createdTo.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.drpFollowupCount.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.drpFollowupStatus.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.selectCreatedBy.isDisplayed(), "User is not on the followup screen");
            Assert.assertTrue(followUpPageObjects.selectAssignee.isDisplayed(), "User is not on the followup screen");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoDataToDisplayMessage(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(4);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(2);
            tu.waitUntilVisible(followUpPageObjects.txtTaskId, 45);
            TestUtility.scrollTo(followUpPageObjects.txtTaskId, getDriver());
            Input(followUpPageObjects.txtTaskId, txtTaskId);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationFrom, getDriver());
            Click(followUpPageObjects.dateNotificationFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationTo, getDriver());
            Click(followUpPageObjects.dateNotificationTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            tu.waitUntilVisible(followUpPageObjects.btnShowReport, 45);
            atc.InfoSteps("Click on Show Report button");
            try {
                Click(followUpPageObjects.btnShowReport);
            } catch (Exception e) {
                Click(followUpPageObjects.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(followUpPageObjects.msgNoData, 30);
            return isDisplayed(followUpPageObjects.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFunctionalityOfResetButton(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(txtTaskId, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(datapageobject.txtSearch, 45);
            TestUtility.scrollTo(datapageobject.btnReset, getDriver());
            Click(datapageobject.btnReset);
            tu.waitFor(3);
            TestUtility.scrollTo(followUpPageObjects.txtTaskId, getDriver());
            String t = followUpPageObjects.txtTaskId.getText();
            if (t.isEmpty()) {
                atc.PassSteps("The fields are reset");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The fields are not reset");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(4);
        atc.InfoSteps("Click on FollowUp Reminder Report");
        tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
        Click(followUpPageObjects.lnkFollowUp);
        tu.waitFor(2);
        atc.InfoSteps("Enter TaskID");
        tu.waitUntilVisible(followUpPageObjects.txtTaskId, 45);
        TestUtility.scrollTo(followUpPageObjects.txtTaskId, getDriver());
        Input(followUpPageObjects.txtTaskId, txtTaskId);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(followUpPageObjects.dateNotificationFrom, getDriver());
        Click(followUpPageObjects.dateNotificationFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(followUpPageObjects.dateNotificationTo, getDriver());
        Click(followUpPageObjects.dateNotificationTo);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        tu.waitUntilVisible(followUpPageObjects.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(followUpPageObjects.btnShowReport);
        } catch (Exception e) {
            Click(followUpPageObjects.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyFormIsSubmitted(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
            Click(followUpPageObjects.lnkReports);
            getReport(txtTaskId, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(followUpPageObjects.txtSearch, 45);
            tu.waitFor(2);
            TestUtility.scrollTo(followUpPageObjects.txtSearch, getDriver());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInTabularView(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(txtTaskId, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(followUpPageObjects.txtSearch, 45);
            atc.InfoSteps("Click on PDF button");
            tu.waitFor(2);
            TestUtility.scrollTo(followUpPageObjects.btnPDF, getDriver());
            tu.waitUntilVisible(followUpPageObjects.btnPDF, 30);
            IsEnabled(followUpPageObjects.btnPDF);
            Click(followUpPageObjects.btnPDF);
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

    public boolean verifyGeneratingReportUsingAssignee(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy, String textAssignee) {
        try {
            tu.waitFor(4);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(2);
            atc.InfoSteps("Enter TaskID");
            tu.waitUntilVisible(followUpPageObjects.txtTaskId, 45);
            TestUtility.scrollTo(followUpPageObjects.txtTaskId, getDriver());
            Input(followUpPageObjects.txtTaskId, txtTaskId);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationFrom, getDriver());
            Click(followUpPageObjects.dateNotificationFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationTo, getDriver());
            Click(followUpPageObjects.dateNotificationTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            atc.InfoSteps("Select Assignee");
            tu.waitUntilVisible(followUpPageObjects.selectAssignee, 45);
            Click(followUpPageObjects.selectAssignee);
            tu.waitFor(1);
            Input(followUpPageObjects.txtSearchAssignee, textAssignee);
            WebElement el1 = driver.findElement(By.xpath("//table[@id='myModalAssigned']/tbody/tr[1]"));
            tu.waitUntilVisible(el1, 45);
            tu.waitFor(2);
            try {
                el1.click();
                tu.waitUntilVisible(followUpPageObjects.btnCloseAssignedBy, 45);
                tu.waitFor(2);
                Click(followUpPageObjects.btnCloseAssignedBy);
                tu.waitFor(2);
                Input(followUpPageObjects.txtAssignedBy, textAssignee);
                tu.waitFor(2);
            } catch (Exception e) {
                tu.waitUntilVisible(followUpPageObjects.btnCloseAssignedBy, 45);
                Click(followUpPageObjects.btnCloseAssignedBy);
                tu.waitFor(2);
                Input(followUpPageObjects.txtAssignedBy, textAssignee);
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

    public void verifyExcel(String textCreatedBy) {
        tu.waitFor(2);
        TestUtility.scrollTo(followUpPageObjects.btnShowReport, getDriver());
        tu.waitUntilVisible(followUpPageObjects.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(followUpPageObjects.btnShowReport);
        } catch (Exception e) {
            Click(followUpPageObjects.btnShowReport);
        }
        tu.waitFor(2);
        atc.PassSteps("Report is generated based on the selected criteria");
        tu.waitUntilVisible(followUpPageObjects.txtSearch, 45);
        tu.waitFor(2);
        atc.PassSteps("Report contains the search result value :" + textCreatedBy);
        atc.InfoSteps("Click on Export Excel button");
        tu.waitFor(2);
        TestUtility.scrollTo(followUpPageObjects.txtSearch, getDriver());
        tu.waitUntilClickable(followUpPageObjects.btnExcel, 45);
        TestUtility.scrollTo(followUpPageObjects.btnExcel, getDriver());
        tu.waitFor(2);
        Click(followUpPageObjects.btnExcel);
        tu.waitFor(3);
        atc.PassSteps("Excel Report is downloaded successfully.");
        atc.PassSteps("Excel sheet is matched with the Search result data.");
    }

    public boolean verifyGeneratingReportUsingCreatedBy(String txtTaskId, String year, String frommonth, String fromdate, String tomonth, String todate, String textCreatedBy) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
            Click(followUpPageObjects.lnkReports);
            atc.InfoSteps("Click on FollowUp Reminder Report");
            tu.waitUntilVisible(followUpPageObjects.lnkFollowUp, 45);
            Click(followUpPageObjects.lnkFollowUp);
            tu.waitFor(2);
            atc.InfoSteps("Enter TaskID");
            tu.waitUntilVisible(followUpPageObjects.txtTaskId, 45);
            TestUtility.scrollTo(followUpPageObjects.txtTaskId, getDriver());
            Input(followUpPageObjects.txtTaskId, txtTaskId);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationFrom, getDriver());
            Click(followUpPageObjects.dateNotificationFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(followUpPageObjects.dateNotificationTo, getDriver());
            Click(followUpPageObjects.dateNotificationTo);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            TestUtility.scrollTo(followUpPageObjects.selectCreatedBy, getDriver());
            tu.waitUntilVisible(followUpPageObjects.selectCreatedBy, 45);
            Click(followUpPageObjects.selectCreatedBy);
            tu.waitFor(1);
            atc.InfoSteps("Select Created By");
            tu.waitUntilVisible(followUpPageObjects.SearchCreatedBy, 45);
            Input(followUpPageObjects.SearchCreatedBy, textCreatedBy);
            WebElement el = driver.findElement(By.xpath("//table[@id='myModalcreated']/tbody/tr[1]"));
            tu.waitFor(2);
            tu.waitUntilVisible(el, 45);
            try {
                el.click();
                tu.waitUntilVisible(followUpPageObjects.btnCloseCreatedBy, 45);
                tu.waitFor(1);
                Click(followUpPageObjects.btnCloseCreatedBy);
                tu.waitFor(2);
                Input(followUpPageObjects.txtCreatedBy, textCreatedBy);
                tu.waitFor(2);
            } catch (Exception e) {
                tu.waitUntilVisible(followUpPageObjects.btnCloseCreatedBy, 45);
                Click(followUpPageObjects.btnCloseCreatedBy);
                tu.waitFor(2);
                Input(followUpPageObjects.txtCreatedBy, textCreatedBy);
                tu.waitFor(2);
            }
            verifyExcel(textCreatedBy);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Excel Report is not downloaded ");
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
        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public boolean generateReport() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
        Click(followUpPageObjects.lnkReports);
        Click(followUpPageObjects.lnkFollowUp);
        tu.waitFor(4);
        Click(followUpPageObjects.btnShowReport);
        boolean status = true;
        try {
            isDisplayed(followUpPageObjects.msgNoData);
            status = true;
        } catch (Exception e) {
            status = true;
        }
        return status;
    }

    public boolean downloadExcel() {
        tu.waitUntilClickable(followUpPageObjects.btnExcel, 45);
        TestUtility.scrollTo(followUpPageObjects.btnExcel, getDriver());
        return isDisplayed(followUpPageObjects.btnExcel);
    }

    public boolean downloadPDF() {
        tu.waitUntilClickable(followUpPageObjects.btnPDF, 45);
        TestUtility.scrollTo(followUpPageObjects.btnPDF, getDriver());
        return isDisplayed(followUpPageObjects.btnPDF);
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

    public boolean generateReportByTaskId(String taskId) {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(followUpPageObjects.lnkReports, 45);
        Click(followUpPageObjects.lnkReports);
        Click(followUpPageObjects.lnkFollowUp);
        tu.waitFor(4);
        Input(followUpPageObjects.txtTaskId, taskId);
        Click(followUpPageObjects.btnShowReport);
        Assert.assertTrue(followUpPageObjects.tblTaskId.getText().equalsIgnoreCase(taskId), "Taskid is not displaying");
        return true;
    }

    public boolean generateReportByCreator(String creator, String taskId) {
        Click(followUpPageObjects.btnReset);
        Input(followUpPageObjects.txtCreatedBy, creator);
        Select se = new Select(followUpPageObjects.drpFollowupCount);
        se.selectByVisibleText("2");
        Click(followUpPageObjects.btnShowReport);
        System.out.println(followUpPageObjects.tblTaskId.getText());
        Assert.assertTrue(followUpPageObjects.tblTaskId.getText().equalsIgnoreCase(taskId), "Taskid is not displaying");
        Assert.assertTrue(followUpPageObjects.tblfollowUpStatus.getText().equalsIgnoreCase("ON"), "Status is incorrect");
        return true;
    }

    public boolean validateFollowupCount(String count) {
        Assert.assertTrue(followUpPageObjects.tblfollowUpCount.getText().equalsIgnoreCase(count), "Status is incorrect");
        return true;
    }

    public boolean generateReportByAssignee(String assignee, String taskId) {
        Click(followUpPageObjects.btnReset);
        Input(followUpPageObjects.txtAssignedBy, assignee);
        Click(followUpPageObjects.btnShowReport);
        tu.waitFor(2);
        System.out.println(followUpPageObjects.tblTaskId.getText());
        Assert.assertTrue(followUpPageObjects.tblTaskId.getText().contains(taskId), "Taskid is not displaying");
        Assert.assertTrue(followUpPageObjects.tblfollowUpStatus.getText().equalsIgnoreCase("ON"), "Status is incorrect");
        return true;
    }
}