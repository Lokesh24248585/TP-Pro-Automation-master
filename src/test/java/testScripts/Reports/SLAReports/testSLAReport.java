package testScripts.Reports.SLAReports;

import com.aventstack.extentreports.Status;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;
import testcomponents.LoginComponent;
import testcomponents.Reports.SLAComponents.SLAReportComponents;
import testconfig.SeleniumTestManager;

import java.util.Map;

public class testSLAReport extends SeleniumTestManager {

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

    @Test(description = "Validate Report Is Generated Using Resolution SLA Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 0, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testSLAReport__validateGeneratingReportUsingResolutionSLAFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the resolution sla filter and excel report is downloaded");
        Allure.step("Verify report is generated using the resolution sla filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResolutionSLAFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("resolution")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the resolution sla filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the resolution sla filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Response SLA Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 1, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testSLAReport__validateGeneratingReportUsingResponseSLAFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the response sla filter and excel report is downloaded");
        Allure.step("Verify report is generated using the response sla filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResponseSLAFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("response")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the response sla filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the response sla filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Resolution Met SLA Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 2, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResolutionSLAMetFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the resolution sla met filter and excel report is downloaded");
        Allure.step("Verify report is generated using the resolution sla met filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResolutionSLAMetFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("resolutionmet")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the resolution sla met filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the resolution sla met filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Resolution Missed SLA Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 3, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResolutionSLAMissedFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the resolution sla missed filter and excel report is downloaded");
        Allure.step("Verify report is generated using the resolution sla missed filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResolutionSLAMissedFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"),
                rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("resolutionmissed")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the resolution sla missed filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the resolution sla missed filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Resolution SLA Met And Missed Filters And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 4, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResolutionSLAMetAndMissedFilters(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the resolution sla met and missed sla filters and excel report is downloaded");
        Allure.step("Verify report is generated using the resolution sla met and missed filters and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResolutionSLAMetAndMissedFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("Both")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the resolution sla met and  missed filters and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the resolution sla met and missed filters and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Response SLA Met Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 5, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResponseSLAMetFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the response sla met filter and excel report is downloaded");
        Allure.step("Verify report is generated using the response sla met filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResponseSLAMetFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("responsemet")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the response sla met filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the response sla met filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Response SLA Missed Filter And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 6, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResponseSLAMissedFilter(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the response sla missed filter and excel report is downloaded");
        Allure.step("Verify report is generated using the response sla missed filter and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResponseSLAMissedFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("responsemissed"), rowData.get("Both")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the response sla missed filter and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the response sla missed filter and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using Response SLA Met And Missed Filters And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 7, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingResponseSLAMetAndMissedFilters(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the response sla met and missed filters and excel report is downloaded");
        Allure.step("Verify report is generated using the response sla met and missed filters and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingResponseSLAMetAndMissedFilter(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority"), rowData.get("Both")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the response sla met and missed filters and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the response sla met and missed filters and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The Selected Created Dates By The User And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 8, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateDataForSelectedCreatedDates(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected created dates and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected created dates and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingCreatedDates(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        slaReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected created dates and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected created dates and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The 'Workgroup' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 9, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateDataForSelectedWorkgroup(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected workgroup and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected workgroup and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingWorkgroup(rowData.get("selectoneworkgroup"), rowData.get("tasktype"), rowData.get("year2"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        slaReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected workgroup and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected workgroup and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The 'TaskType' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 10, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateDataForSelectedTaskType(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected tasktype and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected tasktype and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingTaskType(rowData.get("selectoneworkgroup"), rowData.get("selectonetasktype"), rowData.get("year2"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        slaReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected tasktype and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected tasktype and excel report is downloaded");
    }

    @Test(description = "Validate Whether Data is displayed according To The 'Priority' Selected By The User"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 11, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateDataForSelectedPriority(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether Data is displayed according to the selected priority and excel report is downloaded");
        Allure.step("Verify whether Data is displayed according to the selected priority and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingPriority(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("prioritySelect")));
        slaReportComponents.capturingTableData();
        Allure.step("Data is displayed according to the selected priority and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Data is displayed according to the selected priority and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The CreatedBy Option And Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 12, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingUsingCreatedByOption(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the CreatedBy option and excel report is downloaded");
        Allure.step("Verify report is generated using the CreatedBy option and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingCreatedBy(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("textCreatedBy"), rowData.get("resolution"), rowData.get("response")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the CreatedBy option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the CreatedBy option and excel report is downloaded");
    }

    @Test(description = "Validate Report Is Generated Using The Assignee Option Excel Report Is Downloaded"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 13, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateGeneratingReportUsingAssigneeOption(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify report is generated using the Assignee option and excel report is downloaded");
        Allure.step("Verify report is generated using the Assignee option and excel report is downloaded");
        TestUtility.validateIfTrue(slaReportComponents.verifyGeneratingReportUsingAssignee(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("textAssignee"), rowData.get("resolution"), rowData.get("response"), rowData.get("textAssignee")));
        slaReportComponents.capturingTableData();
        Allure.step("Report is generated successfully using the Assignee option and excel report is downloaded", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Report is generated successfully using the Assignee option and excel report is downloaded");
    }

    @Test(description = "Validate Mandatoryfields are marked with Asterisk"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 14, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateMandatoryfieldsMarkedWithAsterisk(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields are marked with asterisk");
        Allure.step("Verify mandatoryfields are marked with asterisk");
        TestUtility.validateIfTrue(slaReportComponents.verifyMandatoryfieldsMarkedWithAsterisk());
        Allure.step("Mandatoryfields are marked with asterisk", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields are marked with asterisk");
    }

    @Test(description = "Validate All Mandatoryfields"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 15, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage",groups = {"Sanity", "Regression"})
    public void testSLAReport__validateAllMandatoryfields(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify all the mandatory fields are displayed");
        Allure.step("Verify all the mandatory fields are displayed");
        TestUtility.validateIfTrue(slaReportComponents.verifyAllFields());
        Allure.step("All the mandatory fields are displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All the mandatory fields are displayed");
    }

    @Test(description = "Validate Mandatoryfields ErrorMessage"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 16, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateMandatoryfieldsErrorMessasge(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify mandatoryfields error message is displayed");
        Allure.step("Verify mandatoryfields error message is displayed");
        TestUtility.validateIfTrue(slaReportComponents.verifyMandatoryfieldsErrormsg());
        Allure.step("Mandatoryfields error message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Mandatoryfields error message is displayed");
    }

    @Test(description = "Validate Selecting Multiple Options For WorkGroup"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 18, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateSelectingMultipleOptionsForWorkGroup(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one WorkGroup");
        Allure.step("Verify user is able to select more than one WorkGroup");
        TestUtility.validateIfTrue(slaReportComponents.verifyWorkGroupInReport(rowData.get("workgroupSelect"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("User is able to select more than one WorkGroup", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one WorkGroup");
    }

    @Test(description = "Validate Selecting Multiple Options For TaskType "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 19, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateSelectingMultipleOptionsForTaskType(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify user is able to select more than one tasktype");
        Allure.step("Verify user is able to select more than one tasktype");
        TestUtility.validateIfTrue(slaReportComponents.verifyTaskTypeInReport(rowData.get("workgroup"), rowData.get("taskTypeSelect"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("User is able to select more than one tasktype", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "User is able to select more than one tasktype");
    }

    @Test(description = "Validate Whether PDF Report Is Generated For Tabular View"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 20, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validatePDFReportInTabularView(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether pdf report is generated for Chart view");
        Allure.step("Verify whether pdf report is generated for Chart view");
        TestUtility.validateIfTrue(slaReportComponents.validatePDFReportInTabularView(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("PDF report is generated", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "PDF report is generated");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Created Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 21, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateIncorrectDateValidationMessageForCreatedDates(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Created Dates");
        Allure.step("Verify To date must be greater than From date error message for Created Dates");
        TestUtility.validateIfTrue(slaReportComponents.validateIncorrectDateValidationMessageForCreatedDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Created Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Created Dates");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Resolution Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 22, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateIncorrectDateValidationMessageForResolutionDates(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Resolution Dates");
        Allure.step("Verify To date must be greater than From date error message for Resolution Dates");
        TestUtility.validateIfTrue(slaReportComponents.validateIncorrectDateValidationMessageForResolutionDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Resolution Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Resolution Dates");
    }

    @Test(description = "Verify To date Must Be Greater Than From Date Error Message For Response Dates"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 23, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateIncorrectDateValidationMessageForResponseDates(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify To date must be greater than From date error message for Response Dates");
        Allure.step("Verify To date must be greater than From date error message for Response Dates");
        TestUtility.validateIfTrue(slaReportComponents.validateIncorrectDateValidationMessageForResponseDates(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("To date must be greater than From date error message is displayed successfully for Response Dates", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "To date must be greater than From date error message is displayed successfully for Response Dates");
    }

    @Test(description = "Verify Whether The From date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 24, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateFromDateCalendarIsOpened(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is opened");
        Allure.step("Verify whether the From date calendar is opened");
        TestUtility.validateIfTrue(slaReportComponents.validateCalendarIsOpenedForFromDate());
        Allure.step("The From date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From date calendar is opened");
    }

    @Test(description = "Verify Whether The From Date Calendar Is Closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 25, dependsOnMethods = "testSLAReport__validateFromDateCalendarIsOpened", groups = {"Regression"})
    public void testSLAReport__validateFromDateCalendarIsClosed(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From date calendar is closed");
        Allure.step("Verify whether the From date calendar is closed");
        TestUtility.validateIfTrue(slaReportComponents.validateCalendarIsClosedForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The selected From date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected From date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the From Date format is correct or not"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 26, dependsOnMethods = "testSLAReport__validateFromDateCalendarIsClosed", groups = {"Regression"})
    public void testSLAReport__validateDateSelectedFormatForFromDateField(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the From Date format is correct or not");
        Allure.step("Verify whether the From Date format is correct or not");
        TestUtility.validateIfTrue(slaReportComponents.validateDateSelectedFormatInFieldForFromDate(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("The From Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The From Date is in the correct format");
    }

    @Test(description = "Verify Whether The To date Calendar Is Opened "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 27, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateToDateCalendarIsOpened(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is opened");
        Allure.step("Verify whether the To date calendar is opened");
        TestUtility.validateIfTrue(slaReportComponents.validateCalendarIsOpenedForToDate());
        Allure.step("The To date calendar is opened", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To date calendar is opened");
    }

    @Test(description = "Verify whether the To date calendar is closed "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 28, dependsOnMethods = "testSLAReport__validateToDateCalendarIsOpened", groups = {"Regression"})
    public void testSLAReport__validateToDateCalendarIsClosed(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To date calendar is closed");
        Allure.step("Verify whether the To date calendar is closed");
        TestUtility.validateIfTrue(slaReportComponents.validateCalendarIsClosedForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The selected To date is displayed in the text box calendar is closed successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The selected To date is displayed in the text box calendar is closed successfully");
    }

    @Test(description = "Verify whether the To Date format is correct or not "
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 29, dependsOnMethods = "testSLAReport__validateToDateCalendarIsClosed", groups = {"Regression"})
    public void testSLAReport__validateDateSelectedFormatForToDate(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether the To Date format is correct or not");
        Allure.step("Verify whether the To Date format is correct or not");
        TestUtility.validateIfTrue(slaReportComponents.validateDateSelectedFormatInFieldForToDate(rowData.get("year"), rowData.get("tomonth"), rowData.get("todate")));
        Allure.step("The To Date is in the correct format", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "The To Date is in the correct format");
    }

    @Test(description = "Validate Whether No Data Message Is Displayed"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 30, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateNoDataMessage(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether no data message is displayed");
        Allure.step("Verify whether no data message is displayed");
        TestUtility.validateIfTrue(slaReportComponents.verifyNoDataToDisplayMessage(rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("frommonth"), rowData.get("fromdate")));
        Allure.step("No data message is displayed", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "No data message is displayed");
    }

    @Test(description = "Validate Whether Values Under Column Are Displaying"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 31, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateColumValues(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether values under column are displayed");
        Allure.step("Verify whether values under column are displayed");
        TestUtility.validateIfTrue(slaReportComponents.verifyColumnValues(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("Values under column are displayed correctly ", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "Values under column are displayed correctly ");
    }

    @Test(description = "Validate Whether Form Is Submitted Successfully After Clicking On Show Report"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 32, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateFormIsSubmitted(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether form is submitted after clicking on Show Report");
        Allure.step("Verify whether form is submitted after clicking on Show Report");
        TestUtility.validateIfTrue(slaReportComponents.verifyFormIsSubmitted(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "By clicking on Show Reports button after entering all the mandatory fields,the form is submitted successfully");
    }

    @Test(description = "Validate Functionality Of Reset Button"
            , dataProvider = "ExcelDataUsingMaps", dataProviderClass = ExcelDataProviderCustom.class, priority = 33, dependsOnMethods = "testSimpleLogin__validate_TPPro_HomePage", groups = {"Regression"})
    public void testSLAReport__validateFunctionalityOfResetButton(Map<String, String> rowData) {

        SLAReportComponents slaReportComponents = new SLAReportComponents(tc.getDriver(), extentTest);
        extentTest.log(Status.INFO, "Verify whether all selected fields are reset to their default values");
        Allure.step("Verify whether all selected fields are reset to their default values");
        TestUtility.validateIfTrue(slaReportComponents.verifyFunctionalityOfResetButton(rowData.get("workgroup"), rowData.get("tasktype"), rowData.get("year"), rowData.get("frommonth"), rowData.get("fromdate"), rowData.get("tomonth"), rowData.get("todate"), rowData.get("priority")));
        Allure.step("All selected fields are reset to their default values", io.qameta.allure.model.Status.PASSED);
        extentTest.log(Status.PASS, "All selected fields are reset to their default values");
    }
}