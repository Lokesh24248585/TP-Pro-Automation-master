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
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.LoginAuditPageObjects.LoginAnalysisPageObjects;
import pageobject.Reports.ReportsPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class LoginAnalysisComponent extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static LoginAnalysisPageObjects loginAnalysisPageObjects;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    ReportsPageObject reportsPageObject;
    WebDriver driver;

    public LoginAnalysisComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        reportsPageObject = new ReportsPageObject(driver);
        loginAnalysisPageObjects = new LoginAnalysisPageObjects(driver);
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

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.taskSummaryPageobject = (TaskSummaryPageObject) pageobject;
    }

    public static boolean status = true;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public void clickOnReportHeaderLink() {
        getDriver().navigate().refresh();
        tu.waitFor(10);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(8);
        tu.waitFor(6);
        clickOnIcon(loginAnalysisPageObjects.lnkReports);
        tu.waitFor(4);
    }

    public void clickOnLoginAuditTrail() {

        Click(loginAnalysisPageObjects.lnkLoginAuditTrail);
    }

    public void clickOnLoginAnalysis() {

        Click(loginAnalysisPageObjects.lnkLoginAnalysis);
        tu.waitFor(4);
    }

    public boolean validateUserOnLoginAnaylsis() {
        extentTest.log(Status.INFO, "User is on Ageing Report Page");
        Allure.step("User is on Ageing Report Page");
        log.info("User is on Ageing Report Page");
        IsEnabled(loginAnalysisPageObjects.btnShowReport);
        IsEnabled(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
        return true;
    }

    public boolean validateUserOnFieldsOnTheScreen() {
        try {
            extentTest.log(Status.INFO, "Show Report Button is displayed");
            Allure.step("Show Report Button is displayed");
            log.info("Show Report Button is displayed");
            IsEnabled(loginAnalysisPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "WorkGroup DropDown is displayed");
            Allure.step("WorkGroup DropDown is displayed");
            log.info("WorkGroup DropDown is displayed");
            IsEnabled(loginAnalysisPageObjects.workGroupDropDown);
            extentTest.log(Status.INFO, "From date and To date fields are displayed");
            Allure.step("From date and To date fields are displayed");
            log.info("From date and To date fields are displayed");
            IsEnabled(loginAnalysisPageObjects.fromDate);
            IsEnabled(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "FirstName, LastName and UserName textfield are displayed");
            Allure.step("FirstName, LastName and UserName textfield are displayed");
            log.info("FirstName, LastName and UserName textfield are displayed");
            IsEnabled(loginAnalysisPageObjects.txtFirstName);
            IsEnabled(loginAnalysisPageObjects.txtLastName);
            IsEnabled(loginAnalysisPageObjects.txtUsername);
            return true;
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "login Analysis fields are not displayed. Exception : " + e.getMessage());
            Allure.step("login Analysis fields are not displayed : " + e.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(e.getMessage());

            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateEmptyFieldsValidationMessage() {
        try {
            extentTest.log(Status.INFO, "Click on Show Report Button");
            Allure.step("Click on Show Report Button");
            log.info("Click on Show Report Button");
            Click(loginAnalysisPageObjects.workGroupDropDown);
            Click(loginAnalysisPageObjects.selectAllworkGrp);
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Mandatory fields error message is displayed");
            Allure.step("Mandatory fields error message is displayed");
            log.info("Mandatory fields error message is displayed");
            IsEnabled(loginAnalysisPageObjects.workGroupValidationMessage);
            Click(loginAnalysisPageObjects.workGroupDropDown);
            Click(loginAnalysisPageObjects.selectAllworkGrp);
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            Click(loginAnalysisPageObjects.btnShowReport);
            IsEnabled(loginAnalysisPageObjects.fromDateValidationMessage);
            Click(loginAnalysisPageObjects.fromDate);
            selectDate("2023", "Jul", "10");
            Click(loginAnalysisPageObjects.btnShowReport);
            IsEnabled(loginAnalysisPageObjects.toDateValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Mandatory fields error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Mandatory fields error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessage() {
        try {
            tu.waitFor(2);
            Click(loginAnalysisPageObjects.fromDate);
            selectDate("2023", "Jan", "15");
            TestUtility.scrollTo(loginAnalysisPageObjects.toDate, getDriver());
            Click(loginAnalysisPageObjects.toDate);
            selectDate("2022", "Jan", "15");
            Click(loginAnalysisPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            IsEnabled(loginAnalysisPageObjects.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Incorrect date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Incorrect date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateListOfWorkGroups(String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            extentTest.log(Status.INFO, "Click and Select the WorkGroups from the WorkGroup dropdown");
            Allure.step("Click and Select the WorkGroups from the WorkGroup dropdown");
            log.info("Click and Select the WorkGroups from the WorkGroup dropdown");
            Click(loginAnalysisPageObjects.workGroupDropDown);
            Click(loginAnalysisPageObjects.selectAllworkGrp);
            IsEnabled(loginAnalysisPageObjects.workGroupDropDownValueAutomation);
            IsEnabled(loginAnalysisPageObjects.workGroupDropDownValueEUGDPR);
            Click(loginAnalysisPageObjects.workGroupDropDownValueEUGDPR);
            Click(loginAnalysisPageObjects.selectAllworkGrp);
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            tu.waitFor(2);
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(loginAnalysisPageObjects.createdFrom, getDriver());
            Click(loginAnalysisPageObjects.createdFrom);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(loginAnalysisPageObjects.createdTo, getDriver());
            tu.waitFor(2);
            Click(loginAnalysisPageObjects.createdTo);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.searchResults, getDriver());
            selectValueFromDropDown(loginAnalysisPageObjects.searchResults, "100");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(loginAnalysisPageObjects.exportReportExcel, getDriver());
            Click(loginAnalysisPageObjects.exportReportExcel);
            tu.waitFor(8);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the WorkGroups. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the WorkGroups : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedField() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            loginAnalysisPageObjects.lnkReports.click();
            loginAnalysisPageObjects.lnkLoginAuditTrail.click();
            loginAnalysisPageObjects.lnkLoginAnalysis.click();
            extentTest.log(Status.INFO, "Date field is empty");
            Allure.step("Date field is empty");
            log.info("Date field is empty");
            String datestring = loginAnalysisPageObjects.fromDate.getAttribute("value");
            Assert.assertTrue(datestring.isEmpty(), "Date field is empty");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Date field is not empty. Exception : " + ex.getMessage());
            Allure.step("Date field is not empty : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedFormatInField() {
        try {
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            Click(loginAnalysisPageObjects.fromDate);
            String datestring = loginAnalysisPageObjects.fromDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The From date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpened() {
        try {
            tu.waitFor(3);
            extentTest.log(Status.INFO, "The From date calendar is opened");
            Allure.step("The From date calendar is opened");
            log.info("The From date calendar is opened");
            Click(loginAnalysisPageObjects.fromDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosed() {
        try {
            tu.waitFor(3);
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

    public boolean validateToCalendarIsOpened() {
        try {
            extentTest.log(Status.INFO, "The To date calendar is opened");
            Allure.step("The To date calendar is opened");
            log.info("The To date calendar is opened");
            Click(loginAnalysisPageObjects.toDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedFormatInFieldToDate() {
        try {
            tu.waitFor(4);
            extentTest.log(Status.INFO, "Verify whether the To date format is correct");
            Allure.step("Verify whether the To date format is correct");
            log.info("Verify whether the To date format is correct");
            Click(loginAnalysisPageObjects.toDate);
            String datestring = loginAnalysisPageObjects.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is not correct");
            Click(loginAnalysisPageObjects.lbl_headerLoginAnalysis);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportGenerated(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            Assert.assertTrue(loginAnalysisPageObjects.Tabular.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateExportToPDF() {
        TestUtility.pagescroll(250);
        Click(loginAnalysisPageObjects.exportReportPDF);
        tu.waitFor(5);
        getDownloadedFileName();
        deleteFile();
        return isDisplayed(loginAnalysisPageObjects.exportReportPDF);
    }

    public boolean validateExportToExcel() {
        Click(loginAnalysisPageObjects.exportReportExcel);
        return isDisplayed(loginAnalysisPageObjects.exportReportExcel);
    }

    public boolean validateExportToPrint() {
        return isDisplayed(loginAnalysisPageObjects.printReport);
    }

    public boolean validateSearchFieldInTable() {
        return isDisplayed(loginAnalysisPageObjects.reportTableSearch);
    }

    public boolean searchResultInTable(String username) {
        Input(loginAnalysisPageObjects.reportTableSearch, username);
        int size = driver.findElements(By.xpath("//table[@id=\"MangeWorkGroupDataTable\"]//tr[@class=\"odd\"]")).size();
        boolean status = false;
        if (size == 1) {
            status = true;
        }
        return status;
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
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year' or @class = 'year active'][text() = '" + yearvalue + "']"));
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
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month' or @class=\"month active\"][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day' or @class=\"active day\"][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public boolean validateReportGeneratedByFirstName(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Enter firstname");
            Allure.step("Enter firstname");
            String str = TestUtility.getPropertyFileData("Username");
            String[] st = str.split(" ");
            Input(loginAnalysisPageObjects.txtFirstName, st[0]);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.searchResults, getDriver());
            selectValueFromDropDown(loginAnalysisPageObjects.searchResults, "100");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(loginAnalysisPageObjects.exportReportExcel, getDriver());
            Click(loginAnalysisPageObjects.exportReportExcel);
            tu.waitFor(8);
            Assert.assertTrue(loginAnalysisPageObjects.tableDateFirstName.getText().contains(st[0]));
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportGeneratedByLastName(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Enter lastname");
            Allure.step("Enter lastname");
            String str = TestUtility.getPropertyFileData("Username");
            String st = str.substring(str.lastIndexOf(" ")).trim();
            Input(loginAnalysisPageObjects.txtLastName, st);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.searchResults, getDriver());
            selectValueFromDropDown(loginAnalysisPageObjects.searchResults, "100");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(loginAnalysisPageObjects.exportReportExcel, getDriver());
            Click(loginAnalysisPageObjects.exportReportExcel);
            tu.waitFor(8);
            Assert.assertTrue(loginAnalysisPageObjects.tableDateLastName.getText().contains(st));
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportGeneratedByUserName(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Enter Username");
            Allure.step("Enter Username");
            String str = TestUtility.getPropertyFileData("UID");
            Input(loginAnalysisPageObjects.txtUsername, str);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.searchResults, getDriver());
            selectValueFromDropDown(loginAnalysisPageObjects.searchResults, "100");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(loginAnalysisPageObjects.exportReportExcel, getDriver());
            Click(loginAnalysisPageObjects.exportReportExcel);
            tu.waitFor(8);
            Assert.assertTrue(loginAnalysisPageObjects.tableDateUserName.getText().equalsIgnoreCase(str));
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyWorkGroupInReport(String workgroupSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroupSelect, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("User is able to select multiple values for Workgroup");
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.reportTableSearch, getDriver());
            tu.waitFor(3);
            tu.waitUntilVisible(loginAnalysisPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(loginAnalysisPageObjects.searchResults, getDriver());
            selectValueFromDropDown(loginAnalysisPageObjects.searchResults, "100");
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(loginAnalysisPageObjects.exportReportExcel, getDriver());
            Click(loginAnalysisPageObjects.exportReportExcel);
            tu.waitFor(8);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to select multiple workgroups and the selected workgroup is not present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Login Analysis");
        tu.waitUntilVisible(loginAnalysisPageObjects.lnkLoginAnalysis, 45);
        Click(loginAnalysisPageObjects.lnkLoginAnalysis);
        tu.waitFor(4);
        tu.waitUntilVisible(loginAnalysisPageObjects.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        TestUtility.scrollTo(loginAnalysisPageObjects.selectWorkgroup, getDriver());
        Click(loginAnalysisPageObjects.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(loginAnalysisPageObjects.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(loginAnalysisPageObjects.selectWorkgroup);
        tu.waitFor(3);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(loginAnalysisPageObjects.createdFrom, getDriver());
        Click(loginAnalysisPageObjects.createdFrom);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(loginAnalysisPageObjects.createdTo, getDriver());
        tu.waitFor(2);
        Click(loginAnalysisPageObjects.createdTo);
        tu.waitFor(2);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        tu.waitFor(1);
        tu.waitUntilVisible(loginAnalysisPageObjects.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(loginAnalysisPageObjects.btnShowReport);
        } catch (Exception e) {
            Click(loginAnalysisPageObjects.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }


    public boolean validateReportGeneratedByIncorrectUserName(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Enter Username");
            Allure.step("Enter Username");
            Input(loginAnalysisPageObjects.txtUsername, "871628316");
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            Assert.assertTrue(loginAnalysisPageObjects.noDataMsg.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateUserNameLoginCount(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnLoginAuditTrail();
            clickOnLoginAnalysis();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(loginAnalysisPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(loginAnalysisPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Enter Username");
            Allure.step("Enter Username");
            String str = TestUtility.getPropertyFileData("UID");
            Input(loginAnalysisPageObjects.txtUsername, str);
            Click(loginAnalysisPageObjects.btnShowReport);
            tu.waitFor(10);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            int logincount = Integer.parseInt(loginAnalysisPageObjects.tableDateLoginCount.getText());
            Assert.assertTrue(logincount > 0);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();

        // 1. Get Rows from the Scroll Body (Table with ID)
        List<WebElement> rows = driver.findElements(By.xpath("//div[contains(@class,'dataTables_scrollBody')]//table[@id='MangeWorkGroupDataTable']/tbody/tr"));

        // 2. Get Headers from the Scroll Head (Table without ID)
        List<WebElement> headercolumn = driver.findElements(By.xpath("//div[contains(@class,'dataTables_scrollHead')]//table[contains(@class,'dataTable')]//th"));

        int rowCount = rows.size();
        int colCount = headercolumn.size();

        System.out.println("Total Rows found in UI: " + rowCount);
        System.out.println("Total Headers found in UI: " + colCount);

        // 3. Loop through the UI Table
        for (int i = 1; i <= rowCount; i++) {
            Map<String, String> rowData = new LinkedHashMap<String, String>();

            for (int j = 1; j <= colCount; j++) {
                // Dynamic XPath for Header (ScrollHead)
                String headerXpath = "(//div[contains(@class,'dataTables_scrollHead')]//table[contains(@class,'dataTable')]//th)[" + j + "]";
                String header = driver.findElement(By.xpath(headerXpath)).getText();

                // Dynamic XPath for Cell (ScrollBody)
                String cellXpath = "(//div[contains(@class,'dataTables_scrollBody')]//table[@id='MangeWorkGroupDataTable']/tbody/tr)[" + i + "]/td[" + j + "]";
                WebElement columnCell = driver.findElement(By.xpath(cellXpath));

                String value = columnCell.getText().trim();
                rowData.put(header, value);
            }
            sheetData.put(Integer.valueOf(i), rowData);
        }

        System.out.println("Captured UI Data: " + sheetData);

        // 4. Validation against Downloaded Excel
        String filepath = getDownloadedFileName();
        Map<Integer, Map<String, String>> dataExcel = new HashMap<>();
        dataExcel = gettingExcelData(filepath);

        boolean status = sheetData.equals(dataExcel);

        if (status) {
            extentTest.log(Status.PASS, "Verification Successful: UI Table data matches the Downloaded Excel report.");
            Allure.step("Verification Successful: UI Table data matches the Downloaded Excel report", io.qameta.allure.model.Status.PASSED);
            log.info("Downloaded report is equal to application report");
        } else {
            extentTest.log(Status.FAIL, "Verification Failed: UI Table data does not match the Downloaded Excel report.");
            Allure.step("Verification Failed: UI Table data does not match the Downloaded Excel report", io.qameta.allure.model.Status.FAILED);
            log.error("Data Mismatch found between UI and Excel.");
            Assert.fail("Downloaded report is not matching with application report");
        }

        // Cleanup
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