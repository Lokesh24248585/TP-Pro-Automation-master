package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testTaskSummaryScreen extends SeleniumTestManager {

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

    @Test(description = "Verify that User is able to add comment using Add Comment functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTaskSummaryScreen__test_verify_add_comment_functionality(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Task Attribute Details for newly created task");
        Allure.step("Verify Task Attribute Details for newly created task");
        TestUtility.validateIfTrue(taskSummaryComponent.testAddCommentFunctionality());
        Allure.step("Task Attribute details are same as provided", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task Attribute details are same as provided");
    }

    @Test(description = "Verify that User is able to add comment using Add Comment functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testTaskSummaryScreen__test_verify_add_comment_functionality",groups = {"Sanity", "Regression"})
    public void testTaskSummaryScreen__test_add_comment(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Task Attribute Details for newly created task");
        Allure.step("Verify Task Attribute Details for newly created task");
        TestUtility.validateIfTrue(taskSummaryComponent.testAddComment(rowData.get("To"), rowData.get("CC"), rowData.get("Comments"), rowData.get("msgEditTask")));
        Allure.step("Task Attribute details are same as provided", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task Attribute details are same as provided");
    }

    @Test(description = "Verify that mandatory mail fields are empty error message is displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTaskSummaryScreen__test_mail_fields_empty(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that mandatory mail fields are empty error message is displayed");
        Allure.step("Verify that mandatory mail fields are empty error message is displayed");
        TestUtility.validateIfTrue(taskSummaryComponent.testMandatoryFields());
        Allure.step("Mandatory mail fields are empty error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatory mail fields are empty error message is displayed");
    }

    @Test(description = "Verify that To field empty error message is displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTaskSummaryScreen__test_to_field_empty(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that To field empty error message is displayed");
        Allure.step("Verify that To field empty error message is displayed");
        TestUtility.validateIfTrue(taskSummaryComponent.testToFieldEmpty(rowData.get("CC"), rowData.get("Comments")));
        Allure.step("To field empty error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To field empty error message is displayed");
    }

    @Test(description = "Verify that User is able to add comment without email using Add Comment functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTaskSummaryScreen__test_add_comment_without_email(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that User is able to add comment without email using Add Comment functionality");
        Allure.step("Verify that User is able to add comment without email using Add Comment functionality");
        TestUtility.validateIfTrue(taskSummaryComponent.testAddCommentWithoutEmail(rowData.get("msgEditTask")));
        Allure.step("User is able to add comment without email using Add Comment functionality", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to add comment without email using Add Comment functionality");
    }

    @Test(description = "Verify that User is able to add comment without notifying client using Add Comment functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testTaskSummaryScreen__test_add_comment_without_notifying_Client(Map<String, String> rowData) {

        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that User is able to add comment without notifying client using Add Comment functionality");
        Allure.step("Verify that User is able to add comment without notifying client using Add Comment functionality");
        TestUtility.validateIfTrue(taskSummaryComponent.testAddCommentWithoutNotifyingClient(rowData.get("To"), rowData.get("CC"), rowData.get("Comments"), rowData.get("msgEditTask")));
        Allure.step("User is able to add comment without notifying client using Add Comment functionality", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to add comment without notifying client using Add Comment functionality");
    }
}