package testScripts.Reports;

import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import com.aventstack.extentreports.Status;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.*;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testProductivity extends SeleniumTestManager {

    @Test(description = "Validate Successful Login"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0,groups = {"Sanity", "Regression"})
    public void testSimpleLogin__validate_TPPro_HomePage(Map<String, String> rowData) {

        LoginComponent loginComponent = new LoginComponent(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Validate Successful Login");
        Allure.step("Validate Successful Login");
        TestUtility.validateIfTrue(loginComponent.testSimpleLogin(props.getProperty("TPProUrl"), rowData.get("UserName"), rowData.get("Password"), rowData.get("Domain"), rowData.get("Email")), "User is unable to navigate to TP Pro home page ");
        Allure.step("TP Pro homepage is displayed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "TP Pro homepage is displayed successfully");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity","Regression"})
    public void testProductivity__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(productivityComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testProductivity__validateAllMandatoryfields(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(productivityComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields Errormsg"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateMandatoryfieldsErrormsg(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(productivityComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Report Is Generated"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testProductivity__validateGeneratingReport(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated");
        Allure.step("Verify report is generated");
        TestUtility.validateIfTrue(productivityComponents.verifyGeneratingReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Report is generated successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully");
    }

    @Test(description = "Validate Types Of Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateTypesOfReport(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Chart view report is present");
        Allure.step("Verify whether Chart view report is present");
        TestUtility.validateIfTrue(productivityComponents.verifyTypesOfReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Chart view report is present", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Chart view report is present");
    }

    @Test(description = "Validate WorkGroup In Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateWorkGroupInReport(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify selected workgroup is present in the report");
        Allure.step("Verify selected workgroup is present in the report");
        TestUtility.validateIfTrue(productivityComponents.verifyWorkGroupInReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Selected Workgroup is present in the report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Selected Workgroup is present in the report");
    }

    @Test(description = "Validate Selecting TaskType Without Selecting WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 6, dependsOnMethods = "testProductivity__validateWorkGroupInReport",groups = {"Regression"})
    public void testProductivity__validateSelectingTaskTypeWithoutSelectingWorkGroup(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is not able to select tasktype without selecting workgroup");
        Allure.step("Verify user is not able to select tasktype without selecting workgroup");
        TestUtility.validateIfTrue(productivityComponents.verifyselectTaskTypeWithoutWorkgroup());
        Allure.step("User is not able to select tasktype without selecting workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is not able to select tasktype without selecting workgroup");
    }

    @Test(description = "Validate Selecting Multiple Options For TaskType "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 7, dependsOnMethods = "testProductivity__validateSelectingTaskTypeWithoutSelectingWorkGroup",groups = {"Regression"})
    public void testProductivity__validateSelectingMultipleOptionsForTaskType(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(productivityComponents.verifyTaskTypeInReport(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Validate Selecting Multiple Options For Status "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateSelectMultipleOptionsForStatus(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one Status");
        Allure.step("Verify user is able to select more than one Status");
        TestUtility.validateIfTrue(productivityComponents.verifyStatusInReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("User is able to select more than one Status", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one Status");
    }

    @Test(description = "Validate Year Picklist "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateYearPicklist(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether required items are reflected under the year picklist");
        Allure.step("Verify whether required items are reflected under the year picklist");
        TestUtility.validateIfTrue(productivityComponents.verifyYearPicklist());
        Allure.step("Required items are reflected under the year picklist", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Required items are reflected under the year picklist");
    }

    @Test(description = "Validate Functionality Of Chart View Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage" ,groups = {"Sanity", "Regression"})
    public void testProductivity__validateFunctionalityOfChartViewButton(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether task count is displayed in Chart View report");
        Allure.step("Verify whether task count is displayed in Chart View report");
        TestUtility.validateIfTrue(productivityComponents.verifyFunctionalityOfChartViewButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Task count is displayed in Chart View report", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Task count is displayed in Chart View report");
    }

    @Test(description = "Validate Data In Chart View Data And Find Tasks Are Matching"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateChartViewAndFindTasksAreMatching(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the data in Find Tasks and Chart View are matching");
        Allure.step("Verify whether the data in  Find Tasks and Chart View are matching");
        TestUtility.validateIfTrue(productivityComponents.verifyChartViewAndFindTasksData(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("The data in  Find Tasks and Chart View are matching", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The data in  Find Tasks and Chart View are matching");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Chart View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validatePDFReportInChartView(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(productivityComponents.validatePDFReportInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Validate Functionality Of Toggle Fullscreen Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateToggleFullscreenButton(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify functionality of toggle full screen button");
        Allure.step("Verify functionality of toggle full screen button");
        TestUtility.validateIfTrue(productivityComponents.validateToggleFullscreenButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Toggle Fullscreen button functionality is verified", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Toggle Fullscreen button functionality is verified");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateFormIsSubmitted(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(productivityComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected workgroup");
        Allure.step("Verify whether data is displayed according to the selected workgroup");
        TestUtility.validateIfTrue(productivityComponents.verifyDataIsDisplayedForSelectedWorkGroup(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Data is displayed according to the selected workgroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected workgroup");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'TaskType' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 16, dependsOnMethods = "testProductivity__validateDataForSelectedWorkgroup",groups = {"Regression"})
    public void testProductivity__validateDataForSelectedTaskType(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected tasktype");
        Allure.step("Verify whether data is displayed according to the selected tasktype");
        TestUtility.validateIfTrue(productivityComponents.verifyDataIsDisplayedForSelectedTaskType(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Data is displayed according to the selected tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "data is displayed according to the selected tasktype");
    }

    @Test(description = "Validate Whether Data Is Displayed According To The 'Time Frame' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 17,groups = {"Regression"})
    public void testProductivity__validateDataForSelectedTimeFrame(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether data is displayed according to the selected timeframe");
        Allure.step("Verify whether data is displayed according to the selected timeframe");
        TestUtility.validateIfTrue(productivityComponents.verifyDataIsDisplayedForSelectedTimeFrame(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("Data is displayed according to the selected timeframe", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected timeframe");
    }

    @Test(description = "Validate Duplicate Filters Are Not Present In Chart View "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateFiltersInChartView(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify no duplicate filters are present except the required ones in chart view");
        Allure.step("Verify no duplicate filters are present except the required ones in chart view");
        TestUtility.validateIfTrue(productivityComponents.verifyDuplicateFiltersInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("No duplicate filters are present except the required ones in chart view", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No duplicate filters are present except the required ones in chart view");
    }

    @Test(description = "Validate The Results Of The Workgroup Are Hidden After Clicking On Workgroup Button In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validatePriorityColorButtonInChartView(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the results of the workgroup are hidden after clicking on the workgroup button");
        Allure.step("Verify whether the results of the workgroup are hidden after clicking on the workgroup button");
        TestUtility.validateIfTrue(productivityComponents.verifyWorkGroupButtonInChartView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year"), rowData.get("statusbutton")));
        Allure.step("The results of the workgroup are hidden after clicking on the workgroup button", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The results of the workgroup  are hidden after clicking on the workgroup button");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateNoDataMsg(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(productivityComponents.verifyNoDataToDisplayMessage(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority1"), rowData.get("status"), rowData.get("year")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate User Is Able To Navigate Through Tasks Using Scroll Bar In ChartView"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateScrollBar(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the user is able to navigate using scroll bar in Chart View");
        Allure.step("Verify whether the user is able to navigate using scroll bar in Chart View");
        TestUtility.validateIfTrue(productivityComponents.verifyScrollBar(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("priority"), rowData.get("status"), rowData.get("year")));
        Allure.step("The user is able to navigate using scroll bar in Chart View", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The user is able to navigate using scroll bar in Chart View");
    }

    @Test(description = "Validate Selecting Multiple Options For Priority "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, enabled = true, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Regression"})
    public void testProductivity__validateSelectingMultipleOptionsForPriority(Map<String, String> rowData) {

        ProductivityComponents productivityComponents = new ProductivityComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one Priority");
        Allure.step("Verify user is able to select more than one Priority");
        TestUtility.validateIfTrue(productivityComponents.verifyPriorityInReport(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("prioritySelect"), rowData.get("status"), rowData.get("year")));
        Allure.step("User is able to select more than one Priority", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one Priority");
    }
}