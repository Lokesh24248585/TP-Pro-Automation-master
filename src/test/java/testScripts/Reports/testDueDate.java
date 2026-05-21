package testScripts.Reports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.DueDateComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testDueDate extends SeleniumTestManager {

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

    @Test(description = "Validate Due Date Report Is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testDueDate__validateGeneratingDueDateReport(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated");
        Allure.step("Verify report is generated");
        TestUtility.validateIfTrue(dueDateComponents.verifyGeneratingDueDateReport(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully");
    }

    @Test(description = "Validate ChartView Functionality"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testDueDate__validateGeneratingDueDateReport",groups = {"Sanity", "Regression"})
    public void testDueDate__validateChartViewFunctionality(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify Chart View report is displayed");
        Allure.step("Verify Chart View report is displayed");
        TestUtility.validateIfTrue(dueDateComponents.verifyChartView(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Chart View report is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Chart View report is displayed");
    }

    @Test(description = "Validate Mandatoryfields Errormsg"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testDueDate__validateChartViewFunctionality",groups = {"Regression"})
    public void testDueDate__validateMandatoryfieldsErrormsg(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(dueDateComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testDueDate__validateMandatoryfieldsErrormsg",groups = {"Regression"})
    public void testDueDate__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(dueDateComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testDueDate__validateMandatoryfieldsMarkedWithAsterisk",groups = {"Regression"})
    public void testDueDate__validateAllMandatoryfields(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(dueDateComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Selecting TaskType Without Workgroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testDueDate__validateAllMandatoryfields",groups = {"Regression"})
    public void testDueDate__validateSelectingTaskTypeWithoutWorkgroup(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify User is not able to select tasktype without selecting workgroup");
        Allure.step("Verify User is not able to select tasktype without selecting workgroup");
        TestUtility.validateIfTrue(dueDateComponents.verifyselectTaskTypeWithoutWorkgroup());
        Allure.step("User is not able to select tasktype without selecting workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to select tasktype without selecting workgroup");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testDueDate__validateSelectingTaskTypeWithoutWorkgroup",groups = {"Regression"})
    public void testDueDate__validateTypesOfReport(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Grid view and Chart view reports are present");
        Allure.step("Verify whether Grid view and Chart view reports are present");
        TestUtility.validateIfTrue(dueDateComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Grid view and Chart view reports are present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Grid view and Chart view reports are present");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testDueDate__validateTypesOfReport",groups = {"Regression"})
    public void testDueDate__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is not able to select more than one workgroup");
        Allure.step("Verify user is not able to select more than one workgroup");
        TestUtility.validateIfTrue(dueDateComponents.verifyMultiselectOptions(rowData.get("workgroup")));
        Allure.step("User is not able to select more than one workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to select more than one workgroup");
    }

    @Test(description = "Validate Priority Color In Due Date Calendar Is Same As Per Task Priority"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testDueDate__validateSelectingMultipleOptionsForWorkGroup",groups = {"Regression"})
    public void testDueDate__validatePriorityColor(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify priority color in due date calendar is same as per task priority");
        Allure.step("Verify priority color in due date calendar is same as per task priority");
        TestUtility.validateIfTrue(dueDateComponents.verifyPriorityColor(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Priority color in due date calendar is same as per task priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Priority color in due date calendar is same as per task priority");
    }

    @Test(description = "Validate Total Task ID Number Is Same As Task Number Present In The Due Date Calendar"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testDueDate__validatePriorityColor",groups = {"Regression"})
    public void testDueDate__validateTaskIDNumber(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify total task ID number is same as task number present in the due date calendar");
        Allure.step("Verify total task ID number is same as task number present in the due date calendar");
        TestUtility.validateIfTrue(dueDateComponents.verifyTotalTestIDNumber(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Total task ID number is same as task number present in the due date calendar", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Total task ID number is same as task number present in the due date calendar");
    }

    @Test(description = "Validate Whether Selected Task Type Is Same As Task Type Present In the Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10,groups = {"Regression"})
    public void testDueDate__validateTaskType(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether selected task type is same as task type present in the report");
        Allure.step("Verify whether selected task type is same as task type present in the report");
        TestUtility.validateIfTrue(dueDateComponents.verifyTaskTypeInReport(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Selected task type is same as task type present in the report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Selected task type is same as task type present in the report");
    }

    @Test(description = "Validate Whether Selected Status Is Same As Status Present In the Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11,groups = {"Regression"})
    public void testDueDate__validateStatusInReport(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether selected status is same as status present in the report");
        Allure.step("Verify whether selected status  is same as task number present in the report");
        TestUtility.validateIfTrue(dueDateComponents.verifyStatusInReport(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("statusSelect"), rowData.get("year"), rowData.get("month")));
        Allure.step("Selected status is same as task number present in the report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Selected status is same as task number present in the report");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Tabular View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12,groups = {"Regression"})
    public void testDueDate__validatePDFReportInTabularView(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for tabular view");
        Allure.step("Verify whether pdf report is generated for tabular view");
        TestUtility.validateIfTrue(dueDateComponents.validatePDFReportInTabularView(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Chart View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13,groups = {"Regression"})
    public void testDueDate__validatePDFReportInChartView(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for chart view");
        Allure.step("Verify whether pdf report is generated for chart view");
        TestUtility.validateIfTrue(dueDateComponents.validatePDFReportInChartView(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }


    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14,groups = {"Regression"})
    public void testDueDate__validateToggleFullscreenButton(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        TestUtility.validateIfTrue(dueDateComponents.validateToggleFullscreenButton(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15,groups = {"Regression"})
    public void testDueDate__validateNoDataMsg(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(dueDateComponents.verifyNoDataToDisplayMessage(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("monthToGetNoDatamsg")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Whether ChartView And FindTasks Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16,groups = {"Regression"})
    public void testDueDate__validateChartViewAndFindTasksAreMatching(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether chart view and find tasks are matching");
        Allure.step("Verify whether chart view and find tasks are matching");
        TestUtility.validateIfTrue(dueDateComponents.verifyChartViewAndFindTasksAreMatching(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Number of tasks in Chart view and Find Tasks screen are matched", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Number of tasks in Chart view and Find Tasks screen are matched");
    }

    @Test(description = "Validate Whether Year Is Reflected Under Year Picklist"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 17,groups = {"Regression"})
    public void testDueDate__validateYearPicklist(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether year is reflected under year picklist");
        Allure.step("Verify whether year is reflected under year picklist");
        TestUtility.validateIfTrue(dueDateComponents.verifyYearPickList(rowData.get("year")));
        Allure.step("Year is reflected under year picklist", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Year is reflected under year picklist");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18,groups = {"Regression"})
    public void testDueDate__validateMonthPicklist(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether month is reflected under month picklist");
        Allure.step("Verify whether month is reflected under month picklist");
        TestUtility.validateIfTrue(dueDateComponents.verifyMonthPickList(rowData.get("month")));
        Allure.step("Month is reflected under month picklist", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Month is reflected under month picklist");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19,groups = {"Regression"})
    public void testDueDate__validateFormIsSubmitted(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(dueDateComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20,groups = {"Regression"})
    public void testDueDate__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected workgroup");
        Allure.step("Verify whether data is displayed according to the selected workgroup");
        TestUtility.validateIfTrue(dueDateComponents.verifyDataIsDisplayedForSelectedWorkGroup(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("Data is displayed according to the selected workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected workgroup");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Status' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21,groups = {"Regression"})
    public void testDueDate__validateDataForSelectedStatus(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected status");
        Allure.step("Verify whether data is displayed according to the selected status");
        TestUtility.validateIfTrue(dueDateComponents.verifyDataIsDisplayedForSelectedStatus(rowData.get("status")));
        Allure.step("Data is displayed according to the selected status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected status");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Task Type' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22,groups = {"Regression"})
    public void testDueDate__validateDataForSelectedTaskType(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected tasktype");
        Allure.step("Verify whether data is displayed according to the selected tasktype");
        TestUtility.validateIfTrue(dueDateComponents.verifyDataIsDisplayedForSelectedTaskType(rowData.get("taskType")));
        Allure.step("Data is displayed according to the selected tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected tasktype");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23,groups = {"Regression"})
    public void testDueDate__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(dueDateComponents.verifyDataIsDisplayedForSelectedTimeRange(rowData.get("year")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In Tabular Form"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24,groups = {"Regression"})
    public void testDueDate__validateFiltersInTabularForm(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in tabular form");
        Allure.step("Verify no duplicate filters are present except the required ones in tabular form");
        TestUtility.validateIfTrue(dueDateComponents.verifyDuplicateFiltersInTabularForm(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("No duplicate filters are present except the required ones in tabular form", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in tabular form");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In Tabular Form"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25,groups = {"Regression"})
    public void testDueDate__validateFiltersInChartForm(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in chart form");
        Allure.step("Verify no duplicate filters are present except the required ones in chart form");
        TestUtility.validateIfTrue(dueDateComponents.verifyDuplicateFiltersInChartForm(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("No duplicate filters are present except the required ones in chart form", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in chart form");
    }

    @Test(description = "Validate The Results Of The Priority Are Hidden After Clicking On Priority Button In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26,groups = {"Regression"})
    public void testDueDate__validatePriorityColorButtonInChartView(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the results of the priority are hidden after clicking on the priority button");
        Allure.step("Verify whether the results of the priority are hidden after clicking on the priority button");
        TestUtility.validateIfTrue(dueDateComponents.verifyPriorityColorButtonInChartView(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month"), rowData.get("priorityColor")));
        Allure.step("The results of the priority are hidden after clicking on the priority color button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The results of the priority are hidden after clicking on the priority color button");
    }


    @Test(description = "Validate No Extra Priorities Are Present In Bar Graph"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27,groups = {"Regression"})
    public void testDueDate__validateOnlyRequiredPrioritiesAreDisplayedInBarGraph(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no extra priorities are present in the bar graph");
        Allure.step("Verify no extra priorities are present in the bar graph");
        TestUtility.validateIfTrue(dueDateComponents.verifyNoExtraPrioritiesArePresentInBarGraph(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("No extra priorities are present in the bar graph", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No extra priorities are present in the bar graph");
    }

    @Test(description = "Validate User Is Able To Navigate Through Tasks Using Scroll Bar In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28,groups = {"Regression"})
    public void testDueDate__validateScrollBar(Map<String, String> rowData) {

        DueDateComponents dueDateComponents = new DueDateComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate using scroll bar in Chart View");
        Allure.step("Verify whether the user is able to navigate using scroll bar in Chart View");
        TestUtility.validateIfTrue(dueDateComponents.verifyScrollBar(rowData.get("workgroup"), rowData.get("taskType"), rowData.get("status"), rowData.get("year"), rowData.get("month")));
        Allure.step("The user is able to navigate using scroll bar in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate using scroll bar in Chart View");
    }
}