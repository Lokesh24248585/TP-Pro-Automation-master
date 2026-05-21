package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.QuickEditComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testQuickEdit extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to click on Edit Pensil Icon"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleToClickOnEditTaskPensilIcon(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to click on Edit Pensil Icon");
        Allure.step("Verify user is able to click on Edit Pensil Icon");
        QeComponent.testUserIsAbletoClikOnEditTaskIcon();
        extentTest.log(Status.INFO, "User Has Cliked On Edit Task Icon");
        Allure.step("user is able to click on Edit Pensil Icon", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Verify user is able to click on Edit Pensil Icon");
    }

    @Test(description = "Verify user is able to Replay ReplayAll Forward"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleToReplay_ReplayALL_Forward(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to Replay ReplayAll Forward");
        Allure.step("Verify user is able to Replay ReplayAll Forward");
        QeComponent.testUserIsAbletoReplayReplayAllForwardToThecommentsInEditTaskScreen();
        Allure.step("Verify user is able to Replay ReplayAll Forward", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Verify user is able to Replay ReplayAll Forward");
    }

    @Test(description = "Verify that the user is able to Edit the editable fields under  the ‘Task Attribute” section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleTOEditTheEditableFieldsunderTheTaskAttribute(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to Edit the editable fields under  the ‘Task Attribute” section");
        Allure.step("Verify that the user is able to Edit the editable fields under  the ‘Task Attribute” section");
        QeComponent.testUserIsAbletoEditTheEditableFiledsUnderTheTaskAttributeSection();
        Allure.step("Verify that the user is able to Edit the editable fields under  the ‘Task Attribute” section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Verify that the user is able to Edit the editable fields under  the ‘Task Attribute” section");
    }

    @Test(description = "Verify that the user is able to add/delete  the ‘Attachments”  in the Edit Task screen "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleToAddOrDeleteTheAttachementInTheEditTaskScreenn(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to add/delete  the ‘Attachments”  in the Edit Task screen");
        Allure.step("Verify that the user is able to add/delete  the ‘Attachments”  in the Edit Task screen");
        QeComponent.testUserIsAbleToAddOrDeleteAttachmentsOnEditTaskIcon(props.getProperty("FileForAttachment"));

        extentTest.log(Status.PASS, "Verify that the user is able to add/delete  the ‘Attachments”  in the Edit Task screen");
    }

    @Test(description = "Verify that the user is able to Edit the Summary & Description  in the Edit Task screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleToEditTheSummaryAndDescriptionInTheEditTaskScreen(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to Edit the Summary & Description  in the Edit Task screen");
        Allure.step("Verify that the user is able to Edit the Summary & Description  in the Edit Task screen");
        QeComponent.testUserIsAbletoEditSummaryAndDescriptionInEditTaskScreen();
        Allure.step("Verify that the user is able to Edit the Summary & Description  in the Edit Task screen", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Verify that the user is able to Edit the Summary & Description  in the Edit Task screen");
    }

    @Test(description = "Verify that the user is able to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking'  & 'Approval History in the Comments section"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserIsAbleToViewAllTheCommentsNotesAuditTrialTimeTrackingAndApprovalHistory(Map<String, String> rowData) {

        QuickEditComponent QeComponent = new QuickEditComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the user is able to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking'  & 'Approval History");
        Allure.step("Verify that the user is able to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking'  & 'Approval History");
        QeComponent.testUserIsAbletoViewCommentsNotesAuditTrialTimeTrackingApprovalHistory();
        Allure.step(" user is able to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking'  & 'Approval History in the Comments section", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Verify that the user is able to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking");
    }
}