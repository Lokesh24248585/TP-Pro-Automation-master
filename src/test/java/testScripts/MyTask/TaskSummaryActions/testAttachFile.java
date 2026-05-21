package testScripts.MyTask.TaskSummaryActions;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.AttachFileComponent;
import testcomponents.MyTasks.FindTasksComponent;
import testcomponents.MyTasks.TaskSummaryComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAttachFile extends SeleniumTestManager {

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

    @Test(description = "Verify the Attach File Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2,groups = {"Regression"})
    public void testAttachFile__test_verify_file_not_attached(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        TaskSummaryComponent taskSummaryComponent = new TaskSummaryComponent(tc.getDriver(), extentTest);
        AttachFileComponent fileComponent = new AttachFileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the File not attached alert message");
        Allure.step("Verify the File not attached alert message");
        TestUtility.validateIfTrue(findTaskComponent.testSearchTaskInFindTasks(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        TestUtility.validateIfTrue(taskSummaryComponent.testActionIcons());
        TestUtility.validateIfTrue(fileComponent.testFileNotAttached(rowData.get("msgFileNotAttached")));
        Allure.step("File not attached alert message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File not attached alert message is displayed");
    }

    @Test(description = "MyTasks_TC_155_Verify the Cancel Attach File Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testAttachFile__test_verify_file_not_attached",groups = {"Regression"})
    public void testAttachFile__test_verify_cancel_file_attachment(Map<String, String> rowData) {

        AttachFileComponent fileComponent = new AttachFileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_155_Verify the Cancel Attach File Functionality");
        Allure.step("MyTasks_TC_155_Verify the Cancel Attach File Functionality");
        TestUtility.validateIfTrue(fileComponent.testCancelFileAttachment());
        Allure.step("MyTasks_TC_155_User navigated to Task summary screen successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_155_User navigated to Task summary screen successfully");
    }

    @Test(description = "MyTasks_TC_151_Verify the Attach File Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})//dpened=testAttachFile__test_verify_cancel_file_attachment
    public void testAttachFile__test_verify_file_attached(Map<String, String> rowData) {

        AttachFileComponent fileComponent = new AttachFileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_151_Verify the Attach File Functionality");
        Allure.step("MyTasks_TC_151_Verify the Attach File Functionality");
        TestUtility.validateIfTrue(fileComponent.testAttachFile(props.getProperty("taskFile"), rowData.get("msgFileAttached")));
        Allure.step("MyTasks_TC_151_File is attached successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_151_File is attached successfully");
    }

    @Test(description = "Verify the Comments section is updated or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAttachFile__test_verify_file_attached", groups = {"Regression"})
    public void testAttachFile__test_verify_updated_file_attached_actions_in_comments(Map<String, String> rowData) {

        AttachFileComponent fileComponent = new AttachFileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Comments section is updated or not");
        Allure.step("Verify the Comments section is updated or not");
        TestUtility.validateIfTrue(fileComponent.testUpdatedFileAttachmentActionInComments(rowData.get("Download")));
        Allure.step("Comments section is updated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Comments section is updated successfully");
    }

    @Test(description = "Verify the Remove File Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testAttachFile__test_verify_file_attached",groups = {"Sanity", "Regression"})//dtestAttachFile__test_verify_updated_file_attached_actions_in_comments
    public void testAttachFile__test_verify_file_removed(Map<String, String> rowData) {

        AttachFileComponent fileComponent = new AttachFileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Remove File Functionality");
        Allure.step("Verify the Remove File Functionality");
        TestUtility.validateIfTrue(fileComponent.testRemoveFile(rowData.get("msgDelete"), rowData.get("msgConfirmedDeletion")));
        Allure.step("File is removed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is removed successfully");
    }

    @Test(description = "MyTasks_TC_153_Verify the Updated Recently Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testAttachFile__test_verify_file_removed",groups = {"Regression"})
    public void testAttachFile__test_verify_updated_recently_list(Map<String, String> rowData) {

        FindTasksComponent findTaskComponent = new FindTasksComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "MyTasks_TC_153_Verify the Attached File Task Details");
        Allure.step("MyTasks_TC_153_Verify the Attached File Task Details");
        TestUtility.validateIfTrue(findTaskComponent.testTaskInUpdatedRecentlySection(TestUtility.getPropertyFileData("NewTask"), TestUtility.getPropertyFileData("TaskID")));
        Allure.step("MyTasks_TC_153_User is able to navigate to the corresponding task successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "MyTasks_TC_153_User is able to navigate to the corresponding task successfully");
    }
}