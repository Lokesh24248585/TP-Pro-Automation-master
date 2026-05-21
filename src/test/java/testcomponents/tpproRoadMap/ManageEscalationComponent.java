package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.tpproRoadMap.ManageEscalationPageObject;
import testcomponents.ApplicationTestComponents;

@Log4j2
public class ManageEscalationComponent extends SeleniumWebActionManager implements ITestComponent {

    public static ManageEscalationPageObject manageEscalationPageObject;
    public static FindTasksPageObject findTaskPageobject;
    public  static DashBoardPageObject dashBoardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    ApplicationTestComponents atc = new ApplicationTestComponents();
    public static ExtentTest extentTest;

    WebDriver driver;
    public void elementDisplay(WebElement element, String label){
        tu.validateElement(element);
        extentTest.log(Status.PASS, label+" field is displayed");
        Allure.step(label+" field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label+" field is displayed");
    }
    public ManageEscalationComponent(WebDriver driver, ExtentTest extentTest){
        this.driver = driver;
        manageEscalationPageObject = new ManageEscalationPageObject(driver);
        findTaskPageobject=new FindTasksPageObject(driver);
        dashBoardPageobject=new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        this.extentTest =extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.manageEscalationPageObject = (ManageEscalationPageObject) pageobject;
    }

    public void testManageEscalationTriggerMenuAppearUnderAdminTab() {
        try{
            TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks,driver);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Administration link");
            Allure.step("Click on Administration link");
            log.info("Click on Administration link");
            clickOnIcon(manageEscalationPageObject.lnkAdministration);
            atc.InfoSteps("User clicked on Administration link");
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Manage Escalation Trigger");
            Allure.step("Click on Manage Escalation Trigger");
            log.info("Click on Manage Escalation Trigger");
            Click(manageEscalationPageObject.lnkManageTriggerEscalation);
            tu.waitFor(3);
            atc.InfoSteps("User Clicked on Manager Trigger Escalation");
            tu.waitUntilVisible(manageEscalationPageObject.ManageEscalationTab,10);
            atc.PassSteps("User is able to see Manage escalation tab");
            extentTest.log(Status.INFO, "Manage Escalation Trigger Menu appear under Admin Tab.");
            Allure.step("Manage Escalation Trigger Menu appear under Admin Tab.");
            log.info("Manage Escalation Trigger Menu appear under Admin Tab.");
            atc.PassSteps(" Manage Escalation Trigger Menu appear under Admin Tab");
        }catch (Exception ex) {
            atc.FailSteps(" Manage Escalation Trigger Menu does not appear under Admin Tab. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void testonManageEscalationScreen__underOperationswehavetwoActioniconEditandDelete() {
        try{
            TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks,driver);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Administration link");
            Allure.step("Click on Administration link");
            log.info("Click on Administration link");
            clickOnIcon(manageEscalationPageObject.lnkAdministration);
            tu.waitFor(3);
            atc.InfoSteps("User Clicked on Administration link");
            extentTest.log(Status.INFO, "Click on Manage Escalation Trigger");
            Allure.step("Click on Manage Escalation Trigger");
            log.info("Click on Manage Escalation Trigger");
            Click(manageEscalationPageObject.lnkManageTriggerEscalation);
            tu.waitFor(3);
            atc.InfoSteps("User is on Manage Trigger Escalation tab");
            tu.waitUntilVisible(manageEscalationPageObject.editActionBtn,10);
            IsEnabled(manageEscalationPageObject.editActionBtn);
            extentTest.log(Status.INFO, "Edit Action Button Is Visible and Enabled");
            Allure.step("Edit Action Button Is Visible and Enabled");
            log.info("Edit Action Button Is Visible and Enabled");
            atc.PassSteps("Edit Action Button Is Visible and Enabled");
            tu.waitUntilVisible(manageEscalationPageObject.DeleteActionBtn,10);
            extentTest.log(Status.INFO, "Delete Action Button Is Visible and Enabled");
            Allure.step("Delete Action Button Is Visible and Enabled");
            log.info("Delete Action Button Is Visible and Enabled");
            atc.PassSteps("Delete Action Button Is Visible and Enabled");
            atc.PassSteps(" Both Edit Action Button And Delete Action button are Visible and Enabled");
        }catch (Exception ex) {
            atc.FailSteps("Both Edit Action Button And Delete Action button are Not Visible and Enabled. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void test_UserNavigatesTo_EditEscalationMatrixScreen_andUpdateEscalationSuccessfully(String createdEmail,String updatedEmail,String updatedCC,String updatedTaskType) {
        try{
            Input(manageEscalationPageObject.txtSearchEscalationTrigger,createdEmail);
            tu.waitFor(5);
            tu.waitFor(3);
            Click(manageEscalationPageObject.editActionBtn);
            atc.InfoSteps("User has Clicked Edit Action Button ");
            tu.waitFor(15);
            tu.waitUntilVisible(manageEscalationPageObject.editEscalationPage,15);
            atc.InfoSteps("User is On edit Escalation Page");
            tu.waitFor(5);
            Input(manageEscalationPageObject.txtEmailTo,updatedEmail);
            tu.waitFor(5);
            atc.InfoSteps("user has entered new mail id in EmailTO field");
            Input(manageEscalationPageObject.txtEmailCC,updatedCC);
            tu.waitFor(5);
            atc.InfoSteps("user has entered new mail id in EmailCC field");
            selectValueFromDropDown(manageEscalationPageObject.taskTypeDropDown,updatedTaskType);
            tu.waitFor(5);
            atc.InfoSteps("user has updated new task Type");
            TestUtility.scrollTo(manageEscalationPageObject.btnUpdateEscalation,getDriver());
            tu.waitFor(5);
            Click(manageEscalationPageObject.btnUpdateEscalation);
            tu.waitFor(5);
            tu.handlingAlert("Escalation updated successfully");
            atc.PassSteps("User has updated Escalation successfully ");
            atc.PassSteps(" user navigates to Edit Escalation Matrix screen. and Escalation updated successfully");
        }catch (Exception ex) {
            atc.FailSteps(" user does not navigates to Edit Escalation Matrix screen and Escalation does not updated. : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void test_UserIsAbleTOAddNewEscalation(String workGroup,String taskType,String fieldName,String fieldValue,String emailTO,String emailCC,String Escalationtype,String hrs,String minute) {
        try{
            TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks,driver);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Administration link");
            Allure.step("Click on Administration link");
            log.info("Click on Administration link");
            clickOnIcon(manageEscalationPageObject.lnkAdministration);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Manage Escalation Trigger");
            Allure.step("Click on Manage Escalation Trigger");
            log.info("Click on Manage Escalation Trigger");
            Click(manageEscalationPageObject.lnkManageTriggerEscalation);
            tu.waitFor(3);
            atc.InfoSteps("User clicked on Manage Escalation Trigger ");
            Click(manageEscalationPageObject.addNewEscalation);
            atc.InfoSteps("User clicked on Add New Escalation ");
            selectValueFromDropDown(manageEscalationPageObject.workGroupDropDown,workGroup);
            atc.InfoSteps("user selected"+workGroup+"From workgroup Dropdown");
            tu.waitFor(5);
            selectValueFromDropDown(manageEscalationPageObject.taskTypeDropDown,taskType);
            atc.InfoSteps("user selected "+taskType+" From taskType Dropdown");
            tu.waitFor(5);
            selectValueFromDropDown(manageEscalationPageObject.fieldNameDropDown,fieldName);
            atc.InfoSteps("user selected "+fieldName+" From fieldName Dropdown");
            tu.waitFor(10);
            selectValueFromDropDown(manageEscalationPageObject.fielValueDropDown,fieldValue);
            atc.InfoSteps("user selected "+fieldValue+" From fieldValue Dropdown");
            tu.waitFor(5);
            Input(manageEscalationPageObject.txtEmailTo,emailTO);
            atc.InfoSteps("User has entered Email id  in EmailTO Field ");
            tu.waitFor(5);
            Input(manageEscalationPageObject.txtEmailCC,emailCC);
            atc.InfoSteps("User has entered Email id  in EmailCC Field ");
            tu.waitFor(5);
            selectValueFromDropDown(manageEscalationPageObject.escalationTypeDropDown,Escalationtype);
            atc.InfoSteps("user selected "+Escalationtype+" From Escalationtype Dropdown");
            tu.waitFor(5);
            selectValueFromDropDown(manageEscalationPageObject.hoursDropDown,hrs);
            atc.InfoSteps("user selected "+hrs+" From hrs Dropdown");
            tu.waitFor(5);
            selectValueFromDropDown(manageEscalationPageObject.minuteDropDown,minute);
            atc.InfoSteps("user selected "+minute+" From minute Dropdown");
            tu.waitFor(5);
            TestUtility.scrollTo(manageEscalationPageObject.createEscalationTriggerBtn,getDriver());
            tu.waitFor(5);
            Click(manageEscalationPageObject.createEscalationTriggerBtn);
            atc.InfoSteps("user has clicked on createEscalationTriggerBtn ");
            tu.waitFor(5);
            tu.handlingAlert("Escalation Trigger added successfully");
            atc.PassSteps("Escalation Trigger added successfully");
            atc.PassSteps("User is able to add New Escalation");
        }catch (Exception ex) {
            atc.FailSteps("User is does not able to add New Escalation : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void testTheDeleteFunctionality_OnManageEscalationScreen(String searchEscalationTrigger) {
        try{
            Input(manageEscalationPageObject.txtSearchEscalationTrigger,searchEscalationTrigger);
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Delete Action Button");
            Allure.step("Click on Delete Action Button");
            log.info("Click on Delete Action Button");
            Click(manageEscalationPageObject.DeleteActionBtn);
            atc.InfoSteps("User has Clicked on Delete Action Button");
            tu.waitFor(3);
            tu.handlingAlert("Are you sure you want to delete this Escalation Trigger?");
            tu.waitFor(3);
            atc.InfoSteps("Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared");
            atc.InfoSteps("User Is Able to delete The Escalation trigger");
        }catch (Exception ex) {
            atc.FailSteps("User Is Not Able to delete The Escalation trigger. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void confirmDeleteEscalationTrigger(String searchEscalationTrigger)
    {
        atc.InfoSteps("Search the required escalation");
        Input(manageEscalationPageObject.txtSearchEscalationTrigger,searchEscalationTrigger);
        tu.waitFor(3);
        try {
            WebElement escalationTriggerCreated = driver.findElement(By.xpath("//td[normalize-space()='"+searchEscalationTrigger+"']"));
            tu.waitUntilVisible(escalationTriggerCreated,10);
            Assert.fail("Esclation Trigger is not deleted");
        }catch (Exception e)
        {
            atc.PassSteps("Esclation Trigger is Deleted ");
        }
    }

    public void test_PopupMessageAppears__AreyousurewanttodeletewithOKbutton() {
        try{
            tu.waitFor(3);
            extentTest.log(Status.INFO, "Click on Delete Action Button");
            Allure.step("Click on Delete Action Button");
            log.info("Click on Delete Action Button");
            Click(manageEscalationPageObject.DeleteActionBtn);
            atc.InfoSteps("User has Clicked on Delete Action Button");
            tu.waitFor(3);
            String expectedAlertMsg = "Are you sure you want to delete this Escalation Trigger?";
            Alert alert = driver.switchTo().alert();
            // Capturing alert message.
            String alertMessage = driver.switchTo().alert().getText();
            System.out.println(alertMessage);
            tu.waitFor(3);
            if (alertMessage.equalsIgnoreCase(expectedAlertMsg))
            {
                atc.PassSteps("Pop up message appears: 'Are you sure want to delete' with OK button. ");
            }else{
                atc.FailSteps("Pop up message does not appears: Are you sure want to delete with OK button.");
            }
            driver.switchTo().alert().dismiss();
            tu.waitFor(3);
            atc.InfoSteps("Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared");
            extentTest.log(Status.INFO, "Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared");
            Allure.step("Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared");
            log.info("Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared");
            atc.PassSteps("Are you sure you want to delete this Escalation Trigger? Alert Popup Appeared Successfully");
        }catch (Exception ex) {
            atc.FailSteps("Are you sure you want to delete this Escalation Trigger? Alert Popup does not Appeared. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
        }
    }

    public void testupdatedDetails(String updatedEmail) {
        Input(manageEscalationPageObject.txtSearchEscalationTrigger,updatedEmail);
        try{
            WebElement escalationTriggerCreated = driver.findElement(By.xpath("//td[normalize-space()='"+updatedEmail+"']"));
            tu.waitUntilVisible(escalationTriggerCreated,10);
            atc.PassSteps("Escalation Trigger is Updated ");
        }catch (Exception e)
        {
            Assert.fail("Escalation Trigger is not Updated");
        }
    }
}