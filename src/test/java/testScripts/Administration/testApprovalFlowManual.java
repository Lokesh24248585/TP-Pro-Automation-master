package testScripts.Administration;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.Administration.ApprovalFlowManualComponent;
import testcomponents.LoginComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testApprovalFlowManual extends SeleniumTestManager {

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

    @Test(description = "Verify on Add Comment Screen, Only 1 checkbox between Notify Approver & Notify Client user can check at same time"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, groups = "LoggedIn")
    public void testOnAddCommentScreenOnlyOneCheckBoxBetweenNotifyApproverAndNotifyClientUserCanCheckAtSameTime(Map<String, String> rowData) {

        ApprovalFlowManualComponent afmc = new ApprovalFlowManualComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate  Only 1 checkbox between Notify Approver & Notify Client user can check at same time");
        Allure.step("Validate  Only 1 checkbox between Notify Approver & Notify Client user can check at same time");
        afmc.testOnAddCommentScreenOnlyoneCheckBoxBetweenNotifyApprovarAndNotifyClientUserCanSelect();
        Allure.step(" Only 1 checkbox between Notify Approver & Notify Client user can check at same time Successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Only 1 checkbox between Notify Approver & Notify Client user can check at same time Successfully");
    }

    @Test(description = "Verify email ids are not auto -populating in TO,CC and BCC"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, groups = "LoggedIn")
    public void testEmailIdsAreNotAutopopulatedInTOCCandBCC(Map<String, String> rowData) {

        ApprovalFlowManualComponent afmc = new ApprovalFlowManualComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Email ids are not auto -populating in TO,CC and BCC");
        Allure.step("Validate Email ids are not auto -populating in TO,CC and BCC");
        afmc.navigateToAddComments();
        afmc.EmailFieldTOCCandBCCareNotAutoPopulatedVerification();
        Allure.step("Email ids are not auto -populating in TO,CC and BCC", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Email ids are not auto -populating in TO,CC and BCC");
    }

    @Test(description = "Verify Content appears in Mail Editor"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, groups = "LoggedIn")
    public void testContentAppearsInMailEditor(Map<String, String> rowData) {

        ApprovalFlowManualComponent afmc = new ApprovalFlowManualComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Content appears in Mail Editor");
        Allure.step("Validate Content appears in Mail Editor");
        afmc.verifyContentAppersInMailEditor(rowData.get("EmailTo"));
        Allure.step("Content appears in Mail Editor Successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Content appears in Mail Editor Successfully");
    }

    @Test(description = "Verify user is able to modify the verbiage of the mail."
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, groups = "LoggedIn")
    public void testUserIsAbleToModifyVerbiageOfTheMail(Map<String, String> rowData) {

        ApprovalFlowManualComponent afmc = new ApprovalFlowManualComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to modify the verbiage of the mail.");
        Allure.step("Validate user is able to modify the verbiage of the mail.");
        afmc.validateUserIsAbleToModifyVerbiageOfTheMail(rowData.get("enterMailEditorData"));
        Allure.step(" User is able to modify the verbiage of the mail successfully.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to modify the verbiage of the mail successfully.");
    }

    @Test(description = "Verify Pop up Message Appears Please ensure that no sensitive PII information is entered in the mail body or included in attachment. with OK under it"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, groups = "LoggedIn")
    public void testUserIsAbleToViewPopupMessage(Map<String, String> rowData) {

        ApprovalFlowManualComponent afmc = new ApprovalFlowManualComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate user is able to view popup message");
        Allure.step("Validate user is able to view popup message");
        afmc.validatePopupMessage(rowData.get("EmailTo"), rowData.get("expectedAlertMsg"), rowData.get("alertMsg"));
        Allure.step("User is able to view popup message successfully.", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to view popup message successfully.");
    }
}