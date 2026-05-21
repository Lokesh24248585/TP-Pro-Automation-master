package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.MyProfilePageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

@Log4j2
public class MyProfileComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static MyProfilePageObject profilePageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;
    WebDriver driver;

    public MyProfileComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        profilePageobject = new MyProfilePageObject(driver);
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

    public void navigateToMyProfile() {
        getDriver().navigate().refresh();
        tu.waitFor(10);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 30);
        atc.InfoSteps("Click on My tasks");
        Click(dashboardPageobject.lnkMyTasks);
        atc.InfoSteps("Click on spanUserName");
        Click(profilePageobject.spanUserName);
        atc.InfoSteps("Click on My Profile");
        Click(profilePageobject.menuMyProfile);

    }

    public boolean testDetailsUpdate(String edit, String firstName, String middleName, String lastName, String suffix, String timeZone, String email, String phoneNumber, String msg) {
        try {
            navigateToMyProfile();
            if (edit.equalsIgnoreCase("Yes")) {
                atc.InfoSteps("Enter First Name");
                Input(profilePageobject.firstName, firstName);
                atc.InfoSteps("Enter middle name");
                Input(profilePageobject.middleName, middleName);
                atc.InfoSteps("Enter last name");
                Input(profilePageobject.lastName, lastName);
                atc.InfoSteps("Select suffix");
                Click(profilePageobject.selectSuffix);
                WebElement suf = getDriver().findElement(By.xpath("//label[contains(text(),'" + suffix + "')]"));
                Click(suf);
                atc.InfoSteps("Enter email");
                Input(profilePageobject.email, email);
            }
            atc.InfoSteps("Select Time zone");
            Click(profilePageobject.selectTimeZone);
            WebElement tz = getDriver().findElement(By.xpath("//label[contains(text(),'" + timeZone + "')]"));
            Click(tz);
            Click(profilePageobject.firstName);
            atc.InfoSteps("Enter phone number");
            Input(profilePageobject.phoneNumber, phoneNumber);
            atc.InfoSteps("Click on Update");
           // Click(profilePageobject.btnUpdate);
            Click(profilePageobject.btnCancel);
            tu.waitFor(4);
          tu.handlingAlert(msg);
            return isDisplayed(dashboardPageobject.lnkMyTasks);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to update the details. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testChangePassword(String OldPassword, String NewPassword, String ConfirmPassword, String Answer) {
        try {
            navigateToMyProfile();
            String domain = profilePageobject.domain.getText();
            atc.InfoSteps("User belongs to " + domain + " domain");
            tu.waitFor(2);
            atc.InfoSteps("Click on Change Password");
            Click(profilePageobject.tabChangePwd);
            tu.waitFor(2);
            if (domain.equalsIgnoreCase("SHAREDSERVICES") || domain.equalsIgnoreCase("WIND")) {
                isDisplayed(profilePageobject.domain);
                atc.PassSteps("Change password screen is disabled for the users logged in using Wind or shared services account");
            } else {
                Input(profilePageobject.oldPassword, OldPassword);
                Input(profilePageobject.newPassword, NewPassword);
                Input(profilePageobject.confirmPassword, ConfirmPassword);
                Click(profilePageobject.securityQuestionDragdown);
                Click(profilePageobject.securityQuestion);
                tu.waitFor(2);
                Click(profilePageobject.securityQuestionDragdown);
                Input(profilePageobject.securityAnswer, Answer);
                tu.waitFor(1);
                Click(profilePageobject.btnCancel2);
                tu.waitFor(2);
                atc.PassSteps("User is able to update the Password");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Error occurred in Change Password tab. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}