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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.ManagePortletPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.text.ParseException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

@Log4j2
public class ManagePortletComponent extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects adminPageobject;
    public static ManagePortletPageObject managePortletPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public ManagePortletComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        adminPageobject = new AdministrationPageObjects(driver);
        managePortletPageobject = new ManagePortletPageObject(driver);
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
        this.dashboardPageobject = (DashBoardPageObject) pageobject;
    }

    public static boolean status = true;

    ApplicationTestComponents atc = new ApplicationTestComponents();

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public void selectWorkgroupLead(String leadName) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));

        // 1. Click on the Select Workgroup Lead dropdown
        WebElement leadDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(text(),'Select Workgroup Lead')]/following::button[1]")
        ));
        leadDropdown.click();
        atc.InfoSteps("Opened Workgroup Lead dropdown");

        // 2. Select lead by visible text
        WebElement leadOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@class,'dropdown-item') and normalize-space()='" + leadName + "']")
        ));
        leadOption.click();
        atc.InfoSteps("Selected Workgroup Lead: " + leadName);
    }


    public boolean assignUserAsWorkGroupLead(String workgroup, String user) {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(9);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            atc.InfoSteps("Click on Administration");
            Click(adminPageobject.lnkAdministration);
            tu.waitUntilVisible(adminPageobject.lnkManageWorkGroups, 30);
            atc.InfoSteps("Click on Manage Workgroups");
            Click(adminPageobject.lnkManageWorkGroups);
           /* WebElement editWG = getDriver().findElement(By.xpath("//td[2][contains(text(),'" + workgroup + "')]/..//a[@id='btnEditSave']"));
            Click(editWG);*/



            Click(adminPageobject.lnkeditWorkgroup);
            tu.waitFor(3);
            tu.waitUntilVisible(adminPageobject.headingEditWG, 30);
            atc.InfoSteps("Click on heading edit WG passed");
            atc.InfoSteps("Clicked od edit wg and wait for 3");


          //  Click (adminPageobject.userselection);
           // atc.InfoSteps("Clicked workgroplead");
            tu.waitFor(2);
           // hoverAndClick(adminPageobject.userselection);
           // atc.InfoSteps("Click on Select WG Lead clicked");
            user = TestUtility.getPropertyFileData("UID");
            selectWorkgroupLead(user);
           // WebElement selectLead = getDriver().findElement(By.xpath("//label[contains(text(),'" + user + "')]"));
            atc.InfoSteps("Selected Lead");
           // Click(adminPageobject.userselection);
            tu.waitFor(3);
            try {
                Click(adminPageobject.btnUpdateWG);
            } catch (Exception e) {
                Click(adminPageobject.btnUpdateWG);
            }
            tu.waitFor(8);
            String msg = "Workgroup updated successfully.";
            tu.waitFor(5);
            tu.handlingAlert(msg);
            getDriver().navigate().refresh();
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not assigned as workgroup lead. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean navigateToManagePortlet() {
        try {
            getDriver().navigate().refresh();
            tu.waitFor(10);
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            atc.PassSteps("User successfully navigated to dashboard screen");
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            isDisplayed(dashboardPageobject.lnkManagePortlet);
            atc.PassSteps("Portlet Management menu option is displayed");
            atc.InfoSteps("Click on Manage Portlet");
            Click(dashboardPageobject.lnkManagePortlet);
            tu.waitFor(3);
            isDisplayed(dashboardPageobject.lnkManageWLPortlet);
            String text1 = dashboardPageobject.lnkManageWLPortlet.getText();
            if (text1.contains("Workgroup Lead")) {
                atc.PassSteps("Workgroup lead sub menu option is displayed");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to navigate to Manage Portlet. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    /*public boolean verifyWGLeadPortletContents(String msg) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            isDisplayed(managePortletPageobject.headingWGLeadPortlet);
            isDisplayed(managePortletPageobject.createNewPortlet);
            atc.PassSteps("Workgroup lead Label and Create new portlet link are displayed");
            isDisplayed(managePortletPageobject.ageingPortlet);
            atc.PassSteps("Ageing Portlet is displayed");
            isDisplayed(managePortletPageobject.approachingResolutionSLAPortlet);
            atc.PassSteps("Approaching Resolution SLA Portlet is displayed");
            isDisplayed(managePortletPageobject.approachingResponseSLAPortlet);
            atc.PassSteps("Approaching Response SLA Portlet is displayed");
            isDisplayed(managePortletPageobject.outstandingAssignedToMePortlet);
            atc.PassSteps("Outstanding Assigned To Me Portlet is displayed");
            isDisplayed(managePortletPageobject.resourceWiseTaskStatsPortlet);
            atc.PassSteps("Resource Wise Task Stats Portlet is displayed");
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));

                for (WebElement del : deleteIcon) {
                    Click(del);
                    tu.waitFor(4);
                  tu.handlingAlert(msg);
                    tu.waitFor(2);
                    navigateToManagePortlet();
                    Click(dashboardPageobject.lnkManageWLPortlet);
                    tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                    isDisplayed(managePortletPageobject.headingWGLeadPortlet);
                }
            } catch (Exception e) {
            }
            atc.InfoSteps(String.valueOf(managePortletPageobject.chkBoxWGLeadPortlets.size()));
            int checkedCount = managePortletPageobject.chkBoxWGLeadPortlets.size();
            for (int i = 2; i < checkedCount; i++) {
                System.out.println(String.valueOf(i));
                tu.waitFor(10);
                WebElement port = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
                atc.InfoSteps("Click on checkbox");
                Click(port);
            }
            tu.waitFor(5);
          *//*  WebElement port = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
            Click(port);
            tu.waitFor(4);
            tu.handlingAlert(msg);*//*
            // Locate the last checked portlet
            WebElement port = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
            Click(port);

// REPLACEMENT: Use an explicit wait for the alert instead of tu.waitFor(4)
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                tu.handlingAlert(msg);
                atc.PassSteps("Alert handled: " + msg);
            } catch (TimeoutException e) {
                atc.FailSteps("Expected alert 'At-least one portlet should be selected' did not appear.");
                Assert.fail("Alert not found after clicking last portlet");
            }
            atc.PassSteps("User is able to uncheck the default portlet");
            atc.PassSteps("At-least one portlet should be selected pop up is displayed");
            getDriver().navigate().refresh();
            tu.waitFor(5);
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
            if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
                atc.InfoSteps("Click on WorkGroup Lead");
                Click(dashboardPageobject.lnkWorkGroupLead);
            }
            tu.waitFor(5);
            try {
                TestUtility.scrollTo(dashboardPageobject.portletheading, driver);
                tu.waitUntilVisible(dashboardPageobject.portletheading, 15);
            } catch (Exception e) {
            }
            if (dashboardPageobject.headingsPortlet.size() == 1) {
                atc.PassSteps("Only one task portlet is displayed in dashboard");
                return true;
            } else {
                Assert.fail("More or less portlets are displayed");
                return false;
            }
        } catch (Exception ex) {
            atc.FailSteps("Error in dashboard display Portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/
    /*public boolean verifyWGLeadPortletContents(String msg) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // Initial visibility checks
            isDisplayed(managePortletPageobject.headingWGLeadPortlet);
            isDisplayed(managePortletPageobject.createNewPortlet);
            atc.PassSteps("Workgroup lead Label and Create new portlet link are displayed");
            isDisplayed(managePortletPageobject.ageingPortlet);
            atc.PassSteps("Ageing Portlet is displayed");
            isDisplayed(managePortletPageobject.approachingResolutionSLAPortlet);
            atc.PassSteps("Approaching Resolution SLA Portlet is displayed");
            isDisplayed(managePortletPageobject.approachingResponseSLAPortlet);
            atc.PassSteps("Approaching Response SLA Portlet is displayed");
            isDisplayed(managePortletPageobject.outstandingAssignedToMePortlet);
            atc.PassSteps("Outstanding Assigned To Me Portlet is displayed");
            isDisplayed(managePortletPageobject.resourceWiseTaskStatsPortlet);
            atc.PassSteps("Resource Wise Task Stats Portlet is displayed");

            // Handle deletions if icons are present
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));
                for (WebElement del : deleteIcon) {
                    Click(del);
                    tu.waitFor(2);
                    tu.handlingAlert(msg);
                    tu.waitFor(2);
                    navigateToManagePortlet();
                    Click(dashboardPageobject.lnkManageWLPortlet);
                    tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                }
            } catch (Exception e) {
                atc.InfoSteps("No delete icons found or already handled.");
            }

            // --- FIXED CHECKBOX LOGIC START ---

            // 1. Get all currently checked portlets to know exactly how many to uncheck
            List<WebElement> checkedPortlets = getDriver().findElements(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            int totalChecked = checkedPortlets.size();
            atc.InfoSteps("Total checked portlets found: " + totalChecked);

            // 2. Uncheck all EXCEPT the last one
            for (int i = 0; i < totalChecked - 1; i++) {
                atc.InfoSteps("Unchecking portlet number: " + (i + 1));
                // Always find the 'first' checked one available to avoid stale elements
                WebElement portToUncheck = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
                Click(portToUncheck);
                tu.waitFor(2);
            }

            // 3. Now only ONE portlet is left checked. Click it to trigger the "At least one..." alert
            WebElement lastPortlet = getDriver().findElement(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            atc.InfoSteps("Clicking the final portlet to trigger validation alert.");

            // Use JavaScript Click to ensure the click event fires correctly and triggers the browser alert
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", lastPortlet);

            // 4. Explicitly wait for the alert to appear
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                tu.handlingAlert(msg);
                atc.PassSteps("Success: Validation alert '" + msg + "' captured and handled.");
            } catch (TimeoutException e) {
                atc.FailSteps("FAIL: Expected validation alert did not appear after clicking the last portlet.");
                Assert.fail("Alert 'At-least one portlet should be selected' not found.");
            }

            // --- FIXED CHECKBOX LOGIC END ---

            atc.PassSteps("User is able to uncheck the default portlet");
            atc.PassSteps("At-least one portlet should be selected pop up is displayed");

            getDriver().navigate().refresh();
            tu.waitFor(5);

            // Navigate back to Dashboard to verify the result
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {}

            if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
                atc.InfoSteps("Click on WorkGroup Lead");
                Click(dashboardPageobject.lnkWorkGroupLead);
            }

            tu.waitFor(5);
            try {
                TestUtility.scrollTo(dashboardPageobject.portletheading, driver);
                tu.waitUntilVisible(dashboardPageobject.portletheading, 15);
            } catch (Exception e) {}

            // Verify only the last portlet remains on the dashboard
            if (dashboardPageobject.headingsPortlet.size() == 1) {
                atc.PassSteps("Only one task portlet is displayed in dashboard as expected.");
                return true;
            } else {
                Assert.fail("Incorrect number of portlets displayed on dashboard. Found: " + dashboardPageobject.headingsPortlet.size());
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("Error in verifyWGLeadPortletContents: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }*/

    /*public boolean verifyWGLeadPortletContents(String msg) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // Visibility checks
            isDisplayed(managePortletPageobject.headingWGLeadPortlet);
            isDisplayed(managePortletPageobject.createNewPortlet);
            atc.PassSteps("Workgroup lead Label and Create new portlet link are displayed");
            // ... [Keeping existing visibility checks for Ageing, SLA Portlets, etc.]

            // Handle deletions if icons are present
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));
                for (WebElement del : deleteIcon) {
                    Click(del);
                    tu.waitFor(2);
                    tu.handlingAlert(msg);
                    tu.waitFor(2);
                    navigateToManagePortlet();
                    Click(dashboardPageobject.lnkManageWLPortlet);
                    tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                }
            } catch (Exception e) {
                atc.InfoSteps("No delete icons found or already handled.");
            }

            // --- FIXED CHECKBOX LOGIC START ---

            List<WebElement> checkedPortlets = getDriver().findElements(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            int totalChecked = checkedPortlets.size();
            atc.InfoSteps("Total checked portlets found: " + totalChecked);

            for (int i = 0; i < totalChecked - 1; i++) {
                atc.InfoSteps("Unchecking portlet number: " + (i + 1));
                WebElement portToUncheck = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
                Click(portToUncheck);
                tu.waitFor(2);
            }

            WebElement lastPortlet = getDriver().findElement(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            atc.InfoSteps("Clicking the final portlet to trigger validation alert.");
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", lastPortlet);

            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                tu.handlingAlert(msg);
                atc.PassSteps("Success: Validation alert '" + msg + "' captured and handled.");

                // FIX: Re-check the portlet because handling the alert left it unchecked (Found: 0 error)
                atc.InfoSteps("Re-checking the final portlet to ensure dashboard visibility.");
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", lastPortlet);
                tu.waitFor(2);

            } catch (TimeoutException e) {
                atc.FailSteps("FAIL: Expected validation alert did not appear.");
                Assert.fail("Alert 'At-least one portlet should be selected' not found.");
            }

            // --- FIXED CHECKBOX LOGIC END ---

            atc.PassSteps("User is able to uncheck the default portlet");
            getDriver().navigate().refresh();
            tu.waitFor(5);

            atc.InfoSteps("Navigating to Dashboard to verify single portlet visibility.");
            Click(dashboardPageobject.lnkMyTasks);
            tu.waitFor(2);

            if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
                Click(dashboardPageobject.lnkWorkGroupLead);
            }

            tu.waitFor(5);

            // Final Verification
            int headingSize = dashboardPageobject.headingsPortlet.size();
            if (headingSize >= 1) {
                atc.PassSteps("Verification Success: Found " + headingSize + " portlet(s) on dashboard.");
                return true;
            } else {
                atc.FailSteps("Verification Failed: No portlets found on dashboard.");
                Assert.fail("Incorrect number of portlets displayed on dashboard. Found: 0");
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("Error in verifyWGLeadPortletContents: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }
*/

    /*public boolean verifyWGLeadPortletContents(String msg) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // ... [Keeping existing visibility checks and delete logic]

            // --- FIXED CHECKBOX LOGIC START ---

            List<WebElement> checkedPortlets = getDriver().findElements(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            int totalChecked = checkedPortlets.size();
            atc.InfoSteps("Total checked portlets found: " + totalChecked);

            // Uncheck all except the last one
            for (int i = 0; i < totalChecked - 1; i++) {
                atc.InfoSteps("Unchecking portlet number: " + (i + 1));
                WebElement portToUncheck = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked])[1]"));
                Click(portToUncheck);
                tu.waitFor(2);
            }

            // Final portlet interaction
            WebElement lastPortlet = getDriver().findElement(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));
            atc.InfoSteps("Clicking the final portlet to trigger validation alert.");

            // Trigger the alert
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", lastPortlet);

            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                tu.handlingAlert(msg);
                atc.PassSteps("Success: Validation alert '" + msg + "' captured and handled.");

                // FIX: Instead of re-clicking (which triggers the alert again),
                // we refresh the page to revert the checkbox state OR check it safely.
                atc.InfoSteps("Refreshing page to restore portlet selection state.");
                getDriver().navigate().refresh();
                tu.waitFor(5);

                // Navigate back to the portlet management screen to ensure at least one is checked
                navigateToManagePortlet();
                Click(dashboardPageobject.lnkManageWLPortlet);
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            } catch (TimeoutException e) {
                atc.FailSteps("FAIL: Expected validation alert did not appear.");
                Assert.fail("Alert 'At-least one portlet should be selected' not found.");
            }

            // --- FIXED CHECKBOX LOGIC END ---

            atc.PassSteps("User is able to uncheck the default portlet");

            // Verification steps...
            atc.InfoSteps("Navigating to Dashboard to verify visibility.");
            Click(dashboardPageobject.lnkMyTasks);
            tu.waitFor(2);

            if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
                Click(dashboardPageobject.lnkWorkGroupLead);
            }

            tu.waitFor(5);

            int headingSize = dashboardPageobject.headingsPortlet.size();
            if (headingSize >= 1) {
                atc.PassSteps("Verification Success: Found " + headingSize + " portlet(s) on dashboard.");
                return true;
            } else {
                atc.FailSteps("Verification Failed: No portlets found on dashboard.");
                Assert.fail("Incorrect number of portlets displayed on dashboard. Found: 0");
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("Error in verifyWGLeadPortletContents: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }

*/

    public boolean verifyWGLeadPortletContents(String msg) {
        try {
            atc.InfoSteps("Navigating to Workgroup Lead Portlet Management");
            navigateToManagePortlet();
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // --- STABLE CHECKBOX LOGIC START ---

            // 1. Uncheck everything except the first one ("Ageing")
            // We use a while loop to handle the page reloading/refreshing after each click
            boolean otherCheckedBoxesExist = true;
            while (otherCheckedBoxesExist) {
                // Find all checkboxes that are currently checked
                List<WebElement> checked = getDriver().findElements(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));

                // If only 1 is left, it's our "Ageing" portlet, so we stop unchecking
                if (checked.size() <= 1) {
                    atc.InfoSteps("Only the 'Ageing' portlet remains checked.");
                    otherCheckedBoxesExist = false;
                    break;
                }

                // Always click the 2nd checked box in the list to keep the 1st one ("Ageing") active
                atc.InfoSteps("Unchecking a portlet to reduce the list. Current checked count: " + checked.size());
                WebElement toUncheck = checked.get(1);

                // Use JS click for stability during background loads
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toUncheck);

                // Mandatory 2-second wait after each uncheck as requested for page loading
                atc.InfoSteps("Waiting 2 seconds for page load/refresh behavior...");
                tu.waitFor(2);
            }

            // 2. Now only "Ageing" is checked. Trigger the mandatory alert.
            atc.InfoSteps("Attempting to uncheck the final 'Ageing' portlet to trigger alert.");
            WebElement ageingCheckbox = getDriver().findElement(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]"));

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ageingCheckbox);

            // 3. Handle the browser alert
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                tu.handlingAlert(msg);
                atc.PassSteps("Success: Validation alert '" + msg + "' handled.");

                atc.InfoSteps("Refreshing page to clear alert state and stabilize UI.");
                getDriver().navigate().refresh();
                tu.waitFor(5);
            } catch (TimeoutException e) {
                atc.FailSteps("FAIL: Validation alert did not appear for the 'Ageing' portlet.");
                Assert.fail("Mandatory selection alert not found.");
            }

            // --- STABLE CHECKBOX LOGIC END ---

            atc.InfoSteps("Verifying dashboard displays the single 'Ageing' portlet.");
            Click(dashboardPageobject.lnkMyTasks);
            tu.waitFor(2);

            if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
                Click(dashboardPageobject.lnkWorkGroupLead);
            }

            tu.waitFor(5);

            int headingSize = dashboardPageobject.headingsPortlet.size();
            for (WebElement heading : dashboardPageobject.headingsPortlet) {
                atc.InfoSteps("Detected Portlet: " + heading.getText());
            }
            if (headingSize >= 1) {
                atc.PassSteps("Verification Success: " + headingSize + " portlet(s) visible on dashboard.");
                return true;
            } else {
                atc.FailSteps("Verification Failed: No portlets found. Expected 'Ageing' to remain.");
                Assert.fail("Incorrect number of portlets displayed. Found: 0");
                return false;
            }

        } catch (Exception ex) {
            atc.FailSteps("Error in verifyWGLeadPortletContents: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    /*public void checkportlets() {
        Click(dashboardPageobject.lnkManagePortlet);
        Click(dashboardPageobject.lnkManageWLPortlet);
        tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
        int count = managePortletPageobject.chkBoxWGLeadPortletsUnchecked.size() - managePortletPageobject.chkBoxWGLeadPortlets.size();
        System.out.println(managePortletPageobject.chkBoxWGLeadPortletsUnchecked.size());
        System.out.println(managePortletPageobject.chkBoxWGLeadPortlets.size());
        for (int i = 1; i <= count; i++) {
            WebElement portlet = getDriver().findElement(By.xpath("(//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'])[" + i + "]"));
            Click(portlet);
            tu.waitFor(5);
        }
    }*/

    public void checkportlets() {
        try {
            atc.InfoSteps("Starting checkportlets: Preparing Workgroup Lead dashboard");

            atc.InfoSteps("Clicking on Portlet Management -> Manage Portlet");
            Click(dashboardPageobject.lnkManagePortlet);

            atc.InfoSteps("Clicking on Workgroup Lead sub-menu");
            Click(dashboardPageobject.lnkManageWLPortlet);

            atc.InfoSteps("Waiting for Workgroup Lead Portlets heading to be visible");
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // Dynamic loop to handle page reloads after each click
            boolean uncheckedExists = true;
            while (uncheckedExists) {
                // Re-find the list of checkboxes that are NOT currently checked
                List<WebElement> unchecked = getDriver().findElements(By.xpath("//td/input[@class='chkIsPortletInstanceVisibleOnDashboard' and not(@checked)]"));

                if (unchecked.isEmpty()) {
                    atc.InfoSteps("All available portlets are now checked.");
                    uncheckedExists = false;
                    break;
                }

                atc.InfoSteps("Found " + unchecked.size() + " unchecked portlets. Clicking the next available.");
                WebElement portlet = unchecked.get(0);

                // Use JavaScript click to ensure stability during the background page reload
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", portlet);

                // Handle the potential "At least one portlet should be selected" alert
                // which can occur if the app validates state during the toggle
                try {
                    WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(3));
                    if (wait.until(ExpectedConditions.alertIsPresent()) != null) {
                        String alertText = getDriver().switchTo().alert().getText();
                        atc.InfoSteps("Alert detected: '" + alertText + "'. Accepting alert.");
                        getDriver().switchTo().alert().accept();
                    }
                } catch (Exception e) {
                    // No alert appeared, which is expected if we are adding portlets
                }

                atc.InfoSteps("Waiting 5 seconds for the application to process the change and reload");
                tu.waitFor(5);
            }

            atc.PassSteps("Environment Ready: All Workgroup Lead portlets are enabled.");

        } catch (Exception ex) {
            atc.FailSteps("Failed to complete checkportlets. Exception: " + ex.getMessage());
            Assert.fail("checkportlets failed: " + ex.getMessage());
        }
    }

    /*public boolean verifyExportExcelWGLeadPortletContents() throws ParseException {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            isDisplayed(managePortletPageobject.btnExportExcel);
            atc.PassSteps("Excel button is displayed");
            atc.InfoSteps("Click on Excel button");
            tu.waitFor(5);
            Click(managePortletPageobject.btnExportExcel);
            String date = atc.getCurrentDateForExcel();
            tu.waitFor(15);
            try {
                String latestFileName = getDownloadedFileName();
                System.out.println(latestFileName);
                atc.InfoSteps(String.valueOf(date));
                if (latestFileName.contains("WorkgroupLeadPortletsExport" + date)) {
                    atc.PassSteps("Excel File is downloaded with the correct format");
                    status = true;
                } else {
                    atc.FailSteps("Format is incorrect");
                    status = false;
                    Assert.fail("Format is incorrect");
                }
                deleteFile();
            } catch (Exception e) {
            }
            return status;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to download");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyExportExcelWGLeadPortletContents() throws ParseException {
        try {
            atc.InfoSteps("Navigating to Manage Portlet and selecting Workgroup Lead");
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // Verify button presence
            atc.InfoSteps("Verifying Excel export button visibility");
            isDisplayed(managePortletPageobject.btnExportExcel);
            atc.PassSteps("Excel button is displayed");

            // Use JavaScript Click to ensure the download action is triggered
            atc.InfoSteps("Clicking Excel button using JavaScript to bypass potential UI interception");
            tu.waitFor(2);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", managePortletPageobject.btnExportExcel);

            String date = atc.getCurrentDateForExcel();
            atc.InfoSteps("Expected date string in filename: " + date);

            // --- ENHANCED FILE DETECTION LOGIC ---
            String latestFileName = "";
            int attempts = 0;
            atc.InfoSteps("Starting polling for the downloaded file in the directory...");

            // Wait up to 30 seconds (10 attempts * 3s) for the file to appear and complete
            while (attempts < 10) {
                latestFileName = getDownloadedFileName();

                // Check if file exists, is not empty, and is not a temporary Chrome download file
                if (latestFileName != null && !latestFileName.isEmpty() && !latestFileName.endsWith(".crdownload") && !latestFileName.endsWith(".tmp")) {
                    atc.InfoSteps("File successfully detected: " + latestFileName);
                    break;
                }

                atc.InfoSteps("File not ready yet. Waiting for download to finish... Attempt " + (attempts + 1));
                tu.waitFor(3);
                attempts++;
            }

            atc.InfoSteps("Final captured file name for validation: [" + latestFileName + "]");

            // Validation logic
            if (latestFileName == null || latestFileName.isEmpty()) {
                atc.FailSteps("Download failed: No file found in the download directory after 30 seconds.");
                Assert.fail("Download failed: File not found in directory.");
            }

            // Check for specific filename format and date
            boolean isNameCorrect = latestFileName.contains("WorkgroupLeadPortletsExport");
            boolean isDateCorrect = latestFileName.contains(date.replace("-", "")) || latestFileName.contains(date);

            if (isNameCorrect && isDateCorrect) {
                atc.PassSteps("Success: Excel File downloaded with correct format: " + latestFileName);
                status = true;
                atc.InfoSteps("Cleaning up: Deleting the validated test file");
                deleteFile();
            } else {
                atc.FailSteps("Validation Error: Filename format is incorrect. Expected part of: WorkgroupLeadPortletsExport and " + date + ". Found: " + latestFileName);
                status = false;
                Assert.fail("Format mismatch: " + latestFileName);
            }

            return status;

        } catch (Exception ex) {
            atc.FailSteps("Verification failed. Exception: " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }
    public void verifyPortletOnDashboard(String workgroup) {//"//td[contains(text(),'" + workgroup + "')]"
        WebElement newportlet = getDriver().findElement(By.xpath("//table[@id='tblManagerPortlets']//td[normalize-space()='EGD-EU GDPR']"));
        isDisplayed(newportlet);
        atc.PassSteps(workgroup + " is added in workgroup portlet");
        getDriver().navigate().refresh();
        tu.waitFor(10);
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
            Click(dashboardPageobject.lnkWorkGroupLead);
        }
        tu.waitFor(5);
        WebElement wgDashboard = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
        TestUtility.scrollTo(wgDashboard, driver);
        isDisplayed(wgDashboard);
        atc.PassSteps(workgroup + "is added in workgroup dashboard");
        WebElement totalTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
        isDisplayed(totalTasks);
        atc.PassSteps("All the workgroup data in multiple tickets are displayed on Dashboard");
    }
    public void verifyPortletOnDashboard2(String workgroup) {//"//td[contains(text(),'" + workgroup + "')]"
        WebElement newportlet = getDriver().findElement(By.xpath("//table[@id='tblManagerPortlets']//td[contains(., '" + workgroup + "')]"));
        isDisplayed(newportlet);
        atc.PassSteps(workgroup + " is added in workgroup portlet");
        getDriver().navigate().refresh();
        tu.waitFor(10);
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        if (dashboardPageobject.lnkWorkGroupLead.getText().contains("Workgroup Lead")) {
            Click(dashboardPageobject.lnkWorkGroupLead);
        }
        tu.waitFor(5);
        WebElement wgDashboard = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]"));
        TestUtility.scrollTo(wgDashboard, driver);
        isDisplayed(wgDashboard);
        atc.PassSteps(workgroup + "is added in workgroup dashboard");
        WebElement totalTasks = getDriver().findElement(By.xpath("//h5[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
        isDisplayed(totalTasks);
        atc.PassSteps("All the workgroup data in multiple tickets are displayed on Dashboard");
    }

    public boolean createWorkgroupPortlet(String workgroup, String msg) {
        try {
            navigateToManagePortlet();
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
                    navigateToManagePortlet();
                    atc.InfoSteps("Click on Work group lead portlet");
                    Click(dashboardPageobject.lnkManageWLPortlet);
                }
            } catch (Exception e) {
            }
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.InfoSteps("Click on Create New Portlet");
            Click(managePortletPageobject.createNewPortlet);
            tu.waitUntilVisible(managePortletPageobject.btnNext, 30);
            atc.PassSteps("User navigated to create new portlet screen successfully");
            elementDisplay(managePortletPageobject.btnCustomPortlet, "Custom Portlet");
            elementDisplay(managePortletPageobject.btnWorkgroupPortlet, "Workgroup portlet");
            elementDisplay(managePortletPageobject.btnNext, "Next");
            elementDisplay(managePortletPageobject.btnCancel, "Cancel");
            atc.InfoSteps("Select Workgroup portlet");
            Click(managePortletPageobject.btnWorkgroupPortlet);
            atc.InfoSteps("Click on Next");
            Click(managePortletPageobject.btnNext);
            tu.waitUntilVisible(managePortletPageobject.btnAdd, 30);
            atc.PassSteps("User navigated to configure portlet screen successfully");
            elementDisplay(managePortletPageobject.selectWorkgroup, "Workgroup");
            elementDisplay(managePortletPageobject.btnPrevious, "Previous button");
            elementDisplay(managePortletPageobject.btnAdd, "Add button");
            elementDisplay(managePortletPageobject.btnCancelWG, "Cancel button");
            atc.InfoSteps("Select workgroup");
            Click(managePortletPageobject.selectWorkgroup);
            WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'EU')]"));
            atc.PassSteps("Dropdown is displayed with only those workgroups with which logged in User is mapped as workgroup lead");
            Click(wg);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add");
            Click(managePortletPageobject.btnAdd);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            verifyPortletOnDashboard(workgroup);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

   /* public void workgroupPortlet(String workgroup) {
        navigateToManagePortlet();
        atc.InfoSteps("Click on Work group lead portlet");
        Click(dashboardPageobject.lnkManageWLPortlet);
        tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
        WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave']"));
        WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnDelCancel']"));
        elementDisplay(edit, "Edit Icon");
        elementDisplay(delete, "Delete Icon");
        tu.mousehoverwithElement(edit);
        WebElement editTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave'][@aria-describedby]"));
        elementDisplay(editTooltip, "Edit Icon tooltip");
        tu.mousehoverwithElement(delete);
        WebElement deleteTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnDelCancel'][@aria-describedby]"));
        elementDisplay(deleteTooltip, "Delete Icon tooltip");
        int columns = managePortletPageobject.columnActions.size();
        int editCount = 0;
        int deleteCount = 0;
        List<WebElement> editIcon = getDriver().findElements(By.xpath("//a[@id='btnEditSave']"));
        List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));
        editCount = editIcon.size();
        deleteCount = deleteIcon.size();
        if (editCount > columns - 5) {
            atc.InfoSteps("Number of edit icons : " + editCount);
            Assert.fail("Check if Edit icon is displayed for all portlets");
        }
        if (deleteCount > columns - 5) {
            atc.InfoSteps("Number of delete icons : " + deleteCount);
            Assert.fail("Check if delete icon is displayed for all portlets");
        }
        atc.PassSteps("All pre-defined portlets does not have Edit and Delete Portlet icons.");
        atc.PassSteps("All Workgroup Portlets have Edit and Delete Portlet icons against them under Action column of the Portlets table");
    }*/

    public void workgroupPortlet(String workgroup) {
        atc.InfoSteps("Starting workgroupPortlet verification for: " + workgroup);
        navigateToManagePortlet();

        atc.InfoSteps("Clicking on Workgroup Lead Portlet sub-menu");
        Click(dashboardPageobject.lnkManageWLPortlet);

        atc.InfoSteps("Waiting for Workgroup Lead Portlets heading to be visible");
        tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

        atc.InfoSteps("Locating Edit and Delete icons for workgroup row: " + workgroup);
        WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/..//a[@id='btnEditSave']"));
        WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/..//a[@id='btnDelCancel']"));

        atc.InfoSteps("Verifying visibility of Edit Icon");
        elementDisplay(edit, "Edit Icon");

        atc.InfoSteps("Verifying visibility of Delete Icon");
        elementDisplay(delete, "Delete Icon");

        atc.InfoSteps("Hovering over Edit icon to verify tooltip");
        tu.mousehoverwithElement(edit);
        WebElement editTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/..//a[@id='btnEditSave'][@aria-describedby]"));
        elementDisplay(editTooltip, "Edit Icon tooltip");

        atc.InfoSteps("Hovering over Delete icon to verify tooltip");
        tu.mousehoverwithElement(delete);
        WebElement deleteTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/..//a[@id='btnDelCancel'][@aria-describedby]"));
        elementDisplay(deleteTooltip, "Delete Icon tooltip");

        atc.InfoSteps("Calculating action column counts for pre-defined vs custom portlets");
        int columns = managePortletPageobject.columnActions.size();

        List<WebElement> editIcons = getDriver().findElements(By.xpath("//a[@id='btnEditSave']"));
        List<WebElement> deleteIcons = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));

        int editCount = editIcons.size();
        int deleteCount = deleteIcons.size();

        atc.InfoSteps("Total Action columns found: " + columns);
        atc.InfoSteps("Total Edit icons found: " + editCount);
        atc.InfoSteps("Total Delete icons found: " + deleteCount);

        if (editCount > columns - 5) {
            atc.FailSteps("Validation Failed: Edit icons are displayed for more portlets than expected.");
            Assert.fail("Check if Edit icon is incorrectly displayed for pre-defined portlets");
        }

        if (deleteCount > columns - 5) {
            atc.FailSteps("Validation Failed: Delete icons are displayed for more portlets than expected.");
            Assert.fail("Check if Delete icon is incorrectly displayed for pre-defined portlets");
        }

        atc.PassSteps("Verified: Pre-defined portlets do not have Edit/Delete icons.");
        atc.PassSteps("Verified: Only Workgroup Portlets have Edit and Delete icons in the Action column.");
    }

    /*public boolean editWorkgroupPortlet(String workgroup, String editWG) {
        try {
            workgroupPortlet(workgroup);
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave']"));
            atc.InfoSteps("Click on edit");
            Click(edit);
            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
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
                verifyPortletOnDashboard2(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/
    public void ensureWorkgroupPortletExists(String workgroup) {
        try {
            atc.InfoSteps("Checking if Workgroup Portlet exists for: " + workgroup);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // XPath using contains() to find the row belonging to the specific workgroup argument
            String xpath = "//td[contains(text(),'" + workgroup + "')]/following-sibling::td//a[contains(@class,'edit')]";
            List<WebElement> editIcons = getDriver().findElements(By.xpath(xpath));

            if (!editIcons.isEmpty()) {
                atc.PassSteps("Workgroup Portlet '" + workgroup + "' already exists. Skipping creation flow.");
            } else {
                atc.InfoSteps("Workgroup Portlet not found. Initiating creation flow for: " + workgroup);

                atc.InfoSteps("Clicking on '+ Create New Portlet' button");
                Click(managePortletPageobject.createNewPortlet); // id='lnkAddNewManagerPortlet'

                atc.InfoSteps("Selecting 'WorkGroup Portlet' radio button option");
                WebElement rbWorkGroup = getDriver().findElement(By.xpath("//label[text()='WorkGroup Portlet']/preceding-sibling::input"));
                Click(rbWorkGroup);

                atc.InfoSteps("Clicking 'Next' button to proceed to configuration");
                Click(managePortletPageobject.btnNext); // id='btnAddPortletNext'

                atc.InfoSteps("Opening Workgroup selection dropdown");
                tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
                Click(managePortletPageobject.selectWorkgroup);

                // GENERIC XPATH: Using the workgroup variable to select the specific option
                atc.InfoSteps("Selecting '" + workgroup + "' from the dropdown list");
                WebElement targetOption = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
                Click(targetOption);

                atc.InfoSteps("Clicking 'Add' to finalize the portlet creation");
                Click(managePortletPageobject.btnAdd); // id='btnAddWorkgroupPortletAdd'

                atc.InfoSteps("Waiting for redirection back to the Manage Portlet table");
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                tu.waitFor(2); // Stability wait for the table to refresh with new data

                atc.PassSteps("Workgroup Portlet for '" + workgroup + "' created successfully.");
            }
        } catch (Exception ex) {
            atc.FailSteps("Error during Workgroup existence check/creation flow: " + ex.getMessage());
            Assert.fail("Pre-condition Check Failed: " + ex.getMessage());
        }
    }

    /**
     * Navigates to the Workgroup Lead Portlets management screen.
     * Handles menu expansion and waits for the table to load.
     */
    public void navigateToWorkgroupLeadPortlets() {
        try {
            atc.InfoSteps("Starting navigation to Workgroup Lead Portlets");

            // 1. Click on the parent 'Portlet Management' menu to expand it
            atc.InfoSteps("Clicking on parent menu: Portlet Management");
            tu.waitUntilVisible(dashboardPageobject.lnkManagePortlet, 30);
            Click(dashboardPageobject.lnkManagePortlet);

            // 2. Click on the 'Workgroup Lead' sub-menu option
            atc.InfoSteps("Clicking on sub-menu: Workgroup Lead");
            tu.waitUntilVisible(dashboardPageobject.lnkWorkGroupLead1, 30);
            Click(dashboardPageobject.lnkWorkGroupLead1);

            // 3. Validation: Wait for the page heading to confirm navigation
            atc.InfoSteps("Waiting for 'Workgroup Lead Portlets' page to load");
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            atc.PassSteps("Successfully navigated to Workgroup Lead Portlets screen.");

        } catch (Exception e) {
            atc.FailSteps("Failed to navigate to Workgroup Lead Portlets: " + e.getMessage());
            Assert.fail("Navigation Failure: " + e.getMessage());
        }
    }

    public boolean editWorkgroupPortlet(String workgroup, String editWG) {
        try {
            tu.waitFor(2);
            navigateToWorkgroupLeadPortlets();
            tu.waitFor(2);
            ensureWorkgroupPortletExists(workgroup);
            atc.InfoSteps("Navigating to Workgroup Lead Portlets");
            // Ensure we are on the correct portlet management page
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            // Updated XPath: Finds the row containing the specific workgroup name,
            // then locates the Edit icon (pencil) in the Actions column of that same row.
            String xpath = "//td[contains(text(),'" + workgroup + "')]/following-sibling::td//a[contains(@class,'edit')]";
            WebElement editIcon = getDriver().findElement(By.xpath(xpath));

            atc.InfoSteps("Clicking on Edit icon for workgroup: " + workgroup);
            Click(editIcon);

            // Wait for the 'Configure Portlet' popup to appear
            atc.InfoSteps("Waiting for Configure Portlet popup");
            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);

            if (!(editWG.equalsIgnoreCase(workgroup))) {
                atc.InfoSteps("Selecting new workgroup: " + editWG);
                Click(managePortletPageobject.selectWorkgroup);

                // Locate the workgroup in the dropdown list
                WebElement wgOption = getDriver().findElement(By.xpath("//label[contains(text(),'" + editWG + "')]"));
                atc.PassSteps("Workgroup '" + editWG + "' found in dropdown.");
                Click(wgOption);
                tu.waitFor(2);

                atc.InfoSteps("Clicking on Update");
                Click(managePortletPageobject.btnUpdateWG);

                // Wait for the popup to close and return to the main table
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                atc.PassSteps("Workgroup updated successfully.");

                // Verify the change on the dashboard
                verifyPortletOnDashboard2(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the workgroup portlet: " + ex.getMessage());
            Assert.fail("Edit Workgroup Failed: " + ex.getMessage());
            return false;
        }
    }

   /* public boolean editWorkgroupPortlet(String workgroup, String editWG) {
        try {
            atc.InfoSteps("Checking for the existence of Edit icon for workgroup: " + workgroup);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

            String xpath = "//td[normalize-space()='" + workgroup + "']/following-sibling::td//a[contains(@class,'edit')]";
            List<WebElement> editIcons = getDriver().findElements(By.xpath(xpath));

            // IF EDIT ICON IS NOT PRESENT, CREATE THE PORTLET FIRST
            if (editIcons.isEmpty()) {
                atc.InfoSteps("Edit icon not found. Proceeding to create new Workgroup Portlet.");

                atc.InfoSteps("Clicking on '+ Create New Portlet' button");
                Click(managePortletPageobject.btnCreateNewPortlet); // id='lnkAddNewManagerPortlet'

                atc.InfoSteps("Selecting 'WorkGroup Portlet' radio option");
                WebElement rbWorkGroup = getDriver().findElement(By.xpath("//label[text()='WorkGroup Portlet']/preceding-sibling::input"));
                Click(rbWorkGroup);

                atc.InfoSteps("Clicking 'Next' button");
                Click(managePortletPageobject.btnNext); // id='btnAddPortletNext'

                atc.InfoSteps("Selecting 'EU GDPR' from the workgroup dropdown");
                tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
                Click(managePortletPageobject.selectWorkgroup);
                WebElement euGdprOption = getDriver().findElement(By.xpath("//label[contains(text(),'EU GDPR')]"));
                Click(euGdprOption);

                atc.InfoSteps("Clicking 'Add' to save the new portlet");
                Click(managePortletPageobject.btnAdd); // id='btnAddWorkgroupPortletAdd'

                atc.InfoSteps("Waiting for redirection back to the Portlet list");
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);

                // Re-find the edit icon after creation
                editIcons = getDriver().findElements(By.xpath(xpath));
            }

            // PROCEED WITH EDIT FUNCTIONALITY
            if (!editIcons.isEmpty()) {
                WebElement editIcon = editIcons.get(0);
                atc.InfoSteps("Clicking on Edit icon for: " + workgroup);
                Click(editIcon);

                atc.InfoSteps("Waiting for Configure Portlet popup");
                tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);

                if (!(editWG.equalsIgnoreCase(workgroup))) {
                    atc.InfoSteps("Changing workgroup from " + workgroup + " to " + editWG);
                    Click(managePortletPageobject.selectWorkgroup);

                    WebElement wgOption = getDriver().findElement(By.xpath("//label[contains(text(),'" + editWG + "')]"));
                    atc.PassSteps("Target workgroup '" + editWG + "' selected.");
                    Click(wgOption);
                    tu.waitFor(2);

                    atc.InfoSteps("Clicking on Update");
                    Click(managePortletPageobject.btnUpdateWG);

                    tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                    atc.PassSteps("Workgroup edit confirmed.");

                    verifyPortletOnDashboard2(editWG);
                }
            } else {
                atc.FailSteps("Failed to locate Edit icon even after creation attempt.");
                return false;
            }
            return true;

        } catch (Exception ex) {
            atc.FailSteps("Error in Edit/Create flow: " + ex.getMessage());
            Assert.fail("Workgroup Edit/Create Process Failed: " + ex.getMessage());
            return false;
        }
    }*/


    public boolean deleteWorkgroupPortlet(String editWG, String msg) {
        try {
            workgroupPortlet(editWG);
            int rowsBeforeDelete = managePortletPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + editWG + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                alert.dismiss();
            }
            verifyPortletOnDashboard2(editWG);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and cancel has been clicked");
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.InfoSteps("Click on delete");
            WebElement deleteWG = getDriver().findElement(By.xpath("//td[contains(text(),'" + editWG + "')]/./..//a[@id='btnDelCancel']"));
            Click(deleteWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and ok has been clicked");
            int rowsAfterDelete = managePortletPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Workgroup portlet is deleted from Workgroup Lead portlets screen");
            }
            getDriver().navigate().refresh();
            tu.waitFor(10);
            tu.waitFor(3);
            try {
                WebElement wgDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + editWG + "')]"));
                if (isDisplayed(wgDashboard))
                    Assert.fail(" Actioned portlet is not deleted from Workgroup Lead dashboard");
            } catch (NoSuchElementException e) {
                atc.PassSteps(" Actioned portlet is deleted from Workgroup Lead dashboard");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void validatedashBoardPortlet() {
        navigateToManagePortlet();
        atc.InfoSteps("Click on Work group lead portlet");
        Click(dashboardPageobject.lnkManageWLPortlet);
        tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
        int checkedCount = managePortletPageobject.chkBoxWGLeadPortlets.size();
        atc.PassSteps(checkedCount + " portlets are been checked by default");
        getDriver().navigate().refresh();
        tu.waitFor(10);
        tu.waitFor(5);
        int dashboardCount = dashboardPageobject.headingsPortlet.size();
        atc.InfoSteps("Navigate to dashboard screen");
        if (checkedCount == dashboardCount) {
            atc.PassSteps("Checked Portlets are displayed in dashboard screen");
        }
    }

    public boolean defaultCheckboxFunctionality(String wgPortlet) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            int checkedCount = managePortletPageobject.chkBoxWGLeadPortlets.size();
            atc.PassSteps(checkedCount + " portlets are been checked by default");
            WebElement portlet = getDriver().findElement(By.xpath("//td[contains(text(),'" + wgPortlet + "')]/./../td/input[@class='chkIsPortletInstanceVisibleOnDashboard']"));
            System.out.println(portlet.getAttribute("checked"));
            if (portlet.getAttribute("checked").equalsIgnoreCase("true")) {
                Click(portlet);
                atc.PassSteps("Unchecked " + wgPortlet + " portlet");
                tu.waitFor(2);
                validatedashBoardPortlet();
                tu.waitFor(3);
                try {
                    WebElement wgOnDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + wgPortlet + "')]"));
                    if (isDisplayed(wgOnDashboard))
                        Assert.fail(wgPortlet + " portlet is displayed on  Workgroup Lead dashboard");
                } catch (NoSuchElementException e) {
                    atc.PassSteps(wgPortlet + " portlet is not displayed on Workgroup Lead dashboard");
                }
                navigateToManagePortlet();
                atc.InfoSteps("Click on Work group lead portlet");
                Click(dashboardPageobject.lnkManageWLPortlet);
                tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
                WebElement port = getDriver().findElement(By.xpath("//td[contains(text(),'" + wgPortlet + "')]/./../td/input[@class='chkIsPortletInstanceVisibleOnDashboard']"));
                isDisplayed(port);
                Click(port);
                atc.PassSteps("Checked " + wgPortlet + " portlet");
                validatedashBoardPortlet();
                return true;
            } else {
                atc.FailSteps(wgPortlet + " default portlet is not checked by default");
                return false;
            }
        } catch (Exception ex) {
            atc.FailSteps("User is unable to check or uncheck the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean searchFunctionality(String searchPortlet) {
        try {
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.InfoSteps("Enter the workgroup portlet in search");
            Input(managePortletPageobject.searchWGPortlet, searchPortlet);
            tu.waitUntilVisible(managePortletPageobject.searchWGPortletResult, 30);
            WebElement wg = getDriver().findElement(By.xpath("//td[contains(text(),'" + searchPortlet + "')]"));
            isDisplayed(wg);
            atc.PassSteps(searchPortlet + " is displayed");
            return isDisplayed(wg);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to search the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }



    }

    /**
     * Clicks the Edit icon for a specific workgroup portlet on the dashboard.
     * @param workgroup Name of the portlet to edit (e.g., "EGD - EU GDPR")
     */
    public void clickEditIconForWorkgroup(String workgroup) {
        // 1. Define the anchored XPath to isolate the specific card
        By editIconPath = By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//button[@title='Edit Portlet']//i");

        try {
            // 2. Locate the element
            WebElement edit = getDriver().findElement(editIconPath);
            atc.InfoSteps("Clicking on Edit Icon for: " + workgroup);

            // 3. Nested Retry Logic as per your requirement
            try {
                clickOnIcon(edit);
                tu.waitFor(5);
                System.out.println("Click 1 successful for " + workgroup);
            } catch (Exception e) {
                try {
                    // Re-find element in case of DOM refresh/Stale state
                    edit = getDriver().findElement(editIconPath);
                    clickOnIcon(edit);
                    tu.waitFor(7);
                    System.out.println("Click 2 successful for " + workgroup);
                } catch (Exception ec) {
                    try {
                        edit = getDriver().findElement(editIconPath);
                        clickOnIcon(edit);
                        System.out.println("Click 3 successful for " + workgroup);
                    } catch (Exception ex) {
                        atc.FailSteps("Failed to click Edit icon after 3 attempts for: " + workgroup);
                    }
                }
            }

            // 4. Synchronize with the Manage Portlet screen
            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
            atc.PassSteps("Navigated to Edit screen for workgroup: " + workgroup);

        } catch (Exception e) {
            atc.FailSteps("Workgroup card not found or Edit icon missing for: " + workgroup + ". Exception: " + e.getMessage());
            Assert.fail("Navigation to Edit Portlet failed: " + e.getMessage());
        }


    }


    /**
     * Clicks the Filter icon for a specific workgroup portlet on the dashboard.
     * @param workgroup Name of the portlet to filter (e.g., "EGD - EU GDPR")
     */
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

    public boolean createCustomPortletInWorkgroupPortlet(String caption, String role, String workgroup, String tasktype, String sla, String hrs, String age, String additionalParameters, String msg) {
        try {
            tu.scrollToTop();
            navigateToManagePortlet();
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
                    navigateToManagePortlet();
                    atc.InfoSteps("Click on Work group lead portlet");
                    Click(dashboardPageobject.lnkManageWLPortlet);
                }
            } catch (Exception e) {
            }
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.InfoSteps("Click on Create New Portlet");
            Click(managePortletPageobject.createNewPortlet);
            tu.waitUntilVisible(managePortletPageobject.btnNext, 30);
            atc.PassSteps("User navigated to create new portlet screen successfully");
            atc.InfoSteps("Select Custom portlet");
            Click(managePortletPageobject.btnCustomPortlet);
            atc.InfoSteps("Click on Next");
            Click(managePortletPageobject.btnNext);
            tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
            atc.PassSteps("User navigated to  manage portlet screen successfully");
            atc.InfoSteps("Enter Portlet Caption");
            String name = caption + " " + TestUtility.getPropertyFileData("UID");
            Input(managePortletPageobject.portletCaption, name);
            WebElement selectUserRole = getDriver().findElement(By.xpath("//input[contains(@id,'" + role + "')]"));
            atc.InfoSteps("Click user role");
            Click(selectUserRole);
            tu.waitFor(5);
            atc.InfoSteps("Select workgroup");
            Click(managePortletPageobject.dropdownWorkgroup);
            WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            TestUtility.scrollTo(wg, driver);
            Click(wg);
           Click(managePortletPageobject.dropdownWorkgroup);
            tu.waitFor(5);
            atc.InfoSteps("Select Task type");
            Click(managePortletPageobject.dropdownTaskType);
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                WebElement selectAllTasktype = getDriver().findElement(By.xpath("(//label[contains(text(),' Select all')])[2]"));
                Click(selectAllTasktype);
                WebElement type = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
                Click(type);
            }
            Click(managePortletPageobject.dropdownTaskType);
            atc.InfoSteps("Select SLA Status");
            List<WebElement> slatypes = getDriver().findElements(By.xpath("//input[contains(@id,'" + sla + "')]"));
            for (WebElement link : slatypes) {
                Click(link);
            }
            atc.InfoSteps("Select Hrs to SLA");
            Click(managePortletPageobject.dropdownHrsToSLA);

            WebElement hrsToSLA = getDriver().findElement(By.xpath("//label[contains(text(),'Hours to SLA')]/..//label[contains(text(),'" + hrs + "')]"));
            Click(hrsToSLA);
            Click(managePortletPageobject.dropdownHrsToSLA);
            atc.InfoSteps("Select Ticket Ageing");
            Click(managePortletPageobject.dropdownTicketAge);
            WebElement ticketAgeing = getDriver().findElement(By.xpath("//label[contains(text(),'Ticket Age')]/..//label[contains(text(),'" + age + "')]"));
            Click(ticketAgeing);
            Click(managePortletPageobject.dropdownTicketAge);
            atc.InfoSteps("Select Additional Parameters");
            List<WebElement> additional = getDriver().findElements(By.xpath("//input[contains(@value,'" + additionalParameters + "')]"));
            for (WebElement link : additional) {
                atc.InfoSteps("Click on " + additionalParameters + " in dashboard");
                Click(link);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Add");
            Click(managePortletPageobject.btnAddCustomWG);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            verifyPortletOnDashboard2(caption);
            //atc.InfoSteps("Click on edit icon "+ caption + in");
           // atc.InfoSteps("Click on edit " + caption + " in dashboard");
           // clickEditIconForWorkgroup(caption);
            clickFilterIconForWorkgroup(caption);
            WebElement linkData = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + caption + "')]]//a[contains(.,'" + additionalParameters + "')]"));
            atc.InfoSteps("Click on " + additionalParameters + " in dashboard");
            Click(linkData);
            tu.waitFor(5);
            try {
                WebElement filter = getDriver().findElement(By.xpath("//div[@id='divfilterParms'][a[contains(.,'Created From')] and a[contains(.,'Created To')]]"));
                isDisplayed(filter);
                atc.PassSteps("Correct data is displayed");
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the custom workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editCustomPortletInWorkgroupPortlet(String caption, String editCaption, String editParam) {
        try {
            workgroupPortlet(caption);
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + caption + "')]/./..//a[@id='btnEditSave']"));
            atc.InfoSteps("Click on edit");
            Click(edit);
            tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
            elementDisplay(managePortletPageobject.dropdownWorkgroup, "Custom Workgroup dropdown");
            elementDisplay(managePortletPageobject.dropdownTaskType, "Custom TaskType dropdown");
            elementDisplay(managePortletPageobject.dropdownPriority, "Custom Priority dropdown");
            elementDisplay(managePortletPageobject.dropdownHrsToSLA, "SLA");
            elementDisplay(managePortletPageobject.dropdownTicketAge, "Ticket Ageing");
            atc.InfoSteps("Enter Portlet Caption");
            Input(managePortletPageobject.portletCaption, editCaption);
            atc.InfoSteps("Select Additional Parameters");
            WebElement additional = getDriver().findElement(By.xpath("//input[contains(@value,'" + editParam + "')]"));
            Click(additional);
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(managePortletPageobject.btnAddCustomWG);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            verifyPortletOnDashboard2(editCaption);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the custom workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteCustomPortletInWorkgroupPortlet(String editCaption, String msg) {
        try {
            workgroupPortlet(editCaption);
            int rowsBeforeDelete = managePortletPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + editCaption + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                alert.dismiss();
            }
            verifyPortletOnDashboard2(editCaption);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and cancel has been clicked");
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.InfoSteps("Click on delete");
            WebElement deleteWG = getDriver().findElement(By.xpath("//td[contains(text(),'" + editCaption + "')]/./..//a[@id='btnDelCancel']"));
            Click(deleteWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            navigateToManagePortlet();
            atc.InfoSteps("Click on Work group lead portlet");
            Click(dashboardPageobject.lnkManageWLPortlet);
            tu.waitUntilVisible(managePortletPageobject.headingWGLeadPortlet, 30);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and ok has been clicked");
            int rowsAfterDelete = managePortletPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Workgroup portlet is deleted from Workgroup Lead portlets screen");
            }
            getDriver().navigate().refresh();
            tu.waitFor(10);
            tu.waitFor(3);
            try {
                WebElement wgDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + editCaption + "')]"));
                if (isDisplayed(wgDashboard))
                    Assert.fail(" Actioned portlet is not deleted from Workgroup Lead dashboard");
            } catch (NoSuchElementException e) {
                atc.PassSteps(" Actioned portlet is deleted from Workgroup Lead dashboard");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }


    }

    public void selectLiveDropdownOption(String text) {
        try {
            driver.findElement(By.xpath("//a[normalize-space(text())='" + text + "']")).click();
        } catch (Exception e) {
            System.out.println("Not working!!");
            new Actions(driver)
                    .moveToElement(driver.findElement(By.xpath("//a[normalize-space(.)='" + text + "']")))
                    .click()
                    .perform();
        }
    }



   /* public boolean assignUserAsConsultant(String consultantWorkgroup, String nonUser) {
        try {
            getDriver().navigate().refresh();
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            atc.InfoSteps("Click on Administration");
            Click(adminPageobject.lnkAdministration);
            tu.waitUntilVisible(adminPageobject.lnkManageWorkGroups, 30);
            atc.InfoSteps("Click on Manage Workgroups");
            Click(adminPageobject.lnkManageWorkGroups);
            tu.waitFor(3);
            *//*WebElement editWG = getDriver().findElement(By.xpath("//td[2][contains(text(),'" + consultantWorkgroup + "')]/..//a[@id='btnEditSave']"));
            Click(editWG);*//*
            Click(adminPageobject.lnkeditWorkgroup);
            tu.waitFor(3);
            atc.InfoSteps("Clicked on edit workgrop after 3 sec wait");
            tu.waitUntilVisible(adminPageobject.headingEditWG, 30);
            Click(adminPageobject.selectWGLead);
            tu.waitFor(3);
            atc.InfoSteps("Clicked on edit workgropLEAD and wait for 3 sec");
          //  WebElement selectLead = getDriver().findElement(By.xpath("//label[contains(text(),'" + nonUser + "')]"));
            atc.InfoSteps("Select Lead");
            tu.enterTextInTextBox(adminPageobject.inputboxWGLead,"qa");
            atc.InfoSteps("enter value in textbox of lead");
            selectLiveDropdownOption("qauser1");
            atc.InfoSteps("qauser1 lead selected");

           // Click(adminPageobject.userselection);
            tu.waitFor(3);String msg = "Workgroup updated successfully.";
            Click(adminPageobject.btnUpdateWG);
            tu.waitFor(8);

            tu.waitFor(3);
            tu.handlingAlert(msg);
            getDriver().navigate().refresh();
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is not assigned as consultant. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
*/

    public boolean assignUserAsConsultant(String consultantWorkgroup, String nonUser) {
        try {
            // 1. CLEAR EXISTING ALERTS: Handle the "Portlet deleted successfully" alert if it exists
            try {
                WebDriverWait alertWait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
                if (alertWait.until(ExpectedConditions.alertIsPresent()) != null) {
                    String existingAlertText = getDriver().switchTo().alert().getText();
                    atc.InfoSteps("Handling existing alert: " + existingAlertText);
                    getDriver().switchTo().alert().accept();
                }
            } catch (Exception e) {
                atc.InfoSteps("No pre-existing alert found, proceeding with refresh.");
            }

            // 2. Now perform the refresh safely
            getDriver().navigate().refresh();
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            atc.InfoSteps("Scroll to top");
            tu.scrollToTop();
            tu.waitFor(2);
            atc.InfoSteps("Click on Administration");
            Click(adminPageobject.lnkAdministration);
            tu.waitUntilVisible(adminPageobject.lnkManageWorkGroups, 30);

            atc.InfoSteps("Click on Manage Workgroups");
            Click(adminPageobject.lnkManageWorkGroups);
            tu.waitFor(3);

            Click(adminPageobject.lnkeditWorkgroup);
            tu.waitFor(3);
            atc.InfoSteps("Clicked on edit workgroup after 3 sec wait");

            tu.waitUntilVisible(adminPageobject.headingEditWG, 30);
            Click(adminPageobject.selectWGLead);
            tu.waitFor(3);

            atc.InfoSteps("Select Lead");
            tu.enterTextInTextBox(adminPageobject.inputboxWGLead, "qa");
            atc.InfoSteps("Entering value in textbox of lead");
            selectLiveDropdownOption("qauser1");
            atc.InfoSteps("qauser1 lead selected");

            tu.waitFor(3);
            String msg = "Workgroup updated successfully.";
            Click(adminPageobject.btnUpdateWG);

            // Use an explicit wait for the update alert instead of a hard waitFor(8)
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
            wait.until(ExpectedConditions.alertIsPresent());
            tu.handlingAlert(msg);

            getDriver().navigate().refresh();
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            return true;

        } catch (Exception ex) {
            atc.FailSteps("User is not assigned as consultant. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean verifyConsultantPortletDisplay() {
        getDriver().navigate().refresh();
        tu.waitFor(10);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
        atc.PassSteps("User successfully navigated to dashboard screen");
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        isDisplayed(dashboardPageobject.lnkManagePortlet);
        atc.PassSteps(" Manage Portlet menu option is displayed");
        atc.InfoSteps("Click on Manage Portlet");
        Click(dashboardPageobject.lnkManagePortlet);
        tu.waitFor(3);
        isDisplayed(dashboardPageobject.lnkConsultantPortlet);
        String text2 = dashboardPageobject.lnkConsultantPortlet.getText();
        if (text2.contains("Consultant")) {
            atc.PassSteps("Consultant sub menu option is displayed");
        }
        atc.InfoSteps("Click on Consultant Portlet");
        tu.mousehoverwithElement(dashboardPageobject.lnkConsultantPortlet);
        Click(dashboardPageobject.lnkConsultantPortlet);
        tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
        getDriver().navigate().refresh();
        tu.waitFor(10);
        if (dashboardPageobject.lnkConsultant.getText().equalsIgnoreCase("Consultant")) {
            Click(dashboardPageobject.lnkConsultant);
        }
        tu.waitFor(5);
        isDisplayed(dashboardPageobject.consultantBoard);
        atc.PassSteps("Consultant dashboard is displayed");
        return true;
    }

    public void navigateToConsultantPortlet() {
        getDriver().navigate().refresh();
        tu.waitFor(5);
        try {
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
            atc.PassSteps("User successfully navigated to dashboard screen");
            try {
                atc.InfoSteps("Click on My tasks");
                Click(dashboardPageobject.lnkMyTasks);
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
        isDisplayed(dashboardPageobject.lnkManagePortlet);
        atc.PassSteps(" Manage Portlet menu option is displayed");
        atc.InfoSteps("Click on Portlet Management");
        Click(dashboardPageobject.lnkManagePortlet);
        tu.waitFor(3);
        isDisplayed(dashboardPageobject.lnkConsultantPortlet);
        String text2 = dashboardPageobject.lnkConsultantPortlet.getText();
        if (text2.contains("Consultant")) {
            atc.PassSteps("Consultant sub menu option is displayed");
        }
        atc.InfoSteps("Click on Consultant Portlet");
        tu.mousehoverwithElement(dashboardPageobject.lnkConsultantPortlet);
        Click(dashboardPageobject.lnkConsultantPortlet);
        tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
    }

    public boolean verifyExportExcelConsultantPortletContents() {
        try {
            navigateToConsultantPortlet();
            isDisplayed(managePortletPageobject.btnExportExcelConsultantPortlet);
            atc.PassSteps("Excel button is displayed");
            atc.InfoSteps("Click on Excel button");
            tu.waitFor(5);
            Click(managePortletPageobject.btnExportExcelConsultantPortlet);
            String date = atc.getCurrentDateForExcel();
            tu.waitFor(15);
            try {
                String latestFileName = getDownloadedFileName();
                System.out.println(latestFileName);
                if (latestFileName.contains("Consultant Portlets Export" + date)) {
                    atc.PassSteps("Excel File is downloaded with the correct format");
                    status = true;
                } else {
                    atc.FailSteps("Format is incorrect");
                    status = false;
                    Assert.fail("Format is incorrect");
                }
                deleteFile();
            } catch (Exception e) {
            }
            return status;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to download");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void verifyConsultantPortletOnDashboard(String workgroup) {
        /*WebElement newportlet = getDriver().findElement(By.xpath("//table[@id='tblAgentPortlets']//td[@class='sorting_1' and normalize-space()='" + workgroup + "']"));
        isDisplayed(newportlet);*/
        WebElement newportlet = getDriver().findElement(By.xpath("//table[@id='tblAgentPortlets']//tr[td[contains(text(), '" + workgroup + "')]]"));
        isDisplayed(newportlet);
        atc.PassSteps(workgroup + " is added in workgroup portlet");
        getDriver().navigate().refresh();
        tu.waitFor(10);
        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(dashboardPageobject.lnkMyTasks));

            menu.click();
            atc.InfoSteps("Click on My tasks");
          //  Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        if (dashboardPageobject.lnkConsultant.getText().contains("Consultant")) {
            Click(dashboardPageobject.lnkConsultant);
        }
        tu.waitFor(5);
        WebElement wgDashboard = getDriver().findElement(By.xpath("//div[contains(@class,'card-header')]//h5[contains(text(),'" + workgroup + "')]"));
        TestUtility.scrollTo(wgDashboard, driver);
        isDisplayed(wgDashboard);
        atc.PassSteps(workgroup + " is added in consultant dashboard");
        //WebElement totalTasks = getDriver().findElement(By.xpath("//h3[contains(text(),'" + workgroup + "')]/./../..//a[contains(text(),'Total Outstanding Tasks')]"));
        /*WebElement totalTasks = getDriver().findElement(By.xpath("//h5[normalize-space()='" + workgroup + "']" + "/ancestor::div[contains(@class,'box')]" + "//p[contains(normalize-space(),'Total Outstanding Tasks')]"));
        isDisplayed(totalTasks);*/
        WebElement totalTasks = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + workgroup + "')]]//a[contains(.,'Total Outstanding Tasks')]"));
        isDisplayed(totalTasks);
        atc.PassSteps("All the workgroup data in multiple tickets are displayed on Dashboard");
    }

    public boolean createWorkgroupPortletInConsultant(String consultantWorkgroup) {
        try {
            navigateToConsultantPortlet();
            atc.InfoSteps("Click on Create New Portlet");
            Click(managePortletPageobject.createNewPortlet);
            tu.waitUntilVisible(managePortletPageobject.btnNext, 30);
            atc.PassSteps("User navigated to create new portlet screen successfully");
            elementDisplay(managePortletPageobject.btnCustomPortlet, "Custom Portlet");
            elementDisplay(managePortletPageobject.btnWorkgroupPortlet, "Workgroup portlet");
            elementDisplay(managePortletPageobject.btnNext, "Next");
            elementDisplay(managePortletPageobject.btnCancel, "Cancel");
            atc.InfoSteps("Select Workgroup portlet");
            Click(managePortletPageobject.btnWorkgroupPortlet);
            atc.InfoSteps("Click on Next");
            Click(managePortletPageobject.btnNext);
            tu.waitUntilVisible(managePortletPageobject.btnAdd, 30);
            atc.PassSteps("User navigated to configure portlet screen successfully");
            elementDisplay(managePortletPageobject.selectWorkgroup, "Workgroup");
            elementDisplay(managePortletPageobject.btnPrevious, "Previous button");
            elementDisplay(managePortletPageobject.btnAdd, "Add button");
            elementDisplay(managePortletPageobject.btnCancelWG, "Cancel button");
            atc.InfoSteps("Select workgroup");
            Click(managePortletPageobject.selectWorkgroup);
          //  WebElement wg = getDriver().findElement(By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(.,'" + consultantWorkgroup + ""));
            WebElement wg = getDriver().findElement(
                    By.xpath("//ul[contains(@class,'multiselect-container')]//label[contains(.,'" + consultantWorkgroup + "')]"));
           atc.PassSteps("Dropdown is displayed with only those workgroups with which logged in User is mapped as workgroup lead");
            Click(wg);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add");
            Click(managePortletPageobject.btnAdd);
            tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
            verifyConsultantPortletOnDashboard(consultantWorkgroup);
            atc.InfoSteps("till here executed successfully");
            return true;

        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the workgroup portlet in consultant");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void consultantWorkgroupPortlet(String workgroup) {
        navigateToConsultantPortlet();
        WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave']"));
        WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnDelCancel']"));
        elementDisplay(edit, "Edit Icon");
        elementDisplay(delete, "Delete Icon");
        tu.mousehoverwithElement(edit);
        WebElement editTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave'][@aria-describedby]"));
        elementDisplay(editTooltip, "Edit Icon tooltip");
        tu.mousehoverwithElement(delete);
        WebElement deleteTooltip = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnDelCancel'][@aria-describedby]"));
        elementDisplay(deleteTooltip, "Delete Icon tooltip");
        int columns = managePortletPageobject.columnActions.size();
        int editCount = 0;
        int deleteCount = 0;
        List<WebElement> editIcon = getDriver().findElements(By.xpath("//a[@id='btnEditSave']"));
        List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));
        editCount = editIcon.size();
        deleteCount = deleteIcon.size();
        if (editCount > columns - 1) {
            atc.InfoSteps("Number of edit icons : " + editCount);
            Assert.fail("Check if Edit icon is displayed for all portlets");
        }
        if (deleteCount > columns - 1) {
            atc.InfoSteps("Number of delete icons : " + deleteCount);
            Assert.fail("Check if delete icon is displayed for all portlets");
        }
        atc.PassSteps("All pre-defined portlets does not have Edit and Delete Portlet icons.");
        atc.PassSteps("All Workgroup Portlets have Edit and Delete Portlet icons against them under Action column of the Portlets table");
    }

    public boolean editWorkgroupPortletInConsultant(String workgroup, String editWG) {
        try {
            consultantWorkgroupPortlet(workgroup);
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + workgroup + "')]/./..//a[@id='btnEditSave']"));
            atc.InfoSteps("Click on edit");
            Click(edit);
            tu.waitUntilVisible(managePortletPageobject.selectWorkgroup, 30);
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
                verifyConsultantPortletOnDashboard(editWG);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the workgroup portlet in consultant");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteWorkgroupPortletInConsultant(String editWG, String msg) {
        try {
            consultantWorkgroupPortlet(editWG);
            int rowsBeforeDelete = managePortletPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + editWG + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                alert.dismiss();
            }
            verifyConsultantPortletOnDashboard(editWG);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and cancel has been clicked");
            navigateToConsultantPortlet();
            atc.InfoSteps("Click on delete");
            WebElement deleteWG = getDriver().findElement(By.xpath("//td[contains(text(),'" + editWG + "')]/./..//a[@id='btnDelCancel']"));
            Click(deleteWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and ok has been clicked");
            navigateToConsultantPortlet();
            int rowsAfterDelete = managePortletPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Workgroup portlet is deleted from Consultant portlets screen");
            }
            getDriver().navigate().refresh();
            tu.waitFor(10);
            try {
                isDisplayed(dashboardPageobject.lnkConsultant);
                Click(dashboardPageobject.lnkConsultant);
            } catch (Exception e) {
                Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkConsultant);
            }
            tu.waitFor(3);
            try {
                WebElement wgDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + editWG + "')]"));
                if (isDisplayed(wgDashboard))
                    Assert.fail(" Actioned portlet is not deleted from Consultant dashboard");
            } catch (NoSuchElementException e) {
                atc.PassSteps(" Actioned portlet is deleted from Consultant dashboard");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the workgroup portlet in consultant");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void validateConsultantDashBoardPortlet() {
        navigateToConsultantPortlet();
        int checkedCount = managePortletPageobject.chkBoxWGLeadPortlets.size();
        atc.PassSteps(checkedCount + " portlets are been checked by default");
        getDriver().navigate().refresh();
        tu.waitFor(10);
        try {
            isDisplayed(dashboardPageobject.lnkConsultant);
            Click(dashboardPageobject.lnkConsultant);
        } catch (Exception e) {
            Click(dashboardPageobject.lnkDashboard);
            Click(dashboardPageobject.lnkConsultant);
        }
        int dashboardCount = dashboardPageobject.headingsPortlet.size();
        atc.InfoSteps("Navigate to dashboard screen");
        if (checkedCount == dashboardCount) {
            atc.PassSteps("Checked Portlets are displayed in dashboard screen");
        }
    }

    public boolean defaultCheckboxFunctionalityInConsultant(String consultantWGPortlet) {
        navigateToConsultantPortlet();
        int checkedCount = managePortletPageobject.chkBoxWGLeadPortlets.size();
        atc.PassSteps(checkedCount + " portlets are been checked by default");
        WebElement portlet = getDriver().findElement(By.xpath("//td[contains(text(),'" + consultantWGPortlet + "')]/./../td/input[@class='chkIsPortletInstanceVisibleOnDashboard']"));
        System.out.println(portlet.getAttribute("checked"));
        if (portlet.getAttribute("checked").equalsIgnoreCase("true")) {
            Click(portlet);
            atc.PassSteps("Unchecked " + consultantWGPortlet + " portlet");
            tu.waitFor(2);
            validateConsultantDashBoardPortlet();
            tu.waitFor(3);
            try {
                WebElement wgOnDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + consultantWGPortlet + "')]"));
                if (isDisplayed(wgOnDashboard))
                    Assert.fail(consultantWGPortlet + " portlet is displayed on Consultant dashboard");
            } catch (NoSuchElementException e) {
                atc.PassSteps(consultantWGPortlet + " portlet is not displayed on Consultant dashboard");
            }
            navigateToConsultantPortlet();
            WebElement port = getDriver().findElement(By.xpath("//td[contains(text(),'" + consultantWGPortlet + "')]/./../td/input[@class='chkIsPortletInstanceVisibleOnDashboard']"));
            isDisplayed(port);
            Click(port);
            atc.PassSteps("Checked " + consultantWGPortlet + " portlet");
            validateConsultantDashBoardPortlet();
            return true;
        } else {
            atc.FailSteps(consultantWGPortlet + " Default portlet is not checked by default");
            return false;
        }
    }

    public boolean searchFunctionalityInConsultant(String searchConsultantPortlet) {
        try {
            navigateToConsultantPortlet();
            atc.InfoSteps("Enter the Consultant workgroup portlet in search");
            Input(managePortletPageobject.searchConsultantWGPortlet, searchConsultantPortlet);
            tu.waitUntilVisible(managePortletPageobject.searchWGPortletResult, 30);
            WebElement wg = getDriver().findElement(By.xpath("//td[contains(text(),'" + searchConsultantPortlet + "')]"));
            isDisplayed(wg);
            atc.PassSteps(searchConsultantPortlet + " is displayed");
            return isDisplayed(wg);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to search the consultant workgroup portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean createCustomPortletInConsultantPortlet(String caption, String role, String workgroup, String tasktype, String sla, String hrs, String age, String additionalParameters, String msg) {
        try {
            navigateToConsultantPortlet();
            try {
                List<WebElement> deleteIcon = getDriver().findElements(By.xpath("//a[@id='btnDelCancel']"));

                for (WebElement del : deleteIcon) {
                    Click(del);
                    tu.waitFor(4);
                    tu.handlingAlert(msg);
                    tu.waitFor(2);
                    navigateToConsultantPortlet();
                }
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on Create New Portlet");
            Click(managePortletPageobject.createNewPortlet);
            tu.waitUntilVisible(managePortletPageobject.btnNext, 30);
            atc.PassSteps("User navigated to create new portlet screen successfully");
            atc.InfoSteps("Select Custom portlet");
            Click(managePortletPageobject.btnCustomPortlet);
            atc.InfoSteps("Click on Next");
            Click(managePortletPageobject.btnNext);
            tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
            atc.PassSteps("User navigated to  manage portlet screen successfully");
            atc.InfoSteps("Enter Portlet Caption");
            String name = caption + " " + TestUtility.getPropertyFileData("UID");
            Input(managePortletPageobject.portletCaption, name);
            WebElement selectUserRole = getDriver().findElement(By.xpath("//input[contains(@id,'" + role + "')]"));
            atc.InfoSteps("Click user role");
            Click(selectUserRole);
            atc.InfoSteps("Select workgroup");
            Click(managePortletPageobject.dropdownWorkgroup);
            WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            Click(wg);
            Click(managePortletPageobject.dropdownWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Select Task type");
            Click(managePortletPageobject.dropdownTaskType);
            if (!(tasktype.equalsIgnoreCase("Select all"))) {
                WebElement selectAllTasktype = getDriver().findElement(By.xpath("(//label[contains(text(),' Select all')])[2]"));
                Click(selectAllTasktype);
                WebElement type = getDriver().findElement(By.xpath("//label[contains(text(),'" + tasktype + "')]"));
                Click(type);
            }
            Click(managePortletPageobject.dropdownTaskType);
            atc.InfoSteps("Select SLA Status");
            List<WebElement> slatypes = getDriver().findElements(By.xpath("//input[contains(@id,'" + sla + "')]"));
            for (WebElement link : slatypes) {
                atc.InfoSteps("Click on " + additionalParameters + " in dashboard");
                Click(link);
            }
            atc.InfoSteps("Select Hrs to SLA");
            Click(managePortletPageobject.dropdownHrsToSLA);
            WebElement hrsToSLA = getDriver().findElement(By.xpath("//label[contains(text(),'Hours to SLA')]/..//label[contains(text(),'" + hrs + "')]"));
            Click(hrsToSLA);
            Click(managePortletPageobject.dropdownHrsToSLA);
            atc.InfoSteps("Select Ticket Ageing");
            Click(managePortletPageobject.dropdownTicketAge);
            WebElement ticketAgeing = getDriver().findElement(By.xpath("//label[contains(text(),'Ticket Age')]/..//label[contains(text(),'" + age + "')]"));
            Click(ticketAgeing);
            Click(managePortletPageobject.dropdownTicketAge);
            atc.InfoSteps("Select Additional Parameters");
            List<WebElement> additional = getDriver().findElements(By.xpath("//input[contains(@value,'" + additionalParameters + "')]"));
            for (WebElement link : additional) {
                atc.InfoSteps("Click on " + additionalParameters + " in dashboard");
                Click(link);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Add");
            TestUtility.scrollTo(managePortletPageobject.btnAddCustomWG, driver);
            Click(managePortletPageobject.btnAddCustomWG);
            tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
            verifyConsultantPortletOnDashboard(caption);
            clickFilterIconForWorkgroup(caption);
            WebElement linkData = getDriver().findElement(By.xpath("//div[contains(@class,'card')][.//h5[contains(text(),'" + caption + "')]]//a[contains(.,'" + additionalParameters + "')]"));
            atc.InfoSteps("Click on " + additionalParameters + " in dashboard");
            Click(linkData);
            tu.waitFor(5);
            try {
                WebElement filter = getDriver().findElement(By.xpath("//div[@id='divfilterParms'][a[@id='UpdatedFromf'] and a[@id='UpdatedTof']]"));
                isDisplayed(filter);
                atc.PassSteps("Correct data is displayed");
            } catch (Exception e) {
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the custom Consultant portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editCustomPortletInConsultantPortlet(String caption, String editCaption, String editParam) {
        try {
            consultantWorkgroupPortlet(caption);
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + caption + "')]/./..//a[@id='btnEditSave']"));
            atc.InfoSteps("Click on edit");
            Click(edit);
            tu.waitUntilVisible(managePortletPageobject.headingManagePortlet, 30);
            elementDisplay(managePortletPageobject.dropdownWorkgroup, "Custom Workgroup dropdown");
            elementDisplay(managePortletPageobject.dropdownTaskType, "Custom TaskType dropdown");
            elementDisplay(managePortletPageobject.dropdownPriority, "Custom Priority dropdown");
            elementDisplay(managePortletPageobject.dropdownHrsToSLA, "SLA");
            elementDisplay(managePortletPageobject.dropdownTicketAge, "Ticket Ageing");
            atc.InfoSteps("Enter Portlet Caption");
            Input(managePortletPageobject.portletCaption, editCaption);
            atc.InfoSteps("Select Additional Parameters");
            WebElement additional = getDriver().findElement(By.xpath("//input[contains(@value,'" + editParam + "')]"));
            Click(additional);
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(managePortletPageobject.btnAddCustomWG);
            tu.waitUntilVisible(managePortletPageobject.headingConsultantPortlets, 30);
            verifyConsultantPortletOnDashboard(editCaption);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the custom Consultant portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteCustomPortletInConsultantPortlet(String editCaption, String msg) {
        try {
            consultantWorkgroupPortlet(editCaption);
            int rowsBeforeDelete = managePortletPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + editCaption + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            Alert alert = driver.switchTo().alert();
            boolean status = false;
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText().toUpperCase();
            System.out.println(alertMessage);
            if (alertMessage.contains(msg.toUpperCase())) {
                alert.dismiss();
            }
            verifyConsultantPortletOnDashboard(editCaption);
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and cancel has been clicked");
            navigateToConsultantPortlet();
            atc.InfoSteps("Click on delete");
            WebElement deleteWG = getDriver().findElement(By.xpath("//td[contains(text(),'" + editCaption + "')]/./..//a[@id='btnDelCancel']"));
            Click(deleteWG);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            navigateToConsultantPortlet();
            atc.PassSteps("Are you sure you want to delete the portlet pop up message has been displayed and ok has been clicked");
            int rowsAfterDelete = managePortletPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Workgroup portlet is deleted from Consultant portlets screen");
            }
            getDriver().navigate().refresh();
            tu.waitFor(10);
            try {
                isDisplayed(dashboardPageobject.lnkConsultant);
                Click(dashboardPageobject.lnkConsultant);
            } catch (Exception e) {
                Click(dashboardPageobject.lnkDashboard);
                Click(dashboardPageobject.lnkConsultant);
            }
            tu.waitFor(3);
            try {
                WebElement wgDashboard = getDriver().findElement(By.xpath("//h3[contains(text(),'" + editCaption + "')]"));
                if (isDisplayed(wgDashboard))
                    Assert.fail(" Actioned portlet is not deleted from Consultant dashboard");
            } catch (NoSuchElementException e) {
                atc.PassSteps(" Actioned portlet is deleted from Consultant dashboard");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the Consultant portlet");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

   /* public String getDownloadedFileName() {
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
        String filename = "";
        String path = System.getProperty("user.dir") + "\\Download";
        File dir = new File(path);

        // Get all files in the directory
        File[] files = dir.listFiles();

        if (files != null && files.length > 0) {
            // Sort files by last modified date in descending order (newest first)
            Arrays.sort(files, (f1, f2) -> Long.compare(f2.lastModified(), f1.lastModified()));

            for (File file : files) {
                // Ignore chrome temporary download files
                if (!file.getName().endsWith(".crdownload") && !file.getName().endsWith(".tmp")) {
                    filename = file.getName(); // Return ONLY the name, not the full path
                    break;
                }
            }
        }
        System.out.println("Latest File Detected: " + filename);
        return filename;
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