package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.ManagePortletPageObject;
import testcomponents.ApplicationTestComponents;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static testcomponents.MyTasks.FindTasksComponent.count;
import static testcomponents.MyTasks.FindTasksComponent.dashBoardPageobject;

@Log4j2
public class DashboardComponent<DashBoardPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ManagePortletPageObject managePortletPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public DashboardComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        managePortletPageobject = new ManagePortletPageObject(driver);
        this.extentTest = extentTest;
    }

    static ApplicationTestComponents atc = new ApplicationTestComponents();

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.dashboardPageobject = (DashBoardPageObject) pageobject;
    }

    public static boolean status = true;

    public boolean testNavigateToCreateTab() {
        try {
            extentTest.log(Status.INFO, "Click on My Tasks");
            Allure.step("Click on My Tasks");
            log.info("Click on My Tasks");
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            tu.waitUntilClickable(dashboardPageobject.lnkCreateTask, 10);
            extentTest.log(Status.INFO, "Click on Create Task");
            Allure.step("Click on Create Task");
            log.info("Click on Create Task");
            Click(dashboardPageobject.lnkCreateTask);
            TestUtility.scrollTo(createPageobject.btnCreateTask, getDriver());
            return isDisplayed(createPageobject.btnCreateTask);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to navigate to create new task tab. Exception : " + ex.getMessage());
            Allure.step("User is unable to navigate to create new task tab. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n" + "User is unable to navigate to create new task tab");
            return false;
        }
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    /*public boolean navigateToWorkGroupLeadDashboard() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
                atc.InfoSteps("Clicked on My tasks");
            } catch (Exception e) {
            }
            Click(dashboardPageobject.lnkTaskManagement);
            tu.waitUntilVisible(dashboardPageobject.lnkCreateTask, 10);

            try {
               Click(dashboardPageobject.lnkDashboard);
                isDisplayed(dashboardPageobject.lnkWorkGroupLead);
                atc.InfoSteps("Click on Workgroup lead");
                Click(dashboardPageobject.lnkWorkGroupLead);
            } catch (Exception e) {
              //  Click(dashboardPageobject.lnkDashboard);
               // Click(dashboardPageobject.lnkWorkGroupLead);
            }
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding tasks assigned To me dashboard");
            elementDisplay(dashboardPageobject.listAgeing, "Ageing dashboard");
            elementDisplay(dashboardPageobject.listApproachingResolutionSLA, "Approaching Resolution SLA dashboard");
            elementDisplay(dashboardPageobject.listApproachingResponseSLA, "Approaching Response SLA dashboard");
            elementDisplay(dashboardPageobject.listResourceWiseTasks, "Resource wise task stats dashboard");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Default Portlets of Workgroup Lead dashboard are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean navigateToWorkGroupLeadDashboard() {
        try {
            atc.InfoSteps("Initiating navigation to Workgroup Lead Dashboard");

            // 1. Refresh to clear any stuck overlays or search filters
            getDriver().navigate().refresh();
            tu.waitFor(5);

            // 2. Direct navigation to the Dashboard module
            // We use an explicit wait because the sidebar can be slow to load in UAT
            tu.waitUntilClickable(dashboardPageobject.lnkDashboard, 40);
            atc.InfoSteps("Clicking on Dashboards main menu");
            Click(dashboardPageobject.lnkDashboard);

            // 3. Handle the view toggle (Consultant vs Workgroup Lead)
            // Note: We check if the link is visible before clicking
            tu.waitUntilVisible(dashboardPageobject.lnkWorkGroupLead, 20);
            atc.InfoSteps("Switching to Workgroup Lead view");
            Click(dashboardPageobject.lnkWorkGroupLead);

            // 4. Wait for the dashboard container to stabilize
            tu.waitFor(3);

            // 5. Verify visibility of all default Portlets
            // Since your tu.waitUntilVisible is 'void', we call them sequentially.
            // If any of these fail, the method will throw an exception and hit the catch block.

            atc.InfoSteps("Validating Portlet visibility...");

            tu.waitUntilVisible(dashboardPageobject.listOutstandingTasks, 20);
            atc.InfoSteps("SUCCESS: Outstanding Tasks Portlet displayed");

            tu.waitUntilVisible(dashboardPageobject.listAgeing, 15);
            atc.InfoSteps("SUCCESS: Ageing Portlet displayed");

            tu.waitUntilVisible(dashboardPageobject.listApproachingResolutionSLA, 15);
            atc.InfoSteps("SUCCESS: Approaching Resolution SLA Portlet displayed");

            tu.waitUntilVisible(dashboardPageobject.listApproachingResponseSLA, 15);
            atc.InfoSteps("SUCCESS: Approaching Response SLA Portlet displayed");

            tu.waitUntilVisible(dashboardPageobject.listResourceWiseTasks, 15);
            atc.InfoSteps("SUCCESS: Resource Wise Task Stats displayed");

            atc.InfoSteps("All Workgroup Lead portlets verified successfully");
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Failed to navigate or display Workgroup Lead dashboard. Error: " + ex.getMessage());
            // Standard TestNG failure to ensure the report marks this as a FAIL
            Assert.fail("Dashboard Navigation Failure: " + ex.getMessage());
            return false;
        }
    }

    public boolean navigateToConsultantDashboard() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            atc.InfoSteps("Click on My Tasks");
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            Click(dashboardPageobject.lnkTaskManagement);
            tu.waitUntilVisible(dashboardPageobject.lnkCreateTask, 10);
            Click(dashboardPageobject.lnkDashboard);
            try {
                isDisplayed(dashboardPageobject.lnkConsultant);
                atc.InfoSteps("Click on Consultant");
                Click(dashboardPageobject.lnkConsultant);
            } catch (Exception e) {
               // Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkConsultant);
            }
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding tasks assigned To me dashboard");
            elementDisplay(dashboardPageobject.consultantBoard, "Last 7 days Ticket status");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Default Portlets of Consultant dashboard are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean outstandingTasksAssignedToMeContents(String consultantwg, String nonuser, String leadWg, String user) {
        try {
            ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
            navigateToWorkGroupLeadDashboard();
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding Tasks Assigned To Me dashboard ");
            elementDisplay(dashboardPageobject.lnkTotalOutstandingTasks, "Total Outstanding Tasks Link");
            elementDisplay(dashboardPageobject.lnkClosed, "Closed Link");
            elementDisplay(dashboardPageobject.lnkInProgress, "In Progress Link");
            elementDisplay(dashboardPageobject.lnkOnHold, "On Hold Link");
            elementDisplay(dashboardPageobject.lnkOpen, "Open Link");
            elementDisplay(dashboardPageobject.lnkReopen, "Reopen Link");
            elementDisplay(dashboardPageobject.lnkResolved, "Resolved Link");
            elementDisplay(dashboardPageobject.lnkWaitingOnClient, "Waiting On Client Link");
            elementDisplay(dashboardPageobject.outstandingTasksAssignedPieChart, "Outstanding tasks pie chart");
            elementDisplay(dashboardPageobject.textTotalOutstandingTasks, "Total Outstanding Tasks Count");
            String totalTasksInWGLead = dashboardPageobject.textTotalOutstandingTasks.getText();
            atc.PassSteps("Workgroup Lead Dashboard :" + totalTasksInWGLead);
            mp.assignUserAsConsultant(consultantwg, nonuser);
            navigateToConsultantDashboard();
            String totalTasksInConsultant = dashboardPageobject.textTotalOutstandingTasks.getText();
            atc.PassSteps("Consultant Dashboard :" + totalTasksInConsultant);
            mp.assignUserAsWorkGroupLead(leadWg, user);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Outstanding Tasks Assigned To Me contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public static String addCount(List<WebElement> el) {
        int sum = 0;
        for (WebElement e : el) {
            int num = Integer.parseInt(atc.getRequiredsubstring(e.getText(), "(", ")"));
            sum = sum + num;
        }
        String result = String.valueOf(sum);
        return result;
    }

    public boolean testSearchInFindTasksScreen(String count, String assignee, String status) {
        try {
            if (TestUtility.getPropertyFileData("OutstandingListStatus").contains("Total Outstanding Tasks")) {
                status = "Select all";
            }
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.advancedSearch();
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
            atc.InfoSteps("Select status");
            Click(findTaskPageobject.dropdownStatus);
            WebElement selectStatus = getDriver().findElement(By.xpath("(//select[@id='ddlStatus']/./..//label[contains(text(),'" + status + "')])[1]"));
            Click(selectStatus);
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
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("wg" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            tu.waitFor(8);
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            atc.InfoSteps("Based on Search input " + assignee + " and " + status + " the following are the details");
            for (WebElement row : taskTable) {
                if (!row.getText().contains(assignee)) {
                    Assert.fail("Check the assignee");
                }
            }
            for (int i = 1; i <= taskTable.size(); i++) {
                WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                TestUtility.setPropertyFileData("OutstandingTaskBasedOnStatus:" + TestUtility.getPropertyFileData("OutstandingListStatus") + i, task.getText());
            }
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count :" + count);
            } else {
                atc.FailSteps("Obtained count:" + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean outstandingTasksAssignedToMeFunctionality() {
        try {
            navigateToWorkGroupLeadDashboard();
            int tasksList = dashboardPageobject.outstandingTasksAssignedLinks.size();
            for (int j = 1; j <= tasksList; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//h3[contains(text(),'Outstanding Tasks Assigned to Me')]/./../..//div[@class='pad-btm']//a)[" + j + "]"));
                int taskCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                atc.InfoSteps("Type: " + ele.getText());
                if (taskCount != 0) {
                    atc.InfoSteps("Click on Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    try {
                        List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                        leadCount = wgs.size();
                        for (int i = 1; i <= wgs.size(); i++) {
                            WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                            String wg1 = wg.getText();
                            String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                            TestUtility.setPropertyFileData("wg" + i, wg2);
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No workgroup filter");
                    }
                    try {
                        List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                        resstatusCount = stats.size();
                        for (int i = 1; i <= stats.size(); i++) {
                            WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                            TestUtility.setPropertyFileData("status" + i, s.getText());
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No status filter");
                    }
                    try {
                        List<WebElement> priorities = getDriver().findElements(By.xpath("//a[@id='ddlPriorityf']"));
                        prioritycount = priorities.size();
                        for (int i = 1; i <= priorities.size(); i++) {
                            WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlPriorityf'])[" + i + "]"));
                            TestUtility.setPropertyFileData("priority" + i, s.getText());
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No priorities filter");
                    }
                    testSearchCustomTasksInFindTasksScreen(String.valueOf(taskCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean outstandingTasksAssignedToMeDataValidation() {
        try {
            navigateToWorkGroupLeadDashboard();
            int tasksList = dashboardPageobject.outstandingTasksAssignedLinks.size();
            for (int i = 1; i <= tasksList; i++) {
                WebElement status = getDriver().findElement(By.xpath("(//h3[contains(text(),'Outstanding Tasks Assigned to Me')]/./../..//div[@class='pad-btm']//a)[" + i + "]"));
                int statusCount = Integer.parseInt(atc.getRequiredsubstring(status.getText(), "(", ")"));
                String statusType = status.getText();
                atc.InfoSteps("Status:" + statusType + " and Count:" + statusCount);
                if (statusCount > 0) {
                    String getStatus = statusType.substring(0, statusType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("OutstandingListStatus", getStatus);
                    Click(status);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(statusCount))) {
                        atc.PassSteps("Count is same for status" + statusType + " count :" + statusCount);
                    } else {
                        Assert.fail("Count is different for " + statusType);
                    }
                    navigateToWorkGroupLeadDashboard();
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on Outstanding Tasks assigned to me Portlet is not correct. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void navigateToWGDashboard() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on Tasks managemnet");
            Click(dashboardPageobject.lnkTaskManagement);
           tu.waitUntilVisible(dashboardPageobject.lnkCreateTask, 10);
            atc.InfoSteps("Click on Dashboard");
           Click(dashboardPageobject.lnkDashboard);
            try {
                isDisplayed(dashboardPageobject.lnkWorkGroupLead);
                atc.InfoSteps("Click on Workgroup lead");
                Click(dashboardPageobject.lnkWorkGroupLead);
                atc.InfoSteps("navigated successfully to Workgroup lead page");
            } catch (Exception e) {
                Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkWorkGroupLead);
            }
        } catch (Exception ex) {
            atc.FailSteps("Default Portlets of Workgroup Lead dashboard are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
        }
    }

    public boolean outstandingTasksAssignedToMeCollapseButtonValidation() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listOutstandingTasks, "Outstanding tasks assigned To me dashboard");
            atc.InfoSteps("Validate Collapse Icon");
            isDisplayed(dashboardPageobject.btnCollapseOutstandingTasks);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.btnCollapseOutstandingTasks, "Outstanding tasks assigned to me Collapse Icon");
            try {
                clickOnIcon(dashboardPageobject.btnCollapseOutstandingTasks);
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of Outstanding Tasks assigned to me Portlet is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResolutionSLATaskAssignedContents() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listApproachingResolutionSLA, "Approaching Resolution SLA dashboard ");
            elementDisplay(dashboardPageobject.btnResolutionTasksAssigned, "Approaching Resolution SLA Tasks Assigned");
            elementDisplay(dashboardPageobject.btnResolutionTasksUnAssigned, "Approaching Resolution SLA Tasks UnAssigned");
            Click(dashboardPageobject.btnResolutionTasksAssigned);
           /* for (int i = 1; i <= 9; i++) {
                WebElement ele = getDriver().findElement(By.xpath("(//h3[contains(text(),'Approaching Resolution SLA')]/./../..//div[@class='pad-btm']//a)[" + i + "]"));
                String el = ele.getText();
                String getName = el.substring(0, el.indexOf("(") - 1);
                elementDisplay(ele, getName);
            }*/
            List<WebElement> links = getDriver().findElements(By.xpath("//h5[normalize-space()='Approaching Resolution SLA'] /ancestor::div[contains(@class,'box')]  //div[contains(@class,'tab-pane') and contains(@class,'active')]//a"));

            for (WebElement ele : links) {
                String text = ele.getText();
                String name = text.substring(0, text.indexOf("(")).trim();
                elementDisplay(ele, name);
            }

            elementDisplay(dashboardPageobject.textResolutionTotalOutstandingTasksAssigned, "Total Resolution SLA assigned Tasks ");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Approaching Resolution SLA contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateTimeRangeForSLA(Date date1, Date date2, String inpputdatetime) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date inputDate = dateFormat.parse(inpputdatetime);

            if (inputDate.after(date1) && inputDate.before(date2)) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    static String date1;
    static String date2;
    static String d2;
    static String nd;

    public int getTasksCountfromFindTasks() {
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 45);
        String total = findTaskPageobject.taskCounts.getText();
        String tokens[] = total.split(" ");
        String taskCount = tokens[5].replaceAll(",", "");
        int rowCount = Integer.parseInt(taskCount);
        return rowCount;
    }



    public boolean testSearchResolutionDueDatesInFindTasksScreen(String xpath, String type, String assigneeStatus, String count) {
        try {
            int obtainedCount = 0;
            selectStatusAndWorkgroup();
            switch (type) {
                case "Missed SLA":
                    obtainedCount = resolutionMissedSLA(xpath, assigneeStatus);
                    break;
                case "1 hour to SLA":
                    obtainedCount = resolutionSLAs(xpath, "No", 0, 1, assigneeStatus);
                    break;
                case "2 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "No", 1, 2, assigneeStatus);
                    break;
                case "5 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "No", 2, 5, assigneeStatus);
                    break;
                case "8 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "No", 5, 8, assigneeStatus);
                    break;
                case "24 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "Yes", 8, 24, assigneeStatus);
                    break;
                case "48 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "Yes", 24, 26, assigneeStatus);
                    break;
                case "72 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "Yes", 48, 26, assigneeStatus);
                    break;
                case "96 hours to SLA":
                    obtainedCount = resolutionSLAs(xpath, "Yes", 72, 24, assigneeStatus);
                    break;
            }
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
            if (String.valueOf(obtainedCount).equalsIgnoreCase(count)) {
                atc.PassSteps("Count : " + count);
            } else {
                atc.InfoSteps("Obtained Count : " + obtainedCount + " Required Count:" + count);
            }

            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public int resolutionMissedSLA(String resXpath, String assigneeStatus) {
        Date date = new Date();
        String date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String day1 = tokens[2];
        String month = tokens[1];
        String year = tokens[5];
        String day;
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date prevdate = cal.getTime();
        String date2 = String.valueOf(prevdate);
        String tokens1[] = date2.split(" ");
        String prevday1 = tokens1[2];
        String prevmonth = tokens1[1];
        String prevyear = tokens1[5];
        String prevday;
        if (Integer.parseInt(day1) < 10) {
            day = day1.replaceAll("0", "");
        } else {
            day = day1;
        }
        if (Integer.parseInt(prevday1) < 10) {
            prevday = prevday1.replaceAll("0", "");
        } else {
            prevday = prevday1;
        }
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        try {
            atc.InfoSteps("Click on Advanced Search");
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        try {
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 10);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitFor(2);
        atc.InfoSteps("If Date field is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
        Click(findTaskPageobject.btnExpandDate);
        TestUtility.scrollTo(findTaskPageobject.aside, driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on resolution to");
        Click(findTaskPageobject.resolutionDueTo);
        selectDate(prevyear, prevmonth, prevday);
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
        Click(findTaskPageobject.btnCollapseDate);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on Advanced Search");
            Click(findTaskPageobject.btnAdvancedSearchClose);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearchClose);
        }
        int gettotalMissedSlaCountTillyesterday = getTasksCountfromFindTasks();
        atc.InfoSteps("Total Missed SLA Count till yesterday =" + gettotalMissedSlaCountTillyesterday);
        Input(findTaskPageobject.search, "Unassigned");
        tu.waitFor(15);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 20);
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.InfoSteps("Currently no record available");
        }
        int gettUnassignedMissedSlaCountTillyesterday = getTasksCountfromFindTasks();
        atc.InfoSteps("Unassigned Missed SLA Count till yesterday =" + gettUnassignedMissedSlaCountTillyesterday);
        int getAssignedCountTillYesterday = gettotalMissedSlaCountTillyesterday - gettUnassignedMissedSlaCountTillyesterday;
        selectResolutionDueDates(day, month, year, day, month, year);
        tu.waitFor(2);
//Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        int rows = getTasksCountfromFindTasks();
        int gettotalTodayCount = 0;
        for (int i = 1; i <= rows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (getSlaTimes(resdate)) {
                    gettotalTodayCount++;
                }
            } catch (Exception e) {

            }
            tu.waitFor(2);
        }
        Input(findTaskPageobject.search, "Unassigned");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 30);
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.InfoSteps("Currently no record available");
        }
        int unassignedrows = getTasksCountfromFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(10);
        int gettUnassignedMissedSlaCountToday = 0;
        for (int i = 1; i <= unassignedrows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//td[14])[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (getSlaTimes(resdate)) {
                    gettUnassignedMissedSlaCountToday++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }
        int getTodayAssignedCount = gettotalTodayCount - gettUnassignedMissedSlaCountToday;
        System.out.println("Unassigned Count Today:" + gettUnassignedMissedSlaCountToday);
        int totalassignedCount = getAssignedCountTillYesterday + getTodayAssignedCount;
        System.out.println("Assigned Count Today:" + getTodayAssignedCount);
        System.out.println("Assigned Count Yesterday:" + getAssignedCountTillYesterday);
        System.out.println("Assigned Count :" + totalassignedCount);
        int totalUnassignedCount = gettUnassignedMissedSlaCountTillyesterday + gettUnassignedMissedSlaCountToday;
        int missedSla = 0;
        switch (assigneeStatus) {
            case "Assigned":
                missedSla = totalassignedCount;
                atc.InfoSteps("Assigned Count :" + totalassignedCount);
                break;
            case "Unassigned":
                missedSla = totalUnassignedCount;
                atc.InfoSteps("UnAssigned Count :" + totalUnassignedCount);
                break;
            default:
                break;
        }
        return missedSla;
    }

    public int resolutionSLAs(String resXpath, String tillEOD, int hours1, int hrs2, String assigneeStatus) throws ParseException {
        Date date = new Date();
        date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String day1 = tokens[2];
        String month = tokens[1];
        String year = tokens[5];
        String day;
        Calendar c1 = Calendar.getInstance();
        c1.setTime(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        System.out.println("1:" + date1);
        cal.add(Calendar.HOUR_OF_DAY, hours1);
        Date otherdate = cal.getTime();
        date2 = String.valueOf(otherdate);
        String tokens1[] = date2.split(" ");
        Calendar c2 = Calendar.getInstance();
        c2.setTime(otherdate);
        System.out.println("2:" + date2);
        int sundays = 0;
        int saturday = 0;

        while (!c1.after(c2)) {
            if (c1.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                saturday++;
            }
            c1.add(Calendar.DATE, 1);
        }
        hours1 = saturday * 48;
        c2.add(Calendar.HOUR_OF_DAY, hours1);
        Date otherdate2 = c2.getTime();
        d2 = String.valueOf(otherdate2);
        System.out.println("other date:" + otherdate);
        System.out.println("other date2:" + d2);
        String tokens2[] = d2.split(" ");
        String otherday2 = tokens2[2];
        String othermonth2 = tokens2[1];
        String otheryear2 = tokens2[5];
        String od2;
        System.out.println(otherdate2);
        System.out.println("Saturday Count = " + saturday);
        System.out.println("Sunday Count = " + sundays);
        c2.add(Calendar.HOUR_OF_DAY, hrs2);
        Calendar c3 = Calendar.getInstance();
        c3.setTime(otherdate2);
        c3.add(Calendar.HOUR_OF_DAY, hrs2);
        int saturday2 = 0;
        while (!c2.after(c3)) {
            if (c2.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                saturday2++;
            }
            c2.add(Calendar.DATE, 1);
        }
        hrs2 = saturday2 * 48;
        c3.add(Calendar.HOUR_OF_DAY, hrs2);
        Date nextdate = c3.getTime();
        nd = String.valueOf(nextdate);
        System.out.println("next date:" + nextdate);
        String tokens3[] = nd.split(" ");
        String next = tokens3[2];
        String nextmonth = tokens3[1];
        String nextyear = tokens3[5];
        String nd2;
        if (Integer.parseInt(day1) < 10) {
            day = day1.replaceAll("0", "");
        } else {
            day = day1;
        }
        if (Integer.parseInt(otherday2) < 10) {
            od2 = otherday2.replaceAll("0", "");
        } else {
            od2 = otherday2;
        }
        if (Integer.parseInt(next) < 10) {
            nd2 = next.replaceAll("0", "");
        } else {
            nd2 = next;
        }
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        selectResolutionDueDates(od2, othermonth2, otheryear2, nd2, nextmonth, nextyear);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        int rows = getTasksCountfromFindTasks();
        int gettotalCount = 0;
        int getUnassignedSlaCount = 0;
        for (int i = 1; i <= rows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (validateDateTimeRangeForSLA(otherdate2, nextdate, resdate)) {
                    gettotalCount++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }
        System.out.println(gettotalCount);
        Input(findTaskPageobject.search, "Unassigned");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 20);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 30);
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.InfoSteps("Currently no record available");
        }
        int unassignedrows = getTasksCountfromFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        for (int i = 1; i <= unassignedrows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (validateDateTimeRangeForSLA(otherdate2, nextdate, resdate)) {
                    getUnassignedSlaCount++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }
        int getAssignedCount = gettotalCount - getUnassignedSlaCount;
        System.out.println("Unassigned Count:" + getUnassignedSlaCount);
        int totalassignedCount = getAssignedCount;
        System.out.println("Assigned Count :" + totalassignedCount);
        int totalUnassignedCount = getUnassignedSlaCount;
        int sla = 0;
        switch (assigneeStatus) {
            case "Assigned":
                sla = totalassignedCount;
                break;
            case "Unassigned":
                sla = totalUnassignedCount;
                break;
            default:
                break;
        }
        return sla;
    }

    public boolean getSlaTimes(String inpputdatetime) {
        try {
            Date currentdate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            String format = dateFormat.format(currentdate);
            currentdate = dateFormat.parse(format);
            Date inputDate = dateFormat.parse(inpputdatetime);
            if (inputDate.before(currentdate)) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    static int leadCount = 0;
    static int resstatusCount = 0;


    public void selectWorkgroupinAdvancedsearch(String workgroup) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Locate dropdown button
        By dropdownBtn = By.xpath(
                "//button[contains(@class,'multiselect') and contains(@class,'dropdown-toggle')]"
        );

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(dropdownBtn));

        //  Open dropdown if not already open
        if (!button.getAttribute("class").contains("show")) {
            button.click();
        }

        // Locate checkbox inside visible dropdown (CONFIRMED WORKING XPATH)
        By optionLocator = By.xpath(
                "//ul[contains(@class,'multiselect-container') and contains(@class,'show')]"
                        + "//label[contains(normalize-space(),'" + workgroup + "')]/input"
        );

        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));

        // Select only if not already selected
        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        // 5Optional – close dropdown
      //  button.click();
        Click(dashboardPageobject.labelSelectWorkgroup);
    }


    public boolean approachingResolutionSLATasksAssignedFunctionality() {
        try {
            navigateToWGDashboard();
            Click(dashboardPageobject.btnResolutionTasksAssigned);
            for (int j = 1; j <= 9; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//h5[normalize-space()='Approaching Resolution SLA']" +
                        "/ancestor::div[contains(@class,'box')]" +
                        "//div[@id='tab_1' and contains(@class,'active')]" +
                        "//div[contains(@class,'pad-btm')]//a)[" + j + "]")
                );
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                String slaType = ele.getText();
                slaType = slaType.substring(0, slaType.indexOf("(") - 1);
                System.out.println(slaType);
                atc.InfoSteps("SLA :" + slaType + " and Count:" + slaCount);
                if (slaCount != 0 && slaCount < 100) {
                    atc.InfoSteps("Click on Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    leadCount = wgs.size();
                    for (int i = 1; i <= wgs.size(); i++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                        String wg1 = wg.getText();
                        String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                        TestUtility.setPropertyFileData("wg" + i, wg2);
                    }
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    resstatusCount = stats.size();
                    for (int i = 1; i <= stats.size(); i++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                        TestUtility.setPropertyFileData("status" + i, s.getText());
                    }
                    String xpath = "(//table[@id='TaskPicker']//tbody//td[14])";
                    testSearchResolutionDueDatesInFindTasksScreen(xpath, slaType, "Assigned", String.valueOf(slaCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    Click(dashboardPageobject.btnResolutionTasksAssigned);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Resolution SLA Tasks Assigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResolutionSLATasksAssignedDataValidation() {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("Click on Task Assigned");
            Click(dashboardPageobject.btnResolutionTasksAssigned);
            int tasksList = 9;
            for (int i = 1; i <= tasksList; i++) {
                WebElement sla = getDriver().findElement(By.xpath("(//h5[normalize-space()='Approaching Resolution SLA']" +
                        "/ancestor::div[contains(@class,'box')]" +
                        "//div[@id='tab_1' and contains(@class,'active')]" +
                        "//div[contains(@class,'pad-btm')]//a)[" + i + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(sla.getText(), "(", ")"));
                String slaType = sla.getText();
                atc.InfoSteps("sla:" + slaType + " and Count:" + slaCount);
                if (slaCount > 0) {
                    String getSLA = slaType.substring(0, slaType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("resolutionSla", getSLA);
                    atc.InfoSteps("Click on Link");
                    Click(sla);
                    tu.waitFor(8);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaCount))) {
                        atc.PassSteps("Count is same for sla" + slaType + " count :" + slaCount);
                    } else {
                        Assert.fail("Count is different for " + slaType);
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    atc.InfoSteps("Click on Tasks Assigned Tab");
                    Click(dashboardPageobject.btnResolutionTasksAssigned);
                    tu.waitFor(2);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on Approaching Resolution SLA Tasks Assigned Portlet is not correct. Exception : " + ex.getMessage());
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(5);
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResolutionSLATaskUnAssignedContents() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listApproachingResolutionSLA, "Approaching Resolution SLA dashboard ");
            elementDisplay(dashboardPageobject.btnResolutionTasksAssigned, "Approaching Resolution SLA Tasks Assigned");
            elementDisplay(dashboardPageobject.btnResolutionTasksUnAssigned, "Approaching Resolution SLA Tasks UnAssigned");
            atc.InfoSteps("Click on Tasks Unassigned");
            Click(dashboardPageobject.btnResolutionTasksUnAssigned);
            tu.waitFor(2);
            /*for (int i = 1; i <= 9; i++) {
                WebElement ele = getDriver().findElement(By.xpath("(//h3[contains(text(),'Resolution SLA')]/./../..//div[@id='tab_2']//div[@class='pad-btm']//a)[" + i + "]"));
                String el = ele.getText();
                String getName = el.substring(0, el.indexOf("(") - 1);
                elementDisplay(ele, getName);
            }*/
            for (int i = 1; i <= 9; i++) {

                WebElement ele = getDriver().findElement(
                        By.xpath("(//div[@id='tab_2' and contains(@class,'active')]"
                                + "//div[contains(@class,'pad-btm')]"
                                + "//small/a)[" + i + "]")
                );

                String el = ele.getText();              // e.g. "1 hour to SLA (0)"
                String getName = el.substring(0, el.indexOf("(") - 1);

                elementDisplay(ele, getName);
            }
            elementDisplay(dashboardPageobject.textResolutionTotalOutstandingTasksUnAssigned, "Total Resolution SLA Unassigned Tasks ");

            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Approaching Resolution SLA Un assigned contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchResolutionDueDatesUnassignedInFindTasksScreen(String count) {
        try {
            selectStatusAndWorkgroup();
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            Input(findTaskPageobject.search, "Unassigned");
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count : " + count);
            } else {
                atc.FailSteps("Obtained Count : " + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by unassigned and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResolutionSLATasksUnassignedFunctionality() {
        try {
            navigateToWGDashboard();
            Click(dashboardPageobject.btnResolutionTasksUnAssigned);
            for (int j = 1; j <= 9; j++) {
                atc.InfoSteps("Click on Unassigned Tab");
                Click(dashboardPageobject.btnResolutionTasksUnAssigned);
                tu.waitFor(2);
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='tab_2' and contains(@class,'active')]"
                        + "//div[contains(@class,'pad-btm')]"
                        + "//small/a)[" + j + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                String slaType = ele.getText();
                slaType = slaType.substring(0, slaType.indexOf("(") - 1);
                System.out.println(slaType);
                atc.InfoSteps("SLA :" + slaType + " and Count:" + slaCount);
                if (slaCount > 0 && slaCount < 100) {
                    atc.InfoSteps("Click on SLA Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    atc.InfoSteps("Get the Workgroups and status");
                    leadCount = wgs.size();
                    for (int i = 1; i <= wgs.size(); i++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                        String wg1 = wg.getText();
                        String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                        TestUtility.setPropertyFileData("wg" + i, wg2);
                    }
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    resstatusCount = stats.size();
                    for (int i = 1; i <= stats.size(); i++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                        TestUtility.setPropertyFileData("status" + i, s.getText());
                    }
                    String xpath = "(//table[@id='TaskPicker']//tbody//td[14])";
                    testSearchResolutionDueDatesInFindTasksScreen(xpath, slaType, "Unassigned", String.valueOf(slaCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Resolution SLA Tasks UnAssigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResolutionSLATasksUnassignedDataValidation() {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("Click on Task UnAssigned");
            Click(dashboardPageobject.btnResolutionTasksUnAssigned);
            int tasksList = 9;
            for (int i = 1; i <= tasksList; i++) {
                atc.InfoSteps("Click on Unassigned Tab");
                Click(dashboardPageobject.btnResolutionTasksUnAssigned);
                tu.waitFor(2);
                WebElement sla = getDriver().findElement(By.xpath("(//div[@id='tab_2' and contains(@class,'active')]"
                        + "//div[contains(@class,'pad-btm')]"
                        + "//small/a)[" + i + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(sla.getText(), "(", ")"));
                String slaType = sla.getText();
                atc.InfoSteps("sla:" + slaType + " and Count:" + slaCount);
                if (slaCount > 0 /*&& slaCount < 100*/) {
                    String getSLA = slaType.substring(0, slaType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("resolutionSla", getSLA);
                    Click(sla);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaCount))) {
                        atc.PassSteps("Count is same for sla" + slaType + " count :" + slaCount);
                    } else {
                        Assert.fail("Count is different for " + slaType + "Count from Grid is :" + findTaskPageobject.taskCounts.getText());
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on Approaching Resolution SLA Tasks UnAssigned Portlet is not correct. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean approachingResponseSLATaskAssignedContents() {
        try {
            navigateToWGDashboard();
            TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
            elementDisplay(dashboardPageobject.listApproachingResponseSLA, "Approaching Response SLA dashboard ");
            elementDisplay(dashboardPageobject.btnResponseTasksAssigned, "Approaching Response SLA Tasks Assigned");
            elementDisplay(dashboardPageobject.btnResponseTasksUnAssigned, "Approaching Response SLA Tasks UnAssigned");
            Click(dashboardPageobject.btnResponseTasksAssigned);
            for (int i = 1; i <= 9; i++) {
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + i + "]"));
                String el = ele.getText();
                String getName = el.substring(0, el.indexOf("(") - 1);
                elementDisplay(ele, getName);
            }
            elementDisplay(dashboardPageobject.textResponseTotalOutstandingTasksAssigned, "Total Response SLA assigned Tasks ");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Approaching Response SLA contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchResponseDueDatesInFindTasksScreen(String xpath, String type, String assigneeStatus, String count) {
        try {
            int obtainedCount = 0;
            selectStatusAndWorkgroup();
            switch (type) {
                case "Missed SLA":
                    obtainedCount = responseMissedSLA(xpath, assigneeStatus);
                    break;
                case "1 hour to SLA":
                    obtainedCount = responseSLAs(xpath, "No", 0, 1, assigneeStatus);
                    break;
                case "2 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "No", 1, 2, assigneeStatus);
                    break;
                case "5 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "No", 2, 5, assigneeStatus);
                    break;
                case "8 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "No", 5, 8, assigneeStatus);
                    break;
                case "24 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "Yes", 8, 24, assigneeStatus);
                    break;
                case "48 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "Yes", 24, 26, assigneeStatus);
                    break;
                case "72 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "Yes", 48, 26, assigneeStatus);
                    break;
                case "96 hours to SLA":
                    obtainedCount = responseSLAs(xpath, "Yes", 72, 24, assigneeStatus);
                    break;
            }
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
            if (String.valueOf(obtainedCount).equalsIgnoreCase(count)) {
                atc.PassSteps("Count : " + count);
            } else {
                atc.InfoSteps("Obtained Count : " + obtainedCount + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public int responseMissedSLA(String resXpath, String assigneeStatus) {
        Date date = new Date();
        String date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String day1 = tokens[2];
        String month = tokens[1];
        String year = tokens[5];
        String day;
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date prevdate = cal.getTime();
        String date2 = String.valueOf(prevdate);
        String tokens1[] = date2.split(" ");
        String prevday1 = tokens1[2];
        String prevmonth = tokens1[1];
        String prevyear = tokens1[5];
        String prevday;
        if (Integer.parseInt(day1) < 10) {
            day = day1.replaceAll("0", "");
        } else {
            day = day1;
        }
        if (Integer.parseInt(prevday1) < 10) {
            prevday = prevday1.replaceAll("0", "");
        } else {
            prevday = prevday1;
        }
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        try {
            atc.InfoSteps("Click on Advanced Search");
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        try {
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 10);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitFor(2);
        atc.InfoSteps("If Date field is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
        Click(findTaskPageobject.btnExpandDate);
        TestUtility.scrollTo(findTaskPageobject.aside, driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on resoponse to");
        Click(findTaskPageobject.responseDueTo);
        selectDate(prevyear, prevmonth, prevday);
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
        Click(findTaskPageobject.btnCollapseDate);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on Advanced Searchclose");
            Click(findTaskPageobject.btnAdvancedSearchClose);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearchClose);
        }
        int gettotalMissedSlaCountTillyesterday = getTasksCountfromFindTasks();

        Input(findTaskPageobject.search, "Unassigned");
        tu.waitFor(15);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 30);

        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.InfoSteps("Currently no record available");
        }
        int gettUnassignedMissedSlaCountTillyesterday = getTasksCountfromFindTasks();
        int getAssignedCountTillYesterday = gettotalMissedSlaCountTillyesterday - gettUnassignedMissedSlaCountTillyesterday;
        selectResponseDueDates(day, month, year, day, month, year);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.PassSteps("No record are available currently");
        }
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(10);
        int rows = getTasksCountfromFindTasks();
        int gettotalTodayCount = 0;
        for (int i = 1; i <= rows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (getSlaTimes(resdate)) {
                    gettotalTodayCount++;
                }
            } catch (Exception e) {

            }
            tu.waitFor(2);
        }
        System.out.println("Total  Count  Today:" + gettotalTodayCount);
        Input(findTaskPageobject.search, "Unassigned");
        tu.waitFor(15);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 30);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 30);
        } catch (Exception e) {
        }
        int unassignedrows = getTasksCountfromFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        int gettUnassignedMissedSlaCountToday = 0;
        for (int i = 1; i <= unassignedrows && i <= 100; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (getSlaTimes(resdate)) {
                    gettUnassignedMissedSlaCountToday++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }
        int getTodayAssignedCount = gettotalTodayCount - gettUnassignedMissedSlaCountToday;
        System.out.println("Unassigned Count Today:" + gettUnassignedMissedSlaCountToday);
        int totalassignedCount = getAssignedCountTillYesterday + getTodayAssignedCount;
        System.out.println("Assigned Count  Yesterday:" + getAssignedCountTillYesterday);
        int totalUnassignedCount = gettUnassignedMissedSlaCountTillyesterday + gettUnassignedMissedSlaCountToday;
        int missedSla = 0;
        switch (assigneeStatus) {
            case "Assigned":
                missedSla = totalassignedCount;
                break;
            case "Unassigned":
                missedSla = totalUnassignedCount;
                break;
            default:
                break;
        }
        return missedSla;
    }

    public int responseSLAs(String resXpath, String tillEOD, int hours1, int hrs2, String assigneeStatus) throws ParseException {
        Date date = new Date();
        date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String day1 = tokens[2];
        String month = tokens[1];
        String year = tokens[5];
        String day;
        Calendar c1 = Calendar.getInstance();
        c1.setTime(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        System.out.println("1:" + date1);
        cal.add(Calendar.HOUR_OF_DAY, hours1);
        Date otherdate = cal.getTime();
        date2 = String.valueOf(otherdate);
        String tokens1[] = date2.split(" ");
        Calendar c2 = Calendar.getInstance();
        c2.setTime(otherdate);
        System.out.println("2:" + date2);
        int sundays = 0;
        int saturday = 0;
        while (!c1.after(c2)) {
            if (c1.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                saturday++;
            }
            c1.add(Calendar.DATE, 1);
        }
        hours1 = saturday * 48;
        c2.add(Calendar.HOUR_OF_DAY, hours1);
        Date otherdate2 = c2.getTime();
        d2 = String.valueOf(otherdate2);
        System.out.println("other date:" + otherdate);
        System.out.println("other date2:" + d2);
        String tokens2[] = d2.split(" ");
        String otherday2 = tokens2[2];
        String othermonth2 = tokens2[1];
        String otheryear2 = tokens2[5];
        String od2;
        System.out.println(otherdate2);
        System.out.println("Saturday Count = " + saturday);
        System.out.println("Sunday Count = " + sundays);
        c2.add(Calendar.HOUR_OF_DAY, hrs2);
        Calendar c3 = Calendar.getInstance();
        c3.setTime(otherdate2);
        c3.add(Calendar.HOUR_OF_DAY, hrs2);
        int saturday2 = 0;
        while (!c2.after(c3)) {
            if (c2.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                saturday2++;
            }
            c2.add(Calendar.DATE, 1);
        }
        hrs2 = saturday2 * 48;
        c3.add(Calendar.HOUR_OF_DAY, hrs2);
        Date nextdate = c3.getTime();
        nd = String.valueOf(nextdate);
        System.out.println("next date:" + nextdate);
        String tokens3[] = nd.split(" ");
        String next = tokens3[2];
        String nextmonth = tokens3[1];
        String nextyear = tokens3[5];
        String nd2;
        if (Integer.parseInt(day1) < 10) {
            day = day1.replaceAll("0", "");
        } else {
            day = day1;
        }
        if (Integer.parseInt(otherday2) < 10) {
            od2 = otherday2.replaceAll("0", "");
        } else {
            od2 = otherday2;
        }
        if (Integer.parseInt(next) < 10) {
            nd2 = next.replaceAll("0", "");
        } else {
            nd2 = next;
        }
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        selectResponseDueDates(od2, othermonth2, otheryear2, nd2, nextmonth, nextyear);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 20);
        int rows = getTasksCountfromFindTasks();
        int gettotalCount = 0;
        int getUnassignedSlaCount = 0;
        for (int i = 1; i <= rows; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (validateDateTimeRangeForSLA(otherdate2, nextdate, resdate)) {
                    gettotalCount++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }
        System.out.println(gettotalCount);
        Input(findTaskPageobject.search, "Unassigned");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        try {
            tu.waitUntilVisible(findTaskPageobject.textPriority, 20);
            WebElement unassigned = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody//tr[1]//*[contains(text(),'Unassigned')])"));
            tu.waitUntilVisible(unassigned, 30);
        } catch (Exception e) {
            isDisplayed(findTaskPageobject.textNoRecord);
            atc.InfoSteps("Currently no record available");
        }
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(15);
        int unassignedrows = getTasksCountfromFindTasks();
        for (int i = 1; i <= unassignedrows; i++) {
            WebElement resDate = getDriver().findElement(By.xpath(resXpath + "[" + i + "]"));
            String resdate = resDate.getText();
            try {
                if (validateDateTimeRangeForSLA(otherdate2, nextdate, resdate)) {
                    getUnassignedSlaCount++;
                }
            } catch (Exception e) {
            }
            tu.waitFor(2);
        }

        int getAssignedCount = gettotalCount - getUnassignedSlaCount;
        System.out.println("Unassigned Count:" + getUnassignedSlaCount);
        int totalassignedCount = getAssignedCount;
        System.out.println("Assigned Count :" + totalassignedCount);
        int totalUnassignedCount = getUnassignedSlaCount;
        int sla = 0;
        switch (assigneeStatus) {
            case "Assigned":
                sla = totalassignedCount;
                break;
            case "Unassigned":
                sla = totalUnassignedCount;
                break;
            default:
                break;
        }
        return sla;
    }

    public boolean approachingResponseSLATasksAssignedFunctionality() {
        try {
            navigateToWGDashboard();
            TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
            Click(dashboardPageobject.btnResponseTasksAssigned);
            for (int j = 1; j <= 9; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + j + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                String slaType = ele.getText();
                slaType = slaType.substring(0, slaType.indexOf("(") - 1);
                System.out.println(slaType);
                atc.InfoSteps("SLA :" + slaType + " and Count:" + slaCount);
                if (slaCount != 0 && slaCount < 100) {
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 20);
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    leadCount = wgs.size();
                    for (int i = 1; i <= wgs.size(); i++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                        String wg1 = wg.getText();
                        String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                        TestUtility.setPropertyFileData("wg" + i, wg2);
                    }
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    resstatusCount = stats.size();
                    for (int i = 1; i <= stats.size(); i++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                        TestUtility.setPropertyFileData("status" + i, s.getText());
                    }
                    String xpath = "(//table[@id='TaskPicker']//tbody//td[15])";
                    testSearchResponseDueDatesInFindTasksScreen(xpath, slaType, "Assigned", String.valueOf(slaCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
                    Click(dashboardPageobject.btnResponseTasksAssigned);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Response SLA Tasks Assigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
/*
    public boolean approachingResponseSLATasksAssignedDataValidation() {
        try {
            navigateToWGDashboard();
            TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
            atc.InfoSteps("Click on Task Assigned");
            Click(dashboardPageobject.btnResponseTasksAssigned);
            int tasksList = 9;
            for (int i = 1; i <= tasksList; i++) {
                WebElement sla = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + i + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(sla.getText(), "(", ")"));
                String slaType = sla.getText();
                atc.InfoSteps("sla:" + slaType + " and Count:" + slaCount);
                if (slaCount > 0) {
                    String getSLA = slaType.substring(0, slaType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("ResponseSla", getSLA);
                    Click(sla);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaCount))) {
                        atc.PassSteps("Count is same for sla:" + slaType + " count :" + slaCount);
                    } else {
                        Assert.fail("Count is different for " + slaType);
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    atc.InfoSteps("Click on Unassigned Tab");
                    Click(dashboardPageobject.btnResponseTasksAssigned);
                    tu.waitFor(2);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on Approaching Response SLA Tasks Assigned Portlet is not correct. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/
public boolean approachingResponseSLATasksAssignedDataValidation() {
    try {
        atc.InfoSteps("Starting Approaching Response SLA Tasks Assigned Data Validation");

        atc.InfoSteps("Navigating to Workgroup Dashboard");
        navigateToWGDashboard();

        atc.InfoSteps("Scrolling to Approaching Response SLA Portlet");
        WebElement portlet = dashboardPageobject.listApproachingResponseSLA;
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", portlet);

        atc.InfoSteps("Clicking on 'Tasks Assigned' tab using JavaScript to avoid footer overlay");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksAssigned);

        //  Finding the element before passing it to waitUntilVisible
        atc.InfoSteps("Waiting for the Tasks Assigned container to be visible");
        WebElement tabContainer = getDriver().findElement(By.xpath("//div[@id='restab_1']"));
        tu.waitUntilVisible(tabContainer, 20);

        int tasksList = 9;
        for (int i = 1; i <= tasksList; i++) {
            atc.InfoSteps("Locating SLA link at index: " + i);
            WebElement sla = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + i + "]"));

            String slaType = sla.getText();
            int slaCount = Integer.parseInt(atc.getRequiredsubstring(slaType, "(", ")"));
            atc.InfoSteps("Processing SLA Type: " + slaType + " | Expected Count: " + slaCount);

            if (slaCount > 0) {
                String getSLA = slaType.substring(0, slaType.indexOf("(") - 1);
                atc.InfoSteps("Setting Property File Data for 'ResponseSla': " + getSLA);
                TestUtility.setPropertyFileData("ResponseSla", getSLA);

                atc.InfoSteps("Clicking on SLA link: " + slaType);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sla);

                atc.InfoSteps("Waiting for Task Table to display counts");
                tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);

                String actualCountText = findTaskPageobject.taskCounts.getText();
                atc.InfoSteps("Actual Count displayed in Task Table: " + actualCountText);

                if (actualCountText.contains(String.valueOf(slaCount))) {
                    atc.PassSteps("Validation Success: Count matches for " + slaType + " (Count: " + slaCount + ")");
                } else {
                    atc.FailSteps("Validation Failed: Count mismatch for " + slaType + ". Expected: " + slaCount + ", but found: " + actualCountText);
                    Assert.fail("Count is different for " + slaType);
                }

                atc.InfoSteps("Refreshing browser to return to Dashboard");
                getDriver().navigate().refresh();

                atc.InfoSteps("Waiting for Dashboard to reload and scrolling to My Tasks");
                tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dashboardPageobject.lnkMyTasks);

                atc.InfoSteps("Returning to 'Tasks Assigned' tab");
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksAssigned);
                tu.waitFor(2);
            } else {
                atc.InfoSteps("Skipping SLA: " + slaType + " because count is 0");
            }
        }
        atc.PassSteps("Completed data validation for all Approaching Response SLA tasks");
        return true;

    } catch (Exception ex) {
        atc.FailSteps("Error during Approaching Response SLA validation. Exception: " + ex.getMessage());
        Assert.fail("Test failed due to exception: " + ex.getMessage());
        return false;
    }
}



    public boolean approachingResponseSLATaskUnAssignedContents() {
        try {
            navigateToWGDashboard();
            TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
            elementDisplay(dashboardPageobject.listApproachingResponseSLA, "Approaching Response SLA dashboard ");
            elementDisplay(dashboardPageobject.btnResponseTasksAssigned, "Approaching Response SLA Tasks Assigned");
            elementDisplay(dashboardPageobject.btnResponseTasksUnAssigned, "Approaching Response SLA Tasks UnAssigned");
            atc.InfoSteps("Click on Tasks Unassigned");
            Click(dashboardPageobject.btnResponseTasksUnAssigned);
            tu.waitFor(2);
            for (int i = 1; i <= 9; i++) {//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + i + "]"
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='restab_2']//div[contains(@class,'progressrow')])[" + i + "]"));
                String el = ele.getText();
                String getName = el.substring(0, el.indexOf("(") - 1);
                elementDisplay(ele, getName);
            }
            elementDisplay(dashboardPageobject.textResponseTotalOutstandingTasksUnAssigned, "Total Response SLA Unassigned Tasks ");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Approaching Response SLA Un assigned contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean approachingResponseSLATasksUnassignedFunctionality() {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("Click on btn Response task unassigned");
            Click(dashboardPageobject.btnResponseTasksUnAssigned);
            atc.InfoSteps("Working fine 1");
            for (int j = 1; j <= 9; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + j + "]"));
                String fullText = ele.getText().trim();
                // Fix: Check if text is empty or doesn't contain '(' to prevent the end -1 error
                if (fullText.isEmpty() || !fullText.contains("(")) {
                    atc.InfoSteps("Skipping index " + j + " as it contains no SLA data.");
                    continue;
                }
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(fullText, "(", ")"));
                String slaType = fullText.substring(0, fullText.indexOf("(") - 1).trim();
              *//*  int slaCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                String slaType = ele.getText();*//*
                slaType = slaType.substring(0, slaType.indexOf("(") - 1);
                System.out.println(slaType);
                atc.InfoSteps("SLA :" + slaType + " and Count:" + slaCount);
                if (slaCount > 0 && slaCount < 100) {
                    atc.InfoSteps("Click on SLA Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    leadCount = wgs.size();
                    for (int i = 1; i <= wgs.size(); i++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                        String wg1 = wg.getText();
                        String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                        TestUtility.setPropertyFileData("wg" + i, wg2);
                    }

                    atc.InfoSteps("Working fine 2");
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    resstatusCount = stats.size();
                    for (int i = 1; i <= stats.size(); i++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                        TestUtility.setPropertyFileData("status" + i, s.getText());
                    }
                    atc.InfoSteps("Working fine 3");
                    String xpath = "(//table[@id='TaskPicker']//tbody//td[15])";
                    testSearchResponseDueDatesInFindTasksScreen(xpath, slaType, "Unassigned", String.valueOf(slaCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    atc.InfoSteps("Click on Unassigned Tab");
                    Click(dashboardPageobject.btnResponseTasksUnAssigned);
                    tu.waitFor(2);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Response SLA Tasks UnAssigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean approachingResponseSLATasksUnassignedFunctionality() {
        try {
            atc.InfoSteps("Starting Approaching Response SLA Tasks Unassigned Functionality Validation");

            atc.InfoSteps("Navigating to Workgroup Dashboard");
            navigateToWGDashboard();

            atc.InfoSteps("Scrolling to Approaching Resolution SLA Portlet");
            WebElement portlet = dashboardPageobject.listApproachingResponseSLA;
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", portlet);
            tu.waitFor(1);

            atc.InfoSteps("Clicking on 'Tasks Unassigned' tab using JavaScript to avoid footer overlay");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksUnAssigned);

            atc.InfoSteps("Waiting for the Unassigned Tasks container (restab_2) to be visible");
            // FIX: Replaced restab_1 with restab_2 as Unassigned content usually switches the ID
            tu.waitFor(2); // Short stabilization wait after JS click
            WebElement tabContainer = getDriver().findElement(By.xpath("//div[@id='restab_2' or contains(@class, 'active')]"));
            tu.waitUntilVisible(tabContainer, 20);

            atc.InfoSteps("Beginning iteration through SLA categories");
            for (int j = 1; j <= 9; j++) {
                atc.InfoSteps("Locating SLA link at index: " + j);
                // FIX: XPath updated to target the active tab (restab_2)
                WebElement ele = getDriver().findElement(By.xpath("(//div[@id='restab_2']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + j + "]"));
                String fullText = ele.getText().trim();

                if (fullText.isEmpty() || !fullText.contains("(")) {
                    atc.InfoSteps("Skipping index " + j + " as it contains no valid SLA data or count.");
                    continue;
                }

                int slaCount = Integer.parseInt(atc.getRequiredsubstring(fullText, "(", ")"));
                String slaType = fullText.substring(0, fullText.indexOf("(") - 1).trim();
                atc.InfoSteps("Processing SLA: " + slaType + " | Expected Count: " + slaCount);

                if (slaCount > 0 && slaCount < 100) {
                    atc.InfoSteps("Clicking on SLA Link for: " + slaType);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ele);

                    atc.InfoSteps("Waiting for Find Tasks screen to load");
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);

                    atc.InfoSteps("Capturing Workgroup information");
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    for (int i = 1; i <= wgs.size(); i++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                        String wgText = wg.getText();
                        if(wgText.contains("-")) {
                            String wgValue = wgText.substring(0, wgText.indexOf("-") - 1).trim();
                            TestUtility.setPropertyFileData("wg" + i, wgValue);
                        }
                    }

                    atc.InfoSteps("Capturing Status information");
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (int i = 1; i <= stats.size(); i++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                        TestUtility.setPropertyFileData("status" + i, s.getText().trim());
                    }

                    atc.InfoSteps("Validating Due Dates in Find Tasks Screen");
                    String tableXpath = "(//table[@id='TaskPicker']//tbody//td[15])";
                    testSearchResponseDueDatesInFindTasksScreen(tableXpath, slaType, "Unassigned", String.valueOf(slaCount));

                    atc.InfoSteps("Refreshing page to return to Dashboard view");
                    getDriver().navigate().refresh();

                    atc.InfoSteps("Re-locating Dashboard elements after refresh");
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dashboardPageobject.lnkMyTasks);

                    atc.InfoSteps("Returning to 'Tasks Unassigned' tab");
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksUnAssigned);
                    tu.waitFor(2);
                } else {
                    atc.InfoSteps("SLA count (" + slaCount + ") is outside validation range (1-99). Skipping.");
                }
            }
            atc.PassSteps("Successfully validated functionality for Approaching Response SLA Tasks Unassigned Portlet");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to complete validation. Exception: " + ex.getMessage());
            Assert.fail("Validation failed. Exception: " + ex.getMessage());
            return false;
        }
    }
  /*  public boolean approachingResponseSLATasksUnassignedDataValidation() {
        try {
            navigateToWGDashboard();
            TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
            atc.InfoSteps("Click on Task UnAssigned");
            Click(dashboardPageobject.btnResponseTasksUnAssigned);
          *//*  // Fix: Use a dynamic list instead of hardcoding '9' to avoid index errors
            List<WebElement> slaElements = getDriver().findElements(By.xpath("//div[@id='restab_1']//div[contains(@class,'progressrow')]//a"));
            int tasksList = 9;
            for (int i = 1; i <= tasksList; i++) {
                WebElement sla = getDriver().findElement(By.xpath("(//div[@id='restab_1']//div[contains(@class,'col-sm-7')]/div/div/div/div[contains(@class,'progressrow')]//a)[" + i + "]"));
                int slaCount = Integer.parseInt(atc.getRequiredsubstring(sla.getText(), "(", ")"));
                String slaType = sla.getText();
                atc.InfoSteps("sla:" + slaType + " and Count:" + slaCount);
                if (slaCount > 0 *//**//*&& slaCount < 100*//**//*) {
                    String getSLA = slaType.substring(0, slaType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("ResponseSla", getSLA);

                   Click(sla);*//*

            // Fix: Use a dynamic list instead of hardcoding '9' to avoid index errors
            List<WebElement> slaElements = getDriver().findElements(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'Approaching Response SLA')]]//div[contains(@class,'active')]//div[contains(@class,'progressrow')]//a"));

            for (WebElement sla : slaElements) {
                String slaType = sla.getText().trim();

                // Fix: Prevent Exception by checking if text is empty or missing '('
                if (slaType.isEmpty() || !slaType.contains("(")) {
                    continue;
                }

                int slaCount = Integer.parseInt(atc.getRequiredsubstring(slaType, "(", ")"));
                atc.InfoSteps("sla:" + slaType + " and Count:" + slaCount);

                if (slaCount > 0) {
                    // Fix: Safely get the SLA name (e.g., "5 hours to SLA")
                    int openBracketIndex = slaType.indexOf("(");
                    String getSLA = slaType.substring(0, openBracketIndex).trim();

                    TestUtility.setPropertyFileData("ResponseSla", getSLA);
                    Click(sla);


                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaCount))) {
                        atc.PassSteps("Count is same for sla" + slaType + " count :" + slaCount);
                    } else {
                        Assert.fail("Count is different for " + slaType + " Count obtained in Find Tasks screen:" + findTaskPageobject.taskCounts.getText());
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                    navigateToWGDashboard();
                    TestUtility.scrollTo(dashboardPageobject.listApproachingResponseSLA, driver);
                    atc.InfoSteps("Click on Task UnAssigned");
                    Click(dashboardPageobject.btnResponseTasksUnAssigned);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on Approaching Response SLA Tasks UnAssigned Portlet is not correct. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean approachingResponseSLATasksUnassignedDataValidation() {
        try {
            atc.InfoSteps("Starting Approaching Response SLA Tasks Unassigned Data Validation");

            atc.InfoSteps("Navigating to Workgroup Dashboard");
            navigateToWGDashboard();

            atc.InfoSteps("Scrolling Portlet to center to avoid footer interception");
            WebElement portlet = dashboardPageobject.listApproachingResponseSLA;
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", portlet);
            tu.waitFor(1);

            atc.InfoSteps("Clicking on 'Tasks Unassigned' tab using JavaScript");
            // FIX: Using JavaScript click to bypass the footer interception at point (1402, 987)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksUnAssigned);

            atc.InfoSteps("Fetching dynamic list of SLA elements");
            List<WebElement> slaElements = getDriver().findElements(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'Approaching Response SLA')]]//div[contains(@class,'active')]//div[contains(@class,'progressrow')]//a"));

            atc.InfoSteps("Found " + slaElements.size() + " SLA categories to validate");

            for (int i = 0; i < slaElements.size(); i++) {
                // Re-find elements after each navigation/refresh to avoid StaleElementReferenceException
                List<WebElement> currentSlas = getDriver().findElements(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'Approaching Response SLA')]]//div[contains(@class,'active')]//div[contains(@class,'progressrow')]//a"));
                WebElement sla = currentSlas.get(i);

                String slaType = sla.getText().trim();

                if (slaType.isEmpty() || !slaType.contains("(")) {
                    atc.InfoSteps("Skipping empty or invalid SLA element at index " + i);
                    continue;
                }

                int slaCount = Integer.parseInt(atc.getRequiredsubstring(slaType, "(", ")"));
                atc.InfoSteps("Validating SLA: " + slaType + " | Expected Count: " + slaCount);

                if (slaCount > 0) {
                    int openBracketIndex = slaType.indexOf("(");
                    String getSLA = slaType.substring(0, openBracketIndex).trim();

                    atc.InfoSteps("Setting Property Data for ResponseSla: " + getSLA);
                    TestUtility.setPropertyFileData("ResponseSla", getSLA);

                    atc.InfoSteps("Clicking on SLA link: " + slaType);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sla);

                    atc.InfoSteps("Waiting for Find Tasks screen to load");
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);

                    String actualCountText = findTaskPageobject.taskCounts.getText();
                    atc.InfoSteps("Actual Count found: " + actualCountText);

                    if (actualCountText.contains(String.valueOf(slaCount))) {
                        atc.PassSteps("Count matched for SLA: " + slaType);
                    } else {
                        atc.FailSteps("Count mismatch! Expected: " + slaCount + " | Found: " + actualCountText);
                        Assert.fail("Count mismatch for " + slaType);
                    }

                    atc.InfoSteps("Refreshing browser and returning to Dashboard");
                    getDriver().navigate().refresh();

                    atc.InfoSteps("Waiting for Dashboard to reload");
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);

                    atc.InfoSteps("Navigating back to Workgroup Dashboard Portlet");
                    navigateToWGDashboard();

                    atc.InfoSteps("Re-scrolling to Portlet center");
                    WebElement refreshedPortlet = dashboardPageobject.listApproachingResponseSLA;
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", refreshedPortlet);

                    atc.InfoSteps("Re-clicking 'Tasks Unassigned' tab");
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardPageobject.btnResponseTasksUnAssigned);
                    tu.waitFor(2);
                } else {
                    atc.InfoSteps("Skipping " + slaType + " as count is 0");
                }
            }
            atc.PassSteps("Successfully validated all data for Approaching Response SLA Tasks Unassigned Portlet");
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Validation failed for Unassigned Portlet. Exception: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace());
            return false;
        }
    }

    public boolean approachingSLATasksCollapseButtonValidation() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listApproachingResolutionSLA, "Approaching SLA dashboard");
            atc.InfoSteps("Validate Collapse Icon");
            isDisplayed(dashboardPageobject.btnCollapseApproachingResolutionSLA);
            elementDisplay(dashboardPageobject.btnCollapseApproachingResolutionSLA, "Approaching Resolution SLA Collapse Icon");
            try {
                clickOnIcon(dashboardPageobject.btnCollapseApproachingResolutionSLA);
            } catch (Exception e) {
            }
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of Approaching SLA Portlet is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean resourceWiseTaskStatsContents(String workgroup) {
        try {
            navigateToWorkGroupLeadDashboard();
           // Click(dashboardPageobject.btnResolutionTasksAssigned);
            TestUtility.scrollTo(dashboardPageobject.todayTab, driver);
            TestUtility.ScrollToTop();
            tu.waitFor(1);
            elementDisplay(dashboardPageobject.selectWorkgroup, "Workgroup List");
            elementDisplay(dashboardPageobject.todayTab, "Today tab");
            elementDisplay(dashboardPageobject.last7daystab, "Last 7 days tab");
            elementDisplay(dashboardPageobject.allTab, "All tab");
            atc.InfoSteps("Select Workgroup");
            //Click(dashboardPageobject.selectWorkgroup);
            clickOnJS(dashboardPageobject.selectWorkgroup);
            WebElement wg = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container') and contains(@class,'show')]//label[normalize-space()='EU GDPR']/input"));
            Click(wg);
            tu.waitFor(10);
            tu.waitUntilClickable(dashboardPageobject.todayTab, 30);
            Click(dashboardPageobject.todayTab);
            TestUtility.scrollTo(dashboardPageobject.todayTab, driver);
            elementDisplay(dashboardPageobject.usersOnTotalTab, "Assignees List");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Resource Wise Task stats contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public void selectSpecificWorkgroup(String workgroupName) {
        // 1. Click the dropdown trigger first
        WebElement dropdownBtn = driver.findElement(By.xpath("//select[@id='ddlResourcePortletWorkGroup']/following-sibling::div/button"));
        clickOnJS(dropdownBtn);

        // 2. Select the specific label
        String xpath = "//select[@id='ddlResourcePortletWorkGroup']/following-sibling::div//label[contains(.,'" + workgroupName + "')]";
        WebElement targetWg = driver.findElement(By.xpath(xpath));

        TestUtility.scrollTo(targetWg, driver);
        Click(targetWg);
    }

    public boolean resourceWiseTaskStatsContents(String workgroup) {
        try {
            navigateToWorkGroupLeadDashboard();

            tu.waitUntilVisible(dashboardPageobject.headingResourceWiseTaskStats, 30);
            TestUtility.scrollTo(dashboardPageobject.selectWorkgroup, driver);
            tu.waitFor(2);

            tu.waitUntilVisible(dashboardPageobject.selectWorkgroup, 20);
            elementDisplay(dashboardPageobject.selectWorkgroup, "Workgroup List");
            elementDisplay(dashboardPageobject.todayTab, "Today tab");
            elementDisplay(dashboardPageobject.last7daystab, "Last 7 days tab");
            elementDisplay(dashboardPageobject.allTab, "All tab");

            atc.InfoSteps("Selecting Workgroup: " + workgroup);
            selectSpecificWorkgroup(workgroup);

            // --- FIX: SCROLL BACK TO TOP OF PORTLET ---
            // After selection, the page might be scrolled down. Let's pull it back up.
            atc.InfoSteps("Scrolling back to Resource Stats tabs");
            TestUtility.scrollTo(dashboardPageobject.headingResourceWiseTaskStats, driver);
            tu.waitFor(1);
            // ------------------------------------------

            tu.waitFor(2); // Reduced from 5 to keep it lean
            tu.waitUntilClickable(dashboardPageobject.todayTab, 30);

            Click(dashboardPageobject.todayTab);
            elementDisplay(dashboardPageobject.usersOnTotalTab, "Assignees List");

            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Resource Wise Task stats contents. Exception : " + ex.getMessage());
            log.error("Resource Wise Stats Error: " + ex.getMessage());
            Assert.fail(ex.getMessage() + "\n" + ex.getStackTrace() + "\n");
            return false;
        }
    }

    public boolean resourceWiseTaskStatsTodayContents(String workgroup) {
        try {
            resourceWiseTaskStatsContents(workgroup);
            TestUtility.scrollTo(dashboardPageobject.todayTab, driver);
            atc.InfoSteps("Click on Today tab");
            Click(dashboardPageobject.todayTab);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.tasksOnTodayTab, "Tasks on today tab");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Resource Wise Task stats-Today contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean resourceWiseTaskStatsLast7DaysContents(String workgroup) {
        try {
            resourceWiseTaskStatsContents(workgroup);
            TestUtility.scrollTo(dashboardPageobject.todayTab, driver);
            atc.InfoSteps("Click on Last 7 days tab");
            Click(dashboardPageobject.last7daystab);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.tasksOnLast7daysTab, "Tasks on last 7 days tab");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Resource Wise Task stats-Last 7 days contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean resourceWiseTaskStatsAllContents(String workgroup) {
        try {
            resourceWiseTaskStatsContents(workgroup);
            TestUtility.scrollTo(dashboardPageobject.todayTab, driver);
            atc.InfoSteps("Click on all tab");
            Click(dashboardPageobject.allTab);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.tasksOnAlltab, "Total outstanding Tasks on all tab");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying Resource Wise Task stats-All contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean resourceWiseTaskStatsTaskStateContents(String workgroup) {
        try {
            resourceWiseTaskStatsContents(workgroup);
            elementDisplay(dashboardPageobject.headingOpen, "Open Task state");
            elementDisplay(dashboardPageobject.headingInProgress, "In Progress Task state");
            elementDisplay(dashboardPageobject.headingWaitingonClient, "Waiting on Client Task state");
            elementDisplay(dashboardPageobject.headingResolved, "Resolved Task state");
            elementDisplay(dashboardPageobject.headingClosed, "Closed Task state");
            elementDisplay(dashboardPageobject.headingReopened, "Reopened Task state");
            elementDisplay(dashboardPageobject.headingOnHold, "On Hold Task state");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying task states of Resource Wise Task stats portlet. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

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

    public boolean testSearchTodayTasksInFindTasksScreen(String count, String assignee, String status) {
        try {
            Date date = new Date();
            String date1 = String.valueOf(date);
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
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.advancedSearch();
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
            atc.InfoSteps("Select status");
            Click(findTaskPageobject.dropdownStatus);
            WebElement selectStatus = getDriver().findElement(By.xpath("(//select[@id='ddlStatus']/./..//label[contains(text(),'" + status + "')])[1]"));
            Click(selectStatus);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(3);
            atc.InfoSteps("If Build Filter is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Select a workgroup");
            Click(findTaskPageobject.dropdownWorkgroup);
            TestUtility.scrollTo(findTaskPageobject.dropdownWorkgroup, driver);
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("wg" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.createdFrom, 30);
            atc.InfoSteps("Click on created from");
            Click(findTaskPageobject.createdFrom);
            selectDate(year, month, day);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            tu.waitFor(8);
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            atc.InfoSteps("Based on Search input " + assignee + " and " + status + " the following are the details");
            for (WebElement row : taskTable) {
                if (!row.getText().contains(assignee)) {
                    Assert.fail("Check the assignee");
                }
            }
            for (int i = 1; i <= taskTable.size(); i++) {
                WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                TestUtility.setPropertyFileData("OutstandingTaskBasedOnStatus:" + TestUtility.getPropertyFileData("OutstandingListStatus") + i, task.getText());
            }
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count :" + count);
            } else {
                atc.FailSteps("Obtained count:" + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void taskValidationTodayTab(String workgroup) {
        atc.InfoSteps("Click on Today tab");
        Click(dashboardPageobject.todayTab);
        tu.waitFor(2);
        String s1 = dashboardPageobject.tasksOnTodayTab.getText();
        atc.InfoSteps(s1);
        s1 = s1.substring(s1.indexOf(":") + 1, s1.length());
        s1 = s1.replaceAll(" ", "");
        if (s1.equalsIgnoreCase("0")) {
            atc.InfoSteps("No tasks are created today");
        } else {
            int sample = 0;
            for (int i = 1; i <= dashboardPageobject.tasksListOnTodayTab.size(); i++) {
                if (sample < 2) {
                    WebElement el = getDriver().findElement(By.xpath("(//div[contains(@id,'Today')]/./..//tbody/tr/td/a)[" + i + "]"));
                    String c1 = el.getText();
                    if (!(c1.equalsIgnoreCase("0"))) {
                        TestUtility.scrollTo(el, driver);
                        Click(el);
                        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                        try {
                            List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                            leadCount = wgs.size();
                            for (int j = 1; j <= wgs.size(); j++) {
                                WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + j + "]"));
                                String wg1 = wg.getText();
                                String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                                TestUtility.setPropertyFileData("wg" + j, wg2);
                            }
                        } catch (Exception e) {
                            atc.InfoSteps("No workgroup filter");
                        }
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                        TestUtility.setPropertyFileData("GetAssignee", dashboardPageobject.getAssignee.getText());
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])"));
                        TestUtility.setPropertyFileData("GetStatus", s.getText());
                        testSearchTodayTasksInFindTasksScreen(c1, TestUtility.getPropertyFileData("GetAssignee"), TestUtility.getPropertyFileData("GetStatus"));
                        sample++;
                        resourceWiseTaskStatsContents(workgroup);
                        Click(dashboardPageobject.todayTab);
                    }
                }
            }
            sample = 0;
        }
    }

    public boolean testSearchLast7daysTasksInFindTasksScreen(String count, String assignee, String status) {
        try {
            Date date = new Date();
            String date1 = String.valueOf(date);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.add(Calendar.DAY_OF_MONTH, -7);
            Date prevdate = cal.getTime();
            String date2 = String.valueOf(prevdate);
            String tokens1[] = date2.split(" ");
            String prevday1 = tokens1[2];
            String prevmonth = tokens1[1];
            String prevyear = tokens1[5];
            String prevday;
            if (Integer.parseInt(day1) < 10) {
                day = day1.replaceAll("0", "");
            } else {
                day = day1;
            }
            if (Integer.parseInt(prevday1) < 10) {
                prevday = prevday1.replaceAll("0", "");
            } else {
                prevday = prevday1;
            }
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.advancedSearch();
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
            atc.InfoSteps("Select status");
            Click(findTaskPageobject.dropdownStatus);
            WebElement selectStatus = getDriver().findElement(By.xpath("(//select[@id='ddlStatus']/./..//label[contains(text(),'" + status + "')])[1]"));
            Click(selectStatus);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            atc.InfoSteps("If Build Filter is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Select a workgroup");
            Click(findTaskPageobject.dropdownWorkgroup);
            TestUtility.scrollTo(findTaskPageobject.dropdownWorkgroup, driver);
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("wg" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.createdFrom, 30);
            atc.InfoSteps("Click on created from");
            Click(findTaskPageobject.createdFrom);
            selectDate(prevyear, prevmonth, prevday);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on created to");
            Click(findTaskPageobject.createdTo);
            selectDate(year, month, day);
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(5);
            tu.waitFor(8);
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            atc.InfoSteps("Based on Search input " + assignee + " and " + status + " the following are the details");
            for (WebElement row : taskTable) {
                if (!row.getText().contains(assignee)) {
                    Assert.fail("Check the assignee");
                }
            }
            for (int i = 1; i <= taskTable.size(); i++) {
                WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                TestUtility.setPropertyFileData("OutstandingTaskBasedOnStatus:" + TestUtility.getPropertyFileData("OutstandingListStatus") + i, task.getText());
            }
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count :" + count);
            } else {
                atc.FailSteps("Obtained count:" + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void taskValidationLast7DaysTab(String workgroup) {
        atc.InfoSteps("Click on last 7 days tab");
        Click(dashboardPageobject.last7daystab);
        tu.waitFor(2);
        String s1 = dashboardPageobject.tasksOnLast7daysTab.getText();
        atc.InfoSteps(s1);
        s1 = s1.substring(s1.indexOf(":") + 1, s1.length());
        s1 = s1.replaceAll(" ", "");
        atc.InfoSteps(s1);
        if (s1.equalsIgnoreCase("0")) {
            atc.InfoSteps("No tasks are created in last 7 days");
        } else {
            int sample = 0;
            for (int i = 1; i <= dashboardPageobject.tasksListOnLast7daysTab.size(); i++) {
                if (sample < 2) {
                    WebElement el = getDriver().findElement(By.xpath("(//div[contains(@id,'LastSevenDays')]/./..//tbody/tr/td/a)[" + i + "]"));
                    String c1 = el.getText();
                    if (!(c1.equalsIgnoreCase("0"))) {
                        TestUtility.scrollTo(el, driver);
                        Click(el);
                        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                        try {
                            List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                            leadCount = wgs.size();
                            for (int j = 1; j <= wgs.size(); j++) {
                                WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + j + "]"));
                                String wg1 = wg.getText();
                                String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                                TestUtility.setPropertyFileData("wg" + j, wg2);
                            }
                        } catch (Exception e) {
                            atc.InfoSteps("No workgroup filter");
                        }
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                        TestUtility.setPropertyFileData("GetAssignee", dashboardPageobject.getAssignee.getText());
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])"));
                        TestUtility.setPropertyFileData("GetStatus", s.getText());
                        testSearchLast7daysTasksInFindTasksScreen(c1, TestUtility.getPropertyFileData("GetAssignee"), TestUtility.getPropertyFileData("GetStatus"));
                        sample++;
                        resourceWiseTaskStatsContents(workgroup);
                        Click(dashboardPageobject.last7daystab);
                    }
                }
            }
            sample = 0;
        }
    }

    public void taskValidationAllTab(String workgroup) {
        atc.InfoSteps("Click on All tab");
        Click(dashboardPageobject.allTab);
        tu.waitFor(2);
        String s1 = dashboardPageobject.tasksOnAlltab.getText();
        atc.InfoSteps(s1);
        s1 = s1.substring(s1.indexOf(":") + 1, s1.length());
        s1 = s1.replaceAll(" ", "");
        if (s1.equalsIgnoreCase("0")) {
            atc.InfoSteps("No tasks are created");
        } else {
            int sample = 0;
            for (int i = 1; i <= dashboardPageobject.tasksListOnAlltab.size(); i++) {
                if (sample < 2) {
                    WebElement el = getDriver().findElement(By.xpath("(//div[@id='tab_10']/./././/tbody/tr/td/a)[" + i + "]"));
                    String c1 = el.getText();
                    if (!(c1.equalsIgnoreCase("0"))) {
                        TestUtility.scrollTo(el, driver);
                        Click(el);
                        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                        try {
                            List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                            leadCount = wgs.size();
                            for (int j = 1; j <= wgs.size(); j++) {
                                WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + j + "]"));
                                String wg1 = wg.getText();
                                String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                                TestUtility.setPropertyFileData("wg" + j, wg2);
                            }
                        } catch (Exception e) {
                            atc.InfoSteps("No workgroup filter");
                        }
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                        TestUtility.setPropertyFileData("GetAssignee", dashboardPageobject.getAssignee.getText());
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])"));
                        TestUtility.setPropertyFileData("GetStatus", s.getText());
                        testSearchInFindTasksScreen(c1, TestUtility.getPropertyFileData("GetAssignee"), TestUtility.getPropertyFileData("GetStatus"));
                        sample++;
                        resourceWiseTaskStatsContents(workgroup);
                        Click(dashboardPageobject.allTab);
                    }
                }
            }
            sample = 0;
        }
    }

    public boolean resourceWiseTaskStatsFunctionality(String workgroup) {
        try {
            resourceWiseTaskStatsContents(workgroup);
            taskValidationTodayTab(workgroup);
            taskValidationLast7DaysTab(workgroup);
            taskValidationAllTab(workgroup);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error in displaying task states of Resource Wise Task stats portlet. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean resourceWiseTaskStatsCollapseButtonValidation() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listResourceWiseTasks, "Resource wise Task Stats dashboard");
            atc.InfoSteps("Validate Collapse Icon");
            isDisplayed(dashboardPageobject.btnCollapseResourceWiseTasks);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.btnCollapseResourceWiseTasks, "Resource wise Task Stats Collapse Icon");
            try {
                clickOnIcon(dashboardPageobject.btnCollapseResourceWiseTasks);
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of Resource wise Task Stats Portlet is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean ageingContents() {
        try {
            navigateToWorkGroupLeadDashboard();
            for (WebElement el : dashboardPageobject.ageingLinks) {
                elementDisplay(el, el.getText());
            }
            for (WebElement el : dashboardPageobject.ageingLinkCount) {
                elementDisplay(el, el.getText());
            }
            for (WebElement el : dashboardPageobject.ageingLinkPercent) {
                elementDisplay(el, el.getText());
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The contents of ageing Portlet are not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean ageingStatusCheck() {
        try {
            ageingContents();
            int list = dashboardPageobject.ageingLinks.size();
            for (int i = 1; i <= list; i++) {
                WebElement el = getDriver().findElement(By.xpath("(//span[@class='info-box-text']/a)[" + i + "]"));
                String ageing = el.getText();
                WebElement c = getDriver().findElement(By.xpath("(//span[@class='info-box-number'])[" + i + "]"));
                String count = c.getText();
                if (!(count.equalsIgnoreCase("0"))) {
                    Click(el);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (WebElement ele : stats) {
                        if (ele.getText().contains("Closed")) {
                            Assert.fail("Closed status is found in ageing section" + ageing);
                        }
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }

            return true;
        } catch (Exception ex) {
            atc.FailSteps("The ageing portlet contains closed tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean ageingFunctionality() {
        try {
            ageingContents();
            int list = dashboardPageobject.ageingLinks.size();
            for (int i = 1; i <= list; i++) {
                WebElement el = getDriver().findElement(By.xpath("(//span[@class='info-box-text']/a)[" + i + "]"));
                String link = el.getText();
                WebElement c = getDriver().findElement(By.xpath("(//span[@class='info-box-number'])[" + i + "]"));
                TestUtility.scrollTo(c, driver);
                System.out.println(c.getText());
                String linkCount = c.getText();
                if (!(linkCount.equalsIgnoreCase("0"))) {
                    Click(el);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
                    TestUtility.scrollTo(findTaskPageobject.taskCounts, driver);
                    System.out.println(findTaskPageobject.taskCounts.getText());
                    if (findTaskPageobject.taskCounts.getText().contains(linkCount)) {
                        atc.PassSteps("Count is matched for: " + link + " and count:" + linkCount);
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The count is not matched with find tasks screen. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean ageingCollapseButtonValidation() {
        try {
            navigateToWGDashboard();
            elementDisplay(dashboardPageobject.listAgeing, "Ageing dashboard");
            atc.InfoSteps("Validate Collapse Icon");
            isDisplayed(dashboardPageobject.btnCollapseAgeing);
            tu.waitFor(2);
            elementDisplay(dashboardPageobject.btnCollapseAgeing, "Ageing Collapse Icon");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of Ageing Portlet is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean contentsOfWGPortletForConsultant(String workgroup) {
        try {
            List<WebElement> wgLinks = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//div[contains(@class,'pad-btm')]//a"));
            for (WebElement el : wgLinks) {
                String name = el.getText();
                name = name.substring(0, name.indexOf("("));
                elementDisplay(el, name);
            }
            if (wgLinks.size() != 12) {
                Assert.fail("Check the Tasks count section");
            }
           /* List<WebElement> wgRecentLinks = getDriver().findElements(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//legend[text()='Recent']/./..//a"));

            for (WebElement el : wgRecentLinks) {
                String name = el.getText();
                elementDisplay(el, name);
            }
            if (wgRecentLinks.size() != 1) {
                Assert.fail("Check the recent section");
            }*/
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The contents of Workgroup Portlet on Dashboard for Consultant is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteWorkgroupPortletInConsultant(String msg) {
        try {
            ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
            mp.navigateToConsultantPortlet();
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));

                for (WebElement del : deleteIcon) {
                    atc.InfoSteps("Click on delete");
                    Click(del);
                    tu.waitFor(4);
                    tu.handlingAlert(msg);
                    tu.waitFor(5);
                }
            } catch (Exception e) {
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteWorkgroupPortletInWGLead(String msg) {
        try {
            ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
            mp.navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));

                for (WebElement del : deleteIcon) {
                    Click(del);
                    tu.waitFor(4);
                    tu.handlingAlert(msg);
                    tu.waitFor(2);
                    mp.navigateToManagePortlet();
                    atc.InfoSteps("Click on Work group lead portlet");
                    Click(dashboardPageobject.lnkManageWLPortlet);
                }
            } catch (Exception e) {
            }
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean contentsOfWGPortletForWorkgroupLead(String workgroup) {
        try {
            List<WebElement> wgLinks = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//div[@class='pad-btm']//a"));
            for (WebElement el : wgLinks) {
                String name = el.getText();
                name = name.substring(0, name.indexOf("("));
                elementDisplay(el, name);
            }
            if (wgLinks.size() != 12) {
                Assert.fail("Check the Tasks count section");
            }
           /* List<WebElement> wgRecentLinks = getDriver().findElements(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//legend[text()='Recent']/./..//a"));
            WebElement pieChart = getDriver().findElement(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]"));
            elementDisplay(pieChart, "Pie chart");
            for (WebElement el : wgRecentLinks) {
                String name = el.getText();
                elementDisplay(el, name);
            }
            if (wgRecentLinks.size() != 7) {
                Assert.fail("Check the recent section");
            }*/
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The contents of Workgroup Portlet on Dashboard for Consultant is not displayed. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchForWGPortletInFindTasksScreen(String count) {
        try {
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.advancedSearch();
            tu.waitFor(2);
            atc.InfoSteps("If Build Filter is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.waitFor(3);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            atc.InfoSteps("Select a workgroup");
            Click(findTaskPageobject.dropdownWorkgroup);
            TestUtility.scrollTo(findTaskPageobject.dropdownWorkgroup, driver);
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("WG" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(3);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(3);
            atc.InfoSteps("Select status");
            TestUtility.scrollTo(findTaskPageobject.dropdownStatus, driver);
            Click(findTaskPageobject.dropdownStatus);
            for (int i = 1; i <= resstatusCount; i++) {
                WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + TestUtility.getPropertyFileData("WGStatus" + i) + "')])[1]"));
                TestUtility.scrollTo(selectStatus, driver);
                Click(selectStatus);
            }
            Click(findTaskPageobject.dropdownStatus);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            if (TestUtility.getPropertyFileData("wgStatus").contains("Unassigned")) {
                Input(findTaskPageobject.search, "Unassigned");
            }
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count : " + count);
            } else {
                atc.FailSteps("Obtained Count : " + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by workgroup and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletFunctionality(String workgroup) {
        try {
            navigateToWorkGroupLeadDashboard();
            List<WebElement> wgLinks = getDriver().findElements(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//div[@class='pad-btm']//a"));
            int tasksList = wgLinks.size();
            int linkCount = 0;
            for (int i = 1; i <= tasksList; i++) {
                WebElement status = getDriver().findElement(By.xpath("(//h3[contains(text(),'" + workgroup + "')]/./../..//div[@class='pad-btm']//a)[" + i + "]"));
                int statusCount = Integer.parseInt(atc.getRequiredsubstring(status.getText(), "(", ")"));
                String statusType = status.getText();
                atc.InfoSteps("Status:" + statusType + " and Count:" + statusCount);
                if (statusCount != 0 && statusCount < 500 && linkCount < 4) {
                    String getStatus = statusType.substring(0, statusType.indexOf("(") - 1);
                    TestUtility.setPropertyFileData("wgStatus", getStatus);
                    atc.InfoSteps("Click on Link");
                    Click(status);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                    leadCount = wgs.size();
                    for (int j = 1; j <= wgs.size(); j++) {
                        WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + j + "]"));
                        String wg1 = wg.getText();
                        String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                        TestUtility.setPropertyFileData("WG" + j, wg2);
                    }
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    resstatusCount = stats.size();
                    for (int j = 1; j <= stats.size(); j++) {
                        WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + j + "]"));
                        TestUtility.setPropertyFileData("WGStatus" + j, s.getText());
                    }
                    testSearchForWGPortletInFindTasksScreen(String.valueOf(statusCount));
                    navigateToWorkGroupLeadDashboard();
                }
                linkCount++;
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required tasks in wg portlet for wg lead. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletAllTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
             Click(EUGDPRfilter);
            WebElement allTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='All Tasks']"));
            atc.InfoSteps("Click on All Tasks");
            Click(allTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
            if (wg.getText().contains(workgroup)) {
                atc.PassSteps("All tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletRecentlyCreatedTasksFunctionality(String workgroup) {
        try {

            navigateToWGDashboard();
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
            Click(EUGDPRfilter);
            WebElement createdTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='Recently Created']"));
            atc.InfoSteps("Click on Recently Created  Tasks");
            Click(createdTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Created  tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement created = getDriver().findElement(By.id("CreatedFromf"));
            if (!isDisplayed(created)) {
                Assert.fail("Check the created dates filter");
            }
            atc.InfoSteps(created.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Created tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletRecentlyUpdatedTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
            Click(EUGDPRfilter);

            WebElement updatedTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='Recently Updated']"));
            atc.InfoSteps("Click on Recently Updated  Tasks");
            Click(updatedTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Updated tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement updated = getDriver().findElement(By.id("UpdatedFromf"));
            if (!isDisplayed(updated)) {
                Assert.fail("Check the updated dates filter");
            }
            atc.InfoSteps(updated.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Updated tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletRecentlyResolvedTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
            Click(EUGDPRfilter);
            WebElement recentTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='Recently Resolved']"));
            atc.InfoSteps("Click on Recently Resolved  Tasks");
            Click(recentTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Resolved tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
                WebElement status = getDriver().findElement(By.id("ddlStatusf"));
                if (status.getText().contains("Resolved")) {
                    atc.PassSteps("Recently Resolved tasks belonging to the corresponding status to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement resolved = getDriver().findElement(By.id("ddlStatusf"));
            if (!isDisplayed(resolved)) {
                Assert.fail("Check the updated dates filter");
            }
            atc.InfoSteps(resolved.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Resolved tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletCreatedByMeTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
            Click(EUGDPRfilter);
            WebElement createdByMeTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='Created by me']"));
            atc.InfoSteps("Click on Created By Me  Tasks");
            Click(createdByMeTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Created By Me tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Created By Me tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletAssignedtomeTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("filter icon");
            WebElement EUGDPRfilter= getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Filter']//i[contains(@class,'fa-filter')]"));
            Click(EUGDPRfilter);
            WebElement assignedtoMeTask = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card')]//a[normalize-space()='Assigned to me']"));
            atc.InfoSteps("Click on Assigned to me Tasks");
            Click(assignedtoMeTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("ddlTaskWorkGroupIDf"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Assigned to me tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            try {
                tu.waitUntilVisible(findTaskPageobject.textPriority, 30);

                tu.waitFor(5);
                int rows = findTaskPageobject.taskIDlist.size();
                System.out.println(rows);
                for (int i = 1; i <= rows; i++) {
                    WebElement task = getDriver().findElement(By.xpath("//tr[" + i + "]//td[@class=' Task']/a"));
                    atc.InfoSteps("Task ID :" + task.getText());
                    WebElement assigneeName = getDriver().findElement(By.xpath("//tr[" + i + "]//td[11]/span[text()='" + TestUtility.getPropertyFileData("Username") + "']"));
                    String assignee = assigneeName.getText();
                    if (!(assignee.equalsIgnoreCase(TestUtility.getPropertyFileData("Username")))) {
                        Assert.fail(task.getText() + " is not assigned to " + TestUtility.getPropertyFileData("Username"));
                    }
                }
                atc.InfoSteps("User :" + TestUtility.getPropertyFileData("Username"));
                atc.PassSteps("Task ID's assigned to " + TestUtility.getPropertyFileData("Username") + " are displayed in Assigned to me section");
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.PassSteps("No record are available currently");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Assigned to me tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletPieChartContentsAndFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement totalTasks = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//p[contains(@class,'text-bold') and contains(.,'Total Outstanding Tasks')]"));
            elementDisplay(totalTasks, "Total Outstanding task count");
            atc.InfoSteps(totalTasks.getText());
            List<WebElement> pieChartColors = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]/./..//*[@fill]"));
            int colorslist = pieChartColors.size();
            int color = 0;
            for (int i = 1; i < colorslist; i++) {
                WebElement e1 = getDriver().findElement(By.xpath("(//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]/./..//*[@fill])[" + i + "]"));
                String t1 = e1.getAttribute("fill");
                if (!(t1.equalsIgnoreCase("none"))) {
                    color++;
                }
            }
            atc.InfoSteps("No. of paths displayed:" + color);
            atc.PassSteps(" Priority wise color coded tasks distribution across the circumference of the pie chart is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the pie chart contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletCollapseButtonONWGLeadDashboard(String workgroup) {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("Validate Collapse Icon");
            WebElement collapse = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@data-widget='collapse']//i"));
            elementDisplay(collapse, "Collapse Icon");
            Click(collapse);
            tu.waitFor(5);
            WebElement expand = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@data-widget='collapse']//i[contains(@class,'fa-plus')]"));
            Click(expand);
            tu.waitFor(3);
            atc.PassSteps("User is able to click on collapse and expand icons");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of workgroup Portlet in workgroup lead dashboard is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean workgroupPortletCollapseButtonOnConsultantDashboard(String workgroup) {
        try {
            navigateToConsultantDashboard();
            atc.InfoSteps("Validate Collapse Icon");
            //WebElement collapse = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//i[contains(@class,'fa-minus')]"));
            WebElement collapse = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@data-widget='collapse']//i"));
            elementDisplay(collapse, "Collapse Icon");
            Click(collapse);
            tu.waitFor(5);
            WebElement expand = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@data-widget='collapse']//i[contains(@class,'fa-plus')]"));
            Click(expand);
            tu.waitFor(3);
            atc.PassSteps("User is able to click on collapse and expand icons");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of workgroup Portlet in consultant is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }





    public boolean editWorkgroupPortletOnWGLeadDashboard(String workgroup, String editWG) {
        try {
            navigateToWGDashboard();
            WebElement edit = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@title='Edit Portlet']//i"));
            atc.InfoSteps("Click on Edit Icon");
            try {
                clickOnIcon(edit);
                tu.waitFor(5);
                System.out.println("click 1");
            } catch (Exception e) {
                try {
                    clickOnIcon(edit);
                    tu.waitFor(7);
                    System.out.println("click 2");
                } catch (Exception ec) {
                    try {
                        clickOnIcon(edit);
                        System.out.println("click 3");
                    } catch (Exception ex) {

                    }
                }
            }

            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
            atc.PassSteps("User is able to edit the workgroup");
            if (!(editWG.equalsIgnoreCase(workgroup))) {
                atc.InfoSteps("Select workgroup");
                Click(managePortletPageobject.selectWorkgroup);
                WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'" + editWG + "')]"));
                atc.PassSteps("Dropdown is displayed with only those workgroups with which logged in User is mapped as workgroup lead");
                Click(wg);
                tu.waitFor(2);
                atc.InfoSteps("Click on Update");
                Click(managePortletPageobject.btnUpdateWG);
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
                mp.verifyPortletOnDashboard2(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to edit the workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editWorkgroupPortletOnConsultantDashboard(String workgroup, String editWG) {
        try {
            navigateToConsultantDashboard();
            WebElement edit = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Edit Portlet']"));
            atc.InfoSteps("Click on Edit Icon");
            Click(edit);
            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
            atc.PassSteps("User is able to edit the workgroup");
            if (!(editWG.equalsIgnoreCase(workgroup))) {
                atc.InfoSteps("Select workgroup");
                Click(managePortletPageobject.selectWorkgroup);
                WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'" + editWG + "')]"));
                atc.PassSteps("Dropdown is displayed with only those workgroups with which logged in User is mapped as workgroup lead");
                Click(wg);
                tu.waitFor(2);
                atc.InfoSteps("Click on Update");
                Click(managePortletPageobject.btnUpdateWG);
                tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
                ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
                mp.verifyConsultantPortletOnDashboard(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the workgroup portlet in consultant");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteWorkgroupPortletOnWGLeadDashboard(String workgroup, String msgDelete, String msgConfirmDelete) {
        try {
            navigateToWGDashboard();
            WebElement delete = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@title='Delete Portlet']"));
            atc.InfoSteps("Click on Delete Icon");
            Click(delete);
           // tu.handlingAlert(msgDelete);
            tu.handlingAlert(msgConfirmDelete);
            try {
                WebElement wg = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
                isDisplayed(wg);
            } catch (Exception ex) {
                atc.PassSteps("Workgroup deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to delete the workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteWorkgroupPortletOnConsultantDashboard(String workgroup, String msgDelete, String msgConfirmDelete) {
        try {
            navigateToConsultantDashboard();
            WebElement delete = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/ancestor::div[contains(@class,'card-header')]//button[@title='Delete Portlet']"));
            atc.InfoSteps("Click on Delete Icon");
            Click(delete);
          //  tu.handlingAlert(msgDelete);
            tu.handlingAlert(msgConfirmDelete);
            try {
                WebElement wg = getDriver().findElement(By.xpath("//h5[contains(@class,'mb-0') and contains(text(),'" + workgroup + "')]"));
                isDisplayed(wg);
            } catch (Exception ex) {
                atc.PassSteps("Workgroup deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the workgroup portlet in consultant");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }

    }

    public void clickFilterIconForWorkgroup(String workgroup) {
        // 1. Anchored XPath to isolate the specific card and its filter button
        By filterIconPath = By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@title='Filter']//i");

        try {
            atc.InfoSteps("Attempting to click Filter Icon for: " + workgroup);

            // 2. Locate the element dynamically to avoid stale references
            WebElement filter = getDriver().findElement(filterIconPath);
            Click(filter);


            atc.PassSteps("Filter menu is now displayed for workgroup: " + workgroup);

        } catch (Exception e) {
            atc.FailSteps("Could not find or click Filter icon for: " + workgroup + ". Exception: " + e.getMessage());
            Assert.fail("Filter icon interaction failed: " + e.getMessage());
        }
    }

    public boolean contentsOfCustomPortletForWorkgroupLead(String workgroup, String slaStatus, String hours, String age, String additionalParam) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Workgroup");
            WebElement totalOutstandingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
            WebElement inProgressTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'In Progress')]"));
            WebElement onHoldTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'On Hold')]"));
            WebElement openTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Open')]"));
            WebElement reOpenTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Reopen')]"));
            WebElement closedTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Closed')]"));
            WebElement resolvedTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Resolved')]"));
            WebElement waitingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Waiting on Client')]"));
            WebElement pieChart = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]"));
            WebElement textTotalOutstandingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//p[contains(text(),'Total Outstanding Tasks :')]"));

            try {
                WebElement slamissed = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'SLA Missed')]"));
                elementDisplay(slamissed, "SLA Missed Link");
            } catch (Exception e) {

            }
            try {
                WebElement slamet = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'SLA Met')]"));
                elementDisplay(slamet, "SLA Met Link");
            } catch (Exception e) {
            }
            elementDisplay(totalOutstandingTasks, "Total Outstanding Tasks Link");
            elementDisplay(closedTasks, "Closed Link");
            elementDisplay(inProgressTasks, "In Progress Link");
            elementDisplay(onHoldTasks, "On Hold Link");
            elementDisplay(openTasks, "Open Link");
            elementDisplay(reOpenTasks, "Reopen Link");
            elementDisplay(resolvedTasks, "Resolved Link");
            elementDisplay(waitingTasks, "Waiting on client Link");
            elementDisplay(pieChart, "Pie chart");
            clickFilterIconForWorkgroup(workgroup);
            tu.waitFor(2);
            WebElement additional = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Recently Replied')]"));

            elementDisplay(additional, "Recent section");
            clickFilterIconForWorkgroup(workgroup);
            tu.waitFor(2);

            String getTaskCount = textTotalOutstandingTasks.getText();
            atc.InfoSteps(getTaskCount);

            if (!(hours.equalsIgnoreCase("Select all"))) {
                WebElement hrs = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + hours + "')]"));
                elementDisplay(hrs, "SLA Hours");
            } else {
                List<WebElement> slahours = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'to SLA')]"));

                for (WebElement el : slahours) {
                    atc.InfoSteps(el.getText());
                }
            }
            if (!(age.equalsIgnoreCase("Select all"))) {
                WebElement ticketage = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + age + "')]"));
                elementDisplay(ticketage, "Ageing based stats");
            } else {
                List<WebElement> ageing = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Days')]"));
                for (WebElement el : ageing) {
                    atc.InfoSteps(el.getText());
                }
            }

            return true;
        } catch (Exception ex) {
            atc.FailSteps("The contents of Custom portlet on Dashboard for Workgroup Lead are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static int prioritycount;

    public boolean testSearchCustomTasksInFindTasksScreen(String count) {
        try {
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.navigateToFindTasks();
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitFor(5);
            atc.InfoSteps("Click on created by dropdown");
            Click(findTaskPageobject.btnAssignee);
            tu.waitUntilVisible(findTaskPageobject.textAssigneeSearch, 30);
            atc.InfoSteps("Enter Assignee");
            Input(findTaskPageobject.textAssigneeSearch, TestUtility.getPropertyFileData("Username"));
            atc.PassSteps("Assignee Users List has been displayed");
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']//tr//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + "')]"));
            Click(user);
            tu.waitFor(3);
            Click(findTaskPageobject.dropdownStatus);
            for (int i = 1; i <= resstatusCount; i++) {
                WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + TestUtility.getPropertyFileData("status" + i) + "')])[1]"));
                Click(selectStatus);
            }
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitFor(3);
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(2);
            tu.waitFor(3);
            TestUtility.scrollTo(findTaskPageobject.dropdownPriority, driver);
            tu.waitFor(2);
            atc.InfoSteps("Select priority");
            Click(findTaskPageobject.dropdownPriority);
            for (int i = 1; i <= prioritycount; i++) {
                WebElement selectPriority = getDriver().findElement(By.xpath("(//label[contains(text(),'" + TestUtility.getPropertyFileData("priority" + i) + "')])[1]"));
                Click(selectPriority);
            }
            tu.waitFor(3);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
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
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("wg" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
            if (findTaskPageobject.taskCounts.getText().contains(count)) {
                atc.PassSteps("Count : " + count);
            } else {
                atc.FailSteps("Obtained Count : " + findTaskPageobject.taskCounts.getText() + " Required Count:" + count);
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletForWorkgroupLeadFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            List<WebElement> links = getDriver().findElements(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//div[@class='pad-btm']/div[@class='progressrow']//a"));
            int linkssize = links.size();
            for (int j = 1; j <= linkssize; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//h3[contains(text(),'" + workgroup + "')]/./../..//div[@class='pad-btm']/div[@class='progressrow']//a)[" + j + "]"));
                int taskCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                atc.InfoSteps("Type: " + ele.getText());
                if (taskCount != 0) {
                    atc.InfoSteps("Click on Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    try {
                        List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                        leadCount = wgs.size();
                        for (int i = 1; i <= wgs.size(); i++) {
                            WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + i + "]"));
                            String wg1 = wg.getText();
                            String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                            TestUtility.setPropertyFileData("wg" + i, wg2);
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No workgroup filter");
                    }
                    try {
                        List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                        resstatusCount = stats.size();
                        for (int i = 1; i <= stats.size(); i++) {
                            WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlStatusf'])[" + i + "]"));
                            TestUtility.setPropertyFileData("status" + i, s.getText());
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No status filter");
                    }
                    try {
                        List<WebElement> priorities = getDriver().findElements(By.xpath("//a[@id='ddlPriorityf']"));
                        prioritycount = priorities.size();
                        for (int i = 1; i <= priorities.size(); i++) {
                            WebElement s = getDriver().findElement(By.xpath("(//a[@id='ddlPriorityf'])[" + i + "]"));
                            TestUtility.setPropertyFileData("priority" + i, s.getText());
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No priorities filter");
                    }
                    testSearchCustomTasksInFindTasksScreen(String.valueOf(taskCount));
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Resolution SLA Tasks Assigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean totalOutstandingTasksOncustomPortletForWGLeadFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Custom Workgroup");
            WebElement totalOutstandingtasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
            int taskCount = Integer.parseInt(atc.getRequiredsubstring(totalOutstandingtasks.getText(), "(", ")"));
            atc.InfoSteps("Click on Total Outstanding tasks");
            tu.waitFor(2);
            Click(totalOutstandingtasks);
            if (taskCount != 0) {
                try {
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                } catch (Exception e) {
                }
                try {
                    WebElement inProgressTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'In Progress')]"));
                    WebElement onHoldTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'On Hold')]"));
                    WebElement openTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'Open')]"));
                    WebElement reOpenTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'Reopen')]"));
                    WebElement resolvedTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'Resolved')]"));
                    WebElement waitingTasks = getDriver().findElement(By.xpath("//a[@id='ddlStatusf'][contains(text(),'Waiting on Client')]"));
                    elementDisplay(inProgressTasks, "In Progress Filter");
                    elementDisplay(onHoldTasks, "On Hold Filter");
                    elementDisplay(openTasks, "Open Filter");
                    elementDisplay(reOpenTasks, "Reopen Filter");
                    elementDisplay(resolvedTasks, "Resolved Filter");
                    elementDisplay(waitingTasks, "Waiting on client Filter");
                } catch (Exception e) {
                    Assert.fail("Check the status filter");
                }
                getDriver().navigate().refresh();
                TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                tu.waitFor(5);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task of Approaching Resolution SLA Tasks Assigned Portlet from Find Tasks. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletOnWGLeadDataValidation(String workgroup) {
        try {
            navigateToWGDashboard();
            List<WebElement> links = getDriver().findElements(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//div[contains(@class,'box-body')]//div[not(contains(@class,'collapse'))]//a[not(ancestor::fieldset[contains(@class,'collapse')])]"));
            int linkssize = links.size();
            for (int j = 1; j <= 8; j++) {
                WebElement ele = getDriver().findElement(By.xpath("(//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//div[contains(@class,'box-body')]//div[not(contains(@class,'collapse'))]//a[not(ancestor::fieldset[contains(@class,'collapse')])])[" + j + "]"));
                int taskCount = Integer.parseInt(atc.getRequiredsubstring(ele.getText(), "(", ")"));
                atc.InfoSteps("Type: " + ele.getText());
                String type = ele.getText();
                if (taskCount != 0) {
                    atc.InfoSteps("Click on Link");
                    Click(ele);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
                    for (int i = 1; i <= taskTable.size(); i++) {
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 50);
                        if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(taskCount))) {
                            atc.PassSteps("Count is same for type:" + type);
                        } else {
                            Assert.fail("Count is different for " + taskCount + " Count obtained in Find Tasks screen:" + findTaskPageobject.taskCounts.getText());
                        }
                    }
                    navigateToWGDashboard();
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data displayed on custom portlet on wg lead is not correct. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletRecentlyCreatedTasksFunctionality(String workgroup) {
        try {

            navigateToWGDashboard();
            clickFilterIconForWorkgroup(workgroup);
            WebElement recentlycreatedTask = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//a[contains(.,'Recently Created')]"));
            atc.InfoSteps("Click on Recently Created  Tasks");
            Click(recentlycreatedTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.xpath("//td[contains(@class,'medium-coloumn')]//a[starts-with(normalize-space(),'EGD')]"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Created  tasks belonging to the corresponding workgroup to which the custom portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement created = getDriver().findElement(By.id("CreatedFromf"));
            if (!isDisplayed(created)) {
                Assert.fail("Check the created dates filter");
            }
            atc.InfoSteps(created.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Created tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletRecentlyUpdatedTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            clickFilterIconForWorkgroup(workgroup);
            WebElement updatedTask = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//a[contains(.,'Recently Updated')]"));
            atc.InfoSteps("Click on Recently Updated  Tasks");
            Click(updatedTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.xpath("//td[contains(@class,'medium-coloumn')]//a[starts-with(normalize-space(),'EGD')]"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Updated tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement updated = getDriver().findElement(By.id("UpdatedFromf"));
            if (!isDisplayed(updated)) {
                Assert.fail("Check the updated dates filter");
            }
            atc.InfoSteps(updated.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Updated tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletRecentlyResolvedTasksFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            clickFilterIconForWorkgroup(workgroup);
            WebElement recentresolvedTask = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//a[contains(.,'Recently Resolved')]"));
            atc.InfoSteps("Click on Recently Resolved  Tasks");
            Click(recentresolvedTask);
            tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
            isDisplayed(findTaskPageobject.lnkCreatedByMe);
            atc.PassSteps("User navigated to Find Tasks Screen successfully");
            try {
                WebElement wg = getDriver().findElement(By.id("//td[contains(@class,'medium-coloumn')]//a[starts-with(normalize-space(),'EGD')]"));
                if (wg.getText().contains(workgroup)) {
                    atc.PassSteps("Recently Resolved tasks belonging to the corresponding workgroup to which the portlet belongs are displayed");
                }
                WebElement status = getDriver().findElement(By.id("ddlStatusf"));
                if (status.getText().contains("Resolved")) {
                    atc.PassSteps("Recently Resolved tasks belonging to the corresponding status to which the portlet belongs are displayed");
                }
            } catch (Exception e) {
                isDisplayed(findTaskPageobject.textNoRecord);
                atc.InfoSteps("No records are available currently");
            }
            WebElement updated = getDriver().findElement(By.id("UpdatedFromf"));
            if (!isDisplayed(updated)) {
                Assert.fail("Check the updated dates filter");
            }
            atc.InfoSteps(updated.getText());
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required Recently Resolved tasks by workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletPieChartContentsAndFunctionality(String workgroup) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Custom Workgroup");
            WebElement totalTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//p[contains(text(),'Total Outstanding Tasks :')]"));
            elementDisplay(totalTasks, "Total Outstanding task count");
            atc.InfoSteps(totalTasks.getText());
            List<WebElement> pieChartColors = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]/./..//*[@fill]"));
            int colorslist = pieChartColors.size();
            int color = 0;
            for (int i = 1; i < colorslist; i++) {
                WebElement e1 = getDriver().findElement(By.xpath("(//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]/./..//*[@fill])[" + i + "]"));
                String t1 = e1.getAttribute("fill");
                if (!(t1.equalsIgnoreCase("none"))) {
                    color++;
                }
            }
            atc.InfoSteps("No. of paths displayed:" + color);
            atc.PassSteps(" Priority wise color coded tasks distribution across the circumference of the pie chart is displayed");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the pie chart contents. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectStatusAndWorkgroup() {
        FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
        try {
            tu.waitUntilClickable(dashBoardPageobject.lnkFindTasks, 10);
            extentTest.log(Status.INFO, "Click on Find Tasks");
            Allure.step("Click on Find Tasks");
            log.info("Click on Find Tasks");
            Click(dashBoardPageobject.lnkFindTasks);
            tu.waitFor(5);
            tu.waitUntilClickable(findTaskPageobject.btnAdvancedSearch, 20);
        } catch (Exception e) {
            ftc.navigateToFindTasks();
        }
        atc.InfoSteps("Click on Advanced Search");
        try {
            Click(findTaskPageobject.btnAdvancedSearch);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearch);
        }
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        tu.waitFor(2);
        atc.InfoSteps("select status");
        Click(findTaskPageobject.dropdownStatus);
        for (int i = 1; i <= resstatusCount; i++) {
            WebElement selectStatus = getDriver().findElement(By.xpath("(//label[contains(text(),'" + TestUtility.getPropertyFileData("status" + i) + "')])[1]"));
            TestUtility.scrollTo(selectStatus, driver);
            tu.waitFor(3);
            Click(selectStatus);
        }
        tu.waitFor(3);
       /* try {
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
       // Click(findTaskPageobject.dropdownWorkgroup);
        TestUtility.scrollTo(findTaskPageobject.dropdownWorkgroup, driver);
       // String wgName = TestUtility.getPropertyFileData("wg" + 1);
      //  selectWorkgroupinAdvancedsearch(wgName);
        /*for (int i = 1; i <= leadCount; i++) {
            WebElement selectWG = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(., '" + wgName + "')]/input"));
            TestUtility.scrollTo(selectWG, driver);
            tu.waitFor(3);
            Click(selectWG);
        }*/
        /*// Step 1: Open Workgroup dropdown once
        WebElement wgDropdown = getDriver().findElement(
                By.xpath("//label[normalize-space()='Select Workgroup']/following-sibling::div//button")
        );
        TestUtility.scrollTo(wgDropdown, driver);
        Click(wgDropdown);
        tu.waitFor(2);*/

// Step 2: Select Workgroup(s) dynamically
        for (int i = 1; i <= leadCount; i++) {

            String wgName = TestUtility.getPropertyFileData("wg" + i);

            selectWorkgroupinAdvancedsearch(wgName);

            /*WebElement selectWG = getDriver().findElement(
                    By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(normalize-space(),'" + wgName + "')]//input"));*/

            /*TestUtility.scrollTo(selectWG, driver);
            tu.waitFor(1);

            if (!selectWG.isSelected()) {
                Click(selectWG);
            }*/
        }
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
            atc.InfoSteps("Click on Advanced Search Close");
            Click(findTaskPageobject.btnAdvancedSearchClose);
        } catch (Exception e) {
            Click(findTaskPageobject.btnAdvancedSearchClose);
        }
    }

    public void selectResolutionDueDates(String fDay, String fMonth, String fYear, String tDay, String tMonth, String tYear) {
        FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
        atc.InfoSteps("Click on btn Advancesearch");
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        tu.waitFor(2);
        atc.InfoSteps("If Date field is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
        Click(findTaskPageobject.btnExpandDate);
        TestUtility.scrollTo(findTaskPageobject.aside, driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on resolution from");
        Click(findTaskPageobject.resolutionDueFrom);
        selectDate(fYear, fMonth, fDay);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        atc.InfoSteps("Click on resolution to");
        Click(findTaskPageobject.resolutionDueTo);
        selectDate(tYear, tMonth, tDay);
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
        Click(findTaskPageobject.btnCollapseDate);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        atc.InfoSteps("Click on Advanced Search Close");
        Click(findTaskPageobject.btnAdvancedSearchClose);
    }

    public void selectResponseDueDates(String fDay, String fMonth, String fYear, String tDay, String tMonth, String tYear) {
        FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        tu.waitFor(2);
        atc.InfoSteps("If Date field is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
        Click(findTaskPageobject.btnExpandDate);
        TestUtility.scrollTo(findTaskPageobject.responseDueFrom, driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on response from");
        Click(findTaskPageobject.responseDueFrom);
        selectDate(fYear, fMonth, fDay);
       // Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
      //  Click(findTaskPageobject.btnAdvancedSearch);
        atc.InfoSteps("Click on response to");
        Click(findTaskPageobject.responseDueTo);
        selectDate(tYear, tMonth, tDay);
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
        Click(findTaskPageobject.btnCollapseDate);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        atc.InfoSteps("Click on Advanced Search Close");
        Click(findTaskPageobject.btnAdvancedSearchClose);


    }

    public boolean customPortletSLAbasedstatsFunctionality(String workgroup, String hours) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Custom Workgroup");
            try {
                WebElement slaMissed = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'SLA Missed')]"));
                atc.InfoSteps("SLA Missed Link is displayed with corresponding task count");
                String slaMissedCount = slaMissed.getText();
                atc.InfoSteps(slaMissedCount);
                tu.waitFor(2);
                int missedCount = Integer.parseInt(slaMissedCount.substring(slaMissedCount.indexOf("(") + 1, slaMissedCount.indexOf(")")));
                if (missedCount > 0) {
                    atc.InfoSteps("Click on SLA Missed");
                    tu.waitFor(3);
                    Click(slaMissed);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (WebElement ele : stats) {
                        if (ele.getText().contains("Closed")) {
                            Assert.fail("Closed status is found in sla missed section");
                        }
                    }
                    atc.PassSteps("Closed status is not found in sla missed section");
                    if (!(findTaskPageobject.taskCounts.getText().contains(String.valueOf(missedCount)))) {
                        Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + missedCount);
                    }
                    atc.PassSteps("SLA Missed Count matched for find tasks and dashboard");
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            } catch (Exception e) {
            }
            try {
                WebElement slaMet = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//a[contains(.,'SLA MET')]"));
                atc.InfoSteps("SLA Met Link is displayed with corresponding task count");
                String slaMetCount = slaMet.getText();
                atc.InfoSteps(slaMetCount);
                int MetCount = Integer.parseInt(slaMetCount.substring(slaMetCount.indexOf("(") + 1, slaMetCount.indexOf(")")));
                if (MetCount > 0) {
                    atc.InfoSteps("Click on SLA Met");
                    Click(slaMet);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (WebElement ele : stats) {
                        if (!(ele.getText().contains("Closed"))) {
                            Assert.fail("Closed status is not found in sla Met section");
                        }
                    }
                    atc.PassSteps("Closed status is found in sla Met section");
                    if (!(findTaskPageobject.taskCounts.getText().contains(String.valueOf(MetCount)))) {
                        Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + MetCount);
                    }
                    atc.PassSteps("SLA Met Count matched for find tasks and dashboard");
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            } catch (Exception e) {
            }
            if (!(hours.equalsIgnoreCase("Select all"))) {
                WebElement hrs = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + hours + "')]"));
                elementDisplay(hrs, "SLA Hours");
                String hr = hrs.getText();
                int slaHrCount = Integer.parseInt(hr.substring(hr.indexOf("(") + 1, hr.indexOf(")")));
                if (slaHrCount > 0) {
                    atc.InfoSteps("Click on SLA Hour Link");
                    Click(hrs);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaHrCount))) {
                        atc.PassSteps("Count matched for find tasks and dashboard");
                    } else {
                        Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + slaHrCount);
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            } else {
                List<WebElement> slahours = getDriver().findElements(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'to SLA')]"));
                for (WebElement el : slahours) {
                    atc.InfoSteps(el.getText());
                }
                int slaList = slahours.size();
                for (int i = 1; i <= slaList; i++) {
                    WebElement slahour = getDriver().findElement(By.xpath("(//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'to SLA')])[" + i + "]"));
                    String slaHr = slahour.getText();
                    int slaHrCount = Integer.parseInt(slaHr.substring(slaHr.indexOf("(") + 1, slaHr.indexOf(")")));
                    if (slaHrCount > 0) {
                        atc.InfoSteps("Click on SLA Hour Link");
                        Click(slahour);
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                        if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(slaHrCount))) {
                            atc.PassSteps("Count matched for find tasks and dashboard for " + slaHr);
                        } else {
                            Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + slaHrCount);
                        }
                        getDriver().navigate().refresh();
                        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                        tu.waitFor(5);
                    }
                }
            }
            atc.PassSteps("Multiple SLA buckets containing count of the tasks is displayed based on due dates");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the SLA based stats on custom Portlet correctly. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletAgeingbasedstatsFunctionality(String workgroup, String age) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Custom Workgroup");
            if (!(age.equalsIgnoreCase("Select all"))) {
                WebElement ticketage = getDriver().findElement(By.xpath("//div[@id='23409#1#0#1']//form[.//h5[text()='Ageing Based Stats']]//div[contains(@class,'progressrow')]"));
                elementDisplay(ticketage, "Ageing based stats");
                String ageLink = ticketage.getText();
                int ageCount = Integer.parseInt(ageLink.substring(ageLink.indexOf("(") + 1, ageLink.indexOf(")")));
                if (ageCount > 0) {
                    atc.InfoSteps("Click on Age Link");
                    Click(ticketage);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (WebElement ele : stats) {
                        if (ele.getText().contains("Closed")) {
                            Assert.fail("Closed status is found in ageing section");
                        }
                    }
                    if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(ageCount))) {
                        atc.PassSteps("Count matched for find tasks and dashboard:" + ageLink);
                    } else {
                        Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + ageCount);
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }
            } else {
                List<WebElement> ageing = getDriver().findElements(By.xpath("//div[@id='23409#1#0#1']//form[.//h5[text()='Ageing Based Stats']]//div[contains(@class,'progressrow')]"));
                for (WebElement el : ageing) {
                    atc.InfoSteps(el.getText());
                }
                int ageList = ageing.size();
                for (int i = 1; i <= ageList; i++) {
                    WebElement ageDays = getDriver().findElement(By.xpath("//div[@id='23409#1#0#1']//form[.//h5[text()='Ageing Based Stats']]//div[contains(@class,'progressrow')])[" + i + "]"));
                    String ageLink = ageDays.getText();
                    int ageCount = Integer.parseInt(ageLink.substring(ageLink.indexOf("(") + 1, ageLink.indexOf(")")));
                    if (ageCount > 0) {
                        atc.InfoSteps("Click on Age Link");
                        Click(ageDays);
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                        List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                        for (WebElement ele : stats) {
                            if (ele.getText().contains("Closed")) {
                                Assert.fail("Closed status is found in ageing section");
                            }
                        }
                        if (findTaskPageobject.taskCounts.getText().contains(String.valueOf(ageCount))) {
                            atc.PassSteps("Count matched for find tasks and dashboard for " + ageLink);
                        } else {
                            Assert.fail("Obtained count on find tasks:" + findTaskPageobject.taskCounts.getText() + " Required count:" + ageCount);
                        }
                        getDriver().navigate().refresh();
                        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                        tu.waitFor(5);
                    }
                }
            }
            atc.PassSteps("Ageing buckets are displayed based on the configuration made for the Custom portlet");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the Ageing based stats on custom Portlet correctly. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyCustomPortletAgeingbasedstatsClosedTasks(String workgroup, String age) {
        try {
            navigateToWGDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Custom Workgroup");
            if (!(age.equalsIgnoreCase("Select all"))) {
                WebElement ticketage = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'Cu')]]//form[.//h5[text()='Ageing Based Stats']]//div[contains(@class,'progressrow')]"));//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + age + "')]
                elementDisplay(ticketage, "Ageing based stats");
                String ageLink = ticketage.getText();
                int ageCount = Integer.parseInt(ageLink.substring(ageLink.indexOf("(") + 1, ageLink.indexOf(")")));
                if (ageCount > 0) {
                    atc.InfoSteps("Click on SLA Hour Link");
                    Click(ticketage);
                    tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                    List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                    for (WebElement ele : stats) {
                        if (ele.getText().contains("Closed")) {
                            Assert.fail("Closed status is found in ageing section");
                        }
                    }
                    getDriver().navigate().refresh();
                    TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                    tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                    tu.waitFor(5);
                }

            } else {
                List<WebElement> ageing = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Days')]"));
                for (WebElement el : ageing) {
                    atc.InfoSteps(el.getText());
                }
                int ageList = ageing.size();
                for (int i = 1; i <= ageList; i++) {
                    WebElement ageDays = getDriver().findElement(By.xpath("(//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Days')])[" + i + "]"));
                    String ageLink = ageDays.getText();
                    int ageCount = Integer.parseInt(ageLink.substring(ageLink.indexOf("(") + 1, ageLink.indexOf(")")));
                    if (ageCount > 0) {
                        atc.InfoSteps("Click on Age Link");
                        Click(ageDays);
                        tu.waitUntilVisible(findTaskPageobject.taskCounts, 30);
                        List<WebElement> stats = getDriver().findElements(By.xpath("//a[@id='ddlStatusf']"));
                        for (WebElement ele : stats) {
                            if (ele.getText().contains("Closed")) {
                                Assert.fail("Closed status is found in ageing section");
                            }
                        }
                        getDriver().navigate().refresh();
                        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
                        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
                        tu.waitFor(5);
                    }
                }
            }
            atc.PassSteps("Closed status is not found in ageing section");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the status of the Ageing based stats on custom Portlet correctly. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletCollapseButtonOnWGLeadDashboard(String workgroup) {
        try {
            navigateToWGDashboard();
            atc.InfoSteps("Validate Collapse Icon");
            WebElement collapse = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./..//i[@class='fa fa-angle-down']"));
            elementDisplay(collapse, "Collapse Icon");
            try {
                tu.mousehoverwithElement(collapse);
                Click(collapse);
                tu.waitFor(5);
                WebElement expand = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./..//i[@class='fa fa-angle-left fa-plus']"));
                tu.mousehoverwithElement(expand);
                Click(expand);
                tu.waitFor(3);
                atc.PassSteps("User is able to click on collapse and expand icons of custom Portlet in consultant dashboard");
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of custom Portlet in workgroup lead dashboard is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean contentsOfCustomPortletForConsultant(String workgroup, String slaStatus, String hours, String age, String additionalParam) {
        try {
            navigateToConsultantDashboard();
            WebElement wgHeading = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
            elementDisplay(wgHeading, "Workgroup");
            WebElement totalOutstandingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
            WebElement inProgressTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'In Progress')]"));
            WebElement onHoldTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'On Hold')]"));
            WebElement openTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Open')]"));
            WebElement reOpenTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Reopen')]"));
            WebElement closedTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Closed')]"));
            WebElement resolvedTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Resolved')]"));
            WebElement waitingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Waiting on Client')]"));
            WebElement pieChart = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//div[contains(@id,'demoPie')]"));
            WebElement textTotalOutstandingTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//p[contains(text(),'Total Outstanding Tasks :')]"));

            try {
                WebElement slamissed = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'SLA Missed')]"));
                elementDisplay(slamissed, "SLA Missed Link");
            } catch (Exception e) {

            }
            try {
                WebElement slamet = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'SLA Met')]"));
                elementDisplay(slamet, "SLA Met Link");
            } catch (Exception e) {
            }
            elementDisplay(totalOutstandingTasks, "Total Outstanding Tasks Link");
            elementDisplay(closedTasks, "Closed Link");
            elementDisplay(inProgressTasks, "In Progress Link");
            elementDisplay(onHoldTasks, "On Hold Link");
            elementDisplay(openTasks, "Open Link");
            elementDisplay(reOpenTasks, "Reopen Link");
            elementDisplay(resolvedTasks, "Resolved Link");
            elementDisplay(waitingTasks, "Waiting on client Link");
            elementDisplay(pieChart, "Pie chart");
            String getTaskCount = textTotalOutstandingTasks.getText();
            atc.InfoSteps(getTaskCount);
            clickFilterIconForWorkgroup(workgroup);
            tu.waitFor(2);
            WebElement additional = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + additionalParam + "')]"));
            elementDisplay(additional, "Recent section");
            clickFilterIconForWorkgroup(workgroup);
            tu.waitFor(2);
            if (!(hours.equalsIgnoreCase("Select all"))) {
                WebElement hrs = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + hours + "')]"));
                elementDisplay(hrs, "SLA Hours");
            } else {
                List<WebElement> slahours = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'to SLA')]"));
                for (WebElement el : slahours) {
                    atc.InfoSteps(el.getText());
                }
            }
            if (!(age.equalsIgnoreCase("Select all"))) {
                WebElement ticketage = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'" + age + "')]"));
                elementDisplay(ticketage, "Ageing based stats");
            } else {
                List<WebElement> ageing = getDriver().findElements(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Days')]"));
                for (WebElement el : ageing) {
                    atc.InfoSteps(el.getText());
                }
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The contents of Custom portlet on Dashboard for Consultant are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean customPortletCollapseButtonOnConsultantDashboard(String workgroup) {
        try {
            navigateToConsultantDashboard();
            atc.InfoSteps("Validate Collapse Icon");
            WebElement collapse = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@data-widget='collapse']"));
            try {
                tu.mousehoverwithElement(collapse);
                Click(collapse);
                tu.waitFor(5);
                WebElement expand = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@data-widget='collapse']"));
                tu.mousehoverwithElement(expand);
                Click(expand);
                tu.waitFor(3);
                atc.PassSteps("User is able to click on collapse and expand icons of custom Portlet in consultant dashboard");
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The collapse icon of custom Portlet in consultant dashboard is not working. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editCustomPortletOnWGLeadDashboard(String workgroup, String editWG, String editParam) {
        try {
            navigateToWGDashboard();
            WebElement edit = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./..//i[@class='fa fa-pencil']"));
            atc.InfoSteps("Click on Edit Icon");
            try {
                clickOnIcon(edit);
                System.out.println("click 1");
            } catch (Exception e) {
                clickOnIcon(edit);
            }
            try {
                Click(edit);
                System.out.println("click 2");
            } catch (Exception e) {
                clickOnIcon(edit);
            }
            tu.waitUntilVisible(managePortletPageobject.dropdownWorkgroup, 30);
            atc.PassSteps("User is able to edit the workgroup");
            if (!(editWG.equalsIgnoreCase(workgroup))) {
                tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
                elementDisplay(managePortletPageobject.dropdownWorkgroup, "Custom Workgroup dropdown");
                elementDisplay(managePortletPageobject.dropdownTaskType, "Custom TaskType dropdown");
                elementDisplay(managePortletPageobject.dropdownPriority, "Custom Priority dropdown");
                elementDisplay(managePortletPageobject.dropdownHrsToSLA, "SLA");
                elementDisplay(managePortletPageobject.dropdownTicketAge, "Ticket Ageing");
                atc.InfoSteps("Enter Portlet Caption");
                Input(managePortletPageobject.portletCaption, editWG);
                tu.waitFor(2);
                atc.InfoSteps("Click on Update");
                Click(managePortletPageobject.btnAddCustomWG);
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
                mp.verifyPortletOnDashboard2(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to edit the workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteCustomPortletOnWGLeadDashboard(String workgroup, String msgDelete, String msgConfirmDelete) {
        try {
            tu.waitFor(5);
            WebElement total = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
            WebElement delete = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@title='Delete Portlet']"));
            atc.InfoSteps("Click on Delete Icon");
            try {
                clickOnIcon(delete);
                System.out.println("click 1");
            } catch (Exception e) {
                clickOnIcon(delete);
                try {
                    clickOnIcon(delete);
                    System.out.println("click 2");
                } catch (Exception ex) {
                }
                try {
                    clickOnIcon(delete);
                    System.out.println("click 3");
                } catch (Exception ex) {
                }
                try {
                    clickOnIcon(delete);
                    System.out.println("click 4");
                } catch (Exception ex) {
                }
            }
          //  tu.handlingAlert(msgDelete);
            tu.handlingAlert(msgConfirmDelete);
            try {
                WebElement wg = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
                isDisplayed(wg);
            } catch (Exception ex) {
                atc.PassSteps("Workgroup deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to delete the workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void clickOnIcon(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String scrpt = "arguments[0].click();";
            js.executeScript(scrpt, element);
        } catch (Exception e) {
            System.out.println("Not working11");
        }
    }

    public boolean editCustomPortletOnConsultantDashboard(String workgroup, String editWG, String editParam) {
        try {
            navigateToConsultantDashboard();
            WebElement edit = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./..//i[@class='fa fa-pencil']"));
            atc.InfoSteps("Click on Edit Icon");
            try {
                clickOnIcon(edit);
            } catch (Exception e) {
                clickOnIcon(edit);
            }
            try {
                clickOnIcon(edit);
            } catch (Exception e) {
                clickOnIcon(edit);
            }
            tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
            elementDisplay(managePortletPageobject.dropdownWorkgroup, "Custom Workgroup dropdown");
            elementDisplay(managePortletPageobject.dropdownTaskType, "Custom TaskType dropdown");
            elementDisplay(managePortletPageobject.dropdownPriority, "Custom Priority dropdown");
            elementDisplay(managePortletPageobject.dropdownHrsToSLA, "SLA");
            elementDisplay(managePortletPageobject.dropdownTicketAge, "Ticket Ageing");
            atc.InfoSteps("Enter Portlet Caption");
            Input(managePortletPageobject.portletCaption, editWG);
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(managePortletPageobject.btnAddCustomWG);
            tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
            ManagePortletComponent mp = new ManagePortletComponent(getDriver(), extentTest);
            mp.verifyConsultantPortletOnDashboard(editWG);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to edit the custom portlet on consultant. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteCustomPortletOnConsultantDashboard(String workgroup, String msgDelete, String msgConfirmDelete) {
        try {
            navigateToConsultantDashboard();
            WebElement total = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
            WebElement delete = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@data-widget='collapse']"));
            atc.InfoSteps("Click on Delete Icon");
            try {
                clickOnIcon(delete);
                tu.waitFor(2);
                tu.handlingAlert(msgDelete);
                tu.waitFor(2);
            } catch (Exception e) {
                try {

                    clickOnIcon(delete);
                    tu.waitFor(2);
                    tu.handlingAlert(msgDelete);
                    tu.waitFor(2);
                } catch (Exception ex) {
                }
                try {
                    clickOnIcon(delete);
                    tu.waitFor(2);
                    tu.handlingAlert(msgDelete);
                    tu.waitFor(2);
                } catch (Exception ex) {
                }
            }
           // tu.handlingAlert(msgDelete);
            tu.handlingAlert(msgConfirmDelete);
            try {
                WebElement wg = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
                isDisplayed(wg);
            } catch (Exception ex) {
                atc.PassSteps("Workgroup deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to delete the workgroup. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean last7daysGraphOnConsultantDashboard(String workgroup) {
        try {
            navigateToConsultantDashboard();
            try {
                WebElement el = getDriver().findElement(By.xpath("//h3[contains(text(),'Outstanding Tasks Assigned')]/../..//a[contains(text(),'Total Outstanding Tasks')]"));
                String c1 = el.getText();
                if (!(c1.equalsIgnoreCase("0"))) {
                    TestUtility.scrollTo(el, driver);
                    Click(el);
                    tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
                    try {
                        atc.InfoSteps("Get the workgroups");
                        List<WebElement> wgs = getDriver().findElements(By.id("ddlTaskWorkGroupIDf"));
                        leadCount = wgs.size();
                        for (int j = 1; j <= wgs.size(); j++) {
                            WebElement wg = getDriver().findElement(By.xpath("(//a[@id='ddlTaskWorkGroupIDf'])[" + j + "]"));
                            String wg1 = wg.getText();
                            String wg2 = wg1.substring(0, wg1.indexOf("-") - 1);
                            TestUtility.setPropertyFileData("wg" + j, wg2);
                        }
                    } catch (Exception e) {
                        atc.InfoSteps("No workgroup filter");
                    }
                }
                navigateToConsultantDashboard();
                List<WebElement> pieChartColors = getDriver().findElements(By.xpath("//div[contains(@id,'demo-morris-donut')]/./..//*[@fill]"));
                int colorslist = pieChartColors.size();
                int color = 0;
                for (int i = 1; i < colorslist; i++) {
                    WebElement e1 = getDriver().findElement(By.xpath("(//div[contains(@id,'demo-morris-donut')]/./..//*[@fill])[" + i + "]"));
                    String t1 = e1.getAttribute("fill");
                    if (!(t1.equalsIgnoreCase("none"))) {
                        color++;
                        atc.InfoSteps(t1);
                        int getX = e1.getLocation().getX();
                        System.out.println("X coordinate: " + getX);
                        int getY = e1.getLocation().getY();
                        System.out.println("Y coordinate: " + getY);
                        try {
                            Actions actions = new Actions(getDriver());
                            actions.moveByOffset(getX + 1, getY + 1).click();
                            actions.build().perform();
                        } catch (Exception e) {
                        }
                        try {
                            Actions actions = new Actions(getDriver());
                            actions.moveByOffset(getX, getY).click();
                            actions.build().perform();
                        } catch (Exception e) {
                        }
                        try {
                            e1.click();
                        } catch (Exception e) {
                        }
                        WebElement textStatus = getDriver().findElement(By.xpath("(//div[contains(@id,'demo-morris-donut')]//*[@text-anchor='middle'])[1]"));
                        String statusType = textStatus.getText();
                        if (statusType.contains("Waiting On Client")) {
                            statusType = "Waiting on Client";
                        }
                        TestUtility.setPropertyFileData("Last7daysStatus", statusType);
                        WebElement statusCount = getDriver().findElement(By.xpath("(//div[contains(@id,'demo-morris-donut')]//*[@text-anchor='middle'])[2]"));
                        String countOfStatus = statusCount.getText();
                        TestUtility.setPropertyFileData("Last7daysStatus:" + statusType, countOfStatus);
                        atc.InfoSteps(statusType + ":" + countOfStatus);
                        if (Integer.parseInt(countOfStatus) > 0) {
                            selectFiltersForLast7days(countOfStatus);
                            navigateToConsultantDashboard();
                        }
                    }
                }
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The user is unable to get the last 7 days status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectFiltersForLast7days(String count) {
        try {
            Date date = new Date();
            String date1 = String.valueOf(date);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.add(Calendar.DAY_OF_MONTH, -7);
            Date prevdate = cal.getTime();
            String date2 = String.valueOf(prevdate);
            String tokens1[] = date2.split(" ");
            String prevday1 = tokens1[2];
            String prevmonth = tokens1[1];
            String prevyear = tokens1[5];
            String prevday;
            if (Integer.parseInt(day1) < 10) {
                day = day1.replaceAll("0", "");
            } else {
                day = day1;
            }
            if (Integer.parseInt(prevday1) < 10) {
                prevday = prevday1.replaceAll("0", "");
            } else {
                prevday = prevday1;
            }
            tu.waitFor(3);
            FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
            ftc.advancedSearch();
            atc.InfoSteps("If Build Filter is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Select a workgroup");
            Click(findTaskPageobject.dropdownWorkgroup);
            for (int i = 1; i <= leadCount; i++) {
                WebElement selectWG = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("wg" + i) + "')]"));
                TestUtility.scrollTo(selectWG, driver);
                tu.waitFor(3);
                Click(selectWG);
            }
            tu.waitFor(3);
            Click(findTaskPageobject.dropdownWorkgroup);
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseBuild);
            Click(findTaskPageobject.btnCollapseBuild);
            atc.InfoSteps("If Task Attribute is not expanded, click on expand");
            try {
                Click(findTaskPageobject.btnExpandTaskAttribute);
                tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
            } catch (Exception e) {
                Click(findTaskPageobject.btnExpandTaskAttribute);
            }
            tu.waitFor(5);
            atc.InfoSteps("Click on Assignee dropdown");
            Click(findTaskPageobject.btnAssignee);
            tu.waitUntilVisible(findTaskPageobject.textAssigneeSearch, 30);
            atc.InfoSteps("Enter Assignee");
            Input(findTaskPageobject.textAssigneeSearch, TestUtility.getPropertyFileData("Username"));
            atc.PassSteps("Assignee Users List has been displayed");
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("//table[@id='myModalAssigned']//tr//span[contains(text(),'" + TestUtility.getPropertyFileData("Username") + "')]"));
            Click(user);
            tu.waitFor(3);
            atc.InfoSteps("Select status");
            Click(findTaskPageobject.dropdownStatus);
            WebElement selectStatus = getDriver().findElement(By.xpath("(//select[@id='ddlStatus']/./..//label[contains(text(),'" + TestUtility.getPropertyFileData("Last7daysStatus") + "')])[1]"));
            Click(selectStatus);
            tu.waitFor(3);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
            Click(findTaskPageobject.btnCollapseTaskAttribute);
            tu.waitFor(4);
            atc.InfoSteps("If Date field is not expanded, click on expand");
            TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
            tu.mousehoverwithElement(findTaskPageobject.btnExpandDate);
            Click(findTaskPageobject.btnExpandDate);
            tu.waitUntilVisible(findTaskPageobject.createdFrom, 30);
            atc.InfoSteps("Click on created from");
            Click(findTaskPageobject.createdFrom);
            atc.InfoSteps(prevyear + " " + prevmonth + " " + prevday);
            selectDate(prevyear, prevmonth, prevday);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            atc.InfoSteps("Click on created to");
            Click(findTaskPageobject.createdTo);
            selectDate(year, month, day);
            tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
            Click(findTaskPageobject.btnCollapseDate);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(2);
            Click(findTaskPageobject.btnAdvancedSearch);
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitFor(15);
            tu.waitUntilVisible(findTaskPageobject.taskCounts, 60);
            List<WebElement> taskTable = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            atc.InfoSteps("Based on Search input " + TestUtility.getPropertyFileData("Username") + " and " + TestUtility.getPropertyFileData("Last7daysStatus") + " the following are the details");
            for (WebElement row : taskTable) {
                if (!row.getText().contains(TestUtility.getPropertyFileData("Username"))) {
                    Assert.fail("Check the assignee. Obtained Count:" + findTaskPageobject.taskCounts.getText() + " Required Count :" + count);
                }
            }
            if (!(findTaskPageobject.taskCounts.getText().contains(TestUtility.getPropertyFileData("Last7daysStatus:" + TestUtility.getPropertyFileData("Last7daysStatus"))))) {
                Assert.fail("Count mismatched. Required count:" + TestUtility.getPropertyFileData("Last7daysStatus:" + TestUtility.getPropertyFileData("Last7daysStatus")) + " Obtained Count :" + findTaskPageobject.taskCounts.getText());
            }
            TestUtility.scrollTo(findTaskPageobject.lnkCreatedByMe, driver);
            atc.PassSteps("The respective tasks are displayed under the grid");
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by assigned user and status. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
        }
    }
}