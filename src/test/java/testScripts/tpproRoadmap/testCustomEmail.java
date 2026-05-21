package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.CustomEmailComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testCustomEmail extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = "LoggedIn")
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to send mail in edit mode using edit icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testCustomEmail__navigateToFindTaskScreenToSendMailUsingEditIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to send mail in edit mode using edit icon");
        Allure.step("Verify user is able to navigate to find tasks screen to send mail in edit mode using edit icon");
        emailComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to send mail in edit mode using edit icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to send mail in edit mode using edit icon successfully");
    }

    @Test(description = "Verify user is able to open a task  to send mail in edit mode using edit icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingEditIcon")
    public void testCustomEmail__openTaskToSendMailUsingEditIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task  to send mail in edit mode using edit icon");
        Allure.step("Verify user is able to open a task  to send mail in edit mode using edit icon");
        emailComponent.getRequiredTask();
        Allure.step("User is able to  open a task  to send mail in edit mode using edit icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task  to send mail in edit mode using edit icon successfully");
    }

    @Test(description = "Verify user is able to open the task in edit mode to send mail using edit icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testCustomEmail__openTaskToSendMailUsingEditIcon")
    public void testCustomEmail__editTaskUsingEditIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open the task in edit mode to send mail using edit icon");
        Allure.step("Verify user is able to open the task in edit mode to send mail using edit icon");
        emailComponent.editTaskUsingEditIcon();
        Allure.step("User is able to open the task in edit mode to send mail using edit icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open the task in edit mode to send mail using edit icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in edit mode using edit icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testCustomEmail__editTaskUsingEditIcon")
    public void testCustomEmail__verifyConfiguredTemplatesToSendMailUsingEditIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in edit mode using edit icon");
        Allure.step("Verify user is able to get the configured templates to send mail in edit mode using edit icon");
        emailComponent.verifyConfiguredTemplates();
        Allure.step("User is able to get the configured templates to send mail in edit mode using edit icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in edit mode using edit icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in edit mode using edit icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testCustomEmail__verifyConfiguredTemplatesToSendMailUsingEditIcon")
    public void testCustomEmail__selectTemplateToSendMailUsingEditIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in edit mode using edit icon");
        Allure.step("Verify user is able to get the configured templates to send mail in edit mode using edit icon");
        emailComponent.selectTemplate();
        Allure.step("User is able to get the configured templates to send mail in edit mode using edit icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in edit mode using edit icon successfully");
    }

    @Test(description = "Verify user is able to enter details and send mail in task edit mode"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testCustomEmail__selectTemplateToSendMailUsingEditIcon")
    public void testCustomEmail__verifySendMailInEditMode(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to enter details and send mail in task edit mode");
        Allure.step("Verify user is able to enter details and send mail in task edit mode");
        TestUtility.validateIfTrue(emailComponent.testSendMailInEditMode(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("msgEditTask")));
        Allure.step("User is able to enter details and send mail in task edit mode successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to enter details and send mail in task edit mode successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Add Comment Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingEditIcon")
    public void testCustomEmail__navigateToFindTaskScreenToSendMailUsingAddCommentIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Add Comment Icon");
        Allure.step("Verify user is able to navigate to find tasks screen to send mail in task read only mode using Add Comment Icon");
        emailComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to send mail in task read only mode using Add Comment Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to send mail in task read only mode using Add Comment Icon successfully");
    }

    @Test(description = "Verify user is able to open a task  to send mail in task read only mode using Add Comment Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingAddCommentIcon")
    public void testCustomEmail__openTaskToSendMailUsingAddCommentIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task  to send mail in task read only mode using Add Comment Icon");
        Allure.step("Verify user is able to open a task  to send mail in task read only mode using Add Comment Icon");
        emailComponent.getRequiredTask();
        Allure.step("User is able to  open a task  to send mail in task read only mode using Add Comment Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task  to send mail in task read only mode using Add Comment Icon successfully");
    }

    @Test(description = "Verify user is able to open the task in task read only mode to send mail using Add Comment Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testCustomEmail__openTaskToSendMailUsingAddCommentIcon")
    public void testCustomEmail__editTaskUsingAddCommentIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open the task in task read only mode to send mail using Add Comment Icon");
        Allure.step("Verify user is able to open the task in task read only mode to send mail using Add Comment Icon");
        emailComponent.editTaskUsingAddCommentIcon();
        Allure.step("User is able to open the task in task read only mode to send mail using Add Comment Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open the task in task read only mode to send mail using Add Comment Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testCustomEmail__editTaskUsingAddCommentIcon")
    public void testCustomEmail__verifyConfiguredTemplatesToSendMailUsingAddCommentIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon");
        emailComponent.verifyConfiguredTemplates();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Add Comment Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Add Comment Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testCustomEmail__verifyConfiguredTemplatesToSendMailUsingAddCommentIcon")
    public void testCustomEmail__selectTemplateToSendMailUsingAddCommentIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Add Comment Icon");
        emailComponent.selectTemplate();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Add Comment Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Add Comment Icon successfully");
    }

    @Test(description = "Verify user is send mail in task read only mode and through add comment icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testCustomEmail__selectTemplateToSendMailUsingAddCommentIcon")
    public void testCustomEmail__verifySendMailThroughAddComment(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is send mail in task read only mode and through add comment icon");
        Allure.step("Verify user is send mail in task read only mode and through add comment icon");
        TestUtility.validateIfTrue(emailComponent.testSendMailThroughAddComment(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("sensitiveInfo"), rowData.get("msgCommentAdded")));
        Allure.step("User is able to send mail through add comment successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to send mail through add comment successfully");
    }

    @Test(description = "Verify the data populated in the Shift wise Ticket volume Report for email task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testCustomEmail__getEmailTask(Map<String, String> rowData) {
        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the data populated in the Shift wise Ticket volume Report for email task");
        Allure.step("Verify the data populated in the Shift wise Ticket volume Report for email task");
        emailComponent.getEmailTask(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"));
        Allure.step("The data displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply Icon");
        Allure.step("Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply Icon");
        emailComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to send mail in task read only mode using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to send mail in task read only mode using Reply Icon successfully");
    }

    @Test(description = "Verify user is able to open a task  to send mail in task read only mode using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyIcon")
    public void testCustomEmail__openTaskToSendMailUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task  to send mail in task read only mode using Reply Icon");
        Allure.step("Verify user is able to open a task  to send mail in task read only mode using Reply Icon");
        emailComponent.getRequiredTask(); //uncommted the code to get required task
        Allure.step("User is able to  open a task  to send mail in task read only mode using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task  to send mail in task read only mode using Reply Icon successfully");
    }

    @Test(description = "Verify comment tab is already selected or not to send mail using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testCustomEmail__openTaskToSendMailUsingReplyIcon")
    public void testCustomEmail__verifyCommentTabForUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify comment tab is already selected or not to send mail using Reply Icon");
        Allure.step("Verify comment tab is already selected or not to send mail using Reply Icon");
        emailComponent.validateCommentTab();
        Allure.step("Comment tab is already selected or not to send mail using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comment tab is already selected or not to send mail using Reply Icon successfully");
    }

    @Test(description = "Verify user is able to open the task in task read only mode to send mail using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17, dependsOnMethods = "testCustomEmail__verifyCommentTabForUsingReplyIcon")
    public void testCustomEmail__editTaskUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open the task in task read only mode to send mail using Reply Icon");
        Allure.step("Verify user is able to open the task in task read only mode to send mail using Reply Icon");
        emailComponent.editTaskUsingReplyIcon();
        Allure.step("User is able to open the task in task read only mode to send mail using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open the task in task read only mode to send mail using Reply Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testCustomEmail__editTaskUsingReplyIcon")
    public void testCustomEmail__verifyConfiguredTemplatesToSendMailUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon");
        emailComponent.verifyConfiguredTemplates();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Reply Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testCustomEmail__verifyConfiguredTemplatesToSendMailUsingReplyIcon")
    public void testCustomEmail__selectTemplateToSendMailUsingReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Reply Icon");
        emailComponent.selectTemplate();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Reply Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Reply Icon successfully");
    }

    @Test(description = "Verify user is send mail in task read only mode and through reply icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testCustomEmail__selectTemplateToSendMailUsingReplyIcon")
    public void testCustomEmail__verifySendMailThroughReplyIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is send mail in task read only mode and through reply icon");
        Allure.step("Verify user is send mail in task read only mode and through reply icon");
        TestUtility.validateIfTrue(emailComponent.testSendMailThroughReply(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("msgEditTask")));
        Allure.step("User is able to send mail through reply successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to send mail through reply successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply All Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyIcon")
    public void testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply All Icon");
        Allure.step("Verify user is able to navigate to find tasks screen to send mail in task read only mode using Reply All Icon");
        emailComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to send mail in task read only mode using Reply All Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to send mail in task read only mode using Reply All Icon successfully");
    }

    @Test(description = "Verify user is able to open a task  to send mail in task read only mode using Reply All Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyAllIcon")
    public void testCustomEmail__openTaskToSendMailUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task  to send mail in task read only mode using Reply All Icon");
        Allure.step("Verify user is able to open a task  to send mail in task read only mode using Reply All Icon");
        emailComponent.getRequiredTask(); //uncommted code
        Allure.step("User is able to  open a task  to send mail in task read only mode using Reply All Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task  to send mail in task read only mode using Reply All Icon successfully");
    }

    @Test(description = "Verify comment tab is already selected or not to send mail using ReplyAll Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testCustomEmail__openTaskToSendMailUsingReplyAllIcon")
    public void testCustomEmail__verifyCommentTabForUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify comment tab is already selected or not to send mail using ReplyAll Icon");
        Allure.step("Verify comment tab is already selected or not to send mail using ReplyAll Icon");
        emailComponent.validateCommentTab();
        Allure.step("Comment tab is already selected or not to send mail using ReplyAll Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comment tab is already selected or not to send mail using ReplyAll Icon successfully");
    }

    @Test(description = "Verify user is able to open the task in task read only mode to send mail using Reply All Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testCustomEmail__verifyCommentTabForUsingReplyAllIcon")
    public void testCustomEmail__editTaskUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open the task in task read only mode to send mail using Reply All Icon");
        Allure.step("Verify user is able to open the task in task read only mode to send mail using Reply All Icon");
        emailComponent.editTaskUsingReplyAllIcon();
        Allure.step("User is able to open the task in task read only mode to send mail using Reply All Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open the task in task read only mode to send mail using Reply All Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testCustomEmail__editTaskUsingReplyAllIcon")
    public void testCustomEmail__verifyConfiguredTemplatesToSendMailUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon");
        emailComponent.verifyConfiguredTemplates();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Reply All Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Reply All Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testCustomEmail__verifyConfiguredTemplatesToSendMailUsingReplyAllIcon")
    public void testCustomEmail__selectTemplateToSendMailUsingReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Reply All Icon");
        emailComponent.selectTemplate();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Reply All Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Reply All Icon successfully");
    }

    @Test(description = "Verify user is send mail in task read only mode and through reply all all icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testCustomEmail__selectTemplateToSendMailUsingReplyAllIcon")
    public void testCustomEmail__verifySendMailThroughReplyAllIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is send mail in task read only mode and through reply all icon");
        Allure.step("Verify user is send mail in task read only mode and through reply all icon");
        TestUtility.validateIfTrue(emailComponent.testSendMailThroughReplyAll(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("msgEditTask")));
        Allure.step("User is able to send mail through reply all successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to send mail through reply all successfully");
    }

    @Test(description = "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingReplyAllIcon")
    public void testCustomEmail__navigateToFindTaskScreenToSendMailUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to find tasks screen to send mail in task read only mode using Forward Icon");
        Allure.step("Verify user is able to navigate to find tasks screen to send mail in task read only mode using Forward Icon");
        emailComponent.navigateToFindTasks();
        Allure.step("User is able to navigate to find tasks screen to send mail in task read only mode using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to find tasks screen to send mail in task read only mode using Forward Icon successfully");
    }

    @Test(description = "Verify user is able to open a task  to send mail in task read only mode using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testCustomEmail__navigateToFindTaskScreenToSendMailUsingForwardIcon")
    public void testCustomEmail__openTaskToSendMailUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open a task  to send mail in task read only mode using Forward Icon");
        Allure.step("Verify user is able to open a task  to send mail in task read only mode using Forward Icon");
        emailComponent.getRequiredTask();//uncommted
        Allure.step("User is able to  open a task  to send mail in task read only mode using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open a task  to send mail in task read only mode using Forward Icon successfully");
    }

    @Test(description = "Verify comment tab is already selected or not to send mail using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testCustomEmail__openTaskToSendMailUsingForwardIcon")
    public void testCustomEmail__verifyCommentTabForUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify comment tab is already selected or not to send mail using Forward Icon");
        Allure.step("Verify comment tab is already selected or not to send mail using Forward Icon");
        emailComponent.validateCommentTab();
        Allure.step("Comment tab is already selected or not to send mail using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comment tab is already selected or not to send mail using Forward Icon successfully");
    }

    @Test(description = "Verify user is able to open the task in task read only mode to send mail using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testCustomEmail__verifyCommentTabForUsingForwardIcon")
    public void testCustomEmail__editTaskUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to open the task in task read only mode to send mail using Forward Icon");
        Allure.step("Verify user is able to open the task in task read only mode to send mail using Forward Icon");
        emailComponent.editTaskUsingForwardIcon();
        Allure.step("User is able to open the task in task read only mode to send mail using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to open the task in task read only mode to send mail using Forward Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 32, dependsOnMethods = "testCustomEmail__editTaskUsingForwardIcon")
    public void testCustomEmail__verifyConfiguredTemplatesToSendMailUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon");
        emailComponent.verifyConfiguredTemplates();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Forward Icon successfully");
    }

    @Test(description = "Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testCustomEmail__verifyConfiguredTemplatesToSendMailUsingForwardIcon")
    public void testCustomEmail__selectTemplateToSendMailUsingForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon");
        Allure.step("Verify user is able to get the configured templates to send mail in task read only mode using Forward Icon");
        emailComponent.selectTemplate();
        Allure.step("User is able to get the configured templates to send mail in task read only mode using Forward Icon successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to get the configured templates to send mail in task read only mode using Forward Icon successfully");
    }

    @Test(description = "Verify user is send mail in task read only mode and through Forward icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 34, dependsOnMethods = "testCustomEmail__selectTemplateToSendMailUsingForwardIcon")
    public void testCustomEmail__verifySendMailThroughForwardIcon(Map<String, String> rowData) {

        CustomEmailComponent emailComponent = new CustomEmailComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is send mail in task read only mode and through Forward icon");
        Allure.step("Verify user is send mail in task read only mode and through Forward icon");
        TestUtility.validateIfTrue(emailComponent.testSendMailThroughForward(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("msgEditTask")));
        Allure.step("User is able to send mail through Forward successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to send mail through Forward successfully");
    }
}