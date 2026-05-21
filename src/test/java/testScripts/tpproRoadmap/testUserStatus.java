package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.ApplicationTestComponents;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.UserStatusComponent;
import testconfig.SeleniumTestManager;

import java.text.ParseException;
import java.util.Map;

public class testUserStatus extends SeleniumTestManager {

    String otherUser;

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

    @Test(description = "Verify user is able to change the User Status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyUserStatusChange(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to change the User Status");
        Allure.step("Verify user is able to change the User Status");
        TestUtility.validateIfTrue(usComponent.testChangeUserStatus(rowData.get("UpdateToBusy"), rowData.get("UpdateToOffline"), rowData.get("msgUpdateStatus")));
        Allure.step("User is able to change the user status successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to change the user status successfully");
    }

    @Test(description = "Verify user is able to allocate task to user with any type of status"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyTaskAllocationToUser(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to allocate task to user with any type of status");
        Allure.step("Verify user is able to allocate task to user with any type of status");
        TestUtility.validateIfTrue(usComponent.testTaskAllocationToUser(rowData.get("msgUpdateStatus")));
        Allure.step("User is able to change the user status successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to change the user status successfully");
    }

    @Test(description = "Verify  user is able to generate Agent Availability Report for selected Agents and Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyAgentAvailabilityReport(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify  user is able to generate Agent Availability Report for selected Agents and Dates");
        Allure.step("Verify  user is able to generate Agent Availability Report for selected Agents and Dates");
        TestUtility.validateIfTrue(usComponent.testAgentAvailabilityReport(rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("year"), rowData.get("todate"), rowData.get("tomonth"), rowData.get("agent")));
        Allure.step("User is able to generate Agent Availability Report for selected Agents and Dates successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate Agent Availability Report for selected Agents and Dates successfully");
    }

    @Test(description = "Verify Login time in Report when user has not logged in to app"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyAgentAvailabilityReportForNonLoggedUser(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Login time in Report when user has not logged in to app");
        Allure.step("Verify Login time in Report when user has not logged in to app");
        TestUtility.validateIfTrue(usComponent.testAgentAvailabilityReportForNonLoggedUser(rowData.get("fromdate"), rowData.get("frombeforemonth"), rowData.get("year"), rowData.get("todate"), rowData.get("tobeforemonth"), rowData.get("notLoggedUser")));
        Allure.step("User is able to generate blank Agent Availability Report for selected Agents and Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to generate blank Agent Availability Report for selected Agents and Dates");
    }

    @Test(description = "Verify the grid view of the Agent Availability in Create New Task screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyGridViewOfAgentAvailabilityInCreateNewTask(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the grid view of the Agent Availability in Create New Task screen");
        Allure.step("Verify the grid view of the Agent Availability in Create New Task screen");
        TestUtility.validateIfTrue(usComponent.testAgentAvailabilityInCreateNewTask(rowData.get("workgroup")));
        Allure.step("The grid view of the Agent Availability in Create New Task screen is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The grid view of the Agent Availability in Create New Task screen is displayed successfully");
    }

    @Test(description = "Verify the grid view of the Agent Availability in Edit Task screen"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyGridViewOfAgentAvailabilityInEditTask(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the grid view of the Agent Availability in Edit Task screen");
        Allure.step("Verify the grid view of the Agent Availability in Edit Task screen");
        TestUtility.validateIfTrue(usComponent.testAgentAvailabilityInEditTask());
        Allure.step("The grid view of the Agent Availability in Edit Task screen is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The grid view of the Agent Availability in Edit Task screen is displayed successfully");
    }

    @Test(description = "Verify the Log Out Date if the User is still online/logged in"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyLogoutDateForLoggedInUser(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the Log Out Date if the User is still online/logged in");
        Allure.step("Verify the Log Out Date if the User is still online/logged in");
        TestUtility.validateIfTrue(usComponent.testLogoutForLoggedInUser(rowData.get("msgUpdateStatus")));
        Allure.step("The logout date field is remained blank", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The logout date field is remained blank");
    }

    @Test(description = "Verify Login-Logout"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__testLogoutForOtherUser(Map<String, String> rowData) throws ParseException {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        ApplicationTestComponents atc = new ApplicationTestComponents();
        extentTest.log(Status.INFO, "Verify Login-Logout");
        Allure.step("Verify Login-Logout");
        loginComponent.testLogout();
        loginComponent.testReLogin("qauser5", TestUtility.getPropertyFileData("password"), " ", " ");
        otherUser = TestUtility.getPropertyFileData("Username");
        loginComponent.testLogout();
        TestUtility.setPropertyFileData("LogoutTime", atc.getCurrentDate());
        loginComponent.testReLogin(rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email"));
        Allure.step("The user loggedout", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user loggedout");
    }

    @Test(description = "Verify Login Time capture in Agent Availability Report is correct"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyLoginTimeCapture(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Login Time capture in Agent Availability Report is correct");
        Allure.step("Verify Login Time capture in Agent Availability Report is correct");
        TestUtility.validateIfTrue(usComponent.verifyLoginTimeCapture(otherUser));
        Allure.step("The login time is captured successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The login time is captured successfully");
    }

    @Test(description = "Verify user is able to export Agent Availability Report in Excel & PDF Format"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testUserStatus__verifyDownloadedSheets(Map<String, String> rowData) {

        UserStatusComponent usComponent = new UserStatusComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to export Agent Availability Report in Excel & PDF Format");
        Allure.step("Verify user is able to export Agent Availability Report in Excel & PDF Format");
        TestUtility.validateIfTrue(usComponent.testDownloadFile(rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("year"), rowData.get("todate"), rowData.get("tomonth"), rowData.get("agent")));
        Allure.step("The user is able to export Agent Availability Report in Excel & PDF Format successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to export Agent Availability Report in Excel & PDF Format successfully");
    }
}