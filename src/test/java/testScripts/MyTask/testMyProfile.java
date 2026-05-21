package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.MyProfileComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testMyProfile extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"LoggedIn","Sanity","Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Verify Update Button in My profile"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testMyProfile__test_verify_my_profile_update_button(Map<String, String> rowData) {

        MyProfileComponent profileComponent = new MyProfileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Update Button in My profile");
        Allure.step("Verify Update Button in My profile");
        TestUtility.validateIfTrue(profileComponent.testDetailsUpdate(rowData.get("Edit"), rowData.get("FirstName"), rowData.get("MiddleName"), rowData.get("LastName"), rowData.get("Suffix"), rowData.get("TimeZone"), rowData.get("Email"), rowData.get("PhoneNumber"), rowData.get("msgDetailsUpdated")));
        Allure.step("User is able to update the profile successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to update the profile successfully");
    }

    @Test(description = "Verify Change Password in My profile"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testMyProfile__test_verify_my_profile_change_password(Map<String, String> rowData) {

        MyProfileComponent profileComponent = new MyProfileComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Change Password in My profile");
        Allure.step("Verify Change Password in My profile");
        TestUtility.validateIfTrue(profileComponent.testChangePassword(rowData.get("OldPassword"), rowData.get("NewPassword"), rowData.get("ConfirmPassword"), rowData.get("Answer")));
        Allure.step("Change password screen is disabled for shared-services/wind users", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Change password screen is disabled for shared-services/wind users");
    }
}