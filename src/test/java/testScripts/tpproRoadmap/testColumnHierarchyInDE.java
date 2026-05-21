package testScripts.tpproRoadmap;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.tpproRoadMap.HierarchyInDEComponent;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testColumnHierarchyInDE extends SeleniumTestManager {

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

    @Test(description = "Verify user is able to navigate to data extraction reports"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__navigateToDataExtraction(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to navigate to data extraction reports");
        Allure.step("Verify user is able to navigate to data extraction reports");
        hierarchyComponent.navigateToDataExtraction();
        Allure.step("User is able to navigate to data extraction reports successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to navigate to data extraction reports successfully");
    }

    @Test(description = "Validate Report Is Generated Using Task Attributes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__validateGeneratingReportUsingAttributes(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the task attributes");
        Allure.step("Verify report is generated using the task attributes");
        TestUtility.validateIfTrue(hierarchyComponent.verifyGeneratingReportUsingTaskAttributes("AI Email Extraction", rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy"), rowData.get("textAssignee"), rowData.get("status"), rowData.get("priority")));
        Allure.step("Report is generated successfully using the task attributes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the task attributes");
    }

    @Test(description = "Verify if the hierarchy column is displayed or not in the report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__testHierarchyColumns(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the hierarchy column is displayed or not in the report");
        Allure.step("Verify if the hierarchy column is displayed or not in the report");
        TestUtility.validateIfTrue(hierarchyComponent.testHierarchyColumn());
        Allure.step("Hierarchy column is displayed in the report successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Hierarchy column is displayed in the report successfully");
    }

    @Test(description = "Verify hierarchy for parent task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__hierarchyForParenttask(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify hierarchy for sub task");
        Allure.step("Verify hierarchy for sub task");
        hierarchyComponent.getParentTask();
        hierarchyComponent.searchTaskInDE(TestUtility.getPropertyFileData("ParentTask"));
        hierarchyComponent.emptyHierarchyColumn(TestUtility.getPropertyFileData("ParentTask"));
        Allure.step("Hierarchy column is blank for Parent task", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Hierarchy column is blank for Parent task");
    }

    @Test(description = "Create a subtask"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__createSubtask(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Create subtask");
        Allure.step("Create subtask");
        hierarchyComponent.openRequiredTask();//Task(TestUtility.getPropertyFileData("ParentTask"));
        TestUtility.setPropertyFileData("ParentTask", TestUtility.getPropertyFileData("task"));
        hierarchyComponent.createSubtask();
        Allure.step("Sub task is created", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Sub task is created");
    }

    @Test(description = "Verify hierarchy for sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__hierarchyForSubtask(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify hierarchy for sub task");
        Allure.step("Verify hierarchy for sub task");
        hierarchyComponent.verifyGeneratingReportUsingTaskAttributes("EU GDPR", rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy"), rowData.get("textAssignee"), rowData.get("status"), rowData.get("priority"));
        hierarchyComponent.searchTaskInDE(TestUtility.getPropertyFileData("ChildTaskId"));
        hierarchyComponent.getCorrespondingParentTask(TestUtility.getPropertyFileData("ParentTask"));
        Allure.step("Corresponding parent task is displayed in hierarchy successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Corresponding parent task is displayed in hierarchy successfully");
    }

    @Test(description = "Verify if the excel data button is displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__testExcelButton(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the excel data button is displayed");
        Allure.step("Verify if the excel data button is displayed");
        hierarchyComponent.validateExportExcel();
        Allure.step("Export excel button is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Export excel button is displayed successfully");
    }

    @Test(description = "Verify if the user is able to download the report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__testDownload(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify if the user is able to download the report");
        Allure.step("Verify if the user is able to download the report");
        hierarchyComponent.testDownloadFile();
        Allure.step("User downloaded the report successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User downloaded the report successfully");
    }

    @Test(description = "Validate the data in downloaded excel of Data Extraction Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__verifyDownloadedExcelData(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate the data in downloaded excel of Data Extraction Report");
        Allure.step("Validate the data in downloaded excel of Data Extraction Report");
        TestUtility.validateIfTrue(hierarchyComponent.testDownloadedExcelData());
        Allure.step("The downloaded data is matched with the table data successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The downloaded data is matched with the table data successfully");
    }

    @Test(description = "Verify user is able to delete the sub task"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage")
    public void testColumnHierarchyInDE__verifyOpeningtasktodelete(Map<String, String> rowData) {

        HierarchyInDEComponent hierarchyComponent = new HierarchyInDEComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to delete the sub task");
        Allure.step("Verify user is able to delete the sub task");
        hierarchyComponent.navigateToFindTasks();
        hierarchyComponent.openTask(TestUtility.getPropertyFileData("ChildTaskId"));
        hierarchyComponent.testDeleteTask(rowData.get("msgConfirmedDeletion"));
        Allure.step("The sub task is deleted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The sub task is deleted successfully");
    }
}