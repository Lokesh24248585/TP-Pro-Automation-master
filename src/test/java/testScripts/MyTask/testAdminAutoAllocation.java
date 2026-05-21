package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.AutoAllocationComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testAdminAutoAllocation extends SeleniumTestManager {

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

    @Test(description = "Verify the create button functionality in Autoallocation",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAdminAutoAllocation__testCreateAutoAllocationRule(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the create button functionality in Autoallocation");
        Allure.step("Verify the create button functionality in Autoallocation");
        TestUtility.validateIfTrue(autoAllocationComponent.testCreateAutoAllocationRule(rowData.get("category"), rowData.get("workgroup"), rowData.get("text")));
        Allure.step("User is able to create data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to create data from Auto Allocation successfully");
    }

    @Test(description = "Verify the edit button functionality in Autoallocation.",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class,
            priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAdminAutoAllocation__testEditButton(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the edit button functionality in Autoallocation.");
        Allure.step("Verify the edit button functionality in Autoallocation.");
        TestUtility.validateIfTrue(autoAllocationComponent.testEditButton(rowData.get("text"), rowData.get("email")));
        Allure.step("User is able to edit data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to edit data from Auto Allocation successfully");
    }

    @Test(description = "Verify the delete button functionality in Autoallocation.",
            dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class,
            priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAdminAutoAllocation__testDeleteButton(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the delete button functionality in Autoallocation.");
        Allure.step("Verify the delete button functionality in Autoallocation.");
        TestUtility.validateIfTrue(autoAllocationComponent.testDeleteButton(rowData.get("email")));
        Allure.step("User is able to Delete data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to Delete data from Auto Allocation successfully");
    }

    @Test(description = "To verify the search bar functionality given in the tabular view of auto allocation", dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class,
            priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testAdminAutoAllocation__testSearchField(Map<String, String> rowData) {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the search bar functionality given in the tabular view of auto allocation");
        Allure.step("Verify search bar functionality given in the tabular view of auto allocation");
        TestUtility.validateIfTrue(autoAllocationComponent.testSearchField(rowData.get("text2")));
        Allure.step("The search bar functionality given in the tabular view of auto allocation is working successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The search bar functionality given in the tabular view of auto allocation is working successfully");
    }

    @Test(description = "Verify that system allows the user to export Excel data from Auto Allocation.",
            priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAdminAutoAllocation__testExportExcel() {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to export Excel data from Auto Allocation");
        Allure.step("Verify whether the user is able to export Excel data from Auto Allocation");
        TestUtility.validateIfTrue(autoAllocationComponent.testExportExcel());
        Allure.step("User is able to export Excel data from Auto Allocation successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to export Excel data from Auto Allocation successfully");
    }

    @Test(description = "Verify that following fields are mandatory : Rule Category, Content, Task WorkGroup, Assignee",
            priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAdminAutoAllocation__testAdminAutoAllocationRule() {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether allows the user to Auto Allocation rule if he/she does fill all the required fields.");
        Allure.step("Verify whether allows the user to Auto Allocation rule if he/she does fill all the required fields.");
        TestUtility.validateIfTrue(autoAllocationComponent.testAutoAllocationRule());
        Allure.step("User should not be able to create auto allocation rule if  he/she does fill all the required fields. ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User should not be able to create auto allocation rule if  he/she does fill all the required fields.");
    }

    @Test(description = "Verify that following fields are mandatory : Rule Category, Content, Task WorkGroup, Assignee",
            priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testAdminAutoAllocation__testVerifyColumns() {

        AutoAllocationComponent autoAllocationComponent = new AutoAllocationComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether following fields are mandatory : Rule Category, Content, Task WorkGroup, Assignee");
        Allure.step("Verify whether following fields are mandatory : Rule Category, Content, Task WorkGroup, Assignee");
        TestUtility.validateIfTrue(autoAllocationComponent.testVerifyColumns());
        Allure.step("User is not able to create auto allocation rule if Rule Category, Content, Task WorkGroup, Assignee fields are not filled ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to create auto allocation rule if Rule Category, Content, Task WorkGroup, Assignee fields are not filled");
    }
}