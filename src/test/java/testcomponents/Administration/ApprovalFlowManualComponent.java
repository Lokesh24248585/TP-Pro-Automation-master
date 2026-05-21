package testcomponents.Administration;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.*;
import org.testng.Assert;
import pageobject.Administration.ApprovalFlowManualPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.util.List;

@Log4j2
public class ApprovalFlowManualComponent extends SeleniumWebActionManager implements ITestComponent {

    public static ApprovalFlowManualPageObject approvalFlowManualPageObject;
    public static FindTasksPageObject findTaskPageobject;
    public static DashBoardPageObject dashBoardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static ExtentTest extentTest;

    TestUtility tu = new TestUtility();
    ApplicationTestComponents atc = new ApplicationTestComponents();

    WebDriver driver;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public ApprovalFlowManualComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        approvalFlowManualPageObject = new ApprovalFlowManualPageObject(driver);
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
        this.approvalFlowManualPageObject = (ApprovalFlowManualPageObject) pageobject;
    }

    public void navigateToFindTasks() {
        getDriver().navigate().refresh();
        tu.waitFor(10);
        tu.waitUntilVisible(dashBoardPageobject.lnkMyTasks, 30);
        TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks, getDriver());
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashBoardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        tu.waitUntilClickable(dashBoardPageobject.lnkFindTasks, 10);
        extentTest.log(Status.INFO, "Click on Find Tasks");
        Allure.step("Click on Find Tasks");
        log.info("Click on Find Tasks");
        Click(dashBoardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
        extentTest.log(Status.PASS, "User is on Find Tasks Screen");
        Allure.step("User is on Find Tasks Screen", io.qameta.allure.model.Status.PASSED);
        log.info("User is on Find Tasks Screen");
    }


    public void navigateToAddComments() {
        navigateToFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);
        Input(findTaskPageobject.search, "AIE-");
        tu.waitFor(10);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        WebElement wg = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a[contains(text(),'-')])[1]"));
        tu.waitUntilVisible(wg, 45);
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount = rows.size();
        System.out.println(rowcount);
        tu.waitFor(3);
        for (int i = 1; i < rowcount; i++) {
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[@class=' Task']/a"));
            WebElement hierarchy = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[4]"));
            if (tasks.getText().contains("AIE")) {
                if (!(hierarchy.getText().contains("-"))) {
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        String task = getTask.getText();
                        TestUtility.setPropertyFileData("task", task);
                        break;
                    }
                }
            }
        }

        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        WebElement task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + TestUtility.getPropertyFileData("task") + "')]"));
        tu.waitFor(5);
        Click(task);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
        tu.waitFor(20);
        Click(approvalFlowManualPageObject.addComments);
        tu.waitFor(10);
    }

    public void testOnAddCommentScreenOnlyoneCheckBoxBetweenNotifyApprovarAndNotifyClientUserCanSelect() {
        try {
            tu.waitFor(5);
            Click(approvalFlowManualPageObject.notifyApproverUnchekedBox);
            atc.InfoSteps("User has clicked on notify Approver CheckBox");
            tu.waitFor(5);
            validateOnlyOneCheckBoxIsSelected();
            Click(approvalFlowManualPageObject.notifyClientunChekedBox);
            atc.InfoSteps("User has clicked on notify Client CheckBox");
            tu.waitFor(5);
            validateOnlyOneCheckBoxIsSelected();
            atc.PassSteps("Only 1 checkbox between Notify Approver & Notify Client user can check at same time");
        } catch (Exception ex) {
            atc.FailSteps(" Only 1 checkbox between Notify Approver & Notify Client user can Not check at same time. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
        }
    }

    public void validateOnlyOneCheckBoxIsSelected() {
        if (approvalFlowManualPageObject.notifyApproverUnchekedBox.isSelected() && approvalFlowManualPageObject.notifyClientunChekedBox.isSelected()) {
            System.out.println("Error : Both CheckBoxes Are Selected");
            Assert.fail("Error : Both CheckBoxes Are Selected");
        } else {
            System.out.println("Success : Only one check Box is selected");
            atc.PassSteps("Success : Only one check Box is selected");
        }
    }

    public void EmailFieldTOCCandBCCareNotAutoPopulatedVerification() {
        tu.waitFor(5);
        String textValueOfEmailTOField = approvalFlowManualPageObject.txtEmailTO.getAttribute("value");
        if (textValueOfEmailTOField.isEmpty()) {
            System.out.println("Email ID TO Text Filed Is Not AutoPopulated");
            atc.PassSteps("Email ID TO Text Filed Is Not AutoPopulated");
        } else {
            System.out.println("Email ID TO Text Filed Is  AutoPopulated");
            Assert.fail("Email ID TO Text Filed Is  AutoPopulated");
            atc.FailSteps("Email ID TO Text Filed Is  AutoPopulated");
        }

        String textValueOfEmailCCField = approvalFlowManualPageObject.txtEmailCC.getAttribute("value");

        if (textValueOfEmailCCField.isEmpty()) {
            System.out.println("Email ID CC Text Filed Is Not AutoPopulated");
            atc.PassSteps("Email ID CC Text Filed Is Not AutoPopulated");
        } else {
            System.out.println("Email ID CC Text Filed Is  AutoPopulated");
            Assert.fail("Email ID CC Text Filed Is  AutoPopulated");
            atc.FailSteps("Email ID CC Text Filed Is  AutoPopulated");
        }

        String textValueOFEmailBCCFiled = approvalFlowManualPageObject.txtEmailBCC.getAttribute("value");

        if (textValueOFEmailBCCFiled.isEmpty()) {
            System.out.println("Email ID BCC Text Filed Is Not AutoPopulated");
            atc.PassSteps("Email ID BCC Text Filed Is Not AutoPopulated");
        } else {
            System.out.println("Email ID BCC Text Filed Is  AutoPopulated");
            Assert.fail("Email ID CC Text Filed Is  AutoPopulated");
            atc.FailSteps("Email ID CC Text Filed Is  AutoPopulated");
        }
    }

    public void verifyContentAppersInMailEditor(String EmailTo) {
        try {
            tu.waitFor(5);
            Click(approvalFlowManualPageObject.notifyApproverUnchekedBox);
            atc.InfoSteps("User has clicked on notify Approver CheckBox");
            tu.waitFor(5);
            Input(approvalFlowManualPageObject.txtEmailTO, EmailTo);
            atc.InfoSteps("User has entered mail Id in EMail TO TextBox");
            tu.waitFor(5);
            Click(approvalFlowManualPageObject.selectTemplateDropdown);
            atc.InfoSteps("User has selected Approver mail from Template Dropdown");
            tu.waitFor(5);
            Click(approvalFlowManualPageObject.ApproverMail);
            tu.waitFor(5);
            validateContentAppearsInMailEditor();
            tu.waitFor(5);
        } catch (Exception ex) {
            atc.FailSteps(" Content Does Not Appear In Mail editor. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
        }
    }

    static String mailEditorContent;

    public void validateContentAppearsInMailEditor() {
        tu.waitFor(5);
        mailEditorContent = approvalFlowManualPageObject.mailEditorTxt.getText();
        if (!mailEditorContent.isEmpty()) {
            System.out.println("Mail Editor Contains data");
            atc.PassSteps("Content Appears In mail editor ");

        } else {
            System.out.println("Mail Editor does not Contains data ");
            Assert.fail("Mail Editor does not Contains data ");
        }
    }

    public void validateUserIsAbleToModifyVerbiageOfTheMail(String enterMailEditorData) {
        tu.waitFor(5);
        Input(approvalFlowManualPageObject.mailEditorTextBox, enterMailEditorData + mailEditorContent);
        tu.waitFor(5);
        //verify that entered data is displayed in Mail Editor
        String enteredData = approvalFlowManualPageObject.mailEditorTextBox.getText();
        if (enteredData.contains(enterMailEditorData)) {
            System.out.println("User is Able to modify Mail Editor Field");
            atc.PassSteps("User is Able to modify Mail Editor Field");
        } else {
            System.out.println("User is Not Able to modify Mail Editor Field");
            Assert.fail("User is Not Able to modify Mail Editor Field");
            atc.FailSteps("User is Not Able to modify Mail Editor Field");
        }
    }

    public void validatePopupMessage(String EmailTo, String expectedAlertMsg, String alertMsg) {
        tu.waitFor(5);
        Click(approvalFlowManualPageObject.notifyApproverUnchekedBox);
        atc.InfoSteps("User has clicked on notify Approver CheckBox");
        tu.waitFor(5);
        Input(approvalFlowManualPageObject.txtEmailTO, EmailTo);
        atc.InfoSteps("User has entered mail Id in EMail TO TextBox");
        tu.waitFor(5);
        TestUtility.scrollTo(approvalFlowManualPageObject.updateCommentBtn, getDriver());
        tu.waitFor(2);
        Click(approvalFlowManualPageObject.updateCommentBtn);
        tu.waitFor(5);
        try {
            Alert alert = driver.switchTo().alert();
            String actualAlertmessage = alert.getText();
            System.out.println("Alert message : " + actualAlertmessage);

            if (actualAlertmessage.equals(expectedAlertMsg)) {
                System.out.println("Alert message is as expected");
                atc.PassSteps("Alert message is as expected");
            } else {

                System.out.println("Alert Message is Not As Expected");
                Assert.fail("Alert Message is Not As Expected");
            }
            alert.accept();
            tu.waitFor(5);
            tu.handlingAlert(alertMsg);
            atc.PassSteps("Pop up Message Appears Please ensure that no sensitive PII information is entered in the mail body or included in attachment. with OK under it");
        } catch (NoAlertPresentException e) {
            System.out.println("Alert popup is not present");
            atc.FailSteps("Alert popup is not present");
        }
    }
}