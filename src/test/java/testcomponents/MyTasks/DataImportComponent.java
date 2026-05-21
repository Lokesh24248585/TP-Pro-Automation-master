package testcomponents.MyTasks;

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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.*;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

@Log4j2
public class DataImportComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static DataImportPageObject importPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    FindTasksPageObject findTaskPageobject;

    WebDriver driver;

    public DataImportComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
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

    public boolean navigateToDataImport() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(5);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on Bulk Upload Menu");
            Click(importPageobject.bulkUploadMenu);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            atc.PassSteps("User is able to navigate To Bulk Upload Screen");
            return isDisplayed(importPageobject.headingBulkUpload);
        } catch (Exception e) {
            atc.FailSteps("User is unable to navigate to Data Import screen");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public boolean testUpload(String filename) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(5);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on My tasks");
            tu.waitFor(3);
            tu.waitFor(3);
            atc.InfoSteps("Click on Bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            atc.InfoSteps("Upload CSV file");
            TestUtility.fileUpload(importPageobject.btnDataImportFile, filename);
            tu.waitFor(4);
            atc.InfoSteps("Error Message is displayed");
            isDisplayed(importPageobject.workgroupError);
            tu.waitFor(2);
            return true;
        } catch (Exception e) {
            atc.FailSteps("Error Message is not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public boolean testExportButtons() {
        try {
            tu.waitFor(3);
            atc.InfoSteps("Click on Data Import");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            TestUtility.scrollTo(importPageobject.btnExcel, getDriver());
            tu.waitFor(8);
            getDownloadedFileName();
            deleteFile();
            atc.InfoSteps("Click on Export excel button");
            Click(importPageobject.btnExcel);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            Click(importPageobject.btnPdf);
            tu.waitFor(8);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception e) {
            atc.FailSteps("Excel is not exported");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public boolean testSearch() {
        try {
            tu.waitFor(3);
            tu.waitFor(3);
            atc.InfoSteps("Click on Bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            TestUtility.scrollTo(importPageobject.search, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on the Search bar");
            Click(importPageobject.search);
            tu.waitFor(2);
            atc.InfoSteps("Send some values in the search bar");
            importPageobject.search.sendKeys("testing KC");
            tu.waitFor(4);
            return true;
        } catch (Exception e) {
            atc.FailSteps("Search bar does not work");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    /**
     * Selects a Task Type and validates the selection.
     * @param taskTypeToSelect The text of the task type (e.g., "Emails", "Invoice Followup")
     */
    public void selectAndValidateTaskType(String taskTypeToSelect) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

        try {
            // 1. Locate the Task Type dropdown button using its specific ID anchor
            WebElement dropdownBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@id='ddlTaskType']/following-sibling::div/button")));

            // 2. Open the dropdown using a JS click to avoid UI interception
            clickOnIcon(dropdownBtn);
            atc.InfoSteps("Opened Task Type dropdown");

            // 3. Locate and click the specific option from the list
            String optionXpath = "//select[@id='ddlTaskType']/following-sibling::div//ul//label[contains(text(),'" + taskTypeToSelect + "')]";
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();

            // 4. Validation: Verify the button text now matches the selection
            WebElement selectedTextSpan = dropdownBtn.findElement(By.className("multiselect-selected-text"));
            String actualSelectedValue = selectedTextSpan.getText().trim();

            if (actualSelectedValue.equalsIgnoreCase(taskTypeToSelect)) {
                atc.PassSteps("Successfully selected and validated Task Type: " + taskTypeToSelect);
            } else {
                atc.FailSteps("Validation failed. Expected: " + taskTypeToSelect + " but found: " + actualSelectedValue);
            }

        } catch (Exception e) {
            atc.FailSteps("Failed to select Task Type. Error: " + e.getMessage());
            throw new RuntimeException("Task Type selection failed", e);
        }
    }

    public boolean testPresentFields() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(5);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            atc.InfoSteps("Click Bulk Uplaod");
            tu.waitFor(3);
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            elementDisplay(importPageobject.selectWorkgroup, "Workgroup");
            elementDisplay(importPageobject.selectTasktype, "Task Type");
            elementDisplay(importPageobject.btnDataImportFile, "Upload Document with Browse button ");
            elementDisplay(importPageobject.btnUpload, "Upload button");
            elementDisplay(importPageobject.btnCancel, "Cancel button");
          //  elementDisplay(importPageobject.tableReport, "Report Table");
            tu.waitFor(2);
            return true;
        } catch (Exception e) {
            atc.FailSteps("Fields are not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public boolean testColumns() {
        try {
            tu.waitFor(3);
            tu.waitFor(3);
            atc.InfoSteps("Click on Bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            TestUtility.scrollTo(importPageobject.taskWorkgroupName, getDriver());
            elementDisplay(importPageobject.taskWorkgroupName, "Workgroup");
            elementDisplay(importPageobject.fileName, "File Name");
            elementDisplay(importPageobject.uploadedBy, "Uploaded by");
            elementDisplay(importPageobject.uploadedDate, "Uploaded Date");
            elementDisplay(importPageobject.importStatus, "Status");
            elementDisplay(importPageobject.succeededRecords, "Succeeded Records");
            elementDisplay(importPageobject.failedRecords, "Failed Records");
            tu.waitFor(2);
            return true;
        } catch (Exception e) {
            atc.FailSteps("Fields are not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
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

    public boolean testInvalidUpload(String filename, String msg) {
        try {
            tu.waitFor(3);
            tu.waitFor(3);
            atc.InfoSteps("Click on bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            tu.waitFor(2);
            atc.InfoSteps("Upload CSV file");
            TestUtility.fileUpload(importPageobject.btnDataImportFile, filename);
            tu.waitFor(4);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            try {
                tu.waitUntilVisible(importPageobject.btnDeleteFile, 20);
            } catch (Exception e) {
                atc.PassSteps("Invalid File is not uploaded");
            }
            return true;
        } catch (Exception e) {
            atc.FailSteps("Alert is not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    /**
     * Selects a Workgroup and validates the selection.
     * @param workgroupToSelect The text of the workgroup (e.g., "Accounts Payable", "EU GDPR")
     */
    public void selectAndValidateWorkgroup(String workgroupToSelect) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

        try {
            // 1. Locate the Workgroup dropdown button using its specific ID anchor
            WebElement dropdownBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@id='ddlWorkGroupList']/following-sibling::div/button")));

            // 2. Open the dropdown using a JS click to avoid UI interception
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", dropdownBtn);
            atc.InfoSteps("Opened Workgroup dropdown");

            // 3. Locate and click the specific option from the dynamic list
            String optionXpath = "//select[@id='ddlWorkGroupList']/following-sibling::div//ul//label[contains(text(),'" + workgroupToSelect + "')]";
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();

            // 4. Validation: Verify the button's internal text matches the expected selection
            WebElement selectedTextSpan = dropdownBtn.findElement(By.className("multiselect-selected-text"));
            String actualSelectedValue = selectedTextSpan.getText().trim();

            if (actualSelectedValue.contains(workgroupToSelect)) {
                atc.PassSteps("Successfully selected and validated Workgroup: " + workgroupToSelect);
            } else {
                atc.FailSteps("Validation failed. Expected: " + workgroupToSelect + " but found: " + actualSelectedValue);
                Assert.fail("Workgroup selection mismatch.");
            }

        } catch (Exception e) {
            atc.FailSteps("Failed to select Workgroup. Error: " + e.getMessage());
            throw new RuntimeException("Workgroup selection failed", e);
        }
    }

    public boolean testvalidUpload(String filename,String tasktype,String workgroupname) {
        try {
            tu.waitFor(3);
            atc.InfoSteps("Click on Bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            selectAndValidateWorkgroup(workgroupname);
          /*  Click(importPageobject.selectWorkgroup);
            Click(importPageobject.workGrpAIEmail);*/
            tu.waitFor(2);
            selectAndValidateTaskType(tasktype);
            atc.InfoSteps("Upload CSV file");
            TestUtility.fileUpload(importPageobject.btnDataImportFile, filename);
            tu.waitFor(3);
            Click(importPageobject.btnUpload);
            // Replaces tu.waitFor(25) with a dynamic wait for the alert
            new WebDriverWait(getDriver(), Duration.ofSeconds(120)).until(ExpectedConditions.alertIsPresent());
            tu.handlingAlert("Thanks for your patience! We're processing your entries now and will update you shortly.");
            return true;
        } catch (Exception e) {
            atc.FailSteps("File is not uploaded");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public boolean testfailedUploadfile(String filename,String tasktype,String workgroupname) {
        try {
            tu.waitFor(3);
            atc.InfoSteps("Click on Bulk Upload");
            Click(importPageobject.bulkUploadMenu);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
            selectAndValidateWorkgroup(workgroupname);
          /*  Click(importPageobject.selectWorkgroup);
            Click(importPageobject.workGrpAIEmail);*/
            tu.waitFor(2);
            selectAndValidateTaskType(tasktype);
            atc.InfoSteps("Upload CSV file");
            TestUtility.fileUpload(importPageobject.btnDataImportFile, filename);
            tu.waitFor(3);
            Click(importPageobject.btnUpload);
            tu.waitFor(25);
            tu.handlingAlert("File not uploaded successfully, Please check field mapping for missing or incorrect details. Kindly download the template and try again");
            return true;
        } catch (Exception e) {
            atc.FailSteps("File is not uploaded");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace());
            return false;
        }
    }

    public void validateUsernameFileUploadedInTable() {
        String actual = importPageobject.userInTable.getText();
        String expect = TestUtility.getPropertyFileData("Username");
        Assert.assertEquals(actual, expect, "Username is incorrect");
    }

  /*  public void validateFileListedInTable(String filename) {
        tu.waitFor(10);
        String file = importPageobject.fileNameInTable.getText();
        System.out.println("Uploaded filename:" +file);
        atc.InfoSteps("File from table:" + file);
        Assert.assertTrue(filename.contains(file), "File uploaded is not matching");
    }*/
  public void validateFileListedInTable(String filename) {
      // 1. Wait for the UI to update and ensure element is visible
      tu.waitUntilVisible(importPageobject.fileNameInTable, 20);

      // 2. Retrieve the file name from the table and normalize
      // Trim handles hidden spaces that often cause automation failures
      String fileFromTable = importPageobject.fileNameInTable.getText().trim().toLowerCase();
      String fullPathFromProps = filename.trim().toLowerCase();

      // 3. Log both values for debugging in Allure/Extent reports
      atc.InfoSteps("Filename from Table View: " + fileFromTable);
      atc.InfoSteps("Full path from Properties: " + fullPathFromProps);

      // 4. Perform comparison: Check if the long path contains the short name
      // Example: "src/test/resources/autcsv.csv" contains "autcsv.csv"
      boolean isMatch = fullPathFromProps.contains(fileFromTable);

      Assert.assertTrue(isMatch, "File mismatch! Table shows '" + fileFromTable + "' but properties path was '" + fullPathFromProps + "'");
      atc.PassSteps("Successfully validated that " + fileFromTable + " exists in the Table View.");
  }
    static String month;
    static String day;

    public void getDateFormat(String date) {
        String[] tokens = date.split("/");
        month = tokens[0];
        day = tokens[1];
        if (Integer.parseInt(day) < 10) {
            day = day.replaceAll("0", "");
        }
        if (Integer.parseInt(month) < 10) {
            month = month.replaceAll("0", "");
        }
    }

    public void validateDateOfFileUploading() {
        Format f = new SimpleDateFormat("MM/dd/yyyy");
        String strDate = f.format(new Date());
        String[] tokens = strDate.split("/");
        getDateFormat(strDate);
        strDate = month + "/" + day + "/" + tokens[2];
        System.out.println("Current Date = " + strDate);
        String uploadDate = importPageobject.dateInTable.getText();
        System.out.println("Current Date = " + uploadDate);
        Assert.assertTrue(uploadDate.contains(strDate), "Date for uploaded is not matching");
    }

    public void validatefailedFileStatus() {
        tu.waitUntilVisible(importPageobject.headingBulkUpload, 30);
        String actual = importPageobject.statusInTable.getText();
        String expect = "Processed";
        Assert.assertEquals(actual, expect, "Status is incorrect");
    }

    /**
     * Navigates to the Bulk Upload page by refreshing the driver and
     * navigating through the My Tasks and Bulk Upload menus.
     */
    public void navigateToBulkUpload() {
        try {
            // 1. Refresh the page to clear any overlays or session staleness
            getDriver().navigate().refresh();
            tu.waitFor(5);

            // 2. Click on My Tasks menu
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
                atc.InfoSteps("My Tasks menu not clickable or already expanded.");
            }

            tu.waitFor(3);

            // 3. Click on the Bulk Upload sub-menu
            atc.InfoSteps("Click Bulk Upload");
            tu.waitFor(3);
            Click(importPageobject.bulkUploadMenu);

            // 4. Validate successful navigation
            tu.waitUntilVisible(importPageobject.headingBulkUpload, 20);
            atc.PassSteps("Successfully navigated to the Bulk Upload screen.");

        } catch (Exception e) {
            atc.FailSteps("Failed to navigate to Bulk Upload. Error: " + e.getMessage());
            Assert.fail("Navigation to Bulk Upload failed.");
        }
    }

    public void validateFileStatus() {
        // 1. Initial Check: Validate status is "Pending" immediately after upload
        tu.waitUntilVisible(importPageobject.statusInTable, 30);
        String initialStatus = importPageobject.statusInTable.getText().trim();
        atc.InfoSteps("Initial status check: " + initialStatus);
        Assert.assertEquals(initialStatus, "Pending", "Initial status should be Pending but found: " + initialStatus);
        atc.PassSteps("Initial status is 'Pending' as expected.");

        // 2. Polling Loop: Wait for status to change to "Processed"
        int maxRetries = 18; // 18 attempts * 10 seconds = 3 minutes total
        String expect = "Processed";
        String actual = "";
        boolean isProcessed = false;

        atc.InfoSteps("Starting polling to wait for 'Processed' status.");

        for (int i = 0; i < maxRetries; i++) {
            // Refresh triggers a redirect to Dashboard, so navigate back
            getDriver().navigate().refresh();
            tu.waitFor(2);

            atc.InfoSteps("Navigating back to Bulk Upload after refresh.");
            navigateToBulkUpload(); // Use the unique sidebar XPath method

            tu.waitUntilVisible(importPageobject.statusInTable, 20);
            actual = importPageobject.statusInTable.getText().trim();
            atc.InfoSteps("Attempt " + (i + 1) + ": Current status is '" + actual + "'");

            if (actual.equalsIgnoreCase(expect)) {
                isProcessed = true;
                break;
            }

            // Wait 10 seconds before the next refresh cycle
            tu.waitFor(10);
        }

        // 3. Final Validation
        Assert.assertTrue(isProcessed, "Status failed to reach 'Processed' within 3 minutes. Final status: " + actual);
        atc.PassSteps("Final status successfully validated as 'Processed'.");
    }

    public void validateFileStatusProcessed() {
        tu.waitFor(180);
        atc.InfoSteps("Click on Data Import");
        Click(importPageobject.menuDataImport);
        tu.waitFor(2);
        String actual = importPageobject.statusInTable.getText();
        String expect = "Processed";
        Assert.assertEquals(actual, expect, "Status is incorrect");
    }

    public boolean testSearchByClientNameInFindTasksScreen(String clientName) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textClientName, 30);
            atc.InfoSteps("Enter Client Name");
            Input(findTaskPageobject.textClientName, clientName);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            TestUtility.scrollTo(findTaskPageobject.btnSearch, driver);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearch);
            getSearchResult(clientName);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by client name. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchBySummaryInFindTasksScreen(String text) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Enter Text");
            Input(findTaskPageobject.textbyText, text);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(3);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            TestUtility.scrollTo(findTaskPageobject.btnSearch, driver);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            getSearchResult(text);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by text. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void advancedSearch() {
        navigateToFindTasks();
        atc.InfoSteps("Click on Advanced Search");
        try {
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);

        if (isDisplayed(findTaskPageobject.btnCollapseTaskAttribute)) {
            Click(findTaskPageobject.btnCollapseTaskAttribute);
        }
    }

    public void navigateToFindTasks() {
        getDriver().navigate().refresh();
        tu.waitFor(5);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, getDriver());
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        Click(dashboardPageobject.lnkTaskManagement);
        tu.waitFor(1);
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks, 10);
        extentTest.log(Status.INFO, "Click on Find Tasks");
        Allure.step("Click on Find Tasks");
        log.info("Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
        extentTest.log(Status.PASS, "User is on Find Tasks Screen");
        Allure.step("User is on Find Tasks Screen", io.qameta.allure.model.Status.PASSED);
        log.info("User is on Find Tasks Screen");
    }

    public void getSearchResult(String searchInput) {
        tu.waitFor(5);
        try {
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
            atc.InfoSteps("Based on Search input " + searchInput + " the following are the details");
            for (WebElement row : taskTable) {
                if (row.getText().contains(searchInput)) {
                    atc.InfoSteps(row.getText());
                }
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.PassSteps("No record are available currently");
        }
    }

    public boolean compareDate(String uploadDate) {
        try {
            String createDate = findTaskPageobject.getFirstCreatedDate.getText();
            SimpleDateFormat formDate = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date date1 = formDate.parse(createDate);
            Date date2 = formDate.parse(uploadDate);
            if (date1.compareTo(date2) > 0) {
                System.out.println(createDate);
                atc.PassSteps("Tasks are created");
                return true;
            } else {
                System.out.println(uploadDate);
                atc.PassSteps("Tasks are not created");
                return false;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
            return false;
        }
    }

    public boolean validatFailedRecords() {
        driver.navigate().refresh();
        tu.waitFor(5);
        importPageobject.bulkUploadMenu.click();
        tu.waitFor(10);
        Assert.assertEquals(importPageobject.FaiInTable.getText(), "2");
        return true;
    }

    public boolean validatFailedDetails() {
        importPageobject.FaiInTable.click();
        tu.waitFor(10);
        tu.waitUntilVisible(importPageobject.faiInTableErrorMsg, 80);
        Assert.assertEquals(importPageobject.faiInTableErrorMsg.getText(), "1. ColumnName#[Client ID] : Value#[] - Error# : (Mandatory field value is missing)");
        Assert.assertEquals(importPageobject.faiInTableErrorMsg2.getText(), "1. ColumnName#[Client ID] : Value#[] - Error# : (Mandatory field value is missing)");
        importPageobject.closeFailedPopup.click();
        return true;
    }
}