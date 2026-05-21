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
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.ReconcilationPageObjects;
import pageobject.Reports.ReportsPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.*;

@Log4j2
public class ReconcilationComponent extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ReconcilationPageObjects reconcilationPageObjects;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ReportsPageObject reportsPageObject;
    WebDriver driver;

    public ReconcilationComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        reportsPageObject = new ReportsPageObject(driver);
        reconcilationPageObjects = new ReconcilationPageObjects(driver);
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
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        tu.waitFor(2);
        tu.waitFor(4);
        clickOnIcon(reconcilationPageObjects.lnkReports);
        tu.waitFor(4);
    }

    public void clickOnReconciliation() {
        clickOnIcon(reconcilationPageObjects.lnkReconciliation);
    }

    /*public boolean validateUserOnReconcilation() {
        extentTest.log(Status.INFO, "User is on Reconcilation Report Page");
        Allure.step("User is on Reconcilation Report Page");
        log.info("User is on Reconcilation Report Page");
        IsEnabled(reconcilationPageObjects.btnShowReport);
        IsEnabled(reconcilationPageObjects.headerTxtReconciliation);
        return true;
    }*/

    public boolean validateUserOnReconcilation() {
        try {
            extentTest.log(Status.INFO, "User is on Reconcilation Report Page");
            Allure.step("User is on Reconcilation Report Page");
            log.info("User is on Reconcilation Report Page");

            // 1. Wait for the page to stabilize after the click
            tu.waitFor(3);

            // 2. Explicitly wait for the specific 'new' element to appear in the DOM
            tu.waitUntilVisible(reconcilationPageObjects.btnShowReport, 30);

            // 3. Perform the check
            boolean isBtnEnabled = IsEnabled(reconcilationPageObjects.btnShowReport);
            boolean isHeaderVisible = IsEnabled(reconcilationPageObjects.headerTxtReconciliation);

            return isBtnEnabled && isHeaderVisible;

        } catch (StaleElementReferenceException e) {
            // 4. Fallback: If it still goes stale, try one more time (Auto-healing)
            atc.InfoSteps("Caught stale element, retrying validation...");
            tu.waitFor(1);
            return IsEnabled(reconcilationPageObjects.btnShowReport);
        }
    }

    public boolean validateUserOnFieldsOnTheScreen() {
        try {
            extentTest.log(Status.INFO, "Show Report Button is displayed");
            Allure.step("Show Report Button is displayed");
            log.info("Show Report Button is displayed");
            IsEnabled(reconcilationPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "WorkGroup DropDown is displayed");
            Allure.step("WorkGroup DropDown is displayed");
            log.info("WorkGroup DropDown is displayed");
            IsEnabled(reconcilationPageObjects.workGroupDropDown);
            extentTest.log(Status.INFO, "From date and To date fields are displayed");
            Allure.step("From date and To date fields are displayed");
            log.info("From date and To date fields are displayed");
            IsEnabled(reconcilationPageObjects.fromDate);
            IsEnabled(reconcilationPageObjects.toDate);
            return true;
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Reconcilation Report fields are not displayed. Exception : " + e.getMessage());
            Allure.step("Reconcilation Report fields are not displayed : " + e.getMessage(), io.qameta.allure.model.Status.FAILED);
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
            Click(reconcilationPageObjects.workGroupDropDown);
            Click(reconcilationPageObjects.selectAllworkGrp);
            Click(reconcilationPageObjects.headerTxtReconciliation);
            Click(reconcilationPageObjects.btnShowReport);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Mandatory fields error message is displayed");
            Allure.step("Mandatory fields error message is displayed");
            log.info("Mandatory fields error message is displayed");
            IsEnabled(reconcilationPageObjects.workGroupValidationMessage);
            Click(reconcilationPageObjects.workGroupDropDown);
            Click(reconcilationPageObjects.selectAllworkGrp);
            Click(reconcilationPageObjects.headerTxtReconciliation);
            Click(reconcilationPageObjects.btnShowReport);
            IsEnabled(reconcilationPageObjects.fromDateValidationMessage);
            Click(reconcilationPageObjects.fromDate);
            selectDate("2023", "Jul", "10");
            Click(reconcilationPageObjects.btnShowReport);
            IsEnabled(reconcilationPageObjects.toDateValidationMessage);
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
            Click(reconcilationPageObjects.fromDate);
            selectDate("2023", "Jan", "15");
            TestUtility.scrollTo(reconcilationPageObjects.toDate, getDriver());
            Click(reconcilationPageObjects.toDate);
            selectDate("2022", "Jan", "15");
            Click(reconcilationPageObjects.btnShowReport);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            IsEnabled(reconcilationPageObjects.dateRangeValidationMessage);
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
            Click(reconcilationPageObjects.workGroupDropDown);
            Click(reconcilationPageObjects.selectAllworkGrp);
            IsEnabled(reconcilationPageObjects.workGroupDropDownValueAutomation);
            //IsEnabled(reconcilationPageObjects.workGroupDropDownValueEUGDPR);
            IsEnabled(reconcilationPageObjects.workGroupDropDownValueAIEmail);
           // Click(reconcilationPageObjects.workGroupDropDownValueEUGDPR);
            Click(reconcilationPageObjects.selectAllworkGrp);
            Click(reconcilationPageObjects.headerTxtReconciliation);
            tu.waitFor(2);
            tu.waitFor(3);
            atc.InfoSteps("Select from date");
            TestUtility.scrollTo(reconcilationPageObjects.fromDate, getDriver());
            Click(reconcilationPageObjects.fromDate);
            selectDate(year, frommonth, fromdate);
            tu.waitFor(1);
            atc.InfoSteps("Select to date");
            TestUtility.scrollTo(reconcilationPageObjects.toDate, getDriver());
            tu.waitFor(2);
            Click(reconcilationPageObjects.toDate);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            tu.waitFor(1);
            Click(reconcilationPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            tu.waitUntilVisible(reconcilationPageObjects.reportTableSearch, 45);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(reconcilationPageObjects.exportReportExcel, getDriver());
            Click(reconcilationPageObjects.exportReportExcel);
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
            reconcilationPageObjects.lnkReports.click();
            reconcilationPageObjects.lnkReconciliation.click();
            extentTest.log(Status.INFO, "Date field is empty");
            Allure.step("Date field is empty");
            log.info("Date field is empty");
            String datestring = reconcilationPageObjects.fromDate.getAttribute("value");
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
            Click(reconcilationPageObjects.fromDate);
            String datestring = reconcilationPageObjects.fromDate.getAttribute("value");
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
            extentTest.log(Status.INFO, "The From date calendar is opened");
            Allure.step("The From date calendar is opened");
            log.info("The From date calendar is opened");
            Click(reconcilationPageObjects.fromDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(reconcilationPageObjects.headerTxtReconciliation);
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
            Click(reconcilationPageObjects.toDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(reconcilationPageObjects.headerTxtReconciliation);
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
            extentTest.log(Status.INFO, "Verify whether the To date format is correct");
            Allure.step("Verify whether the To date format is correct");
            log.info("Verify whether the To date format is correct");
            Click(reconcilationPageObjects.toDate);
            String datestring = reconcilationPageObjects.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is not correct");
            Click(reconcilationPageObjects.headerTxtReconciliation);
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
            clickOnReconciliation();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Click(reconcilationPageObjects.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(reconcilationPageObjects.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            tu.waitFor(2);
            Click(reconcilationPageObjects.btnShowReport);
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            Assert.assertTrue(reconcilationPageObjects.Tabular.isDisplayed());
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
        Click(reconcilationPageObjects.exportReportPDF);
        tu.waitFor(5);
        getDownloadedFileName();
        tu.waitFor(5);
        deleteFile();
        return isDisplayed(reconcilationPageObjects.exportReportPDF);
    }

    public boolean validateExportToExcel() {
        Click(reconcilationPageObjects.exportReportExcel);
        return isDisplayed(reconcilationPageObjects.exportReportExcel);
    }

    public boolean validateExportToPrint() {
        return isDisplayed(reconcilationPageObjects.printReport);
    }

    public boolean validateSearchFieldInTable() {
        return isDisplayed(reconcilationPageObjects.reportTableSearch);
    }

    public boolean searchResultInTable(String username) {
        Input(reconcilationPageObjects.reportTableSearch, username);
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

    public boolean verifyWorkGroupInReport(String workgroupSelect, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroupSelect, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("User is able to select multiple values for Workgroup");
            tu.waitUntilVisible(reconcilationPageObjects.reportTableSearch, 45);
            TestUtility.scrollTo(reconcilationPageObjects.reportTableSearch, getDriver());
            tu.waitFor(3);
            tu.waitUntilVisible(reconcilationPageObjects.reportTableSearch, 45);
            atc.InfoSteps("Click on Export Excel button");
            TestUtility.scrollTo(reconcilationPageObjects.exportReportExcel, getDriver());
            Click(reconcilationPageObjects.exportReportExcel);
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
        atc.InfoSteps("Click on Reconcilation Report");
        tu.waitUntilVisible(reconcilationPageObjects.lnkReconciliation, 45);
        Click(reconcilationPageObjects.lnkReconciliation);
        tu.waitFor(4);
        tu.waitUntilVisible(reconcilationPageObjects.selectWorkgroup, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        TestUtility.scrollTo(reconcilationPageObjects.selectWorkgroup, getDriver());
        Click(reconcilationPageObjects.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(reconcilationPageObjects.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        Click(reconcilationPageObjects.selectWorkgroup);
        tu.waitFor(3);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(reconcilationPageObjects.fromDate, getDriver());
        Click(reconcilationPageObjects.fromDate);
        selectDate(year, frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(reconcilationPageObjects.toDate, getDriver());
        tu.waitFor(2);
        Click(reconcilationPageObjects.toDate);
        tu.waitFor(2);
        selectDate(year, tomonth, todate);
        tu.waitFor(1);
        tu.waitFor(1);
        tu.waitUntilVisible(reconcilationPageObjects.btnShowReport, 45);
        atc.InfoSteps("Click on Show Report button");
        try {
            Click(reconcilationPageObjects.btnShowReport);
        } catch (Exception e) {
            Click(reconcilationPageObjects.btnShowReport);
        }
        tu.waitFor(2);
        atc.InfoSteps("Report is generated");
    }

  /*  public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='ReconciliationDataTable']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id = 'ReconciliationDataTable']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();

            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id = 'ReconciliationDataTable']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id = 'ReconciliationDataTable']//tr[@role='row'][" + i + "]/td[" + j + "]"));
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
*/

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();

        try {
            // 1. Wait for the table body to have at least one row (prevents 0 rows error)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@id='ReconciliationDataTable']/tbody/tr[1]")));

            // 2. Locate all Header Names using the working Anchor XPath
            List<WebElement> headerElements = driver.findElements(By.xpath("//th[contains(text(),'Total Mails Received')]/parent::tr/th"));
            List<String> headerNames = new ArrayList<>();

            for (WebElement header : headerElements) {
                // Using textContent via JS to bypass any hidden HTML/Icons
                String name = (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", header);
                headerNames.add(name.trim());
            }

            // 3. Identify all individual Data Rows
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='ReconciliationDataTable']/tbody/tr"));

            int rowCount = rows.size();
            int colCount = headerNames.size();

            System.out.println("Total Rows to capture: " + rowCount);
            System.out.println("Total Headers identified: " + headerNames);

            // 4. Iterate through Rows and Columns
            for (int i = 1; i <= rowCount; i++) {
                Map<String, String> rowData = new LinkedHashMap<String, String>();

                for (int j = 1; j <= colCount; j++) {
                    // Precise XPath for each individual cell
                    String cellXpath = "//table[@id='ReconciliationDataTable']/tbody/tr[" + i + "]/td[" + j + "]";
                    WebElement cell = driver.findElement(By.xpath(cellXpath));

                    // Capture cell value using textContent
                    String value = (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", cell);

                    rowData.put(headerNames.get(j - 1), value.trim());
                }
                sheetData.put(i, rowData);
            }

            System.out.println("Final UI Data Map: " + sheetData);

            // 5. File Download Handling (Wait for .crdownload to finish)
            tu.waitFor(3);
            String filepath = getDownloadedFileName();

            // Logic to ensure the file is fully downloaded and not a temp .crdownload file
            int retry = 0;
            while (filepath.contains(".crdownload") && retry < 10) {
                tu.waitFor(2);
                filepath = getDownloadedFileName();
                retry++;
            }

            // 6. Data Validation
            Map<Integer, Map<String, String>> dataexcel = gettingExcelData(filepath);
            boolean status = sheetData.equals(dataexcel);

            if (status) {
                extentTest.log(Status.PASS, "Downloaded report matches the application UI report.");
                Allure.step("Validation Successful: UI Data matches Excel Data", io.qameta.allure.model.Status.PASSED);
            } else {
                extentTest.log(Status.FAIL, "Data Mismatch: UI Data does not match Excel Data.");
                Allure.step("Validation Failed: UI Data vs Excel Data mismatch", io.qameta.allure.model.Status.FAILED);
                Assert.fail("The data in the downloaded Excel does not match the data displayed in the UI table.");
            }

        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Error during table data capture: " + e.getMessage());
            Assert.fail("Test failed due to exception in capturingTableData: " + e.getMessage());
        } finally {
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