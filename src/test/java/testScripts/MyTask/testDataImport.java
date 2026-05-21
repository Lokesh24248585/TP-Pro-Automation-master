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

public class testDataImport extends SeleniumTestManager {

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
    @Test(description = "Verify navigate to Data Import Tab"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDataImport__navigateToDataImport(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify navigate to Data Import Tab");
        Allure.step("Verify navigate to Data Import Tab");
        TestUtility.validateIfTrue(importComponent.navigateToDataImport());
        Allure.step("User is able to navigate to Data Import Tab successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Data Import Tab successfully");
    }

    @Test(description = "Verify that user is able to upload only csv file"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testUpload(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("Verify navigate to Data Import Tab");
        TestUtility.validateIfTrue(importComponent.testUpload(props.getProperty("dataimportFile")));
        Allure.step("File is Uploaded successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is Uploaded successfully");
    }

    @Test(description = "Verify that user is able to download the grid view data in the excel and PDF format and able to print it"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testExportButtons(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to download the grid view data in the excel and PDF format and able to print it");
        Allure.step("Verify user is able to download the grid view data in the excel and PDF format and able to print it");
        TestUtility.validateIfTrue(importComponent.testExportButtons());
        Allure.step("User is able to download the grid view data in the excel and PDF format and able to print it", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to Data Import Tab successfully");
    }

    @Test(description = "Verify that the mentioned fields are displayed on Data upload Page-Workgroup,Upload document,Upload button,Cancel Button,Table that displays information (regarding files that are uploaded)"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testPresentFields(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that the mentioned fields are displayed on Data upload Page-Workgroup,Upload document,Upload button,Cancel Button,Table that displays information (regarding files that are uploaded)");
        Allure.step("Verify that the mentioned fields are displayed on Data upload Page-Workgroup,Upload document,Upload button,Cancel Button,Table that displays information (regarding files that are uploaded)");
        TestUtility.validateIfTrue(importComponent.testPresentFields());
        Allure.step("Fields are displayed on Data upload Page-Workgroup,Upload document,Upload button,Cancel Button,Table that displays information (regarding files that are uploaded)", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Fields are displayed on Data upload Page-Workgroup,Upload document,Upload button,Cancel Button,Table that displays information (regarding files that are uploaded)");
    }

    @Test(description = "Verify the search bar functionality given in the tabular view of Data import"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testSearch(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the search bar functionality given in the tabular view of Data import");
        Allure.step("Verify the search bar functionality given in the tabular view of Data import");
        TestUtility.validateIfTrue(importComponent.testSearch());
        Allure.step("Search bar functionality given in the tabular view of Data import works successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Search bar functionality given in the tabular view of Data import works successfully");
    }

    @Test(description = "Verify the columns displayed in the grid/Table view"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testColumns(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify the columns displayed in the grid/Table view");
        Allure.step("Verify the columns displayed in the grid/Table view");
        TestUtility.validateIfTrue(importComponent.testColumns());
        Allure.step("The columns displayed in the grid/Table view are displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The columns displayed in the grid/Table view are displayed successfully");
    }

    @Test(description = "Verify that user is able to upload only csv file"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testInvalidUpload(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.validateIfTrue(importComponent.testInvalidUpload(props.getProperty("taskFile"), "File type is not supported"));
        Allure.step("File is not  Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Verify that user is able to upload only csv file"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDataImport__testValidUpload(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.setPropertyFileData("validFileDate", TestUtility.currentDate());
      //  TestUtility.validateIfTrue(importComponent.testvalidUpload(props.getProperty("dataimportFile",rowData.get("tasktype"));
        TestUtility.validateIfTrue(importComponent.testvalidUpload(props.getProperty("dataimportFile"), rowData.get("tasktype"),rowData.get("workgroupname")),
                "File is not Uploaded");

        Allure.step("File is not  Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Verify that user name uplaoded the file name", priority = 10, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFileUploadedUsername() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateUsernameFileUploadedInTable();
        Allure.step("File is Uploaded by correct username", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is Uploaded by correct username");
    }

    @Test(description = "Verify date of user uplaoded the file", priority = 11, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFileUploadedDate() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateDateOfFileUploading();
        Allure.step("File is Uploaded and date is matched", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is Uploaded and date is matched");
    }

    @Test(description = "Verify filename user name uploadded the file", priority = 12, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFileUploadedfilename() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateFileListedInTable(props.getProperty("dataimportFile"));
        Allure.step("Correct File is Uploaded and showing in the table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Correct File is Uploaded and showing in the table");
    }

    @Test(description = "Verify the status of file added", priority = 13, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFileStatus() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateFileStatus();
        Allure.step("File Status is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File Status is correct");
    }

    @Test(description = "Verify that user is able to upload only csv file"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataImport__testValidUploadFailedRecords(Map<String, String> rowData) {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify that user is able to upload only csv file");
        Allure.step("To verify that user is able to upload only csv file");
        TestUtility.setPropertyFileData("validFailFileDate", TestUtility.currentDate());
        TestUtility.validateIfTrue(importComponent.testvalidUpload(props.getProperty("dataimportFileFailed"), rowData.get("tasktype"),rowData.get("workgroupname")), "File is not Uploaded");
        Allure.step("File is not  Uploaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is not Uploaded");
    }

    @Test(description = "Verify that user name uplaoded the file name", priority = 15, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFailedFileUploadedUsername() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateUsernameFileUploadedInTable();
        Allure.step("File is Uploaded by correct username", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is Uploaded by correct username");
    }

    @Test(description = "Verify date of user uplaoded the file", priority = 16, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFailedFileUploadedDate() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateDateOfFileUploading();
        Allure.step("File is Uploaded and date is matched", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File is Uploaded and date is matched");
    }

    @Test(description = "Verify failed file confirmation message", priority = 17, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFailedFileUploadedfilename() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateFileListedInTable(props.getProperty("dataimportFileFailed"));
        Allure.step("Correct File is Uploaded and showing in the table", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Correct File is Uploaded and showing in the table");


    }

    @Test(description = "Verify the status of file added", priority = 18, dependsOnMethods = "testDataImport__testValidUpload",groups = {"Regression"})
    public void validateFailedFileStatus() {

        DataImportComponent importComponent = new DataImportComponent(tc.getDriver(), extentTest);
        importComponent.validateFileStatus();
        Allure.step("File Status is correct", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "File Status is correct");
    }
}