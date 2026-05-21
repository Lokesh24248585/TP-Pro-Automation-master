package testcomponents.Administration;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageobject.Administration.ReportSchedulingPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

@Log4j2
public class ReportSchedulingComponent<CreatePageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static ReportSchedulingPageObject reportSchedulingPageObject;
    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public ReportSchedulingComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        reportSchedulingPageObject = new ReportSchedulingPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject autoallocationpageobject) {
        this.reportSchedulingPageObject = (ReportSchedulingPageObject) reportSchedulingPageObject;
    }

    @Override
    public void setTestResultManager(ITestResultManager ResultManager) {
    }

    public static boolean status = true;

    public void setData(String name, String text) {
        TestUtility.setPropertyFileData(name, text);
        extentTest.log(Status.INFO, name + ":" + text);
        Allure.step(name + ":" + text);
        log.info(name + ":" + text);
    }

    public void clickOnAdministration() {
        atc.InfoSteps("Click on Administartion link");
        driver.navigate().refresh();
        tu.waitFor(10);
        tu.clickOnJS(reportSchedulingPageObject.lnkAdministration);
        tu.waitFor(5);
    }

    public void clickOnReportScheduling() {
        atc.InfoSteps("Click on Report Scheduling menu");
        Assert.assertTrue(reportSchedulingPageObject.lnkReportScheduling.isDisplayed(), "reportScheduling link is not displaying");
        reportSchedulingPageObject.lnkReportScheduling.click();
    }

    public boolean validateUserOnReportSchedulingPage() {
        atc.InfoSteps("Validate User On Report Scheduling Page");
        return reportSchedulingPageObject.headerReportScheduling.isDisplayed();
    }

    public boolean validateCreateNewReportSchedulingButton() {
        atc.InfoSteps("Validate Create New ReportScheduling Button");
        return reportSchedulingPageObject.lnkAddNewScheduleType.isDisplayed();
    }

    public void clickOnCreateNewReportSchedulingButton() {
        atc.InfoSteps("Click On Create New ReportScheduling");
        reportSchedulingPageObject.lnkAddNewScheduleType.click();
    }

    public void validateDeleteingSchedule(String content) {
        try {
            reportSchedulingPageObject.tableSearch.clear();
            reportSchedulingPageObject.tableSearch.sendKeys(content);
            tu.waitFor(5);
            reportSchedulingPageObject.tableFirstRowDelete.click();
            tu.waitFor(5);
            tu.handlingAlert("Are you sure you want to delete this schedule type?");
        } catch (Exception e) {
        }
    }

    static String scheduleName;

    public boolean validateScheduleCreation(String scdeule, String freq, String wrpgrp, String reportType, String range, String email) {

        scheduleName = scdeule + TestUtility.getRandomNumberInRange(100, 999);
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnAdministration();
        clickOnReportScheduling();
        tu.waitFor(5);
        clickOnCreateNewReportSchedulingButton();
        validateDeleteingSchedule("schedule");
        reportSchedulingPageObject.txtScheduleName.sendKeys(scheduleName);
        tu.selectFromDropdownByText(freq, reportSchedulingPageObject.ddlFrequency);  //Daily
        tu.selectFromDropdownByText(wrpgrp, reportSchedulingPageObject.ddlTaskWorkGroupID);  //AIE - AI Email Extraction
        reportSchedulingPageObject.txtEmailTo.sendKeys(email);
        tu.clickOnJS(reportSchedulingPageObject.txtResponseDueDate);
        reportSchedulingPageObject.headerNewReportScheduling.click();
        tu.selectFromDropdownByText(reportType, reportSchedulingPageObject.ddlReportMaster);  //Ageing
        tu.selectFromDropdownByText(range, reportSchedulingPageObject.ddlRange);  //Last 1 day
        tu.waitFor(5);
        reportSchedulingPageObject.btnCreateSchedule.click();
        tu.handlingAlert("Schedule added successfully");
        return true;
    }

    public boolean validateScheduleCreatedIsListed() {
        tu.waitFor(3);
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        tu.waitUntilVisible(reportSchedulingPageObject.tableFirstRowScheduleName, 15);
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowScheduleName.getText(), scheduleName, "Schedule is not created");
        return true;
    }

    public boolean validateColumnsInTable() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitUntilVisible(reportSchedulingPageObject.tableFirstRowScheduleName, 15);
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowScheduleName.isDisplayed());
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowFrequency.isDisplayed());
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowDate.isDisplayed());
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowLastRunDate.isDisplayed());
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowLastModified.isDisplayed());
        return true;
    }

    public boolean validateScheduleCreatedHasDisableButton() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertTrue(reportSchedulingPageObject.tableFirstRowDisableEnable.isDisplayed(), "Disable button not displaying");
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowDisableEnable.getText(), "Disable", "Disable is not displaying");
        return true;
    }

    public boolean validateScheduleCreatedHasEnableButton() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        reportSchedulingPageObject.tableFirstRowDisableEnable.click();
        tu.handlingAlert("Are you sure you want to disable ?");
        tu.handlingAlert("Schedule type disabled sucessfully");
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowDisableEnable.getText(), "Re-enable", "Re-enable is not displaying");
        return true;
    }

    public boolean validateScheduleReEnabling() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        reportSchedulingPageObject.tableFirstRowDisableEnable.click();
        tu.handlingAlert("Are you sure you want to enable ?");
        tu.waitFor(2);
        tu.handlingAlert("Schedule type re-enabled sucessfully");
        tu.waitFor(4);
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowDisableEnable.getText(), "Disable", "Re-enable is not displaying");
        return true;
    }

    public boolean validateScheduleEditing() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        reportSchedulingPageObject.tableFirstRowEdit.click();
        tu.waitFor(5);
        Assert.assertEquals(reportSchedulingPageObject.txtSenderEmailAddress.getAttribute("disabled"), "true", "Sender email is not disabled");
        return true;
    }

    public boolean validateScheduleEditingByFrequency(String newFreq) {
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnAdministration();
        clickOnReportScheduling();
        tu.waitFor(5);
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        reportSchedulingPageObject.tableFirstRowEdit.click();
        tu.waitFor(5);
        tu.selectFromDropdownByText(newFreq, reportSchedulingPageObject.ddlFrequency);  //Daily
        reportSchedulingPageObject.btnCreateSchedule.click();
        tu.handlingAlert("Schedule updated successfully");
        tu.waitFor(5);
        return true;
    }

    public boolean validateLastModifiedDateColumn() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertTrue(!reportSchedulingPageObject.tableFirstRowLastModified.getText().isEmpty(), "Last Modified date fiedl is not updated");
        return true;
    }

    public boolean validateFrequencyInTable(String newFreq) {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowFrequency.getText(), newFreq, "Frequency is not updated in schedule");
        return true;
    }

    public boolean validateDeletingSchedule() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        reportSchedulingPageObject.tableFirstRowDelete.click();
        tu.handlingAlert("Are you sure you want to delete this schedule type?");
        return true;
    }

    public boolean validateScehduleIsDeleted() {
        reportSchedulingPageObject.tableSearch.clear();
        reportSchedulingPageObject.tableSearch.sendKeys(scheduleName);
        tu.waitFor(5);
        Assert.assertEquals(reportSchedulingPageObject.tableFirstRowScheduleName.getText(), "No matching records found", "schedule Name is displaying");
        return true;
    }

    public boolean validateSenderEmailFieldDisabledWhileCreation() {
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnAdministration();
        clickOnReportScheduling();
        tu.waitFor(5);
        clickOnCreateNewReportSchedulingButton();
        validateDeleteingSchedule("schedule");
        Assert.assertEquals(reportSchedulingPageObject.txtSenderEmailAddress.getAttribute("disabled"), "true", "Sender email is not disabled");
        return true;
    }
}