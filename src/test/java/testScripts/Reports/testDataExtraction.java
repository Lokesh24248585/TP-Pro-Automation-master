package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.DataExtractionComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testDataExtraction extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, groups = {"Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate Report Is Generated Using Task Attributes And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDataExtraction__validateGeneratingReportUsingAttributes(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the task attributes and excel report is downloaded");
        Allure.step("Verify report is generated using the task attributes and excel report is downloaded");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingTaskAttributes("EU GDPR", rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy"), rowData.get("textAssignee"), rowData.get("status"), rowData.get("priority")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated successfully using the task attributes and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the task attributes and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The CreatedBy Option And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReportUsingUsingCreatedByOption(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the CreatedBy option and excel report is downloaded");
        Allure.step("Verify report is generated using the CreatedBy option and excel report is downloaded");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingCreatedBy(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated successfully using the CreatedBy option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the CreatedBy option and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The Assignee Option Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReportUsingAssigneeOption(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the Assignee option and excel report is downloaded");
        Allure.step("Verify report is generated using the Assignee option and excel report is downloaded");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingAssignee(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textAssignee"), rowData.get("textAssignee")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated successfully using the Assignee option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the Assignee option and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The Status And Priority Options Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReportUsingStatusAndPriorityOptions(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the Assignee option and excel report is downloaded");
        Allure.step("Verify report is generated using the Assignee option and excel report is downloaded");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingStatusAndPriority(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textAssignee"), rowData.get("textAssignee"), rowData.get("statusSelect"), rowData.get("prioritySelect")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated successfully using the Assignee option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the Assignee option and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The Selected Created Dates By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedCreatedDates(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected created dates");
        Allure.step("Verify whether data is displayed according to the selected created dates");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingCreatedDate(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected created dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected created dates");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The Selected Updated Dates By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedUpdatedDates(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected updated dates");
        Allure.step("Verify whether data is displayed according to the selected updated dates");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingUpdatedDate(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected updated dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected updated dates");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The Selected Resolution Due Dates By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedResolutionDueDates(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected resolution due dates");
        Allure.step("Verify whether data is displayed according to the selected resolution due dates");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingResolutionDueDate(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected resolution due dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected resolution due dates");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The Selected Response Due Dates By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedResponseDueDates(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected response due dates");
        Allure.step("Verify whether data is displayed according to the selected response due dates");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportUsingResponseDueDate(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected response due dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected response due dates");
    }

    @Test(description = "Validate Generating Report As Per Status Using Task Attributes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReportAsPerStatusUsingTaskAttributes(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether report is generated as per status using Task Attributes");
        Allure.step("Verify whether report is generated as per status using Task Attributes");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportAsPerStatusUsingTaskAttributes(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy"), rowData.get("textAssignee"), rowData.get("statusSelect"), rowData.get("priority")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated as per status using Task Attributes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated as per status using Task Attributes");
    }

    @Test(description = "Validate Generating Report As Per Priority Using Task Attributes"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReportAsPerPriorityUsingTaskAttributes(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether report is generated as per priority using Task Attributes");
        Allure.step("Verify whether report is generated as per priority using Task Attributes");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReportAsPerPriorityUsingTaskAttributes(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("textCreatedBy"), rowData.get("textAssignee"), rowData.get("status"), rowData.get("prioritySelect")));
        dataExtractionComponents.capturingTableData();
        Allure.step("Report is generated as per priority using Task Attributes", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated as per priority using Task Attributes");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDataExtraction__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateAllMandatoryfields(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields Errormsg"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateMandatoryfieldsErrormsg(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Report Is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateGeneratingReport(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated according to the search criteria");
        Allure.step("Verify report is generated according to the search criteria");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyGeneratingReport(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("Report is generated successfully as per the selected criteria", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully as per the selected criteria");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateTypesOfReport(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Grid view report is present");
        Allure.step("Verify whether Grid view report is present");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyTypesOfReport(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("Grid view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Grid view report is present");
    }

    @Test(description = "Validate Selecting TaskType Without Selecting WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateSelectingTaskTypeWithoutSelectingWorkGroup(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is not able to select tasktype without selecting workgroup");
        Allure.step("Verify user is not able to select tasktype without selecting workgroup");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyselectTaskTypeWithoutWorkgroup());
        Allure.step("User is not able to select tasktype without selecting workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to select tasktype without selecting workgroup");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testDataExtraction__validateSelectingTaskTypeWithoutSelectingWorkGroup",groups = {"Regression"})
    public void testDataExtraction__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one WorkGroup");
        Allure.step("Verify user is able to select more than one WorkGroup");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyWorkGroupInReport(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("User is able to select more than one WorkGroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one WorkGroup");
    }

    @Test(description = "Validate Selecting Multiple Options For TaskType "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17, dependsOnMethods = "testDataExtraction__validateSelectingMultipleOptionsForWorkGroup",groups = {"Regression"})
    public void testDataExtraction__validateSelectingMultipleOptionsForTaskType(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyTaskTypeInReport(rowData.get("workgroupname"), rowData.get("taskTypeSelect"), rowData.get("taskfield")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Validate Selecting Multiple Options For Task Field"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18, dependsOnMethods = "testDataExtraction__validateSelectingMultipleOptionsForTaskType",groups = {"Regression"})
    public void testDataExtraction__validateSelectingMultipleOptionsForTaskField(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyTaskFieldsInReport(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfieldSelect")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateIncorrectDateValidationMessage(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message");
        Allure.step("Verify To date must be greater than From date error message");
        TestUtility.validateIfTrue(dataExtractionComponents.validateIncorrectDateValidationMessage(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("Incorrectyear"), rowData.get("Incorrectmonth"), rowData.get("InfromDate"), rowData.get("Incorrectmonth"), rowData.get("InTodate")));
        Allure.step("To date must be greater than From date error message is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected workgroup");
        Allure.step("Verify whether data is displayed according to the selected workgroup");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyDataIsDisplayedForSelectedWorkGroup(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("Data is displayed according to the selected workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected workgroup");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'TaskType' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testDataExtraction__validateDataForSelectedWorkgroup",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedTaskType(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected tasktype");
        Allure.step("Verify whether data is displayed according to the selected tasktype");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyDataIsDisplayedForSelectedTaskType(rowData.get("workgroupname"), rowData.get("selectonetasktype"), rowData.get("taskfield")));
        Allure.step("Data is displayed according to the selected tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected tasktype");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 22, dependsOnMethods = "testDataExtraction__validateDataForSelectedTaskType",groups = {"Regression"})
    public void testDataExtraction__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("rfmonth"), rowData.get("date2"), rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("date2"), rowData.get("rfmonth"), rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("rtday"), rowData.get("mnth2")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Whether Values Under Column Are Displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateColumValues(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether values under column are displayed");
        Allure.step("Verify whether values under column are displayed");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyColumnValues(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("Values under column are displayed correctly ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Values under column are displayed correctly ");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(dataExtractionComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testDataExtraction__validateFromDateCalendarIsOpened",groups = {"Regression"})
    public void testDataExtraction__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(dataExtractionComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testDataExtraction__validateFromDateCalendarIsClosed",groups = {"Regression"})
    public void testDataExtraction__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(dataExtractionComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(dataExtractionComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testDataExtraction__validateToDateCalendarIsOpened",groups = {"Regression"})
    public void testDataExtraction__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(dataExtractionComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testDataExtraction__validateToDateCalendarIsClosed",groups = {"Regression"})
    public void testDataExtraction__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(dataExtractionComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testDataExtraction__validateNoDataMsg(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyNoDataToDisplayMessage(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield"), rowData.get("nodatayear"), rowData.get("nodatamnth"), rowData.get("fromdate"), rowData.get("nodatamnth"), rowData.get("todate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Functionality Of Reset Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 31, dependsOnMethods = "testDataExtraction__validateNoDataMsg",groups = {"Regression"})
    public void testDataExtraction__validateFunctionalityOfResetButton(Map<String, String> rowData) {

        DataExtractionComponents dataExtractionComponents = new DataExtractionComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether all selected fields are reset to their default values");
        Allure.step("Verify whether all selected fields are reset to their default values");
        TestUtility.validateIfTrue(dataExtractionComponents.verifyFunctionalityOfResetButton(rowData.get("workgroupname"), rowData.get("tasktype"), rowData.get("taskfield")));
        Allure.step("All selected fields are reset to their default values", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All selected fields are reset to their default values");
    }
}