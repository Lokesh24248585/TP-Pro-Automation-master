package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.CommentsComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testCommentsSection extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn" , "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify the Reply Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnGroups = "LoggedIn",groups = {"Sanity", "Regression"})
    public void testCommentsSection__test_verify_reply_comments(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        CommentsComponent commentsComponent = new CommentsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Reply Functionality");
        Allure.step("Verify the Reply Functionality");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(commentsComponent.testReply(rowData.get("To"), rowData.get("CC"), rowData.get("BCC"), rowData.get("Comment"), rowData.get("Attach"), props.getProperty("taskFile"), rowData.get("msgReply")));
        Allure.step("User is able to reply successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to reply successfully");
    }

    @Test(description = "Verify the Reply All Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testCommentsSection__test_verify_reply_comments",groups = {"Regression"})
    public void testCommentsSection__test_verify_replyAll_comments(Map<String, String> rowData) {

        CommentsComponent commentsComponent = new CommentsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Reply All Functionality");
        Allure.step("Verify the Reply All Functionality");
        TestUtility.validateIfTrue(commentsComponent.testReplyAll(rowData.get("ReplyAllTo"), rowData.get("ReplyAllCC"), rowData.get("ReplyAllBCC"), rowData.get("ReplyAllComment"), rowData.get("ReplyAllAttach"), props.getProperty("taskFile"), rowData.get("msgReply")));
        Allure.step("User is able to reply all successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to reply all successfully");
    }

    @Test(description = "Verify the Forward Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testCommentsSection__test_verify_reply_comments",groups = {"Regression"})
    public void testCommentsSection__test_verify_Forward_comments(Map<String, String> rowData) {

        CommentsComponent commentsComponent = new CommentsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Forward Functionality");
        Allure.step("Verify the Forward Functionality");
        TestUtility.validateIfTrue(commentsComponent.testForward(rowData.get("ForwardTo"), rowData.get("ForwardCC"), rowData.get("ForwardBCC"), rowData.get("ForwardComment"),
                rowData.get("ForwardAttach"), props.getProperty("taskFile"), rowData.get("msgReply")));
        Allure.step("User is able to Forward successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to Forward successfully");
    }

    @Test(description = "Verify the Comment Deletion Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnGroups = "LoggedIn",groups = {"Regression"})
    public void testCommentsSection__test_verify_delete_comment(Map<String, String> rowData) {

        CommentsComponent commentsComponent = new CommentsComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Comment Deletion Functionality");
        Allure.step("Verify the Comment Deletion Functionality");
        TestUtility.validateIfTrue(commentsComponent.testDeleteComment(rowData.get("msgDelete"), rowData.get("msgConfirmedDeletion")));
        Allure.step("Comment is deleted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comment is deleted successfully");
    }
}