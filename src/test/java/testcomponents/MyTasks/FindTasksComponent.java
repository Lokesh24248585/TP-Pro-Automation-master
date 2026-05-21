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
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

import static testcomponents.MyTasks.ReassignTaskToNewWGComponent.findTasksPageobject;

@Log4j2
public class FindTasksComponent<FindTasksPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static FindTasksPageObject findTaskPageobject;
    public static DashBoardPageObject dashBoardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    ApplicationTestComponents atc = new ApplicationTestComponents();
    public static ExtentTest extentTest;
    WebDriver driver;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public FindTasksComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        findTaskPageobject = new FindTasksPageObject(driver);
        dashBoardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.findTaskPageobject = (FindTasksPageObject) pageobject;
    }

    public static boolean status = true;

    public void navigateToFindTasks() {
        getDriver().navigate().refresh();
        atc.InfoSteps("Page refreshed");
        tu.waitFor(15);
       tu.ScrollToTop();
        atc.InfoSteps("Scrolled to the top");
        tu.waitFor(2);
        Click(dashBoardPageobject.TaskManagement);
        atc.InfoSteps("Clicked On Task Management");
        tu.waitFor(5);
       // tu.waitUntilVisible(dashBoardPageobject.lnkMyTasks, 30);
       // TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks, getDriver());
       // tu.waitFor(2);
      /*  try {
            atc.InfoSteps("Click on Task Management");
            Click(dashBoardPageobject.TaskManagement);
            tu.waitFor(3);


        } catch (Exception e) {
            Click(dashBoardPageobject.TaskManagement);
        }*/
        tu.waitUntilClickable(dashBoardPageobject.lnkFindTasks, 10);
        extentTest.log(Status.INFO, "Click on Find Tasks");
        Allure.step("Click on Find Tasks");
        log.info("Click on Find Tasks");
        Click(dashBoardPageobject.lnkFindTasks);
        atc.InfoSteps("Clicked on Find task ");
        tu.waitFor(20);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
        extentTest.log(Status.PASS, "User is on Find Tasks Screen");
        Allure.step("User is on Find Tasks Screen", io.qameta.allure.model.Status.PASSED);
        log.info("User is on Find Tasks Screen");
    }

    public  void captureNonAPTaskId() {
        navigateToFindTasks();
        tu.waitFor(3);
        extentTest.log(Status.INFO, "Search the required Task 123");
        Allure.step("Search the required Task");
        log.info("Search the required Task");
        List<WebElement> tasks = driver.findElements(
                By.xpath("//table[@id='TaskPicker']//tbody//td[contains(@class,'Task')]//a")
        );

        atc.InfoSteps("Total tasks found in Task table: " + tasks.size());

        for (WebElement task : tasks) {
            String taskId = task.getText().trim();
            atc.InfoSteps("Validating Task ID: " + taskId);

            if (!taskId.startsWith("AP")) {
                TestUtility.setPropertyFileData("TaskID", taskId);
                atc.InfoSteps("Non-AP Task captured and stored: " + taskId);
                return;
            }
        }

        atc.InfoSteps("No non-AP task found in current Task list");
    }




    public void goToFindTasks(String newTask, String taskId) {
        if (newTask.equalsIgnoreCase("TRUE")) {


           // captureNonAPTaskId();
            TestUtility.getPropertyFileData("TaskID");
        } else {
            extentTest.log(Status.INFO, "Task ID:" + taskId);
            Allure.step("Task ID:" + taskId);
            log.info("Task ID:" + taskId);
            TestUtility.setPropertyFileData("TaskID", taskId);
        }
        navigateToFindTasks();
    }

    public void searchTask(String taskId) {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        extentTest.log(Status.INFO, "Search the required Task");
        Allure.step("Search the required Task");
        log.info("Search the required Task");
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult, 120);
        tu.waitFor(5);
        tu.waitFor(10);
        WebElement task = null;
        try {
            task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
        } catch (Exception e) {
            try {
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(3);
            } catch (Exception ex) {
                try {
                    task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                    tu.waitFor(3);
                } catch (Exception ex1) {
                }
            }
        }
        elementDisplay(task, "Searched Task:" + taskId);
    }

    public void openTask(String taskId) {
        tu.waitFor(10);
        WebElement task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
        tu.waitFor(5);
        try {
            tu.waitUntilClickable(task, 10);
            Click(task);
        } catch (Exception e) {
            try {
                tu.waitUntilClickable(task, 10);
                Click(task);
            } catch (Exception ec) {
                try {
                    tu.waitUntilClickable(task, 10);
                    Click(task);
                } catch (Exception ex) {
                }
            }
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 45);
        atc.PassSteps("User successfully opened the Task :" + taskId);
    }

    public String changeDateFormat(String month, String year, String day) {
        Date date = new Date(month + " " + day + " " + year);
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        String format = formatter.format(date);
        System.out.println(format);
        return format;
    }

    public boolean testSearchTaskInFindTasks(String newTask, String taskId) {
        try {
            goToFindTasks(newTask, taskId);
            searchTask(taskId);
            openTask(taskId);
            return isDisplayed(taskSummaryPageobject.pageTaskSummary);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testTaskInUpdatedRecentlySection(String newTask, String taskID) {
        try {
            goToFindTasks(newTask, taskID);
            extentTest.log(Status.INFO, "Click on Updated Recently");
            Allure.step("Click on Updated Recently");
            log.info("Click on Updated Recently");
            Click(findTaskPageobject.lnkUpdatedRecently);
            tu.waitFor(2);
            searchTask(taskID);
            openTask(taskID);
            return isDisplayed(taskSummaryPageobject.pageSummary);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task in updated recently list. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task in updated recently list. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testCreatedRecentlyInFindTasks() {
        try {
            navigateToFindTasks();
            atc.InfoSteps("Click on Created Recently");
            try {
                Click(findTaskPageobject.lnkCreatedRecently);
                Click(findTaskPageobject.lnkCreatedRecently);
            } catch (Exception e) {
                Click(findTaskPageobject.lnkCreatedRecently);
            }
            tu.waitFor(2);
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Created Recently '][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Created Recently");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            atc.InfoSteps("Wait until first row is displayed");
            tu.waitFor(10);
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
                int rows = findTaskPageobject.getRows.size();
                System.out.println(rows);
                for (int i = 1; i <= rows && i <= 10; i++) {
                    WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                    atc.InfoSteps("Task ID :" + task.getText());
                    WebElement createdDate = getDriver().findElement(By.xpath("//tr[" + i + "]//td[13]"));
                    String date = createdDate.getText();
                    atc.InfoSteps(date);
                    atc.validateDateTimeRange(date);
                    if (i > 1) {
                        String count = String.valueOf(i - 1);
                        WebElement prevDate = getDriver().findElement(By.xpath("//tr[" + count + "]//td[13]"));
                        String otherDate = prevDate.getText();
                        atc.validateDateTimeOrder(otherDate, date);
                    }
                }
                atc.PassSteps("Task ID's and corresponding Created Dates are displayed in Created Recently section");
                atc.PassSteps("Task ID's and corresponding Created Dates are displayed in descending order in Created Recently section");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task in created recently list. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testUpdatedRecentlyInFindTasks() {
        try {
            atc.InfoSteps("Click on Updated Recently");
            try {
                Click(findTaskPageobject.lnkUpdatedRecently);
                Click(findTaskPageobject.lnkUpdatedRecently);
            } catch (Exception e) {
                Click(findTaskPageobject.lnkUpdatedRecently);
            }
            tu.waitFor(2);
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Updated Recently '][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Updated Recently ");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            atc.InfoSteps("Wait until first row is displayed");
            tu.waitFor(10);
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
                tu.waitFor(10);
                int rows = findTaskPageobject.getRows.size();
                System.out.println(rows);
                for (int i = 1; i <= rows && i <= 10; i++) {
                    WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                    atc.InfoSteps("Task ID :" + task.getText());
                    WebElement createdDate = getDriver().findElement(By.xpath("//tr[" + i + "]//td[13]"));
                    String date = createdDate.getText();
                    atc.InfoSteps(date);
                    atc.validateDateTimeRange(date);
                }
                atc.PassSteps("Task ID's and corresponding Created Dates are displayed in Updated Recently section");
                atc.PassSteps("Task ID's and corresponding Created Dates are displayed in descending order in Updated Recently section");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task in updated recently list. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task in updated recently list. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testResolvedRecentlyInFindTasks() {
        try {
            atc.InfoSteps("Click on Resolved Recently");
            try {
                Click(findTaskPageobject.lnkResolvedRecently);
                Click(findTaskPageobject.lnkResolvedRecently);
            } catch (Exception e) {
                Click(findTaskPageobject.lnkResolvedRecently);
            }
            tu.waitFor(2);
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Resolved Recently'][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Updated Recently ");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            atc.InfoSteps("Wait until first row is displayed");
            tu.waitFor(10);
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 15);
                tu.waitFor(5);
                int rows = findTaskPageobject.getRows.size();
                System.out.println(rows);
                for (int i = 1; i <= rows && i <= 10; i++) {
                    WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                    atc.InfoSteps("Task ID :" + task.getText());
                    WebElement issue = getDriver().findElement(By.xpath("//tr[" + i + "]//td[text()='Resolved']"));
                    String status = issue.getText();
                    if (!(status.equalsIgnoreCase("Resolved"))) {
                        Assert.fail(task.getText() + " is not of status resolved");
                    }
                    atc.InfoSteps("Status :" + status);
                }
                atc.PassSteps("Task ID's and corresponding Status are displayed in Resolved Recently section");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task in Resolved recently list. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task in Resolved recently list. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testCreatedByMeInFindTasks() {
        try {
            extentTest.log(Status.INFO, "Click on Created By Me");
            Allure.step("Click on Created By Me");
            log.info("Click on Created By Me");
            try {
                Click(findTaskPageobject.lnkCreatedByMe);
                Click(findTaskPageobject.lnkCreatedByMe);
            } catch (Exception e) {
                Click(findTaskPageobject.lnkCreatedByMe);
            }
            tu.waitFor(2);
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Created by me'][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Created By Me");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            atc.InfoSteps("Wait until first row is displayed");
            tu.waitFor(10);
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
                tu.waitFor(10);
                int rows = findTaskPageobject.taskIDlist.size();
                for (WebElement task : findTaskPageobject.taskIDlist) {
                    atc.InfoSteps("Task ID :" + task.getText());
                }
                atc.PassSteps("Tasks created by the user has been displayed successfully");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task in created by me list. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task in created by me list. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAssignedToMeInFindTasks() {
        try {
            atc.InfoSteps("Click on Assigned To Me");
            try {
                Click(findTaskPageobject.lnkAssignedByMe);
                Click(findTaskPageobject.lnkAssignedByMe);
            } catch (Exception e) {
                Click(findTaskPageobject.lnkAssignedByMe);
            }
            tu.waitFor(2);
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Assigned to me'][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Assigned to me");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            atc.InfoSteps("Wait until first row is displayed");
            tu.waitFor(10);
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 45);
                tu.waitFor(5);
                int rows = findTaskPageobject.taskIDlist.size();
                System.out.println(rows);
                for (int i = 1; i <= rows && i <= 10; i++) {
                    WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                    atc.InfoSteps("Task ID :" + task.getText());
                    WebElement assigneeName = getDriver().findElement(By.xpath("//tr[" + i + "]//td[12]/span[text()='" + TestUtility.getPropertyFileData("Username") + "']"));
                    String assignee = assigneeName.getText();
                    if (!(assignee.equalsIgnoreCase(TestUtility.getPropertyFileData("Username")))) {
                        Assert.fail(task.getText() + " is not assigned to " + TestUtility.getPropertyFileData("Username"));
                    }
                    atc.InfoSteps("User :" + TestUtility.getPropertyFileData("Username"));
                }
                atc.PassSteps("Task ID's assigned to " + TestUtility.getPropertyFileData("Username") + " are displayed in Assigned to me section");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task in Assigned to me list. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task in Assigned to me list. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testOpenTaskFromFindTasks() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilClickable(findTaskPageobject.getFirstTask, 30);
            TestUtility.setPropertyFileData("TaskID", findTaskPageobject.getFirstTask.getText());
            tu.waitFor(8);
            WebElement selectTask = getDriver().findElement(By.xpath("//a[text()='" + TestUtility.getPropertyFileData("TaskID") + "']"));
            TestUtility.scrollTo(selectTask, getDriver());
            openTask(TestUtility.getPropertyFileData("TaskID"));
            return isDisplayed(taskSummaryPageobject.pageSummary);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testIconsInFindTasks() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            tu.validateElement(findTaskPageobject.btnReassignWithinWG);
            atc.PassSteps("Reassign Within Workgroup Icon is present");
            tu.validateElement(findTaskPageobject.btnReassignToNewWG);
            atc.PassSteps("Reassign To New Workgroup Icon is present");
            tu.validateElement(findTaskPageobject.btnChangeStatus);
            atc.PassSteps("Change Status Icon is present");
            tu.validateElement(findTaskPageobject.btnDeleteTask);
            atc.PassSteps("Delete Task Icon is present");
            tu.validateElement(findTaskPageobject.btnExportToExcel);
            atc.PassSteps("Export To Excel Icon is present");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to see the icons in the Find Task screen. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean testExcelDownloadInFindTasks(String download) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            atc.InfoSteps("Click on Export Excel");
            TestUtility.scrollTo(findTaskPageobject.btnExportToExcel, getDriver());
            tu.waitFor(15);
            try {
                Click(findTaskPageobject.btnExportToExcel);
                tu.waitFor(1);
            } catch (Exception e) {
                Click(findTaskPageobject.btnExportToExcel);
                tu.waitFor(1);
            }
            tu.waitFor(30);
            String date = atc.getCurrentDate();
            tu.waitFor(30);
            try {
                String latestFileName = getDownloadedFileName();
                System.out.println(latestFileName);
                if (latestFileName.contains("Tasks Export")) {
                    atc.PassSteps("Excel File is downloaded ");
                    status = true;
                } else {
                    atc.FailSteps("Format is incorrect:" + latestFileName);
                    status = false;
                    Assert.fail("Format is incorrect");
                }
                deleteFile();
            } catch (Exception e) {
            }
            return status;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to download the excel. Exception : " + ex.getMessage());
            Allure.step("User is unable to download the excel. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/
    public static String waitForLatestDownloadedFile(int timeoutInSeconds) {
        String downloadDir = System.getProperty("user.home") + File.separator + "Downloads";
        File dir = new File(downloadDir);

        long endTime = System.currentTimeMillis() + (timeoutInSeconds * 1000);
        File latestFile = null;

        while (System.currentTimeMillis() < endTime) {
            File[] files = dir.listFiles();

            if (files != null && files.length > 0) {
                latestFile = Arrays.stream(files)
                        .filter(file -> !file.getName().endsWith(".crdownload")) // ignore partial downloads
                        .max(Comparator.comparingLong(File::lastModified))
                        .orElse(null);

                if (latestFile != null) {
                    return latestFile.getName();
                }
            }

            try {
                Thread.sleep(1000); // wait 1 sec and re-check
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return null;
    }

    public boolean testExcelDownloadInFindTasks(String download) {
        boolean status = false;
        try {
            navigateToFindTasks();

            // Click Search All
            Click(findTaskPageobject.searchAll);

            // Wait for grid to load
            tu.waitUntilVisible(findTaskPageobject.taskPickerTable, 30);

            atc.InfoSteps("Click on Export Excel");

            // Scroll & wait
            TestUtility.scrollTo(findTaskPageobject.btnExportToExcel, getDriver());
            tu.waitUntilClickable(findTaskPageobject.btnExportToExcel, 20);

            // Click using JS (IMPORTANT)
            TestUtility.jsClick(findTaskPageobject.btnExportToExcel);

            // Wait until file is downloaded
            String latestFileName = waitForLatestDownloadedFile(60);

            if (latestFileName != null &&
                    latestFileName.contains("Tasks Export") &&
                    (latestFileName.endsWith(".xls") || latestFileName.endsWith(".xlsx"))) {

                atc.PassSteps("Excel File downloaded successfully: " + latestFileName);
                status = true;
            } else {
                atc.FailSteps("Excel file not downloaded or incorrect format: " + latestFileName);
                Assert.fail("Excel file download failed");
            }

            deleteFile();
            return status;

        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to download the excel. Exception : " + ex.getMessage());
            Allure.step("User is unable to download the excel. Exception : " + ex.getMessage(),
                    io.qameta.allure.model.Status.FAILED);
            Assert.fail(ex.getMessage());
            return false;
        }
    }


    public boolean getFirstTask() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilClickable(findTaskPageobject.getFirstTask, 60);
            tu.waitFor(10);
            TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
            tu.waitFor(10);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testSearchValidTaskFromFindTasks() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            TestUtility.setPropertyFileData("TaskID", findTaskPageobject.getFirstTask.getText());
            searchTask(TestUtility.getPropertyFileData("TaskID"));
            Click(findTaskPageobject.searchAll);
            tu.waitFor(3);

            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to get the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    static int selectCount = 0;

    public void clickOnIcon(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String scrpt = "arguments[0].click();";
            js.executeScript(scrpt, element);
        } catch (Exception e) {
            System.out.println("Not working11");
        }
    }

    /*public boolean testSelectMultipleTasksToReassign() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            tu.waitFor(10);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));////table[@id='TaskPicker']//tbody/tr[1]//input[@type='checkbox']
            int rowcount = rows.size();
            System.out.println(rowcount);
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[@class=' Task']/a"));
                if (tasks.getText().contains("AIE")) {
                    WebElement status = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(status.getText().equalsIgnoreCase("Closed"))) {
                        selectedCount++;
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                        String task = TestUtility.getPropertyFileData("task" + selectedCount);
                        if (selectedCount == 1) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                            String getWGType1 = task.substring(0, task.indexOf("-"));
                            TestUtility.setPropertyFileData("getWGType", getWGType1);
                        }
                        if (selectedCount >= 2) {
                            WebElement getotherTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                            if (getotherTask.getText().contains(TestUtility.getPropertyFileData("getWGType"))) {
                                getTaskDetails(task, String.valueOf(selectedCount));
                            } else {
                                selectedCount--;
                            }
                            if (selectedCount >= 2)
                                break;
                        }
                    }
                }
            }
            atc.InfoSteps("newlay Added method executed");
            List<WebElement> rows = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int rowcount = rows.size();
            System.out.println(rowcount);

            int selectedCount = 0;

            for (int i = 1; i < rowcount; i++) {

                //  FIXED Task link XPath
                WebElement tasks = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a")
                );

                if (tasks.getText().contains("AIE")) {

                    // Status column (kept index as in your code)
                    WebElement status = getDriver().findElement(
                            By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]")
                    );

                    if (!(status.getText().equalsIgnoreCase("Closed"))) {

                        tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
                        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");

                        // CLICK CHECKBOX
                        WebElement checkbox = getDriver().findElement(
                                By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//input[@type='checkbox']")
                        );

                        if (!checkbox.isSelected()) {
                            checkbox.click();
                        }

                        selectedCount++;

                        // FIXED Task cell XPath
                        WebElement getTask = getDriver().findElement(
                                By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]")
                        );

                        TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                        String task = TestUtility.getPropertyFileData("task" + selectedCount);

                        if (selectedCount == 1) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                            String getWGType1 = task.substring(0, task.indexOf("-"));
                            TestUtility.setPropertyFileData("getWGType", getWGType1);
                        }

                        if (selectedCount >= 2) {

                            // FIXED XPath (same as above, just reused)
                            WebElement getotherTask = getDriver().findElement(
                                    By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]")
                            );

                            if (getotherTask.getText().contains(
                                    TestUtility.getPropertyFileData("getWGType"))) {

                                getTaskDetails(task, String.valueOf(selectedCount));

                            } else {
                                selectedCount--;
                            }

                            if (selectedCount >= 2)
                                break;
                        }
                    }
                }
            }



            atc.InfoSteps("newlay Added method executed passed1");

           // tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
          //  selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the required task. Exception : " + ex.getMessage());
            Allure.step("User is select the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

   /* public boolean testSelectMultipleTasksToReassign() {
        try {
            navigateToFindTasks();
            atc.InfoSteps("navigate to find tasks execuated successfully");
            Click(findTaskPageobject.searchAll);

            // Set pagination ONCE (IMPORTANT)
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 60);

            List<WebElement> rows = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int rowcount = rows.size();
            int selectedCount = 0;

            for (int i = 1; i <= rowcount; i++) {

                WebElement taskLink = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a")
                );

                if (!taskLink.getText().contains("AIE")) {
                    continue;
                }

                WebElement status = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]")
                );

                if (status.getText().equalsIgnoreCase("Closed")) {
                    continue;
                }

                //  Click checkbox (NO refresh after this)
                WebElement checkbox = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//input[@type='checkbox']")
                );

                if (!checkbox.isSelected()) {
                    checkbox.click();
                }

                selectedCount++;

                WebElement taskCell = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]")
                );

                String task = taskCell.getText();
                TestUtility.setPropertyFileData("task" + selectedCount, task);

                if (selectedCount == 1) {
                    getTaskDetails(task, String.valueOf(selectedCount));
                    String wgType = task.substring(0, task.indexOf("-"));
                    TestUtility.setPropertyFileData("getWGType", wgType);
                } else {
                    if (task.contains(TestUtility.getPropertyFileData("getWGType"))) {
                        getTaskDetails(task, String.valueOf(selectedCount));
                    } else {
                        selectedCount--;
                    }
                }

                if (selectedCount == 2) {
                    break;
                }
            }

            atc.InfoSteps("Tasks selected successfully for reassignment");

            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL,
                    "User is unable to select the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the required task",
                    io.qameta.allure.model.Status.FAILED);
            log.error(ex.getMessage(), ex);
            Assert.fail(ex.getMessage());
            return false;
        }
    }*/


   /* public boolean testSelectMultipleTasksToReassign() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);

            // Set dropdown ONLY ONCE
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);

            List<WebElement> rows = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int selectedCount = 0;
            String workGroupType = null;

            for (int i = 1; i <= rows.size(); i++) {

                // 🔹 Always re-locate task link
                WebElement taskLink = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a")
                );

                String taskId = taskLink.getText();

                if (!taskId.contains("AIE")) {
                    continue;
                }

                WebElement status = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]")
                );

                if (status.getText().equalsIgnoreCase("Closed")) {
                    continue;
                }

                //Extract WG type from first task
                if (selectedCount == 0) {
                    workGroupType = taskId.substring(0, taskId.indexOf("-"));
                }

                //Enforce same WG type
                if (!taskId.startsWith(workGroupType)) {
                    continue;
                }

                //Click checkbox (task based, not row state based)
                WebElement checkbox = getDriver().findElement(
                        By.xpath("//a[text()='" + taskId + "']/ancestor::tr//input[@type='checkbox']")
                );

                if (!checkbox.isSelected()) {
                    checkbox.click();
                }

                selectedCount++;
                TestUtility.setPropertyFileData("task" + selectedCount, taskId);

                //Call details AFTER checkbox selection
                getTaskDetails(taskId, String.valueOf(selectedCount));

                if (selectedCount == 2) {
                    break;
                }
            }

            atc.InfoSteps("Successfully selected two tasks without unselection");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);

        } catch (Exception ex) {
            extentTest.log(Status.FAIL,
                    "User is unable to select the required task. Exception : " + ex.getMessage());
            Allure.step("User is unable to select the required task",
                    io.qameta.allure.model.Status.FAILED);
            Assert.fail(ex.getMessage());
            return false;
        }
    }*/

   /* public boolean testSelectMultipleTasksToReassign() {

        try {
            // Load all tasks
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");

            List<WebElement> rows = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int selectedCount = 0;
            String workGroupPrefix = null;

            for (int i = 1; i <= rows.size(); i++) {

                // Get Task ID
                String taskXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]/a";

                WebElement taskLink = getDriver().findElement(By.xpath(taskXpath));
                String taskId = taskLink.getText().trim();

                // Only AIE tasks
                if (!taskId.startsWith("AIE")) {
                    continue;
                }

                // Get Status (before clicking checkbox)
                String statusXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[8]";
                String status = getDriver().findElement(By.xpath(statusXpath)).getText().trim();

                if (status.equalsIgnoreCase("Closed")) {
                    continue;
                }

                // Ensure same Work Group
                String currentPrefix = taskId.substring(0, taskId.indexOf("-"));
                if (workGroupPrefix == null) {
                    workGroupPrefix = currentPrefix;
                } else if (!workGroupPrefix.equals(currentPrefix)) {
                    continue;
                }

                // Click checkbox LAST
                String checkboxXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]//input[@type='checkbox']";

                WebElement checkbox = getDriver().findElement(By.xpath(checkboxXpath));

                if (!checkbox.isSelected()) {
                    checkbox.click();
                    atc.InfoSteps("Selected task : " + taskId);
                }

                selectedCount++;
                TestUtility.setPropertyFileData("task" + selectedCount, taskId);

                // Stop once 2 tasks are selected
                if (selectedCount == 2) {
                    break;
                }
            }

            return selectedCount == 2;

        } catch (Exception e) {
            extentTest.log(Status.FAIL,
                    "User is unable to select the required tasks. Exception : " + e.getMessage());
            Assert.fail(e.getMessage());
            return false;
        }
    }*/
/*
    public boolean testSelectMultipleTasksToReassign() {

        try {
            tu.waitFor(2);
            Click(findTaskPageobject.searchAll);
            tu.waitFor(3);
            atc.InfoSteps("Started method : testSelectMultipleTasksToReassign");

            atc.InfoSteps("Waiting for Task Picker table to be visible");
            tu.waitUntilVisible(findTaskPageobject.taskPickerTable, 30);

            atc.InfoSteps("Setting search result dropdown to 100 entries");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(3);

            int selectedCount = 0;
            String workGroupPrefix = null;

            atc.InfoSteps("Fetching all task IDs from Task Picker table");
            List<WebElement> taskIds = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody//td[a]/a")
            );

            atc.InfoSteps("Total tasks found in table : " + taskIds.size());

            for (int i = 0; i < taskIds.size(); i++) {

                atc.InfoSteps("Processing task index : " + (i + 1));

                WebElement taskLink = getDriver().findElements(
                        By.xpath("//table[@id='TaskPicker']//tbody//td[a]/a")
                ).get(i);

                String taskId = taskLink.getText().trim();
                atc.InfoSteps("Task ID fetched : " + taskId);

                if (!taskId.startsWith("AIE")) {
                    atc.InfoSteps("Skipping task as it does not start with AIE");
                    continue;
                }

                WebElement row = taskLink.findElement(By.xpath("./ancestor::tr"));

                String status = row.findElement(By.xpath("./td[8]")).getText().trim();
                atc.InfoSteps("Task status : " + status);

                if (status.equalsIgnoreCase("Closed")) {
                    atc.InfoSteps("Skipping task as status is Closed");
                    continue;
                }

                String prefix = taskId.substring(0, taskId.indexOf("-"));
                atc.InfoSteps("Task prefix identified : " + prefix);

                if (workGroupPrefix == null) {
                    workGroupPrefix = prefix;
                    atc.InfoSteps("Workgroup prefix set to : " + workGroupPrefix);
                } else if (!workGroupPrefix.equals(prefix)) {
                    atc.InfoSteps("Skipping task due to different workgroup prefix");
                    continue;
                }

                atc.InfoSteps("Locating checkbox for task : " + taskId);
                WebElement checkbox = row.findElement(By.xpath(".//input[@type='checkbox']"));

                if (!checkbox.isSelected() && checkbox.isDisplayed() && checkbox.isEnabled()) {
                    atc.InfoSteps("Scrolling to checkbox");
                   tu.scrollToElement(checkbox);



                    atc.InfoSteps("Clicking checkbox for task : " + taskId);
                    tu.waitFor(1);
                    checkbox.click();
                }

                atc.InfoSteps("Validating checkbox selection for task : " + taskId);
                Assert.assertTrue(checkbox.isSelected(),
                        "Checkbox not selected for task : " + taskId);

                selectedCount++;
                TestUtility.setPropertyFileData("task" + selectedCount, taskId);

                atc.InfoSteps("Successfully selected task " + selectedCount + " : " + taskId);

                if (selectedCount == 2) {
                    atc.InfoSteps("Required number of tasks selected (2). Exiting loop.");
                    break;
                }
            }

            atc.InfoSteps("Total tasks selected : " + selectedCount);
            Assert.assertEquals(selectedCount, 2, "Required 2 tasks were not selected");

            atc.InfoSteps("Successfully selected two tasks without unselection");

            return true;

        } catch (Exception e) {

            atc.InfoSteps("Exception occurred in testSelectMultipleTasksToReassign");
            extentTest.log(Status.FAIL,
                    "Task selection failed due to exception : " + e.getMessage());

            Assert.fail(e.getMessage());
            return false;
        }
    }*/

    public boolean testSelectMultipleTasksToReassign() {


        try {

            tu.waitFor(2);
            Click(findTaskPageobject.searchAll);
            tu.waitFor(5);

            atc.InfoSteps("Started method : testSelectMultipleTasksToReassign");

            atc.InfoSteps("Waiting for Task Picker table to be visible");
            tu.waitUntilVisible(findTaskPageobject.taskPickerTable, 30);

            atc.InfoSteps("Setting search result dropdown to 100 entries");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);

            int selectedCount = 0;
            String workGroupPrefix = null;

            atc.InfoSteps("Fetching all task IDs from Task Picker table");

            List<WebElement> taskLinks = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody//td[a]/a")
            );

            atc.InfoSteps("Total tasks found in table : " + taskLinks.size());

            for (int i = 0; i < taskLinks.size(); i++) {

                atc.InfoSteps("Processing task index : " + (i + 1));

                // Re-fetch to avoid stale elements
                taskLinks = getDriver().findElements(
                        By.xpath("//table[@id='TaskPicker']//tbody//td[a]/a")
                );

                WebElement taskLink = taskLinks.get(i);
                String taskId = taskLink.getText().trim();

                atc.InfoSteps("Task ID fetched : " + taskId);

                if (taskId.isEmpty() || !taskId.startsWith("AIE")) {
                    atc.InfoSteps("Skipping task as it does not start with AIE");
                    continue;
                }

                WebElement row = taskLink.findElement(By.xpath("./ancestor::tr"));

                String status = row.findElement(By.xpath("./td[8]")).getText().trim();
                atc.InfoSteps("Task status : " + status);

                if (status.equalsIgnoreCase("Closed")) {
                    atc.InfoSteps("Skipping task as status is Closed");
                    continue;
                }

                String prefix = taskId.substring(0, taskId.indexOf("-"));
                atc.InfoSteps("Task prefix identified : " + prefix);

                if (workGroupPrefix == null) {
                    workGroupPrefix = prefix;
                    atc.InfoSteps("Workgroup prefix set to : " + workGroupPrefix);
                } else if (!workGroupPrefix.equals(prefix)) {
                    atc.InfoSteps("Skipping task due to different workgroup prefix");
                    continue;
                }

                atc.InfoSteps("Locating checkbox for task : " + taskId);

                WebElement checkbox = row.findElement(By.xpath(".//input[@type='checkbox']"));

                // Scroll checkbox to center
                ((JavascriptExecutor) getDriver())
                        .executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);

                // Click using JavaScript (fixes React/Angular issue)
                atc.InfoSteps("Clicking checkbox for task : " + taskId);
                ((JavascriptExecutor) getDriver())
                        .executeScript("arguments[0].click();", checkbox);

                // Wait until checkbox is selected
                new WebDriverWait(getDriver(), Duration.ofSeconds(5)).until(
                        driver -> row.getAttribute("class").toLowerCase().contains("selected")
                );

                atc.InfoSteps("Task row is selected for task : " + taskId);

                selectedCount++;
                TestUtility.setPropertyFileData("task" + selectedCount, taskId);

                atc.InfoSteps("Successfully selected task " + selectedCount + " : " + taskId);

                if (selectedCount == 2) {
                    atc.InfoSteps("Required number of tasks selected (2). Exiting loop.");
                    break;
                }
            }

            atc.InfoSteps("Total tasks selected : " + selectedCount);
            Assert.assertEquals(selectedCount, 2, "Required 2 tasks were not selected");

            atc.InfoSteps("Successfully selected two tasks without unselection");
            return true;

        } catch (Exception e) {

            atc.InfoSteps("Exception occurred in testSelectMultipleTasksToReassign");
            extentTest.log(Status.FAIL,
                    "Task selection failed due to exception : " + e.getMessage());

            Assert.fail(e.getMessage());
            return false;
        }
    }

    public boolean selectMultipleAieTasks(int requiredCount) {

        try {
            // Ensure table is fully loaded
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");

            List<WebElement> rows = getDriver().findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int selectedCount = 0;
            String workGroupPrefix = null;

            for (int i = 1; i <= rows.size(); i++) {

                // 🔹 Always re-locate task link (no caching)
                String taskXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]/a";

                WebElement taskLink = getDriver().findElement(By.xpath(taskXpath));
                String taskId = taskLink.getText().trim();

                // Only AIE tasks
                if (!taskId.startsWith("AIE")) {
                    continue;
                }

                // 🔹 Read status BEFORE clicking checkbox
                String statusXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[8]";
                String status = getDriver().findElement(By.xpath(statusXpath)).getText().trim();

                if (status.equalsIgnoreCase("Closed")) {
                    continue;
                }

                // 🔹 Workgroup validation
                String currentPrefix = taskId.substring(0, taskId.indexOf("-"));
                if (workGroupPrefix == null) {
                    workGroupPrefix = currentPrefix;
                } else if (!workGroupPrefix.equals(currentPrefix)) {
                    continue;
                }

                // 🔹 Click checkbox (LAST step for this row)
                String checkboxXpath =
                        "//table[@id='TaskPicker']//tbody/tr[" + i + "]//input[@type='checkbox']";

                WebElement checkbox = getDriver().findElement(By.xpath(checkboxXpath));

                if (!checkbox.isSelected()) {
                    checkbox.click();
                    atc.InfoSteps("Selected task : " + taskId);
                }

                selectedCount++;
                TestUtility.setPropertyFileData("task" + selectedCount, taskId);

                if (selectedCount == requiredCount) {
                    break;
                }
            }

            return selectedCount == requiredCount;

        } catch (Exception e) {
            extentTest.log(Status.FAIL, "Unable to select tasks : " + e.getMessage());
            Assert.fail("Task selection failed due to exception");
            return false;
        }
    }

    public void getTaskDetails(String taskId, String count) {
        WebElement selectTask = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']/./../..//input"));
        tu.waitUntilClickable(selectTask, 30);
        WebElement resolutionDate = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']/./../..//td[14]"));
        WebElement responseDate = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']/./../..//td[15]"));
        WebElement status = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']/./../..//td[9]"));
        WebElement task = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']"));
        tu.waitUntilVisible(task, 45);
        tu.waitFor(2);
        atc.PassSteps("Searched Task : " + taskId + " is displayed");
        TestUtility.setPropertyFileData("task" + count, task.getText());
        TestUtility.scrollTo(selectTask, getDriver());
        tu.waitFor(12);
        atc.InfoSteps("Click on the check box to select the task :" + taskId);
        tu.waitFor(12);
        try {
            Click(selectTask);
        } catch (Exception e) {
            clickOnIcon(selectTask);
            try {
                clickOnIcon(selectTask);
            } catch (Exception ex) {
                clickOnIcon(selectTask);
                try {
                    clickOnIcon(selectTask);
                } catch (Exception exe) {
                    clickOnIcon(selectTask);
                    try {
                        clickOnIcon(selectTask);
                    } catch (Exception e1) {
                        clickOnIcon(selectTask);
                    }
                }
            }
        }
        tu.waitFor(3);
        TestUtility.setPropertyFileData("ResolutionDate" + count, resolutionDate.getText());
        TestUtility.setPropertyFileData("ResponseDate" + count, responseDate.getText());
        TestUtility.setPropertyFileData("Status" + count, status.getText());
        TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
        tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
    }

    public void storeTaskIds() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(10);
        int count = 1;
        List<WebElement> inprogress = driver.findElements(By.xpath("//table[@id='TaskPicker']//td[text() = 'In Progress']/../td[3]/a[contains(text() , 'AIE-')]"));
        if (inprogress.size() > 0) {
            for (WebElement we : inprogress) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskIdinprogress" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        count = 1;
        List<WebElement> open = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[contains(text() , 'AIE-')]"));
        if (open.size() > 0) {
            for (WebElement we : open) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskIdopen" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        count = 1;
        List<WebElement> onHold = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[contains(text() , 'AIE-')]"));
        if (onHold.size() > 0) {
            for (WebElement we : onHold) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskIdonHold" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        //fetching data for different workgroups
        count = 1;
        List<WebElement> inprogressDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[not(contains(text() , 'AIE-'))]"));
        if (inprogressDiffWrkGrp.size() > 0) {
            for (WebElement we : inprogressDiffWrkGrp) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskinprogressDiffWrkGrp" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        count = 1;
        List<WebElement> openDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[not(contains(text() , 'AIE-'))]"));
        if (openDiffWrkGrp.size() > 0) {
            for (WebElement we : openDiffWrkGrp) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskopenDiffWrkGrp" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        count = 1;
        List<WebElement> onHoldDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[not(contains(text() , 'AIE-'))]"));
        if (onHoldDiffWrkGrp.size() > 0) {
            for (WebElement we : onHoldDiffWrkGrp) {
                if (count <= 2) {
                    String str = we.getText();
                    TestUtility.setPropertyFileData("TaskonHoldDiffWrkGrp" + count, str);
                    System.out.println(str);
                    count++;
                } else {
                    break;
                }
            }
        }
        count = 1;
    }

    public boolean testReassignMultipleTasksToNewWorkgroup(String reassign, String workGroup, String taskType, String msg) {
        try {
            tu.waitFor(3);
            atc.InfoSteps("scrolled to link created recenly");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedRecently, getDriver());
            atc.InfoSteps("waited until btn reassigned to new WG");
            tu.waitUntilClickable(findTaskPageobject.btnReassignToNewWG, 30);
            atc.InfoSteps("Click on Reassign To New WorkGroup Icon in summary page");
            tu.waitFor(5);
           TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
            try {
                TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
                Click(findTaskPageobject.btnReassignToNewWG);
                atc.InfoSteps("try executed");
            } catch (Exception e) {
                TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
                clickOnIcon(findTaskPageobject.btnReassignToNewWG);
                atc.InfoSteps("catch executed");
            }
            tu.waitUntilVisible(createPageobject.elementWorkgroup1, 40);
            atc.InfoSteps("Click on Workgroup");
            try {
                Click(createPageobject.elementWorkgroup1);
            } catch (Exception e) {
                Click(createPageobject.elementWorkgroup1);
            }
            tu.waitFor(1);
            atc.InfoSteps("try cathc block executed");
            WebElement selectWorkgroup = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[normalize-space()='" + workGroup + "']"));
            atc.InfoSteps("Select Workgroup");
            Click(selectWorkgroup);
            tu.waitFor(2);
            tu.waitUntilVisible(createPageobject.taskType2, 120);
            tu.mousehoverwithElement(createPageobject.taskType2);
            atc.InfoSteps("Click on Task type");
            Click(createPageobject.taskType2);
            tu.waitFor(1);
            WebElement selectTaskType = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[normalize-space()='" + taskType + "']"
            ));
            atc.InfoSteps("Select Task type");
            tu.waitFor(2);
            Click(selectTaskType);
            tu.waitFor(2);
            tu.validateNotEquals(createPageobject.resolutionSLA.getAttribute("value"), null, "Resolution SLA is not auto populated");
            atc.PassSteps("Resolution SLA :" + createPageobject.resolutionSLA.getAttribute("value"));
            tu.validateNotEquals(createPageobject.responseSLA.getAttribute("value"), null, "Response SLA is not auto populated");
            atc.PassSteps("Response SLA :" + createPageobject.responseSLA.getAttribute("value"));
            if (reassign.equalsIgnoreCase("Yes")) {
                atc.InfoSteps("Click on Update");
                elementDisplay(findTaskPageobject.btnUpdateMultipleReassign, "Update");
                Click(findTaskPageobject.btnUpdateMultipleReassign);
                tu.waitFor(3);
                atc.InfoSteps("Check for the alert pop up");
                tu.waitFor(4);
                tu.handlingAlert(msg);
                atc.PassSteps("Task re-assigned successfully message is displayed");
                Allure.step("Task re-assigned successfully message is displayed", io.qameta.allure.model.Status.PASSED);
                log.info("Task re-assigned successfully message is displayed");
                tu.waitFor(2);
                tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 20);
                elementDisplay(findTaskPageobject.lnkCreatedByMe, "Find Tasks screen");
              /*  for (int i = 1; i <= 2; i++) {
                    WebElement taskid = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a[contains(text(),'-')])[" + i + "]"));
                    TestUtility.setPropertyFileData("task" + i, taskid.getText());
                }*/

                for (int i = 1; i <= 2; i++) {
                    WebElement taskid = getDriver().findElement(
                            By.xpath("(//table[@id='TaskPicker']//tbody/tr/td[contains(@class,'Task')]/a[contains(text(),'-')])[" + i + "]")
                    );
                    TestUtility.setPropertyFileData("task" + i, taskid.getText());
                }
               /* for (int i = 1; i <= 2; i++) {
                    atc.InfoSteps("Details of task" + i);
                    WebElement resolutionDate = getDriver().findElement(By.xpath("//a[text()='" + TestUtility.getPropertyFileData("task" + i) + "']/./../..//td[14]"));
                    WebElement responseDate = getDriver().findElement(By.xpath("//a[text()='" + TestUtility.getPropertyFileData("task" + i) + "']/./../..//td[15]"));
                    TestUtility.setPropertyFileData("NewResolutionDate" + i, resolutionDate.getText());
                    TestUtility.setPropertyFileData("NewResponseDate" + i, responseDate.getText());

                    tu.validateNotEquals(TestUtility.getPropertyFileData("NewResolutionDate" + i), null, "Resolution Due Date is not updated");
                    atc.PassSteps("Updated Resolution Due Date :" + TestUtility.getPropertyFileData("NewResolutionDate" + i));

                    tu.validateNotEquals(TestUtility.getPropertyFileData("NewResponseDate" + i), null, "Response Due Date is not updated");
                    atc.PassSteps("Updated Response Due Date :" + TestUtility.getPropertyFileData("NewResponseDate" + i));
                }*/

                for (int i = 1; i <= 2; i++) {
                    atc.InfoSteps("Details of task" + i);

                    // Locate the row containing the task link
                    String baseRowXpath = "//table[@id='TaskPicker']//tbody/tr[td[contains(@class,'Task')]/a[text()='"
                            + TestUtility.getPropertyFileData("task" + i) + "']]";

                    WebElement resolutionDate = getDriver()
                            .findElement(By.xpath(baseRowXpath + "/td[14]"));

                    WebElement responseDate = getDriver()
                            .findElement(By.xpath(baseRowXpath + "/td[15]"));

                    TestUtility.setPropertyFileData("NewResolutionDate" + i, resolutionDate.getText());
                    TestUtility.setPropertyFileData("NewResponseDate" + i, responseDate.getText());

                    tu.validateNotEquals(
                            TestUtility.getPropertyFileData("NewResolutionDate" + i),
                            null,
                            "Resolution Due Date is not updated"
                    );
                    atc.PassSteps("Updated Resolution Due Date : "
                            + TestUtility.getPropertyFileData("NewResolutionDate" + i));

                    tu.validateNotEquals(
                            TestUtility.getPropertyFileData("NewResponseDate" + i),
                            null,
                            "Response Due Date is not updated"
                    );
                    atc.PassSteps("Updated Response Due Date : "
                            + TestUtility.getPropertyFileData("NewResponseDate" + i));
                }


            } else {
                atc.InfoSteps("Click on Cancel");
                Click(findTaskPageobject.btnCancelMultipleReassign);
            }
            TestUtility.setPropertyFileData("getWGType", "");
            return true;
        } catch (Exception ex) {
            TestUtility.setPropertyFileData("getWGType", "");
            atc.FailSteps("User is unable to reassign multiple tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignWithoutSelectingTask(String msg) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            tu.waitFor(2);
            tu.waitUntilClickable(findTaskPageobject.btnReassignToNewWG, 30);
            atc.InfoSteps("Click on Reassign To New WorkGroup Icon in summary page");
            tu.waitFor(2);
            TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
            Click(findTaskPageobject.btnReassignToNewWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Select atleast one task pop up has been displayed");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Select at-least one task pop up is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksOfDifferentWGsToReassign() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            tu.waitFor(5);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']/tbody/tr[@role='row']"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(
                        By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]//td[contains(@class,'Task')]//a")
                );
                if (tasks.getText().contains("-")) {
                    WebElement status = rows.get(i - 1).findElement(
                            By.xpath(".//td[contains(@class,'ftcol-8')]"));
                    if (!(status.getText().equalsIgnoreCase("Closed"))) {
                        selectedCount++;
                        WebElement getTask = getDriver().findElement(
                                By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]"));
                                TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                        String task = TestUtility.getPropertyFileData("task" + selectedCount);
                        if (selectedCount == 1) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                            String getWGType1 = task.substring(0, task.indexOf("-"));
                            TestUtility.setPropertyFileData("getWGType", getWGType1);
                        }
                        if (selectedCount >= 2) {
                            WebElement getotherTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]"));
                            if (!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getWGType")))) {
                                getTaskDetails(task, String.valueOf(selectedCount));
                            } else {
                                selectedCount--;
                            }
                            if (selectedCount >= 2)
                                break;
                        }
                    }
                }
            }
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to select the required task. Exception : " + ex.getMessage());
            Allure.step("User is select the required task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignForDifferentWorkGroupTasks(String msg) {
        try {
            tu.waitFor(2);
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, getDriver());
            tu.waitUntilClickable(findTaskPageobject.btnReassignToNewWG, 30);
            TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, getDriver());
            atc.InfoSteps("Click on Reassign To New WorkGroup Icon in summary page");
            tu.waitFor(2);
            try {
                TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
                Click(findTaskPageobject.btnReassignToNewWG);
            } catch (Exception e) {
                TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
                Click(findTaskPageobject.btnReassignToNewWG);
            }
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Select tasks belonging to same workgroup pop up is displayed");
            TestUtility.setPropertyFileData("getWGType", "");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            TestUtility.setPropertyFileData("getWGType", "");
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            atc.FailSteps("Select tasks belonging to same workgroup pop up is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignTaskContent(String newtask, String taskId, String workGroup, String taskType, String msg) {
        try {
            goToFindTasks(newtask, taskId);
            searchTask(taskId);
            openTask(taskId);
            ReassignTaskToNewWGComponent newWGComponent = new ReassignTaskToNewWGComponent(getDriver(), extentTest);
            newWGComponent.testReassignTaskToNewWorkGroup(workGroup, taskType, msg);
            commentSection();
            newWGComponent.testUpdatedReassignedToNewWGActionInComments();
            notepadSection();
            auditSection();
            newWGComponent.validateUpdatedDueDates();
            return isDisplayed(taskSummaryPageobject.pageSummary);
        } catch (Exception ex) {
            atc.FailSteps("Task Content after Reassigning to new Workgroup has not been updated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void commentSection() {
        tu.waitFor(2);
        List<WebElement> comments = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tr"));
        if (comments.size() >= 2) {
            for (WebElement comment : comments) {
                atc.InfoSteps(comment.getText());
            }
            atc.PassSteps("Previous Comments are displayed");
        }
    }

    public void notepadSection() {
        tu.waitFor(2);
        atc.InfoSteps("Click on Notepad");
        Click(taskSummaryPageobject.notepadTab);
        tu.waitFor(2);
        TestUtility.scrollTo(taskSummaryPageobject.btnSearchNote, getDriver());
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on Search Note");
            Click(taskSummaryPageobject.btnSearchNote);
        } catch (Exception e) {
            Click(taskSummaryPageobject.btnSearchNote);
        }
        List<WebElement> notes = getDriver().findElements(By.xpath("//table[@id='datatableNotepad']//tr"));
        if (notes.size() >= 2) {
            for (WebElement note : notes) {
                atc.InfoSteps(note.getText());
            }
            atc.PassSteps("Previous Notes if any are displayed");
        }
    }

    public void auditSection() {
        atc.InfoSteps("Click on Audit Trail");
        Click(taskSummaryPageobject.auditTrailTab);
        tu.waitFor(2);
        atc.InfoSteps("Click on Search Audit");
        Click(taskSummaryPageobject.btnSearchAudit);
        tu.waitFor(2);
        List<WebElement> auditTrails = getDriver().findElements(By.xpath("//table[@id='datatableAudtTrail']//tr"));
        if (auditTrails.size() >= 2) {
            for (WebElement auditTrail : auditTrails) {
                atc.InfoSteps(auditTrail.getText());
            }
            atc.PassSteps("Previous Audit Trails are displayed");
        }
    }

    public boolean testTaskStatusUpdateToInProgress(String newtask, String taskId, String currentStatus, String updatedStatus, String comments) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            searchTask(taskId);
            tu.waitFor(3);
            ChangeTaskStatus(taskId, updatedStatus, comments);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Task status is not updated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void ChangeTaskStatus(String taskId, String status, String comments) {
        WebElement selectTask = getDriver().findElement(By.xpath("//a[text()='" + taskId + "']/./../..//input"));
        TestUtility.scrollTo(selectTask, getDriver());
        tu.waitFor(3);
        atc.InfoSteps("Click on the check box to select the task");
        try {
            Click(selectTask);
        } catch (Exception e) {
            Click(selectTask);
        }
        atc.InfoSteps("Click on the Change Status button");
        TestUtility.scrollTo(findTaskPageobject.btnChangeStatus, getDriver());
        try {
            Click(findTaskPageobject.btnChangeStatus);
        } catch (Exception e) {
            Click(findTaskPageobject.btnChangeStatus);
        }
        tu.waitUntilVisible(findTaskPageobject.btnUpdateStatus, 30);
        TestUtility.scrollTo(findTaskPageobject.selectStatus, getDriver());
        atc.InfoSteps("Click and select the status");
        try {
            Click(findTaskPageobject.selectStatus);
        } catch (Exception e) {
            Click(findTaskPageobject.selectStatus);
        }
        tu.waitFor(1);
        WebElement statusType = getDriver().findElement(By.xpath("//label[contains(text(),'" + status + "')]"));
        Click(statusType);
        atc.InfoSteps("Enter comments");
        Input(findTaskPageobject.textStatusComment, comments + " : " + status);
        tu.waitFor(3);
        atc.InfoSteps("Click on Update");
        Click(findTaskPageobject.btnUpdateStatus);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 45);
        searchTask(taskId);
        WebElement updatedStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody//td[contains(@class,'ftcol-8')]"));
        if (updatedStatus.getText().equalsIgnoreCase(status)) {
            atc.PassSteps("Status updated to :" + updatedStatus.getText());
        } else {
            atc.PassSteps("Status updated to :" + updatedStatus.getText());
            Assert.fail("Status updated incorrectly");
        }
        searchTask(taskId);
        openTask(taskId);
        tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 45);
        atc.PassSteps("User successfully opened the Task :" + TestUtility.getPropertyFileData("TaskID"));
        TestUtility.scrollTo(taskSummaryPageobject.commentsTab, getDriver());
        elementDisplay(findTaskPageobject.textStatusChangedInComments, "Status Changed Action");
    }

    public void verifyStatusChange() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        extentTest.log(Status.INFO, "Search the required Task");
        Allure.step("Search the required Task");
        log.info("Search the required Task");
        Input(findTaskPageobject.txtSearch, TestUtility.getPropertyFileData("TaskID"));
        tu.waitFor(6);
        tu.waitUntilVisible(findTaskPageobject.searchResult, 45);
        tu.waitFor(10);
        WebElement task = getDriver().findElement(By.xpath("//td[@class=' Task']//a[contains(text(),'" + TestUtility.getPropertyFileData("TaskID") + "')]"));
        tu.waitFor(12);
        elementDisplay(task, "Searched Task:" + TestUtility.getPropertyFileData("TaskID"));
        tu.waitFor(10);
        try {
            Click(task);
        } catch (Exception e) {
            try {
                Click(task);
            } catch (Exception ex) {
            }
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
        atc.PassSteps("User successfully opened the Task :" + TestUtility.getPropertyFileData("TaskID"));
        TestUtility.scrollTo(taskSummaryPageobject.commentsTab, getDriver());
        elementDisplay(findTaskPageobject.textStatusChangedInComments, "Status Changed Action");
    }

    public boolean testTaskStatusUpdate(String newTask, String taskId, String updatedStatus, String comments) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            searchTask(taskId);
            ChangeTaskStatus(taskId, updatedStatus, comments);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Task status is not updated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksOfSameStatusType() {
        try {
            // ===== NAVIGATION =====
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);

            String workGroup = "AIE";
            String selectedStatus = null;

            // ===== IDENTIFY A STATUS HAVING MULTIPLE TASKS =====
            if (driver.findElements(By.xpath(
                    "//table[@id='TaskPicker']//td[text()='In Progress']/../td[3]/a[contains(text(),'AIE-')]"
            )).size() > 1) {
                selectedStatus = "In Progress";
            } else if (driver.findElements(By.xpath(
                    "//table[@id='TaskPicker']//td[text()='Open']/../td[3]/a[contains(text(),'AIE-')]"
            )).size() > 1) {
                selectedStatus = "Open";
            } else if (driver.findElements(By.xpath(
                    "//table[@id='TaskPicker']//td[text()='On Hold']/../td[3]/a[contains(text(),'AIE-')]"
            )).size() > 1) {
                selectedStatus = "On Hold";
            } else {
                Assert.fail("No status has multiple tasks for workgroup AIE");
            }

            // ===== APPLY FILTER =====
            selectStatusAndWorkgroup(selectedStatus, workGroup);
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);

            // ===== SELECT MULTIPLE TASKS OF SAME STATUS =====
            List<WebElement> rows = driver.findElements(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")
            );

            int selectedCount = 0;

            for (WebElement row : rows) {

                String rowStatus = row.findElement(
                        By.xpath(".//td[contains(@class,'ftcol-8')]")
                ).getText().trim();

                if (rowStatus.equalsIgnoreCase(selectedStatus)) {

                    WebElement checkbox = row.findElement(
                            By.xpath(".//input[@type='checkbox']")
                    );

                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", checkbox
                    );

                    checkbox.click();
                    selectedCount++;

                    if (selectedCount == 2) {
                        break;
                    }
                }
            }

            if (selectedCount < 2) {
                Assert.fail("Less than 2 tasks found with status: " + selectedStatus);
            }

            // ===== FINAL VALIDATION =====
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);

            return isDisplayed(findTaskPageobject.lnkCreatedByMe);

        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }




/*
    public boolean testSelectMultipleTasksOfSameStatusType() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            tu.waitFor(5);
            TestUtility.setPropertyFileData("getWGType", "AIE");
            TestUtility.setPropertyFileData("getCurrentStatus", "");
            List<WebElement> inprogressoneWrkGrp = null;
            try {
                inprogressoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(inprogressoneWrkGrp.size());
            } catch (Exception e) {

            }
            List<WebElement> openoneWrkGrp = null;
            try {
                openoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(openoneWrkGrp.size());
            } catch (Exception e) {

            }
            List<WebElement> onHoldoneWrkGrp = null;
            try {
                onHoldoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(onHoldoneWrkGrp.size());
            } catch (Exception e) {
            }
            if (inprogressoneWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "In Progress");
            } else if (openoneWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "Open");
            } else if (onHoldoneWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "On Hold");
            }
            selectStatusAndWorkgroup(TestUtility.getPropertyFileData("getCurrentStatus"), TestUtility.getPropertyFileData("getWGType"));
            tu.waitFor(5);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            WebElement status = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr/td[contains(text(),'" + TestUtility.getPropertyFileData("getCurrentStatus") + "')])[1]"));
            selectedCount++;
            WebElement getTask = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr//td[contains(text(),'" + TestUtility.getPropertyFileData("getCurrentStatus") + "')]/..//td[contains(@class,'Task')]/a[contains(text(),'" + TestUtility.getPropertyFileData("getWGType") + "')])[1]"));
            TestUtility.setPropertyFileData("status" + selectedCount, TestUtility.getPropertyFileData("getCurrentStatus"));
            TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
            String task;
            task = TestUtility.getPropertyFileData("task" + selectedCount);
            String currentStatus = TestUtility.getPropertyFileData("status" + selectedCount);
            if (selectedCount == 1) {
                getTaskDetails(task, String.valueOf(selectedCount));
                String getWGType1 = task.substring(0, task.indexOf("-"));
                TestUtility.setPropertyFileData("getWGType", getWGType1);
                TestUtility.setPropertyFileData("getCurrentStatus", currentStatus);
            }
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            selectedCount++;
            WebElement getotherTask = getDriver().findElement(By.xpath("(//table/tbody[1]//tr[2]//td[3]//a)"));
            String task2 = getotherTask.getText();
            System.out.println(task2);
            tu.waitUntilVisible(getotherTask, 30);
            tu.waitFor(10);
            getTaskDetails(task2, String.valueOf(selectedCount));
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
            */
/*selectStatusAndWorkgroup(
                    TestUtility.getPropertyFileData("getCurrentStatus"),
                    TestUtility.getPropertyFileData("getWGType")
            );

            tu.waitFor(5);
            // ===== WAIT FOR TABLE ROWS =====
            By tableRows = By.xpath("//table[@id='TaskPicker']//tbody/tr");
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(40));
            wait.until(ExpectedConditions.presenceOfElementLocated(tableRows));

            List<WebElement> rows = getDriver().findElements(tableRows);
            int rowcount = rows.size();
            int selectedCount = 0;

            // ===== FIRST TASK =====
            By firstTaskBy = By.xpath(
                    "(//table[@id='TaskPicker']//tbody/tr//td[contains(text(),'"
                            + TestUtility.getPropertyFileData("getCurrentStatus")
                            + "')]/..//td[contains(@class,'Task')]/a[contains(text(),'"
                            + TestUtility.getPropertyFileData("getWGType")
                            + "')])[1]"
            );

            WebElement getTask = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(firstTaskBy)
            );

            selectedCount++;

            TestUtility.setPropertyFileData(
                    "status" + selectedCount,
                    TestUtility.getPropertyFileData("getCurrentStatus")
            );
            TestUtility.setPropertyFileData(
                    "task" + selectedCount,
                    getTask.getText()
            );

            String task = TestUtility.getPropertyFileData("task" + selectedCount);
            String currentStatus = TestUtility.getPropertyFileData("status" + selectedCount);

            getTaskDetails(task, String.valueOf(selectedCount));

            // ===== UPDATE WG & STATUS =====
            String getWGType1 = task.substring(0, task.indexOf("-"));
            TestUtility.setPropertyFileData("getWGType", getWGType1);
            TestUtility.setPropertyFileData("getCurrentStatus", currentStatus);

            // ===== WAIT FOR TABLE REFRESH =====
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);

            // ===== SECOND TASK =====
            selectedCount++;

            By otherTaskBy = By.xpath("//table[@id='TaskPicker']//tbody/tr[2]/td[3]/a");

            // wait for any loader / overlay to disappear (safe even if not present)
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]")
            ));

            WebElement getOtherTask = wait.until(ExpectedConditions.refreshed(
                    ExpectedConditions.elementToBeClickable(otherTaskBy)
            ));

            // scroll into view (CRITICAL)
            ((JavascriptExecutor) getDriver()).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", getOtherTask
            );

            String task2 = getOtherTask.getText();
            System.out.println(task2);

            // JS click to avoid interactability issues
            ((JavascriptExecutor) getDriver()).executeScript(
                    "arguments[0].click();", getOtherTask
            );

            getTaskDetails(task2, String.valueOf(selectedCount));

            // ===== CONTINUE FLOW =====
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);

            return isDisplayed(findTaskPageobject.lnkCreatedByMe);*//*

        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean testChangeStatusOfMultipleTasksOfSameStatusType(String status1, String status2, String comments) {
        try {
            atc.InfoSteps("Click on the Change Status button");
            TestUtility.scrollTo(findTaskPageobject.btnChangeStatus, getDriver());
            try {
                Click(findTaskPageobject.btnChangeStatus);
            } catch (Exception e) {
                Click(findTaskPageobject.btnChangeStatus);
            }
            tu.waitUntilVisible(findTaskPageobject.btnUpdateStatus, 30);
            TestUtility.scrollTo(findTaskPageobject.selectStatus, getDriver());
            WebElement statusText = getDriver().findElement(By.xpath("//label[@for='Status']//following-sibling::div//button/span"));
            String currentStatus = statusText.getText();
            String updateTo = null;
            if (currentStatus.equalsIgnoreCase(status1))
                updateTo = status2;
            else updateTo = status1;
            atc.InfoSteps("Click and select the status");
            try {
                Click(findTaskPageobject.selectStatus);
            } catch (Exception e) {
                Click(findTaskPageobject.selectStatus);
            }
            tu.waitFor(1);
            WebElement statusType = getDriver().findElement(By.xpath("//label[contains(text(),'" + updateTo + "')]"));
            Click(statusType);
            atc.InfoSteps("Enter comments");
            Input(findTaskPageobject.textStatusComment, comments + ":" + updateTo);
            tu.waitFor(3);
            atc.InfoSteps("Click on Update");
            Click(findTaskPageobject.btnUpdateStatus);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 45);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            for (int i = 1; i <= 2; i++) {
                Click(dashBoardPageobject.lnkFindTasks);
                tu.waitFor(5);
                tu.waitUntilVisible(findTaskPageobject.getFirstTask, 15);
                TestUtility.setPropertyFileData("FirstTask", TestUtility.getPropertyFileData("task" + i));
                testSearchByTaskIDInFindTasksScreen();
                WebElement updatedStatus = getDriver().findElement(By.xpath("//tbody/tr[1]/td[9]"));
                if (updatedStatus.getText().equalsIgnoreCase(updateTo)) {
                    atc.PassSteps("Status updated to :" + updatedStatus.getText());
                } else {
                    atc.PassSteps("Status updated to :" + updatedStatus.getText());
                    Assert.fail("Status updated incorrectly");
                }
                Click(findTaskPageobject.getFirstTask);
                tu.waitUntilVisible(taskSummaryPageobject.pageSummary, 20);
                TestUtility.scrollTo(taskSummaryPageobject.commentsTab, getDriver());
                elementDisplay(findTaskPageobject.textStatusChangedInComments, "Status Changed Action");
                TestUtility.ScrollToTop();
                tu.waitFor(1);
                TestUtility.scrollTo(taskSummaryPageobject.btnReturnSearch, getDriver());
                try {
                    Click(taskSummaryPageobject.btnReturnSearch);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.btnReturnSearch);
                }
                tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            }
            return true;
        } catch (Exception ex) {
            getDriver().navigate().refresh();
            tu.waitFor(10);
            atc.FailSteps("Status cannot be changed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksOfDifferentStatus() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            tu.waitFor(5);
            TestUtility.setPropertyFileData("getWGType", "");
            TestUtility.setPropertyFileData("getCurrentStatus", "");
            List<WebElement> inprogressAIEWrkGrp = null;
            try {
                inprogressAIEWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(inprogressAIEWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> openAIEWrkGrp = null;
            try {
                openAIEWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(openAIEWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> onHoldAIEWrkGrp = null;
            try {
                onHoldAIEWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(onHoldAIEWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> inprogressTESWrkGrp = null;
            try {
                inprogressTESWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(inprogressTESWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> openTESWrkGrp = null;
            try {
                openTESWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(openTESWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> onHoldTESWrkGrp = null;
            try {
                onHoldTESWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(onHoldTESWrkGrp.size());
            } catch (Exception e) {
            }
            if (openAIEWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "Open");
                TestUtility.setPropertyFileData("getWGType", "AIE");
            } else if (inprogressAIEWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "In Progress");
                TestUtility.setPropertyFileData("getWGType", "AIE");
            } else if (onHoldAIEWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "On Hold");
                TestUtility.setPropertyFileData("getWGType", "AIE");
            } else if (inprogressTESWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "In Progress");
                TestUtility.setPropertyFileData("getWGType", "AUT");
            } else if (openTESWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "Open");
                TestUtility.setPropertyFileData("getWGType", "AUT");
            } else if (onHoldTESWrkGrp.size() > 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "On Hold");
                TestUtility.setPropertyFileData("getWGType", "AUT");//table[@id='TaskPicker']//tbody/tr[1]/td[@class=' Task']/a
            }
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a"));
                if (tasks.getText().contains("-")) {
                    WebElement status = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-8')]"));
                    if (!(status.getText().equalsIgnoreCase("Closed"))) {
                        selectedCount++;
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]"));
                        WebElement curStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-8')]"));
                        TestUtility.setPropertyFileData("status" + selectedCount, curStatus.getText());
                        TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                        String task = TestUtility.getPropertyFileData("task" + selectedCount);
                        String currentStatus = TestUtility.getPropertyFileData("status" + selectedCount);
                        if (selectedCount == 1) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                            String getWGType1 = task.substring(0, task.indexOf("-"));
                            TestUtility.setPropertyFileData("getWGType", getWGType1);
                            TestUtility.setPropertyFileData("getCurrentStatus", currentStatus);
                        }
                        if (selectedCount >= 2) {
                            WebElement getotherTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]"));
                            if ((!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getWGType")))) && (!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getCurrentStatus"))))) {
                                getTaskDetails(task, String.valueOf(selectedCount));
                            } else {
                                selectedCount--;
                            }
                            if (selectedCount >= 2)
                                break;
                        }
                    }
                }
            }
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectStatusAndWorkgroup(String status, String workgroup) {
        atc.InfoSteps("Click on Advanced Search");
        try {
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        tu.waitFor(2);
        Click(findTaskPageobject.dropdownStatus);
        WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + status + "')])[1]"));
        TestUtility.scrollTo(selectStatus, driver);
        tu.waitFor(3);
        Click(selectStatus);
        tu.waitFor(3);
        Click(findTaskPageobject.lblStatus);
      /*  try {
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitFor(2);
        try {
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }*/
        tu.waitFor(3);
        atc.InfoSteps("Click on collapse icon");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
        Click(findTaskPageobject.btnCollapseTaskAttribute);
        tu.waitFor(2);
        atc.InfoSteps("If Build Filter is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
        Click(findTaskPageobject.btnExpandBuild);
        tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
        atc.InfoSteps("Select a workgroup");
        Click(findTaskPageobject.dropdownWorkgroup);
        TestUtility.scrollTo(findTaskPageobject.dropdownWorkgroup, driver);
        WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        TestUtility.scrollTo(selectWG, driver);
        tu.waitFor(3);
        Click(selectWG);
        tu.waitFor(2);
        atc.InfoSteps("Click on collapse icon");
        TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
        Click(findTaskPageobject.btnCollapseBuild);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(5);
        try {
            atc.InfoSteps("Click on Close Advanced Search");
            Click(findTaskPageobject.btnAdvancedSearchClose);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearchClose);
        }
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.getFirstTask, 15);
    }

    public boolean testChangeStatusOfMultipleTasksOfDifferentStatusType(String msg) {
        try {
            atc.InfoSteps("Click on the Change Status button");
            TestUtility.scrollTo(findTaskPageobject.btnChangeStatus, getDriver());
            try {
                Click(findTaskPageobject.btnChangeStatus);
            } catch (Exception e) {
                Click(findTaskPageobject.btnChangeStatus);
            }
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Status cannot be changed alert has been displayed");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            for (int i = 1; i <= 2; i++) {
                searchTask(TestUtility.getPropertyFileData("task" + i));
                openTask(TestUtility.getPropertyFileData("task" + i));
                String updatedStatus = taskSummaryPageobject.status.getText();
                if (updatedStatus.equalsIgnoreCase(TestUtility.getPropertyFileData("Status" + i))) {
                    atc.PassSteps("Status remained as :" + updatedStatus);
                } else {
                    atc.PassSteps("Status updated to :" + updatedStatus);
                    Assert.fail("Status updated incorrectly");
                }
                try {
                    Click(taskSummaryPageobject.btnReturnSearch);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.btnReturnSearch);
                }

                tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Status is changed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksOfDifferentWGSameStatus() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
            tu.waitFor(5);
            TestUtility.setPropertyFileData("getWGType", "");
            TestUtility.setPropertyFileData("getCurrentStatus", "");
            List<WebElement> inprogressoneWrkGrp = null;
            try {
                inprogressoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(inprogressoneWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> openoneWrkGrp = null;
            try {
                openoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(openoneWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> onHoldoneWrkGrp = null;
            try {
                onHoldoneWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[contains(text(),'AIE-')]"));
                System.out.println(onHoldoneWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> inprogressDiffWrkGrp = null;
            try {
                inprogressDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'In Progress']/../td[3]/a[not(contains(text() , 'AIE-'))][contains(text(),'-')]"));
                System.out.println(inprogressDiffWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> openDiffWrkGrp = null;
            try {
                openDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'Open']/../td[3]/a[not(contains(text() , 'AIE-'))][contains(text(),'-')]"));
                System.out.println(openDiffWrkGrp.size());
            } catch (Exception e) {
            }
            List<WebElement> onHoldDiffWrkGrp = null;
            try {
                onHoldDiffWrkGrp = driver.findElements(By.xpath("//table[@id=\"TaskPicker\"]//td[text() = 'On Hold']/../td[3]/a[not(contains(text() , 'AIE-'))][contains(text(),'-')]"));
                System.out.println(onHoldDiffWrkGrp.size());
            } catch (Exception e) {
            }
            if (inprogressDiffWrkGrp.size() >= 1 && inprogressoneWrkGrp.size() >= 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "In Progress");
            } else if (openDiffWrkGrp.size() >= 1 && openoneWrkGrp.size() >= 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "Open");
            } else if (onHoldDiffWrkGrp.size() >= 1 && onHoldoneWrkGrp.size() >= 1) {
                TestUtility.setPropertyFileData("getCurrentStatus", "On Hold");
            }
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]//a"));
                if (tasks.getText().contains("-")) {
                    WebElement status = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-3')]"));
                    if (!(status.getText().equalsIgnoreCase("Closed"))) {
                        selectedCount++;
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a"));
                        WebElement curStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[contains(@class, 'ftcol-8')]"));
                        TestUtility.setPropertyFileData("status" + selectedCount, curStatus.getText());
                        TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                        String task = TestUtility.getPropertyFileData("task" + selectedCount);
                        String currentStatus = TestUtility.getPropertyFileData("status" + selectedCount);
                        if (selectedCount == 1) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                            String getWGType1 = task.substring(0, task.indexOf("-"));
                            TestUtility.setPropertyFileData("getWGType", getWGType1);
                            TestUtility.setPropertyFileData("getCurrentStatus", currentStatus);
                        }
                        if (selectedCount >= 2) {
                            Input(findTaskPageobject.search, TestUtility.getPropertyFileData("getCurrentStatus"));
                            tu.waitFor(10);
                            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
                            tu.waitFor(10);
                            WebElement getotherTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a"));
                            if (!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getWGType")))) {
                                getTaskDetails(task, String.valueOf(selectedCount));
                            } else {
                                selectedCount--;
                            }
                            if (selectedCount >= 2)
                                break;
                        }
                    }
                }
            }
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksOfDifferentWGsAndStatus() {
        try {
            TestUtility.setPropertyFileData("getWGType", "");
            TestUtility.setPropertyFileData("getCurrentStatus", "");
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            tu.waitFor(5);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'ftcol-2')]//a"));
                WebElement status = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                if (((!(status.getText().equalsIgnoreCase("Closed")))) && ((tasks.getText().contains("-")))) {
                    selectedCount++;
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    WebElement curStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/./../..//td[9]"));
                    TestUtility.setPropertyFileData("status" + selectedCount, curStatus.getText());
                    TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                    String task = TestUtility.getPropertyFileData("task" + selectedCount);
                    String currentStatus = TestUtility.getPropertyFileData("status" + selectedCount);
                    if (selectedCount == 1) {
                        getTaskDetails(task, String.valueOf(selectedCount));
                        String getWGType1 = task.substring(0, task.indexOf("-"));
                        TestUtility.setPropertyFileData("getWGType", getWGType1);
                        TestUtility.setPropertyFileData("getCurrentStatus", currentStatus);
                    }
                    if (selectedCount >= 2) {

                        WebElement getotherTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]"));
                        if (!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getCurrentStatus"))) && (!(getotherTask.getText().contains(TestUtility.getPropertyFileData("getWGType"))))) {
                            getTaskDetails(task, String.valueOf(selectedCount));
                        } else {
                            selectedCount--;
                        }
                        if (selectedCount >= 2)
                            break;
                    }
                }
            }
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testChangeStatusOfMultipleTasks(String msg) {
        try {
            atc.InfoSteps("Click on the Change Status button");
            TestUtility.scrollTo(findTaskPageobject.btnChangeStatus, getDriver());
            try {
                Click(findTaskPageobject.btnChangeStatus);
            } catch (Exception e) {
                Click(findTaskPageobject.btnChangeStatus);
            }
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Status cannot be changed alert has been displayed");
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            for (int i = 1; i <= 2; i++) {
                searchTask(TestUtility.getPropertyFileData("task" + i));
                WebElement updatedStatus = getDriver().findElement(By.xpath("//tbody/tr[1]/td[9]"));
                if (updatedStatus.getText().equalsIgnoreCase(TestUtility.getPropertyFileData("Status" + i))) {
                    atc.PassSteps("Status remained as :" + updatedStatus.getText());
                }
                tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            }
            return true;
        } catch (Exception ex) {
            tu.waitFor(10);
            atc.FailSteps("Status is changed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
/*
    public boolean testReassignMultipleTasksWithinWorkgroup(String reAssigneeName, String msg) {
        try {
            reAssigneeName = TestUtility.getPropertyFileData("Username");
            tu.waitFor(6);
            tu.waitUntilClickable(findTaskPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(findTaskPageobject.btnReassignWithinWG, getDriver());
            atc.InfoSteps("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(5);
            WebElement btnReassign = getDriver().findElement(By.xpath("//i[@class='fa fa-retweet']"));
            try {
                //btnReassign.click();
                clickOnIcon(btnReassign);
                atc.InfoSteps("Clicked on Reassign Within WorkGroup Icon in summary page");
            } catch (Exception e) {
                clickOnIcon(btnReassign);
            }
          *//*  try {
                tu.waitUntilVisible(createPageobject.lblAssigneeInRessigntkwithnwg, 40);
            } catch (Exception e) {
                TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
                Click(findTaskPageobject.btnReassignWithinWG);
            }*//*
            tu.waitUntilVisible(createPageobject.lblAssigneeInRessigntkwithnwg, 40);
            atc.InfoSteps("Assignee lable in Reassign Tasks Within WorkGroup page has displyed");
            CreateComponent reassignee = new CreateComponent(getDriver(), extentTest);
            reassignee.validateAssignee(reAssigneeName);
            atc.InfoSteps("Click on Update");
            elementDisplay(taskSummaryPageobject.btnUpdateTaskInReassignTskWthinWg1, "Update");
            Click(taskSummaryPageobject.btnUpdateTaskInReassignTskWthinWg1);
            tu.waitFor(3);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(3);
            tu.handlingAlert(msg);
            atc.PassSteps("Task reassigned pop up has been displayed successfully");
            for (int i = 1; i <= 2; i++) {
                WebElement taskid = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]//td[contains(@class,'Task')]//a[contains(text(),'-')]"));//(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a[contains(text(),'-')])[" + i + "]
                TestUtility.setPropertyFileData("task" + i, taskid.getText());
            }
            for (int i = 1; i <= 2; i++) {
                atc.InfoSteps("Click on task" + i);
               // WebElement task = getDriver().findElement(By.xpath("//a[text()='" + TestUtility.getPropertyFileData("task" + i) + "']"));
                WebElement task = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//a[normalize-space()='" + TestUtility.getPropertyFileData("task" + i) + "']"));
                Click(task);
                tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 20);
                tu.validateEquals(taskSummaryPageobject.assigneeName.getText(), reAssigneeName);
                atc.PassSteps("Assignee name is updated successfully");
                tu.waitFor(2);
                try {
                    Click(taskSummaryPageobject.btnReturnSearch);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.btnReturnSearch);
                }
            }
            return true;
        } catch (Exception ex) {
            getDriver().navigate().refresh();
            tu.waitFor(10);
            extentTest.log(Status.FAIL, "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/


    public boolean testReassignMultipleTasksWithinWorkgroup(String reAssigneeName, String msg) {
        try {
            reAssigneeName = TestUtility.getPropertyFileData("Username");

            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));

            // Click Reassign Within Workgroup
            tu.waitUntilClickable(findTaskPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(findTaskPageobject.btnReassignWithinWG, getDriver());
            atc.InfoSteps("Click on Reassign Within WorkGroup Icon in summary page");

            WebElement btnReassign = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//i[contains(@class,'fa-retweet')]"))
            );
            clickOnIcon(btnReassign);

            // Wait for Reassign page
            wait.until(ExpectedConditions.visibilityOf(createPageobject.lblAssigneeInRessigntkwithnwg));
            atc.InfoSteps("Assignee label displayed in Reassign Tasks Within WorkGroup page");

            CreateComponent reassignee = new CreateComponent(getDriver(), extentTest);
            reassignee.validateAssignee(reAssigneeName);

            // Click Update
            atc.InfoSteps("Click on Update");
            wait.until(ExpectedConditions.elementToBeClickable(
                    taskSummaryPageobject.btnUpdateTaskInReassignTskWthinWg1)).click();

            // Handle alert
            tu.handlingAlert(msg);
            atc.PassSteps("Task reassigned pop up has been displayed successfully");

            // Wait for TaskPicker table to reload
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr")));

// Capture reassigned task IDs
            for (int i = 1; i <= 2; i++) {
                WebElement taskIdElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]//a")));
                TestUtility.setPropertyFileData("task" + i, taskIdElement.getText().trim());
            }

// Validate reassigned tasks
            for (int i = 1; i <= 2; i++) {
                String taskId = TestUtility.getPropertyFileData("task" + i);
                atc.InfoSteps("Opening task : " + taskId);

                WebElement taskLink = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//table[@id='TaskPicker']//td[contains(@class,'Task')]//a[contains(.,'" + taskId + "')]")));
                taskLink.click();

                wait.until(ExpectedConditions.visibilityOf(taskSummaryPageobject.pageSummary));
                tu.validateEquals(taskSummaryPageobject.assigneeName.getText(), reAssigneeName);
                atc.PassSteps("Assignee name updated successfully for task : " + taskId);

                wait.until(ExpectedConditions.elementToBeClickable(
                        taskSummaryPageobject.btnReturnSearch)).click();

                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//table[@id='TaskPicker']//tbody/tr")));
            }

            return true;

        } catch (Exception ex) {
            getDriver().navigate().refresh();
            tu.waitFor(5);
            extentTest.log(Status.FAIL,
                    "User is unable to get the reassigned task details. Exception : " + ex.getMessage());
            Allure.step("User is unable to get the reassigned task details. Exception : " + ex.getMessage(),
                    io.qameta.allure.model.Status.FAILED);
            log.error(ex.getMessage(), ex);
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean testReassignWithinWGWithoutSelectingTask(String msg) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(findTaskPageobject.btnReassignWithinWG, getDriver());
            atc.InfoSteps("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(2);
            TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, driver);
            Click(findTaskPageobject.btnReassignWithinWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Select at least one task pop up has been displayed");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Select at-least one task pop up is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignWithinWGForDifferentWorkGroupTasks(String msg) {
        try {
            tu.waitFor(2);
            tu.waitUntilClickable(findTaskPageobject.btnReassignWithinWG, 30);
            TestUtility.scrollTo(findTaskPageobject.btnReassignToNewWG, getDriver());
            atc.InfoSteps("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(3);
            try {
                TestUtility.scrollTo(findTaskPageobject.btnReassignWithinWG, driver);
                Click(findTaskPageobject.btnReassignWithinWG);
            } catch (Exception e) {
                TestUtility.scrollTo(findTaskPageobject.btnReassignWithinWG, driver);
                Click(findTaskPageobject.btnReassignWithinWG);
            }
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Select tasks belonging to same workgroup pop up is displayed");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Select tasks belonging to same workgroup pop up is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testReassignWithinWGTaskContent(String newTask, String taskId, String assigneeName, String msg) {
        try {
            goToFindTasks(newTask, taskId);
            searchTask(taskId);
            openTask(taskId);
            assigneeName = TestUtility.getPropertyFileData("Username");
            ReassignTaskWithinWGComponent withinWGComponent = new ReassignTaskWithinWGComponent(getDriver(), extentTest);
            withinWGComponent.testReassignTaskWithinWorkGroup(assigneeName, msg);
            commentSection();
            withinWGComponent.testUpdatedReassignedWithinWGActionInComments();
            notepadSection();
            auditSection();
            tu.validateEquals(taskSummaryPageobject.assigneeName.getText(), assigneeName);
            atc.PassSteps("Assignee name is updated successfully");
            tu.waitFor(2);
            return isDisplayed(taskSummaryPageobject.pageSummary);
        } catch (Exception ex) {
            atc.FailSteps("Task Contents after reassigning within same workgroup are not updated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectMultipleTasksToDelete() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
            tu.waitFor(5);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']/tbody/tr[" + i + "]//td[contains(@class,'Task')]//a"));
                if (tasks.getText().contains("-")) {
                    selectedCount++;
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    WebElement curStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/./../..//td[9]"));
                    TestUtility.setPropertyFileData("status" + selectedCount, curStatus.getText());
                    TestUtility.setPropertyFileData("task" + selectedCount, getTask.getText());
                    String task = TestUtility.getPropertyFileData("task" + selectedCount);
                    if (selectedCount <= 2) {
                        getTaskDetails(task, String.valueOf(selectedCount));
                    }
                    if (selectedCount >= 2)
                        break;
                }
            }
            tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Tasks of same status are not selected. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteMultipleTasks(String delete, String msg, String confirmationMsg) {
        try {
            atc.InfoSteps("Click on Delete Task Icon in summary page");
            try {
                Click(findTaskPageobject.btnDeleteTask);
            } catch (Exception e) {
                Click(findTaskPageobject.btnDeleteTask);
            }
            tu.waitFor(2);
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                if (delete.equalsIgnoreCase(("Yes"))) {
                    alert.accept();
                    tu.handlingAlert(confirmationMsg);
                    atc.PassSteps("Selected Record Deleted pop up has been displayed");
                } else {
                    alert.dismiss();
                }
            }
            tu.waitUntilVisible(findTaskPageobject.search, 45);
            if (delete.equalsIgnoreCase(("Yes"))) {
                for (int i = 1; i < 2; i++) {
                    Input(findTaskPageobject.search, TestUtility.getPropertyFileData("task" + i));
                    tu.waitUntilVisible(findTaskPageobject.textNoRecord, 30);
                    atc.PassSteps(TestUtility.getPropertyFileData("task" + i) + " is not displayed on find screen");
                    for (int j = 0; j < TestUtility.getPropertyFileData("task" + i).length(); j++) {
                        Input(findTaskPageobject.search, String.valueOf(Keys.BACK_SPACE));
                    }
                    tu.waitUntilVisible(findTaskPageobject.getFirstRow, 30);

                    TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
                }
            }
            return isDisplayed(findTaskPageobject.search);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteWithoutSelectingTask(String msg) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnDeleteTask, 30);
            TestUtility.scrollTo(findTaskPageobject.btnDeleteTask, getDriver());
            atc.InfoSteps("Click on Reassign Within WorkGroup Icon in summary page");
            tu.waitFor(2);
            Click(findTaskPageobject.btnDeleteTask);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Select at least one task pop up has been displayed");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("Select at-least one task pop up is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void advancedSearch() {
        navigateToFindTasks();
        Click(findTaskPageobject.searchAll);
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

    public boolean testSearchByTaskIDInFindTasksScreen() {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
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
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Enter Task ID");
            Input(findTaskPageobject.textTaskID, TestUtility.getPropertyFileData("FirstTask"));
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilClickable(findTaskPageobject.btnSearch, 30);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            getSearchResult(TestUtility.getPropertyFileData("FirstTask"));
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by task ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByClientIDInFindTasksScreen(String clientID) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textClientID, 30);
            atc.InfoSteps("Enter Client ID");
            Input(findTaskPageobject.textClientID, clientID);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            getSearchResult(clientID);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by client ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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
            Click(findTaskPageobject.btnAdvancedSearchClose);
            getSearchResult(clientName);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by client name. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByTextInFindTasksScreen(String text) {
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
            if (isDisplayed(findTaskPageobject.summaryChecked)) {
                Click(findTaskPageobject.summaryChecked);
            }
            if (isDisplayed(findTaskPageobject.descriptionUnChecked)) {

            } else {
                Click(findTaskPageobject.descriptionChecked);
            }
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

    public boolean testSearchByTextInSDInFindTasksScreen(String text) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Enter Text");
            Input(findTaskPageobject.textbyText, text);
            if (isDisplayed(findTaskPageobject.summaryUnChecked)) {
                Click(findTaskPageobject.summaryUnChecked);
            }
            if (isDisplayed(findTaskPageobject.descriptionUnChecked)) {
                Click(findTaskPageobject.descriptionUnChecked);
            }
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            TestUtility.scrollTo(findTaskPageobject.btnSearch, driver);
            atc.InfoSteps("Click on Search");
            tu.waitFor(3);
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

    public boolean testSearchByCreatedUserInFindTasksScreen(String createdUser) {
        try {
            createdUser = TestUtility.getPropertyFileData("Username");
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Click on created by dropdown");
            Click(findTaskPageobject.btnCreatedBy);
            tu.waitUntilVisible(findTaskPageobject.textCreatedBySearch, 30);
            atc.PassSteps("Created Users List has been displayed");
            atc.InfoSteps("Enter Username");
            Input(findTaskPageobject.textCreatedBySearch, createdUser);
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("//h4[contains(text(),'Created By')]/./../..//tr//span[contains(text(),'" + createdUser + "')]"));
            Click(user);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
            atc.InfoSteps("Based on Search input " + createdUser + " the following are the details");
            for (WebElement row : taskTable) {
                atc.InfoSteps(row.getText());
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by created user. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByAssigneeInFindTasksScreen(String assignee) {
        try {
            assignee = TestUtility.getPropertyFileData("Username");
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Click on created by dropdown");
            Click(findTaskPageobject.btnAssignee);
            tu.waitUntilVisible(findTaskPageobject.textAssigneeSearch, 30);
            atc.InfoSteps("Enter Assignee");
            Input(findTaskPageobject.textAssigneeSearch, assignee);
            atc.PassSteps("Assignee Users List has been displayed");
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']//tr//span[contains(text(),'" + assignee + "')]"));
            Click(user);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            getSearchResult(assignee);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectByWorkGroup(String workgroup) {
        atc.InfoSteps("If Build Filter is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
        Click(findTaskPageobject.btnExpandBuild);
        tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
        atc.InfoSteps("Select a workgroup");
        Click(findTaskPageobject.dropdownWorkgroup);
        WebElement selectWG = getDriver().findElement(By.xpath("(//label[contains(text(),'" + workgroup + "')])[1]"));
        TestUtility.scrollTo(selectWG, driver);
        Click(selectWG);
        tu.waitFor(3);
        Click(findTaskPageobject.dropdownWorkgroup);
    }

    public boolean testSearchByWorkGroupInFindTasksScreen(String workgroup) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Build Filter is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            try {
                Click(findTaskPageobject.btnExpandTaskAttribute);
                tu.waitFor(5);
                tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            } catch (Exception e) {
                Click(findTaskPageobject.btnExpandTaskAttribute);
            }
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Select a workgroup");
            Click(findTaskPageobject.dropdownWorkgroup);
            WebElement selectWG = getDriver().findElement(By.xpath("(//label[contains(text(),'" + workgroup + "')])[1]"));
            TestUtility.scrollTo(selectWG, driver);
            Click(selectWG);
            tu.waitFor(1);
            Click(findTaskPageobject.dropdownWorkgroupLabel);

            tu.waitFor(2);
            /*Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(3);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(3);*/
           // atc.InfoSteps("Click on collapse icon");
          //  TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
           // Click(findTaskPageobject.btnCollapseTaskAttribute);
            /*tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);*/
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
            atc.InfoSteps("Based on Search input " + workgroup + " the following are the details");
            for (WebElement row : taskTable) {
                atc.InfoSteps(row.getText());
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testSearchByTaskTypeInFindTasksScreen(String workgroup, String tasktype) {
        try {
            advancedSearch();
            tu.waitFor(2);
            selectByWorkGroup(workgroup);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Select a task type");
            Click(findTaskPageobject.dropdownTaskType);
            WebElement selectTaskType = getDriver().findElement(By.xpath("(//label[contains(text(),'" + tasktype + "')])[1]"));
            atc.PassSteps("All the task types based on the selected workgroup are displayed");
            Click(selectTaskType);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            getSearchResult(workgroup);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by taskType. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testSearchByStatusInFindTasksScreen(String status) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Select status");
            Click(findTaskPageobject.dropdownStatus);
            WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + status + "')])[1]"));
            Click(selectStatus);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            getSearchResult(status);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
            return false;
        }
    }

    public boolean testSearchByPriorityInFindTasksScreen(String priority) {
        try {
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            TestUtility.scrollTo(findTaskPageobject.dropdownPriority, driver);
            tu.waitFor(2);
            atc.InfoSteps("Select priority");
            Click(findTaskPageobject.dropdownPriority);
            WebElement selectPriority = getDriver().findElement(By.xpath("(//label[contains(text(),'" + priority + "')])[1]"));
            atc.PassSteps("Priority options are displayed");
            Click(selectPriority);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']"));
            atc.InfoSteps("Based on Search input " + priority + " the following are the details");
            for (WebElement row : taskTable) {
                atc.InfoSteps(row.getText());
            }
            WebElement priorityType = getDriver().findElement(By.xpath("//a[@id='ddlPriorityf'][contains(text(),'" + priority + "')]"));
            isDisplayed(priorityType);
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(priorityType);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by taskType. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to get the required task");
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
            WebElement selectYear = driver.findElement(By.xpath("//span[contains(@class,'year')][text() = '" + yearvalue + "']"));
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
        WebElement selectMonth = driver.findElement(By.xpath("//span[contains(@class,'month')][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public boolean testSearchByUpdatedFromAndToDatesInFindTasksScreen(String ufDay, String ufMonth, String ufYear, String utDay, String utMonth, String utYear) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.updatedFrom, 30);
            atc.InfoSteps("Click on updated From");
            Click(findTaskPageobject.updatedFrom);
         //   Click(findTaskPageobject.updatedFrom);
            selectDate(ufYear, ufMonth, ufDay);
           // Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
           // Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on updated to");
            Click(findTaskPageobject.updatedTo);
            selectDate(utYear, utMonth, utDay);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            try {
                List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));

                atc.InfoSteps("Based on Search input updated from:" + ufDay + "/" + ufMonth + "/" + ufYear + " to the date:" + utDay + "/" + utMonth + "/" + utYear + "  the following are the details");
                for (WebElement row : taskTable) {
                    atc.InfoSteps(row.getText());
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No records are found under the selected dates");
            }
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by updated from and to. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByPlannedFromAndToDatesInFindTasksScreen(String pfDay, String pfMonth, String pfYear, String ptDay, String ptMonth, String ptYear) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.createdFrom, 30);
            atc.InfoSteps("Click on planned from");
            tu.waitFor(2);
            Click(findTaskPageobject.plannedFrom);
            selectDate(pfYear, pfMonth, pfDay);
           // Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
           // Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on planned to");
            Click(findTaskPageobject.plannedTo);
            selectDate(ptYear, ptMonth, ptDay);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            try {
                List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));

                atc.InfoSteps("Based on Search input planned from:" + pfDay + "/" + pfMonth + "/" + pfYear + " to the date:" + ptDay + "/" + ptMonth + "/" + ptYear + "  the following are the details");
                for (WebElement row : taskTable) {
                    atc.InfoSteps(row.getText());
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No records are found under the selected dates");
            }
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by planned from and to dates. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByCreatedFromAndToDatesInFindTasksScreen(String cfDay, String cfMonth, String cfYear, String ctDay, String ctMonth, String ctYear) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.createdFrom, 30);
            atc.InfoSteps("Click on created from");
            Click(findTaskPageobject.createdFrom);
            selectDate(cfYear, cfMonth, cfDay);
           // Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
           // Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on created to");
            Click(findTaskPageobject.createdTo);
            selectDate(ctYear, ctMonth, ctDay);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            try {
                List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
                atc.InfoSteps("Based on Search input planned from:" + cfDay + "/" + cfMonth + "/" + cfYear + " to the date:" + ctDay + "/" + ctMonth + "/" + ctYear + "  the following are the details");
                for (WebElement row : taskTable) {
                    atc.InfoSteps(row.getText());
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No records are found under the selected dates");
            }
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by planned from and to dates. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByResolutionFromAndToDatesInFindTasksScreen(String resolutionfDay, String resolutionfMonth, String resolutionfYear, String resolutiontDay, String resolutiontMonth, String resolutiontYear) {
        try {
            advancedSearch();

            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            TestUtility.scrollTo(findTaskPageobject.aside, driver);
            tu.waitFor(2);
            atc.InfoSteps("Click on resolution from");
            Click(findTaskPageobject.resolutionDueFrom);
            selectDate(resolutionfYear, resolutionfMonth, resolutionfDay);
           // Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
          //  Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on resolution to");
            Click(findTaskPageobject.resolutionDueTo);
            selectDate(resolutiontYear, resolutiontMonth, resolutiontDay);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitFor(5);
            try {
                List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']"));

                atc.InfoSteps("Based on Search input planned from:" + resolutionfDay + "/" + resolutionfMonth + "/" + resolutionfYear + " to the date:" + resolutiontDay + "/" + resolutiontMonth + "/" + resolutiontYear + "  the following are the details");
                for (WebElement row : taskTable) {
                    atc.InfoSteps(row.getText());
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No records are found under the selected dates");
            }
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by resolution from and to dates. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchByResponseDueFromAndToDatesInFindTasksScreen(String responsefDay, String responsefMonth, String responsefYear, String responsetDay, String responsetMonth, String responsetYear) {
        try {
            advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.updatedFrom, 30);
            TestUtility.scrollTo(findTaskPageobject.aside, driver);
            TestUtility.scrollTo(findTaskPageobject.aside, driver);
            tu.waitFor(3);
            atc.InfoSteps("Click on response from");
            Click(findTaskPageobject.responseDueFrom);
            selectDate(responsefYear, responsefMonth, responsefDay);
            //Click(findTaskPageobject.btnAdvancedSearch);
           // tu.waitFor(2);
           // Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            TestUtility.scrollTo(findTaskPageobject.aside, driver);
            atc.InfoSteps("Click on response to");
            Click(findTaskPageobject.responseDueTo);
            selectDate(responsetYear, responsetMonth, responsetDay);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearchClose);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "10");
            tu.waitUntilVisible(findTaskPageobject.textPriority, 60);
            try {
                List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']"));
                atc.InfoSteps("Based on Search input planned from:" + responsefDay + "/" + responsefMonth + "/" + responsefYear + " to the date:" + responsetDay + "/" + responsetMonth + "/" + responsetYear + "  the following are the details");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No records are found under the selected dates");
            }
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by response from and to dates. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectMultipleFilters(String assignee, String status) {
        assignee = TestUtility.getPropertyFileData("Username");
        advancedSearch();
        tu.waitFor(2);
        atc.InfoSteps("If Task Attribute is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
        Click(findTaskPageobject.btnExpandTaskAttribute);
        tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
        atc.InfoSteps("Click on created by dropdown");
        Click(findTaskPageobject.btnAssignee);
        tu.waitUntilVisible(findTaskPageobject.textAssigneeSearch, 30);
        atc.InfoSteps("Enter Assignee");
        Input(findTaskPageobject.textAssigneeSearch, assignee);
        atc.PassSteps("Assignee Users List has been displayed");
        tu.waitFor(2);
        WebElement user = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']//tr//span[contains(text(),'" + assignee + "')]"));
        Click(user);
        tu.waitFor(3);
        tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
        atc.InfoSteps("Select status");
        Click(findTaskPageobject.dropdownStatus);
        WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + status + "')])[1]"));
        Click(selectStatus);
        tu.waitFor(3);
        atc.InfoSteps("Click on collapse icon");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
        Click(findTaskPageobject.btnCollapseTaskAttribute);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearchClose);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
        atc.InfoSteps("Total Number of rows based on search results:" + rows.size());
        atc.InfoSteps("Based on Search input " + assignee + " and " + status + " the following are the details");
        try {
            for (WebElement row : taskTable) {
                if (row.getText().contains(assignee) || row.getText().contains(status)) {
                    atc.InfoSteps(row.getText());
                }
            }
        } catch (Exception e) {
        }
    }

    public boolean testResetSearchInFindTasksScreen(String assignee, String status) {
        try {
            selectMultipleFilters(assignee, status);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitUntilVisible(findTaskPageobject.btnReset, 30);
            atc.InfoSteps("Click on Reset Button");
            Click(findTaskPageobject.btnReset);
            tu.waitFor(3);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            List<WebElement> rowsAfterReset = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody//tr"));
            atc.PassSteps("Total Number of rows after reset:" + rowsAfterReset.size());
            WebElement selectedSection = getDriver().findElement(By.xpath("//a[text()='Updated Recently '][contains(@style,'font-weight: bold')]"));
            elementDisplay(selectedSection, "Updated Recently ");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to reset the search details. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSelectedFiltersInFindTasksScreen(String assignee, String status) {
        try {
            assignee = TestUtility.getPropertyFileData("Username");
            selectMultipleFilters(assignee, status);
            Click(findTaskPageobject.btnAdvancedSearch);
            List<WebElement> filters = getDriver().findElements(By.xpath("//div[@id='divfilterParms']/a"));
            for (WebElement filter : filters) {
                atc.InfoSteps(filter.getText());
            }
            WebElement assigneeFilter = getDriver().findElement(By.xpath("//div[@id='divfilterParms']/a[contains(text(),'" + assignee + "')]"));
            WebElement statusFilter = getDriver().findElement(By.xpath("//div[@id='divfilterParms']/a[contains(text(),'" + status + "')]"));
            isDisplayed(assigneeFilter);
            isDisplayed(statusFilter);
            atc.PassSteps("Selected Filters from advance search are displayed under Selected filter section");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to reset the search details. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDeleteSelectedFiltersInFindTasksScreen(String assignee, String status) {
        try {
            assignee = TestUtility.getPropertyFileData("Username");
            selectMultipleFilters(assignee, status);
            Click(findTaskPageobject.btnAdvancedSearch);
            List<WebElement> filters = getDriver().findElements(By.xpath("//div[@id='divfilterParms']/a"));
            for (WebElement filter : filters) {
                atc.InfoSteps(filter.getText());
            }
            WebElement assigneeFilter = getDriver().findElement(By.xpath("//div[@id='divfilterParms']/a[contains(text(),'" + assignee + "')]"));
            WebElement statusFilter = getDriver().findElement(By.xpath("//div[@id='divfilterParms']/a[contains(text(),'" + status + "')]"));
            isDisplayed(assigneeFilter);
            isDisplayed(statusFilter);
            atc.PassSteps("Selected Filters from advance search are displayed under Selected filter section");
            List<WebElement> deleteFilters = getDriver().findElements(By.xpath("//p[@id='pSelectedFilters']/./..//div[@id='divfilterParms']//i"));
            int filtersCount = deleteFilters.size();
            for (int i = 1; i <= filtersCount; i++) {
                WebElement del = getDriver().findElement(By.xpath("(//p[@id='pSelectedFilters']/./..//div[@id='divfilterParms']//i)[1]"));
                atc.PassSteps("Result count based on filter: " + findTaskPageobject.taskCounts.getText());
                TestUtility.scrollTo(del, driver);
                tu.waitFor(5);
                Click(del);
                atc.PassSteps("User is able to delete the filter");
                tu.waitFor(5);
            }
            atc.PassSteps("Result count based on filter: " + findTaskPageobject.taskCounts.getText());
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the search details. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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

    public boolean testEditIconInFindTasksScreen(String priority, String editAssignee, String followUpdecision, String msg) {
        try {
            Date date = new Date();
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.add(Calendar.DAY_OF_MONTH, +2);
            date = cal.getTime();
            String date1 = String.valueOf(date);
            System.out.println(date1);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            if (Integer.parseInt(day1) < 10) {
                day = day1.replaceAll("0", "");
            } else {
                day = day1;
            }
            navigateToFindTasks();
            Click(findTaskPageobject.searchAll);
            tu.waitUntilVisible(findTaskPageobject.getFirstTask, 30);
            List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount = rows.size();
            int selectedCount = 0;
            for (int i = 1; i < rowcount; i++) {
                WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("FirstTask", getTask.getText());
                    break;
                }
            }
            TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
            atc.InfoSteps("Enter the Task ID");
            Input(findTaskPageobject.search, TestUtility.getPropertyFileData("FirstTask"));
            tu.waitUntilVisible(findTaskPageobject.searchResult, 30);
            tu.waitUntilClickable(findTaskPageobject.quickEdit, 10);
            atc.PassSteps("User is able to see Quick Edit icon");
            Click(findTaskPageobject.quickEdit);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            extentTest.log(Status.INFO, "Edit Priority");
            Allure.step("Edit Priority");
            log.info("Edit Priority");
            selectValueFromDropDown(taskSummaryPageobject.selectPriority, priority);
            extentTest.log(Status.INFO, "Edit Assignee");
            Allure.step("Edit Assignee");
            log.info("Edit Assignee");
            editAssignee = TestUtility.getPropertyFileData("Username");
            selectValueFromDropDown(taskSummaryPageobject.selectAssignee, editAssignee);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Edit Follow Up");
            Allure.step("Edit Follow Up");
            log.info("Edit Follow Up");
            selectValueFromDropDown(taskSummaryPageobject.selectFollowUp, followUpdecision);
            tu.waitFor(2);
            if (followUpdecision.equalsIgnoreCase("Yes")) {
                TestUtility.scrollTo(taskSummaryPageobject.followUpDate, driver);
                Click(taskSummaryPageobject.followUpDate);
                tu.waitFor(1);
                selectFollowUpDate("//div[@id='datetimepicker4']//i[@class='fa fa-calendar']", year, month, day);//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][26]
            }
            TestUtility.scrollTo(taskSummaryPageobject.textAddComment, getDriver());
            atc.InfoSteps("scrolled to the Add Comments");
            if (isDisplayed(taskSummaryPageobject.notifyClientChecked)) {
                extentTest.log(Status.INFO, "Uncheck Notify Client");
                Allure.step("Uncheck Notify Client");
                log.info("Uncheck Notify Client");
                try {
                    tu.waitFor(2);
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                } catch (Exception e) {
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }
            }
            tu.waitFor(2);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the details. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectFollowUpDate(String calXpath, String yearvalue, String monthvalue, String dayvalue) {
        if (count == 0) {
            WebElement monthHeader = getDriver().findElement(By.xpath("((//div[@class='bootstrap-datetimepicker-widget dropdown-menu'])[26]//tr/th[@class= 'switch'])[1]"));
            TestUtility.scrollTo(monthHeader, getDriver());
            Click(monthHeader);
            tu.waitFor(1);
            WebElement yearHeader = getDriver().findElement(By.xpath("((//div[@class='bootstrap-datetimepicker-widget dropdown-menu'])[26]//tr/th[@class= 'switch'])[2]"));
            Click(yearHeader);
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = getDriver().findElement(By.xpath("" + calXpath + "//span[contains(@class,'year')][text() = '" + yearvalue + "']"));
            Click(selectYear);
            tu.waitFor(1);
            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = getDriver().findElement(By.xpath("(" + calXpath + "//th[@class = 'prev'])[3]"));
            Click(yearPrevList);
            tu.waitFor(1);
            selectFollowUpDate(calXpath, yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);
        WebElement selectMonth = getDriver().findElement(By.xpath("" + calXpath + "//span[contains(@class,'month')][text() = '" + monthvalue + "']"));
        Click(selectMonth);
        tu.waitFor(1);
        WebElement selectDay = getDriver().findElement(By.xpath("" + calXpath + "//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        Click(selectDay);
        tu.waitFor(1);
    }

  /*  public String getDownloadedFileName() {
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
    }*/

    public String getDownloadedFileName() {

        String downloadPath = System.getProperty("user.dir") + "\\Download";
        File dir = new File(downloadPath);

        File latestFile = null;
        long latestModified = Long.MIN_VALUE;

        File[] files = dir.listFiles();
        if (files == null) {
            return "";
        }

        for (File file : files) {

            String fileName = file.getName();

            if (fileName.endsWith(".xlsx")
                    && fileName.contains("Tasks Export")
                    && !fileName.endsWith(".crdownload")) {

                if (file.lastModified() > latestModified) {
                    latestModified = file.lastModified();
                    latestFile = file;
                }
            }
        }

        return latestFile != null ? latestFile.getName() : "";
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