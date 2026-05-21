package testScripts.MyTask;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.MyTasks.DataImportComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testDataImportTaskCreation extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, groups = {"LoggedIn", "Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate data Import Task Creation",
            enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDataImport__testDataImportTaskCreation() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.validateIfTrue(importComponent.testSearchBySummaryInFindTasksScreen("Testing of file upload"));
        Allure.step("File is not  Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Validate date for Import Task Creation"
            , enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testDateForTaskCreation() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.validateIfTrue(importComponent.compareDate(TestUtility.getPropertyFileData("validFileDate")));
        Allure.step("Task is not created", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Validate data Import Failed Records Added"
            , enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testFailedRecordsAdded() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.validateIfTrue(importComponent.validatFailedRecords());
        Allure.step("File is not Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Validate data Import Failed Records Added"
            , enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testFailedRecordsDetails() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.validateIfTrue(importComponent.validatFailedDetails());
        Allure.step("File is not Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }
}