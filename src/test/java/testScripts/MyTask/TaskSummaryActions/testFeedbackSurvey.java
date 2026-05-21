package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.FeedbackComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testFeedbackSurvey extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn", "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }
    @Test(description = "Verify the creation of new task"
            , enabled = true, priority = 1,groups = {"Sanity", "Regression"})
    public void testtestFeedbackSurvey__createNewTaskForFeedbackSurvey() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the creation of new task");
        Allure.step("Verify the creation of new task");
        TestUtility.validateIfTrue(feedbackComponent.testCreateNewTask());
        Allure.step("User is able to create the new Task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create the new Task successfully");
    }

    @Test(description = "Verify User On Task Summary Screen"
            , enabled = true, priority = 2,groups = {"Sanity", "Regression"})
    public void testtestFeedbackSurvey__validateUserOnTaskSummaryScreen() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify User On Task Summary Screen");
        Allure.step("Verify User On Task Summary Screen");
        TestUtility.validateIfTrue(feedbackComponent.validateUserOnTaskSummaryScreen());
        Allure.step("User On Task Summary Screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User On Task Summary Screen");
    }

    @Test(description = "Validate Comment Section is Displaying on Task Summary screen"
            , enabled = true, priority = 3,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateCommentSecDisplaying() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Comment Section is Displaying on Task Summary screen");
        Allure.step("Validate Comment Section is Displaying on Task Summary screen");
        TestUtility.validateIfTrue(feedbackComponent.validateCommentSecDisplaying());
        Allure.step("Comment Section is Displaying on Task Summary screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comment Section is Displaying on Task Summary screen");
    }

    @Test(description = "Validate Templates are displaying in comment section"
            , enabled = true, priority = 4,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateTemplates() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Templates are displaying in comment section");
        Allure.step("Validate Templates are displaying in comment section");
        feedbackComponent.ClickReplyAll();
        Allure.step("Templates are displaying in comment section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Templates are displaying in comment section");
    }

    @Test(description = "Validate user is able to see ToEmail Field"
            , enabled = true, priority = 5,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateToEmailField() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to see ToEmail Field");
        Allure.step("Validate user is able to see ToEmail Field");
        TestUtility.validateIfTrue(feedbackComponent.validateToEmailField());
        Allure.step("user is able to see ToEmail Field", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see ToEmail Field");
    }

    @Test(description = "Validate user is able to see CC Email Field"
            , enabled = true, priority = 6,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateCCEmailField() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to see CC Email Field");
        Allure.step("Validate user is able to see CC Email Field");
        TestUtility.validateIfTrue(feedbackComponent.validateCCEmailField());
        Allure.step("User is able to see CC Email Field", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see CC Email Field");
    }

    @Test(description = "Validate User is able to see BCC Email Field"
            , enabled = true, priority = 7,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateBCCEmailField() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate User is able to see BCC Email Field");
        Allure.step("Validate User is able to see BCC Email Field");
        TestUtility.validateIfTrue(feedbackComponent.validateBCCEmailField());
        Allure.step("User is able to see BCC Email Field", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to see BCC Email Field");
    }

    @Test(description = "Validate template dropdown is opening"
            , enabled = true, priority = 8,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateTemplateDropdown() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate template dropdown is opening");
        Allure.step("Validate template dropdown is opening");
        feedbackComponent.ClickTemplateDropdown();
        TestUtility.validateIfTrue(feedbackComponent.validateTemplateDropdown());
        Allure.step("Template dropdown is opening", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Template dropdown is opening");
    }

    @Test(description = "Validate template dropdown is value Closure Template is displaying"
            , enabled = true, priority = 9,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateClosureTemplateDropdown() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate template dropdown is value Closure Template is displaying");
        Allure.step("Validate template dropdown is value Closure Template is displaying");
        feedbackComponent.ClickTemplateDropdown();
        TestUtility.validateIfTrue(feedbackComponent.validateClosureTemplateDropdown());
        Allure.step("Template dropdown is value Closure Template is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Template dropdown is value Closure Template is displaying");
    }

    @Test(description = "Validate template dropdown is value Feedback Template is displaying"
            , enabled = true, priority = 10,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateFeedbackTemplateDropdown() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate template dropdown is value Feedback Template is displaying");
        Allure.step("Validate template dropdown is value Feedback Template is displaying");
        TestUtility.validateIfTrue(feedbackComponent.validateFeedbackTemplateDropdown());
        Allure.step("Template dropdown is value Feedback Template is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Template dropdown is value Feedback Template is displaying");
    }

    @Test(description = "Validate Add Closure Email template"
            , enabled = true, priority = 11,groups = {"Sanity", "Regression"})
    public void testtestFeedbackSurvey__validateAddClosureEmail() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Add Closure Email template");
        Allure.step("Validate Add Closure Email template");
        feedbackComponent.clickOnCancelButton();
        TestUtility.validateIfTrue(feedbackComponent.addClosureEmail("abc@wns.com"));
        Allure.step("Closure Email template is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Closure Email template is updated successfully");
    }

    @Test(description = "Validate Closure Email template response is updated successfully in comment section"
            , enabled = true, priority = 12,groups = {"Regression"})
    public void testtestFeedbackSurvey__validateClosureCommentUpdate() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Closure Email template response is updated successfully in comment section");
        Allure.step("Validate Closure Email template response is updated successfully in comment section");
        TestUtility.validateIfTrue(feedbackComponent.validateClosureCommentUpdate());
        Allure.step("Closure Email template response is updated successfully in comment section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Closure Email template response is updated successfully in comment section");

    }

    @Test(description = "Validate after Closure Email template response, task is closed"
            , enabled = true, priority = 13,groups = {"Sanity", "Regression"})
    public void testtestFeedbackSurvey__validateTicketStatus() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate after Closure Email template response, task is closed");
        Allure.step("Validate after Closure Email template response, task is closed");
        TestUtility.validateIfTrue(feedbackComponent.validateTicketStatus());
        Allure.step("After Closure Email template response, task is closed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "After Closure Email template response, task is closed");
    }

    @Test(description = "Verify the creation of new task"
            , enabled = true, priority = 14,groups = {"Regression"})
    public void testFeedbackSurvey__testCreateNewTaskFeebackLink() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the creation of new task");
        Allure.step("Verify the creation of new task");
        TestUtility.validateIfTrue(feedbackComponent.testCreateNewTask());
        Allure.step("User is able to create the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create the new master contact successfully");
    }

    @Test(description = "Validate user is able to add feedback template"
            , enabled = true, priority = 15,groups = {"Regression"})
    public void testFeedbackSurvey__addFeebackLinkComment() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to add feedback template");
        Allure.step("Validate user is able to add feedback template");
        TestUtility.validateIfTrue(feedbackComponent.addFeebackLinkComment("abc@wns.com"));
        Allure.step("User is able to add feedback template", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to add feedback template");
    }

    @Test(description = "Validate feedback template response is added in comment section successfully"
            , enabled = true, priority = 16,groups = {"Regression"})
    public void testFeedbackSurvey__validateFeedbackCommentUpdate() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate feedback template response is added in comment section successfully");
        Allure.step("Validate feedback template response is added in comment section successfully");
        TestUtility.validateIfTrue(feedbackComponent.validateFeedbackCommentUpdate());
        Allure.step("Feedback template response is added in comment section successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Feedback template response is added in comment section successfully");
    }

    @Test(description = "Verify the creation of new task"
            , enabled = true, priority = 17,groups = {"Regression"})
    public void testFeedbackSurvey__testCreateNewTaskClosureAddComment() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the creation of new task");
        Allure.step("Verify the creation of new task");
        TestUtility.validateIfTrue(feedbackComponent.testCreateNewTask());
        Allure.step("User is able to create the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create the new master contact successfully");
    }

    @Test(description = "Validate Add Closure Email template using Add Comment section"
            , enabled = true, priority = 18,groups = {"Regression"})
    public void testFeedbackSurvey__validateAddCommentsClosureTemplate() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Add Closure Email template using Add Comment section");
        Allure.step("Validate Add Closure Email template using Add Comment section");
        feedbackComponent.clickOnAddComment();
        TestUtility.validateIfTrue(feedbackComponent.validateAddCommentsClosureTemplate("abc@wns.com"));
        Allure.step("Added Closure Email template using Add Comment section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Added Closure Email template using Add Comment section");
    }

    @Test(description = "Verify the creation of new task Feedback Add Comment"
            , enabled = true, priority = 19,groups = {"Regression"})
    public void testFeedbackSurvey__testCreateNewTaskFeedbackAddComment() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the creation of new task");
        Allure.step("Verify the creation of new task");
        TestUtility.validateIfTrue(feedbackComponent.testCreateNewTask());
        Allure.step("User is able to create the new master contact successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create the new master contact successfully");
    }

    @Test(description = "Validate Add Feedback Email template using Add Comment section"
            , enabled = true, priority = 20,groups = {"Regression"})
    public void testFeedbackSurvey__validateAddCommentsFeedbackTemplate() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Add Feedback Email template using Add Comment section");
        Allure.step("Validate Add Feedback Email template using Add Comment section");
        feedbackComponent.clickOnAddComment();
        TestUtility.validateIfTrue(feedbackComponent.validateAddCommentsFeedbackTemplate("abc@wns.com"));
        Allure.step("Feedback Email template using Add Comment section is added", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Feedback Email template using Add Comment section is added");
    }

    @Test(description = "Validate Rating Response link under Dashboard"
            , enabled = true, priority = 21,groups = {"Regression"})
    public void testFeedbackSurvey__validateRatingResponseLink() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Rating Response link under Dashboard");
        Allure.step("Validate Rating Response link under Dashboard");
        TestUtility.validateIfTrue(feedbackComponent.validateRatingResponseLink());
        Allure.step("Rating Response link under Dashboard is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Rating Response link under Dashboard is displaying");
    }

    @Test(description = "Validate the Rating response dashboard screen displaying"
            , enabled = true, priority = 22,groups = {"Regression"})
    public void testFeedbackSurvey__validateRatingResponseData() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the Rating response dashboard screen displaying");
        Allure.step("Validate the Rating response dashboard screen displaying");
        TestUtility.validateIfTrue(feedbackComponent.validateRatingResponseData("AP-00001500"));
        Allure.step("Rating response dashboard screen displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Rating response dashboard screen displaying");

    }

    @Test(description = "Validate chart view on Rating Response dashboard screen"
            , enabled = true, priority = 23,groups = {"Regression"})
    public void testFeedbackSurvey__validateChartIsVisible() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate chart view on Rating Response dashboard screen");
        Allure.step("Validate chart view on Rating Response dashboard screen");
        TestUtility.validateIfTrue(feedbackComponent.validateChartIsVisible());
        Allure.step("Chart is diplaying on Rating Response dashboard screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Chart is diplaying on Rating Response dashboard screen");
    }

    @Test(description = "Validate Rating Response link on reports screen"
            , enabled = true, priority = 24,groups = {"Regression"})
    public void testFeedbackSurvey__validateRatingResponseReportLink() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Rating Response link on reports screen");
        Allure.step("Validate Rating Response link on reports screen");
        TestUtility.validateIfTrue(feedbackComponent.validateRatingResponseReportLink());
        Allure.step("Rating Response link on reports screen is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Rating Response link on reports screen is displaying");
    }

    @Test(description = "Validate Rating Response report on reports screen is displaying"
            , enabled = true, priority = 25,groups = {"Regression"})
    public void testFeedbackSurvey__validateRatingResponseReportsData() {

        FeedbackComponent feedbackComponent = new FeedbackComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Rating Response report on reports screen is displaying");
        Allure.step("Validate Rating Response report on reports screen is displaying");
        TestUtility.validateIfTrue(feedbackComponent.validateRatingResponseReportsData("AP-00001500"));
        Allure.step("Rating Response report on reports screen is displaying", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Rating Response report on reports screen is displaying");
    }
}