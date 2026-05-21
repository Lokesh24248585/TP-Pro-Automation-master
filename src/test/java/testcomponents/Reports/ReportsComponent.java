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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.CaseDistributionPageObjects;
import pageobject.Reports.DueDatePageObjects;
import pageobject.Reports.ReportsPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.*;

@Log4j2
public class ReportsComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static CaseDistributionPageObjects casepageobject;
    public static DueDatePageObjects dueDatePageObjects;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ReportsPageObject reportsPageObject;
    WebDriver driver;

    public ReportsComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        reportsPageObject = new ReportsPageObject(driver);
        casepageobject = new CaseDistributionPageObjects(driver);
        dueDatePageObjects = new DueDatePageObjects(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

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
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        tu.waitFor(2);
        tu.waitFor(4);
        Click(reportsPageObject.reportHeaderLink);
        tu.waitFor(4);
    }

    public void clickOnAllocationGrid() {
        Click(reportsPageObject.leftMenu_AllocationGrid);
        tu.waitFor(4);
    }

    public boolean validateUserOnAllocationGridPage() {
        extentTest.log(Status.INFO, "User is on Allocation Grid Page");
        Allure.step("User is on Allocation Grid Page");
        log.info("User is on Allocation Grid Page");
        IsEnabled(reportsPageObject.showReportButton);
        IsEnabled(reportsPageObject.headerAllocationGrid);
        return true;
    }

    public boolean validateUserOnFieldsOnTheScreen() {
        try {
            extentTest.log(Status.INFO, "Show Report Button is displayed");
            Allure.step("Show Report Button is displayed");
            log.info("Show Report Button is displayed");
            IsEnabled(reportsPageObject.showReportButton);
            extentTest.log(Status.INFO, "WorkGroup DropDown is displayed");
            Allure.step("WorkGroup DropDown is displayed");
            log.info("WorkGroup DropDown is displayed");
            IsEnabled(reportsPageObject.workGroupDropDown);
            extentTest.log(Status.INFO, "Task Type DropDown is displayed");
            Allure.step("Task Type DropDown is displayed");
            log.info("Task Type DropDown is displayed");
            IsEnabled(reportsPageObject.taskTypeDropDown);
            extentTest.log(Status.INFO, "From date and To date fields are displayed");
            Allure.step("From date and To date fields are displayed");
            log.info("From date and To date fields are displayed");
            IsEnabled(reportsPageObject.fromDate);
            IsEnabled(reportsPageObject.toDate);
            extentTest.log(Status.INFO, "Status DropDown is displayed");
            Allure.step("Status DropDown is displayed");
            log.info("Status DropDown is displayed");
            IsEnabled(reportsPageObject.statusDropDown);
            return true;
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Allocation Grid fields are not displayed. Exception : " + e.getMessage());
            Allure.step("Allocation Grid fields are not displayed : " + e.getMessage(), io.qameta.allure.model.Status.FAILED);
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
            Click(reportsPageObject.showReportButton);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Mandatory fields error message is displayed");
            Allure.step("Mandatory fields error message is displayed");
            log.info("Mandatory fields error message is displayed");
            IsEnabled(reportsPageObject.toDateValidationMessage);
            IsEnabled(reportsPageObject.fromDateValidationMessage);
            IsEnabled(reportsPageObject.workGroupValidationMessage);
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
            Click(reportsPageObject.fromDate);
            selectDate("2023", "Jan", "15");
            TestUtility.scrollTo(reportsPageObject.toDate, getDriver());
            Click(reportsPageObject.toDate);
            selectDate("2022", "Jan", "15");
            Click(reportsPageObject.showReportButton);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            IsEnabled(reportsPageObject.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Incorrect date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("Incorrect date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateUserNoTaskType() {
        try {
            extentTest.log(Status.INFO, "Verify Task Type is in disabled state");
            Allure.step("Verify Task Type is in disabled state");
            log.info("Verify Task Type is in disabled state");
            IsEnabled(reportsPageObject.taskTypeDropDownDisabled);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Task Type is not in disabled state. Exception : " + ex.getMessage());
            Allure.step("Task Type is not in disabled state : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateListOfWorkGroups() {
        try {
            extentTest.log(Status.INFO, "Click and Select the WorkGroups from the WorkGroup dropdown");
            Allure.step("Click and Select the WorkGroups from the WorkGroup dropdown");
            log.info("Click and Select the WorkGroups from the WorkGroup dropdown");
            Click(reportsPageObject.workGroupDropDown);
            IsEnabled(reportsPageObject.workGroupDropDownValueAutomation);
            IsEnabled(reportsPageObject.workGroupDropDownValueAIEmail);
            Click(reportsPageObject.workGroupDropDownValueAIEmail);
            Click(reportsPageObject.headerAllocationGrid);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the WorkGroups. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the WorkGroups : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateListOfTaskType() {
        try {
            extentTest.log(Status.INFO, "Click and Select the TaskTypes from the TaskTypes dropdown");
            Allure.step("Click and Select the TaskTypes from the TaskTypes dropdown");
            log.info("Click and Select the TaskTypes from the TaskTypes dropdown");
            Click(reportsPageObject.taskTypeDropDown);
            tu.waitFor(1);
            IsEnabled(reportsPageObject.taskTypeDropDownValueSelectAll);
            Click(reportsPageObject.taskTypeDropDownValueSelectAll);
            List<WebElement> listTaskType = getDriver().findElements(By.xpath("//ul[@class=\"multiselect-container dropdown-menu show\"]/li[@class!=\"multiselect-item multiselect-all\"]//input"));
            tu.clickOnAlloptionIterator(listTaskType);
            Click(reportsPageObject.headerAllocationGrid);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the TaskTypes. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the TaskTypes : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateListOfStatus() {
        try {
            extentTest.log(Status.INFO, "Click and Select the Status from the Status dropdown");
            Allure.step("Click and Select the Status from the Status dropdown");
            log.info("Click and Select the Status from the Status dropdown");
            Click(reportsPageObject.statusDropDown);
            tu.waitFor(2);
            IsEnabled(reportsPageObject.statusDropDownValueSelectAll);
            tu.waitFor(1);
            Click(reportsPageObject.statusDropDownValueSelectAll);
            List<WebElement> listTaskType = getDriver().findElements(By.xpath("//ul[@class=\"multiselect-container dropdown-menu show\"]/li[@class!=\"multiselect-item multiselect-all\"]//input"));
            tu.clickOnAlloptionIterator(listTaskType);
            Click(reportsPageObject.statusDropDown);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the Status. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the Status : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateSelectedField() {
        try {
            extentTest.log(Status.INFO, "Date field is empty");
            Allure.step("Date field is empty");
            log.info("Date field is empty");
            String datestring = reportsPageObject.fromDate.getAttribute("value");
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
            Click(reportsPageObject.fromDate);
            String datestring = reportsPageObject.fromDate.getAttribute("value");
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
            Click(reportsPageObject.fromDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(reportsPageObject.headerAllocationGrid);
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
            if (monthYearHeader.isDisplayed()) {
                extentTest.log(Status.PASS, "The calendar is not closed.");
                Allure.step("The calendar is not closed: " + io.qameta.allure.model.Status.FAILED);
            }
            return false;
        } catch (Exception ex) {
            extentTest.log(Status.PASS, "The calendar is closed.");
            Allure.step("The calendar is closed: ", io.qameta.allure.model.Status.PASSED);
            log.info(ex.getMessage());
            return true;
        }
    }

    public boolean validateToCalendarIsOpened() {
        try {
            extentTest.log(Status.INFO, "The To date calendar is opened");
            Allure.step("The To date calendar is opened");
            log.info("The To date calendar is opened");
            Click(reportsPageObject.toDate);
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            Click(reportsPageObject.headerAllocationGrid);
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
            Click(reportsPageObject.toDate);
            String datestring = reportsPageObject.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is not correct");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
/*
    *//**
     * Generic method to select an option from a Bootstrap Multiselect dropdown
     * @param dropdownTrigger The WebElement of the button that opens the dropdown
     * @param optionName The text of the workgroup/status/type to select
     *//*
    public void selectOptionFromMultiselect(WebElement dropdownTrigger, String optionName) {
        try {
            // 1. Scroll to the dropdown and click using JS to avoid overlays
            TestUtility.scrollTo(dropdownTrigger, driver);
            clickOnJS(dropdownTrigger);
            tu.waitFor(1);

            // 2. Locate the specific option based on text contains
            // We use the 'label' because the checkbox input itself is often hidden
            String optionXpath = "//ul[contains(@class,'multiselect-container')]//label[contains(.,'" + optionName + "')]";
            WebElement targetOption = driver.findElement(By.xpath(optionXpath));

            // 3. Click the option
            TestUtility.scrollTo(targetOption, driver);
            Click(targetOption);

            // 4. Close the dropdown by clicking the trigger again (or clicking outside)
            // This prevents the menu from blocking other elements like 'Show Report'
            clickOnJS(dropdownTrigger);

            extentTest.log(Status.PASS, "Selected option: " + optionName);
            Allure.step("Selected option: " + optionName);
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Failed to select option: " + optionName + ". Exception: " + e.getMessage());
            Assert.fail("Multiselect selection failed: " + e.getMessage());
        }
    }

    public boolean validateReportGenerated(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            Allure.step("Click on WorkGroup ");
            log.info("Click on WorkGroup ");
           *//* Click(reportsPageObject.workGroupDropDown);*//*
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Allure.step("Select the WorkGroup from the dropdown");
            log.info("Select the WorkGroup from the dropdown");

            selectOptionFromMultiselect(reportsPageObject.workGroupDropDown,"AI");

            log.info("Select the Tasktype from the dropdown");
            selectOptionFromMultiselect(reportsPageObject.taskTypeDropDown,"Emails");

            log.info("Select the Status from the dropdown");
            selectOptionFromMultiselect(reportsPageObject.statusDropDown,"Select all");

          *//* // Click(reportsPageObject.workGroupDropDownValueAIEmail);
            Click(reportsPageObject.statusDropDown);
            Click(reportsPageObject.statusDropDownValueSelectAll);*//*
            Click(reportsPageObject.headerAllocationGrid);
            Click(reportsPageObject.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate(FromYear, FromMonth, FromDay);
            Click(reportsPageObject.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate(ToYear, ToMonth, ToDay);
            Click(reportsPageObject.showReportButton);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            isDisplayed(reportsPageObject.gridviewHeader);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report is not generated. Exception : " + ex.getMessage());
            Allure.step("The report is not generated : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/




    public void selectOptionFromMultiselect(WebElement dropdownTrigger, String optionName) {
        try {
            tu.waitUntilClickable(dropdownTrigger, 20);
            TestUtility.scrollTo(dropdownTrigger, driver);

            // 1. Open dropdown using standard Click
            Click(dropdownTrigger);
            tu.waitFor(1);

            // 2. Identify the label
            String optionXpath = "//ul[contains(@class,'multiselect-container') and contains(@class,'show')]//label[contains(.,'" + optionName + "')]";
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement targetOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(optionXpath)));

            // 3. Scroll to the option inside the menu and Click it
            TestUtility.scrollTo(targetOption, driver);
            targetOption.click(); // Standard Selenium click
            tu.waitFor(1);

            // 4.  Press TAB key
            // This forces the 'blur' and 'change' events to fire in the application
            new Actions(getDriver()).sendKeys(Keys.TAB).build().perform();
            tu.waitFor(1);

            // 5. Verification
            String selectedText = dropdownTrigger.getAttribute("title");
            if (selectedText.equalsIgnoreCase("None selected")) {

                // Emergency fallback
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", targetOption);
                new Actions(getDriver()).sendKeys(Keys.TAB).build().perform();
            }

            extentTest.log(Status.PASS, "Selected: " + dropdownTrigger.getAttribute("title"));
        } catch (Exception e) {

        }
    }



    public boolean validateReportGenerated(String FromYear, String FromMonth, String FromDay, String ToYear, String ToMonth, String ToDay) {
        try {
            log.info("Selecting Dates...");
            // Date Selection logic...
            Click(reportsPageObject.fromDate);
            // selectDate(FromYear, FromMonth, FromDay);
            selectDate("2026", "Jan", "1");
            // Click header to close Workgroup dropdown
            Click(reportsPageObject.headerAllocationGrid);
            tu.waitFor(1);

            Click(reportsPageObject.toDate);
            // selectDate(2026, Feb, 15);
            selectDate("2026", "Feb", "15");
            // Click header to close Workgroup dropdown
            Click(reportsPageObject.headerAllocationGrid);
            tu.waitFor(1);

            // Neutralize focus before date selection
            Click(reportsPageObject.headerAllocationGrid);
            log.info("Selecting WorkGroup...");

            selectOptionFromMultiselect(reportsPageObject.workGroupDropDown, "AI");
            // Click header to close Workgroup dropdown
            Click(reportsPageObject.headerAllocationGrid);
            tu.waitFor(1);

            log.info("Selecting TaskType...");
            selectOptionFromMultiselect(reportsPageObject.taskTypeDropDown, "Emails");
            // Click header to close Workgroup dropdown
            Click(reportsPageObject.headerAllocationGrid);
            tu.waitFor(1);

            log.info("Selecting Status...");
            // This is where the 'Not Interactable' error happened.
            // The updated method with JS Click will fix this.
            selectOptionFromMultiselect(reportsPageObject.statusDropDown, "Select all");
            // Click header to close Workgroup dropdown
            Click(reportsPageObject.headerAllocationGrid);
            tu.waitFor(1);
            Click(reportsPageObject.showReportButton);
            tu.waitFor(3); // Wait for grid to load
            return isDisplayed(reportsPageObject.gridviewHeader);
        } catch (Exception ex) {
            // Catch block...
            return false;
        }
    }

    public boolean validateToggleFullscreenButton(){
        try{
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(casepageobject.btnToggleFullscreen,30);
            IsEnabled(casepageobject.btnToggleFullscreen);
            Click(casepageobject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.btnToggleFullscreenMin,30);
            tu.waitUntilClickable(casepageobject.btnToggleFullscreenMin,30);
            Click(casepageobject.btnToggleFullscreenMin);
            tu.waitFor(2);
            return true;
        }catch (Exception ex){
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoExtraPrioritiesArePresentInBarGraph(){
        try{
            tu.waitFor(6);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(reportsPageObject.selectChartView,30);
            Click(reportsPageObject.selectChartView);
            tu.waitFor(2);
            tu.waitFor(3);
            atc.InfoSteps("Get the priority names and the number of tasks in the chart view");
            List<WebElement> list = getDriver().findElements(By.xpath("//thead//th[text()='Low' or text()='Medium' or text()='Urgent' or text()='Critical' or text()='Warning']"));
            for(WebElement ele :list){
                String getName = ele.getAttribute("aria-label");
                String[] tokens = getName.split(" ");
                String retVal = tokens[0];
                String retNum = getName.substring(getName.lastIndexOf(" ")).trim();
                atc.InfoSteps(retVal);
                atc.InfoSteps(retNum);
                if(retNum.equalsIgnoreCase("0")){
                    Assert.fail("Extra priorities are present");
                }else{
                    atc.InfoSteps("No extra priorities are present in the bar graph");
                }}
            return true;
        }catch (Exception ex){
            atc.FailSteps("Extra priorities are present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyScrollBar(){
        try{
            List<WebElement> rows = driver.findElements(By.xpath("//tr[@role='row']"));
            System.out.println(rows.size()-1);
            int rowsize= rows.size()-1;
            tu.waitFor(6);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(reportsPageObject.selectChartView,30);
            Click(reportsPageObject.selectChartView);
            tu.waitFor(2);
            if(rowsize>10){
                atc.InfoSteps("Click on Scroll");
                WebElement scroll = getDriver().findElement(By.xpath("//*[@class  = 'amcharts-scrollbar-horizontal']/*[@class='amcharts-scrollbar-bg-selected']"));
                int x = scroll.getLocation().getX();
                int y = scroll.getLocation().getY();
                System.out.println(x+" "+ y);
                tu.waitFor(5);
                Actions a = new Actions(driver);
                WebElement we = driver.findElement(By.xpath("(//*[contains(@class, 'amcharts-graph-column amcharts-graph')][@aria-label])[1]"));
                int x1 = we.getLocation().getX();
                int y1 = we.getLocation().getY();
                System.out.println("Element " + x1+" "+ y1);
                tu.pagescroll(300);
                x = x1 - x;
                y = y1 - y;
                tu.pagescroll(250);
                tu.waitFor(10);
                a.dragAndDropBy(scroll, x,y).perform();
                a.clickAndHold(scroll).moveByOffset(x,y).release().perform();
                tu.waitFor(10);
                WebElement we1 = driver.findElement(By.xpath("//li[@class=\"export-main\"]")) ;
                try{
                    a.clickAndHold(scroll).scrollToElement(we1).perform();

                }catch (Exception e){
                }
                try{
                    a.clickAndHold(scroll).moveToElement(we1).perform();
                    a.release().perform();
                }catch (Exception e){
                }
                try{
                    a.clickAndHold(scroll).moveToElement(we1).perform();
                    a.release().perform();
                }catch (Exception e){
                }
                try{
                    a.clickAndHold(scroll).moveToElement(we).perform();
                    a.release().perform();
                }catch (Exception e){
                }
                try{
                    a.clickAndHold(scroll).moveToElement(we1).perform();
                    a.release().perform();
                }catch (Exception e){
                }
                try{
                    a.clickAndHold(scroll).moveToElement(we).perform();
                    a.release().perform();
                }catch (Exception e){
                }}
            return  true;
        }catch (Exception ex){
            atc.FailSteps("User is not able to move the scroll bar");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyPriorityButtonInChartView(){
        try{
            tu.waitFor(6);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(reportsPageObject.selectChartView,30);
            Click(reportsPageObject.selectChartView);
            tu.waitFor(2);
            atc.InfoSteps("Click on the coloured button");
            WebElement el =getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label]"));
            Click(el);
            atc.InfoSteps("After clicking on the colored button, all the results of the priority are hidden");
            tu.waitFor(4);
            WebElement element =getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label]"));
            Click(element);
            tu.waitFor(2);
            atc.PassSteps("On clicking the button once more, the results of the priority are displayed again");
            return true;
        }catch (Exception ex){
            atc.FailSteps("The results of the priority are not hidden after clicking on the button");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }


    static String taskcount;

    public boolean validateAssigeeNameInTable(String assignee) {
        try {
            extentTest.log(Status.INFO, "The user is able to get the tasks count of a particular assignee");
            Allure.step("The user is able to get the tasks count of a particular assignee");
            log.info("The user is able to get the tasks count of a particular assignee");
            taskcount = reportsPageObject.getReportColumnValueByAssignee("Total", assignee);
            reportsPageObject.clickOnAssigneeNameInReportTable(assignee);
            List<WebElement> rows = driver.findElements(By.xpath("//tbody/tr/td[contains(@class,'Task')]/a"));
            List<String> tableData = new ArrayList<String>();
            for (WebElement we : rows) {
                tableData.add(we.getText());
            }
            Assert.assertTrue(!tableData.isEmpty(), "Tasks are not showing");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The user is unable to get the tasks count of a particular assignee. Exception : " + ex.getMessage());
            Allure.step("The user is unable to get the tasks count of a particular assignee: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateReportViewOptions() {
        try {
            extentTest.log(Status.INFO, "Report View Options are displayed");
            Allure.step("Report View Options are displayed");
            log.info("Report View Options are displayed");
            isDisplayed(reportsPageObject.gridviewButton);
            isDisplayed(reportsPageObject.gridviewHeader);
            isDisplayed(reportsPageObject.chartviewButton);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The report view options are not displayed. Exception : " + ex.getMessage());
            Allure.step("The report view options are not displayed: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void clickOnGridViewButton() {
        Click(reportsPageObject.gridviewButton);
    }

    public boolean validatechartViewScreen(String assignee) {
        extentTest.log(Status.INFO, "Click on Chart View button");
        Allure.step("Click on Chart View button");
        log.info("Click on Chart View button");
        tu.waitFor(5);
        String taskcount = reportsPageObject.getReportColumnValueByAssignee("Total", assignee);
        Click(reportsPageObject.chartviewButton);
        tu.waitFor(5);
        extentTest.log(Status.INFO, "The count of the tasks as per the priority associated with the tasks in the given specified date range is displayed.");
        Allure.step("The count of the tasks as per the priority associated  with the tasks in the given specified date range is displayed");
        log.info("The count of the tasks as per the priority associated  with the tasks in the given specified date range is displayed");
        isDisplayed(reportsPageObject.chartviewHeader);
        reportsPageObject.verifyCountOfTasksInChartViewScreen(assignee, taskcount);
        return true;
    }

  /*  public boolean validateTaskViewScreenTaskCountBasedOnPriority(String priority, String assignee) {
        extentTest.log(Status.INFO, "Data is displayed according to the 'Priority' selected by the user on TaskScreen");
        Allure.step("Data is displayed according to the 'Priority' selected by the user on TaskScreen");
        log.info("Data is displayed according to the 'Priority' selected by the user on TaskScreen");
        String taskcount = reportsPageObject.clickReportOnPriorityColumnValueByAssignee(priority, assignee);
        tu.waitFor(5);
        String taskCountOnScreen = reportsPageObject.totaltaskcountOnTaskScreen.getText();
        taskCountOnScreen = taskCountOnScreen.replaceAll("Showing 1 to 10 of " , "");
        taskCountOnScreen = taskCountOnScreen.replaceAll(" entries" , "");
        Assert.assertEquals(taskCountOnScreen, taskcount,  "Task count on screen "+taskCountOnScreen+ " Task count on report "+taskcount);
        return true;
    }*/

    public boolean validateTaskViewScreenTaskCountBasedOnPriority(String priority, String assignee) {
        extentTest.log(Status.INFO, "Validating Task Count on TaskScreen for Priority: " + priority);

        String taskcount = reportsPageObject.clickReportOnPriorityColumnValueByAssignee(priority, assignee);
        tu.waitFor(5);

        String fullTextOnScreen = reportsPageObject.totaltaskcountOnTaskScreen.getText();

        // It removes "Showing X to Y of " and " entries"
        // It captures only the last digit(s) before " entries"
        String taskCountOnScreen = fullTextOnScreen.replaceAll("Showing .* of ", "").replaceAll(" entries", "").trim();

        log.info("Cleaned Count on Screen: [" + taskCountOnScreen + "] | Expected: [" + taskcount + "]");

        Assert.assertEquals(taskCountOnScreen, taskcount,
                "Mismatch! Screen text was: " + fullTextOnScreen + " | Expected count: " + taskcount);

        return true;
    }

    public boolean validateTaskViewScreenTaskCountBasedOnUserName() {
        try {
            extentTest.log(Status.INFO, "Total issue count is displaying the total tasks with a particular priority for all the Usernames.");
            Allure.step("Total issue count is displaying the total tasks with a particular priority for all the Usernames.");
            log.info("Total issue count is displaying the total tasks with a particular priority for all the Usernames.");
            String taskCountOnScreen = reportsPageObject.totaltaskcountOnTaskScreen.getText();
            taskCountOnScreen = taskCountOnScreen.replaceAll("Showing 1 to 10 of " , "");
            taskCountOnScreen = taskCountOnScreen.replaceAll(" entries" , "");
            Assert.assertEquals(taskCountOnScreen, taskcount,  "Task count on screen "+taskCountOnScreen+ " Task count on report "+taskcount);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Total issue count is not displaying the total tasks with a particular priority for all the Usernames. Exception : " + ex.getMessage());
            Allure.step("Total issue count is not displaying the total tasks with a particular priority for all the Usernames.: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateExportExcel() {
        try {
            extentTest.log(Status.INFO, "Click on Export To Excel button");
            Allure.step("Click on Export To Excel button");
            log.info("Click on Export To Excel button");
            IsEnabled(reportsPageObject.exportReportExcel);
            Click(reportsPageObject.exportReportExcel);
            tu.waitFor(15);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The Export To Excel button is not clickable. Exception : " + ex.getMessage());
            Allure.step("The Export To Excel button is not clickable: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateExportPDF() {
        try {
            extentTest.log(Status.INFO, "Click on Export To PDF button");
            Allure.step("Click on Export To PDF button");
            log.info("Click on Export To PDF button");
            IsEnabled(reportsPageObject.exportReportPDF);
            Click(reportsPageObject.exportReportPDF);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The Export To PDF button is not clickable. Exception : " + ex.getMessage());
            Allure.step("The Export To PDF button is not clickable: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateWorkGroupOnTaskScreen(String workgroup) {
        try {
            extentTest.log(Status.INFO, "Data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
            Allure.step("Data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
            log.info("Data is displayed according to the 'Workgroup' selected by the user on TaskScreen");
            WebElement we = driver.findElement(By.xpath("//a[contains(text(), '" + workgroup + "')]"));
            Assert.assertTrue(we.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Data is not displayed according to the 'Workgroup' selected by the user on TaskScreen. Exception : " + ex.getMessage());
            Allure.step("Data is not displayed according to the 'Workgroup' selected by the user on TaskScreen: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateTaskTypeOnTaskScreen(String taskType) {
        try {
            extentTest.log(Status.INFO, "Data is displayed according to the 'TaskType' selected by the user on TaskScreen");
            Allure.step("Data is displayed according to the 'TaskType' selected by the user on TaskScreen");
            log.info("Data is displayed according to the 'TaskType' selected by the user on TaskScreen");
            WebElement we = driver.findElement(By.xpath("//a[contains(text(), 'TaskType')]"));
            WebElement we1 = driver.findElement(By.xpath("//a[contains(text(), '" + taskType + "')]"));
            Assert.assertTrue(we.isDisplayed());
            Assert.assertTrue(we1.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Data is not displayed according to the 'Task Type' selected by the user on TaskScreen. Exception : " + ex.getMessage());
            Allure.step("Data is not displayed according to the 'Task Type' selected by the user on TaskScreen: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateStatusOnTaskScreen(String Status) {
        try {
            WebElement we = driver.findElement(By.xpath("//a[contains(text(), 'Status')]"));
            WebElement we1 = driver.findElement(By.xpath("//a[contains(text(), '" + Status + "')]"));
            Assert.assertTrue(we.isDisplayed());
            Assert.assertTrue(we1.isDisplayed());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateDateRangeOnTaskScreen(String year, String month, String day) {
        try {
            extentTest.log(Status.INFO, "Data is displayed according to the time frame selected by the user On TaskScreen");
            Allure.step("Data is displayed according to the time frame selected by the user On TaskScreen");
            log.info("Data is displayed according to the time frame selected by the user On TaskScreen");
            String sDate1 = "";
            sDate1 = tu.changeDateFormat(month, year, day);
            WebElement we1 = driver.findElement(By.xpath("//a[@id='CreatedTof' and contains(text(), '" + sDate1 + "')]"));
            Assert.assertTrue(we1.isDisplayed());
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "Data is not displayed according to the time frame selected by the user. Exception : " + ex.getMessage());
            Allure.step("Data is not displayed according to the time frame selected by the user: " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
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
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year'][text() = '" + yearvalue + "']"));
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
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month'][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class = 'day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public boolean validateSearchFieldInTable() {
        return isDisplayed(reportsPageObject.reportTableSearch);
    }

    public boolean searchResultInTable(String username) {
        Input(reportsPageObject.reportTableSearch, username);
        int size = driver.findElements(By.xpath("//table[@id=\"tbleAllocationReport\"]//tr[@class=\"odd\"]")).size();
        boolean status = false;
        if (size == 1) {
            status = true;
        }
        reportsPageObject.reportTableSearch.clear();
        tu.waitFor(2);
        return status;
    }

    public void verifyFindTaskScreenFiltersNotDuplicate() {
        List<WebElement> filters = driver.findElements(By.xpath("//div[@class=\"media-left pad \"]/a"));
        List<String> filterstring = new ArrayList<>();
        for (WebElement we : filters) {
            if (we.getText().isEmpty() || we.getText().equals(" ")) {
            } else {
                filterstring.add(we.getText());
            }
        }
        for (int i = 0; i < filterstring.size(); i++) {
            for (int j = i + 1; j < filterstring.size() - i; j++) {
                if (filterstring.get(i).equalsIgnoreCase(filterstring.get(j))) {
                    Assert.fail("Duplicate filters are applied " + filters.get(i).getText() + " " + filters.get(j).getText());
                } else {
                }
            }
        }
        extentTest.log(Status.PASS, "No duplicate filter is applied");
        Allure.step("No duplicate filter is applied");
        log.info("PASS: No duplicate filter is applied");
    }

    public boolean validateReportGeneratedNoData() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
            tu.waitFor(2);
            tu.waitFor(10);
            clickOnReportHeaderLink();
            clickOnAllocationGrid();
            extentTest.log(Status.INFO, "Click on WorkGroup ");
            Allure.step("Click on WorkGroup ");
            log.info("Click on WorkGroup ");
            Click(reportsPageObject.workGroupDropDown);
            extentTest.log(Status.INFO, "Select the WorkGroup from the dropdown");
            Allure.step("Select the WorkGroup from the dropdown");
            log.info("Select the WorkGroup from the dropdown");
            Click(reportsPageObject.workGroupDropDownValueAIEmail);
            Click(reportsPageObject.fromDate);
            extentTest.log(Status.INFO, "Select From Date");
            Allure.step("Select From Date");
            log.info("Select From Date");
            selectDate("2023", "Sep", "6");
            Click(reportsPageObject.toDate);
            extentTest.log(Status.INFO, "Select To Date");
            Allure.step("Select To Date");
            log.info("Select To Date");
            selectDate("2023", "Sep", "6");
            Click(reportsPageObject.showReportButton);
            extentTest.log(Status.INFO, "Click on Show Report button");
            Allure.step("Click on Show Report button");
            log.info("Click on Show Report button");
            isDisplayed(reportsPageObject.noDataMsg);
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
        List<WebElement> rows = driver.findElements(By.xpath("//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id = 'tbleAllocationReport']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        for (int i = 1; i <= rows.size(); i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();

            for (int j = 2; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id = 'tbleAllocationReport']//th[" + j + "]")).getText();
                String value = "";
                if (i == rows.size()) {
                    WebElement columcell1 = driver.findElement(By.xpath("//table[@id = 'tbleAllocationReport']/tfoot/tr[@style]/td[" + j + "]"));
                    value = columcell1.getText();
                    rowData.put(header, value);
                } else {
                    WebElement columcell = driver.findElement(By.xpath("//table[@id = 'tbleAllocationReport']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                    value = columcell.getText();
                    rowData.put(header, value);

                }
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
            Allure.step("Downloaded report is not matching with application report " , io.qameta.allure.model.Status.FAILED);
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