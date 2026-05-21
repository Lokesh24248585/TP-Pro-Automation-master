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
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.AutoAllocationPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;

@Log4j2
public class AutoAllocationComponent<CreatePageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static AutoAllocationPageObject autoallocationpageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static AdministrationPageObjects pageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public AutoAllocationComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        autoallocationpageobject = new AutoAllocationPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }


    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.createPageobject = (CreatePageObject) pageobject;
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

    public boolean testMandatoryFieldsForAutoAllocation() {
        try {
            TestUtility.scrollTo(autoallocationpageobject.autoAllocationMenu, getDriver());
            Click(autoallocationpageobject.autoAllocationMenu);
            tu.waitFor(2);
            Click(autoallocationpageobject.addAutoAllocationRule);
            tu.waitFor(2);
            tu.waitUntilVisible(autoallocationpageobject.submitButton, 20);
            Click(autoallocationpageobject.submitButton);
            tu.waitUntilVisible(autoallocationpageobject.errorMessage, 30);
            return isDisplayed(autoallocationpageobject.errorMessage);
        } catch (Exception ex) {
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

    public boolean testVerifyColumns() {
        try {
            TestUtility.scrollTo(autoallocationpageobject.ruleCategoryLabel, getDriver());
            tu.waitFor(2);
            elementDisplay(autoallocationpageobject.ruleCategoryLabel, "Rule Category");
            elementDisplay(autoallocationpageobject.contentLabel, "Content");
            elementDisplay(autoallocationpageobject.taskWorkGroupLabel, "Task Workgroup");
            elementDisplay(autoallocationpageobject.assigneeLabel, "Assignee");
            elementDisplay(autoallocationpageobject.operationsLabel, "Operations");
            elementDisplay(autoallocationpageobject.editButton, "Edit Button");
            elementDisplay(autoallocationpageobject.deleteButton, "Delete button");
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testExportExcel() {
        try {
            TestUtility.scrollTo(autoallocationpageobject.searchField, getDriver());
            tu.waitFor(3);
            atc.InfoSteps("Click on Export excel button");
            Click(autoallocationpageobject.exportExcel);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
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

    public boolean testDeleteButton(String search) {
        try {
            atc.InfoSteps("Click on AutoAllocation Menu");
            Click(autoallocationpageobject.autoAllocationMenu);
            tu.waitFor(5);
            TestUtility.scrollTo(autoallocationpageobject.searchField, getDriver());
            Input(autoallocationpageobject.searchField, search);
            TestUtility.scrollTo(autoallocationpageobject.deleteButton, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Delete button");
            Click(autoallocationpageobject.deleteButton);
            tu.waitFor(2);
            atc.InfoSteps("Click OK on the alert");
            Alert alert = getDriver().switchTo().alert();
            if (alert != null) {
                alert.accept();  // Click OK on the alert
            }
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean navigateToAdministration() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(pageobject.lnkAdministration, 30);
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Administration");
            Allure.step("Click on Administration");
            log.info("Click on Administration");
            try {
                Click(pageobject.lnkAdministration);
            } catch (Exception e) {
                Click(pageobject.lnkAdministration);
            }
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    public boolean testCreateAutoAllocationRule(String category, String workgroup, String text) {
        try {
            navigateToAdministration();
            atc.InfoSteps("Click on AutoAllocation Menu");
            Click(autoallocationpageobject.autoAllocationMenu);
            tu.waitFor(2);
            atc.InfoSteps("Click on Add AutoAllocation Rule");
            Click(autoallocationpageobject.addAutoAllocationRule);
            tu.waitFor(2);
            TestUtility.scrollTo(autoallocationpageobject.category, getDriver());
            tu.waitFor(1);
            atc.InfoSteps("Fill all the mandatory fields");
            atc.InfoSteps("Select category");
            selectValueFromDropDown(autoallocationpageobject.category, category);
            tu.waitFor(1);
            atc.InfoSteps("Select workgroup");
            selectValueFromDropDown(autoallocationpageobject.workgroup, workgroup);
            atc.InfoSteps("Select assignee");
            Click(autoallocationpageobject.assignee);
            tu.waitFor(2);
            WebElement assignee = getDriver().findElement(By.xpath("//label[contains(text(),'" + TestUtility.getPropertyFileData("Username") + "')]"));
            Click(assignee);
            atc.InfoSteps("Enter content");
            Click(autoallocationpageobject.content);
            atc.InfoSteps("Enter some text input");
            Input(autoallocationpageobject.content, text);
            tu.waitFor(1);
            atc.InfoSteps("Click on submit button");
            Click(autoallocationpageobject.submitButton);
            tu.waitFor(1);
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testEditButton(String search, String email) {
        try {
            TestUtility.scrollTo(autoallocationpageobject.searchField, getDriver());
            Input(autoallocationpageobject.searchField, search);
            atc.InfoSteps("Click on edit button");
            Click(autoallocationpageobject.editButton);
            TestUtility.scrollTo(autoallocationpageobject.submitButton, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Enter email");
            Input(autoallocationpageobject.content, email);
            atc.InfoSteps("Click on submit button");
            Click(autoallocationpageobject.submitButton);
            tu.waitFor(5);
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAutoAllocationRule() {
        try {
            navigateToAdministration();
            atc.InfoSteps("Click on AutoAllocation Menu");
            Click(autoallocationpageobject.autoAllocationMenu);
            tu.waitUntilVisible(autoallocationpageobject.addAutoAllocationRule, 45);
            atc.InfoSteps("Click on Add AutoAllocation Rule");
            Click(autoallocationpageobject.addAutoAllocationRule);
            tu.waitFor(1);
            TestUtility.scrollTo(autoallocationpageobject.submitButton, getDriver());
            tu.waitFor(2);
            tu.waitUntilVisible(autoallocationpageobject.submitButton, 45);
            atc.InfoSteps("Click on submit button");
            Click(autoallocationpageobject.submitButton);
            tu.waitUntilVisible(autoallocationpageobject.errorMessage, 30);
            atc.InfoSteps("Error Message is displayed");
            return isDisplayed(autoallocationpageobject.errorMessage);
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testSearchField(String text2) {
        try {

            TestUtility.scrollTo(autoallocationpageobject.searchField, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on search field");
            Click(autoallocationpageobject.searchField);
            tu.waitFor(2);
            atc.InfoSteps("Type 'By Email' in the Search field");
            //autoallocationpageobject.searchField.sendKeys("By Email");
            Input(autoallocationpageobject.searchField, text2);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testColumns() {
        try {
            navigateToAdministration();
            atc.InfoSteps("Click on AutoAllocation Menu");
            Click(autoallocationpageobject.autoAllocationMenu);
            return true;
        } catch (Exception ex) {
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}