package testcomponents.Reports;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.Reports.CaseDistributionPageObjects;
import pageobject.Reports.DueDatePageObjects;
import pageobject.Reports.ReportsPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.util.List;

@Log4j2
public class CaseDistributionComponents<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {
    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    public static AdministrationPageObjects pageobject;
    public static ReportsPageObject reportsPageObject;
    public static DueDatePageObjects duedatepageobject;
    public static CaseDistributionPageObjects casepageobject;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public CaseDistributionComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        reportsPageObject = new ReportsPageObject(driver);
        duedatepageobject = new DueDatePageObjects(driver);
        pageobject = new AdministrationPageObjects(driver);
        casepageobject = new CaseDistributionPageObjects(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.taskSummaryPageobject = (TaskSummaryPageObject) pageobject;
    }

    public boolean verifyMandatoryfieldsMarkedWithAsterisk() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilVisible(casepageobject.lnkReports, 45);
            Click(casepageobject.lnkReports);
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 30);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitUntilVisible(casepageobject.asterisk, 45);
            return isDisplayed(casepageobject.asterisk);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields are not marked with asterisk");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public boolean verifyAllFields() {
        try {
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            elementDisplay(casepageobject.selectWorkgroup, "WorkGroup");
            elementDisplay(casepageobject.selectFromCal, "From");
            elementDisplay(casepageobject.selectToCal, "To");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All the mandatory fields are not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyMandatoryfieldsErrormsg() {
        try {
            atc.InfoSteps("Click on Reports");
            atc.InfoSteps("Click on Case Distribution");
            atc.InfoSteps("Click on Show Report button");
            tu.waitUntilVisible(casepageobject.btnShowReport, 30);
            try {
                Click(casepageobject.btnShowReport);
            } catch (Exception e) {
                Click(casepageobject.btnShowReport);
            }
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.errormsg, 30);
            return isDisplayed(casepageobject.errormsg);
        } catch (Exception ex) {
            atc.FailSteps("Mandatoryfields error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyGeneratingCaseDistrbutionReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
            tu.waitFor(2);
            List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
            int list = wrkgrpList.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                String w = element.getText();
                atc.InfoSteps("WorkGroup List : " + w);
            }
            atc.PassSteps("Report is generated");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Report is not generated as per the selected workgroup and time range");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        tu.waitFor(2);
        atc.InfoSteps("Click on Case Distribution");
        tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 45);
        Click(casepageobject.lnkCaseDistribution);
        tu.waitFor(4);
        tu.waitUntilVisible(casepageobject.btnShowReport, 45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(casepageobject.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
        if (!(workgroup.equalsIgnoreCase("Select all"))) {
            Click(casepageobject.allWorkgroupsSelected);
            selectwrkgrp.click();
        }
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(casepageobject.fromDate);
        selectDate(year, frommonth, fromdate);
        TestUtility.scrollTo(casepageobject.toDate, getDriver());
        atc.InfoSteps("Select to date");
        Click(reportsPageObject.toDate);
        selectDate(year, tomonth, todate);
        atc.InfoSteps("Click on Show Report button");
        Click(casepageobject.btnShowReport);
        tu.waitFor(2);
    }

    public boolean verifyReportWithoutClickingOnDrillable(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            atc.PassSteps("Report is generated");
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
            tu.waitFor(2);
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            if (isDisplayed(casepageobject.txtSearch)) {
                atc.PassSteps("The report is drillable further");
            } else {
                Assert.fail("The report is not drillable");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The report is not drillable further");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyReportWithClickingOnDrillable(String workgroup) {
        try {
            TestUtility.scrollTo(casepageobject.headingCaseDistributionReport, getDriver());
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 45);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(casepageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (!(workgroup.equalsIgnoreCase("Select all"))) {
                Click(casepageobject.allWorkgroupsSelected);
                selectwrkgrp.click();
            }
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            Click(casepageobject.fromDate);
            selectDate("2026", "Jan", "1");
            TestUtility.scrollTo(casepageobject.toDate, getDriver());
            atc.InfoSteps("Select to date");
            Click(reportsPageObject.toDate);
            selectDate("2026", "Mar", "20");
            tu.waitFor(1);
            atc.InfoSteps("Check Drillable");
            Click(casepageobject.selectDrillable);
            tu.waitFor(2);
            atc.InfoSteps("Click on Show Report button");
            Click(casepageobject.btnShowReport);
            tu.waitFor(2);
            atc.PassSteps("Report is generated");
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
            tu.waitFor(2);
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            if (isDisplayed(casepageobject.btnBack)) {
                TestUtility.scrollTo(casepageobject.btnBack, getDriver());
                atc.PassSteps("The report is drillable further");
                atc.PassSteps("A pie chart of the selected workgroup is displayed");
            } else {
                Assert.fail("The report is drillable further");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The report is not drillable further");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

  /*  public boolean verifyTypesOfReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            tu.waitFor(2);
            elementDisplay(casepageobject.selectPieChart, "Pie Chart report");
            tu.waitFor(1);
            elementDisplay(casepageobject.selectChartView, "Chart View report");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Pie Chart and Chart view reports are not present");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyTypesOfReport(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            atc.InfoSteps("Initiating Report: " + workgroup + " for " + year);
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);

            atc.InfoSteps("Waiting for results table to be visible...");
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);

            atc.InfoSteps("Validating visibility of Pie Chart and Chart View report icons.");


            elementDisplay(casepageobject.selectPieChart, "Pie Chart report");

            tu.waitFor(1);

            elementDisplay(casepageobject.selectBartView, "Chart View report");

            atc.PassSteps("SUCCESS: Both report views are present.");
            return true;

        } catch (Exception ex) {
            atc.FailSteps("ERROR: One or more report views were not found.");
            atc.InfoSteps("Technical Detail: " + ex.getMessage());
            Assert.fail("Test failed due to: " + ex.getMessage());
            return false;
        }
    }

    public void afterWorkgroup() {
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(casepageobject.fromDate);
        selectDate("2026", "Jan", "1");
        TestUtility.scrollTo(casepageobject.toDate, getDriver());
        atc.InfoSteps("Select to date");
        Click(reportsPageObject.toDate);
        selectDate("2026", "Mar", "20");
        atc.InfoSteps("Click on Show Report button");
        Click(casepageobject.btnShowReport);
        tu.waitFor(2);
        tu.waitFor(2);
        atc.PassSteps("Report is generated");
        tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
        TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
        tu.waitFor(2);
    }

    public void goToTasks() {
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
        String a = firstWrkgrp.getText();
        String b = a.substring(0, a.indexOf(":"));
        TestUtility.setPropertyFileData("workgroupInPieChartView", b);
        atc.InfoSteps("Workgroup in PieChart :" + b);
        tu.waitFor(4);
        Click(firstWrkgrp);
        tu.waitUntilVisible(casepageobject.txtSearch, 45);
        WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + TestUtility.getPropertyFileData("workgroupInPieChartView") + "')])"));
        atc.InfoSteps("Selected workgroup : " + TestUtility.getPropertyFileData("workgroupInPieChartView"));
        if (element.getText().contains(TestUtility.getPropertyFileData("workgroupInPieChartView"))) {
            atc.PassSteps("The selected workgroup is present in the report");
        } else {
            atc.FailSteps("The selected workgroup is not present in the report");
        }
    }

    public boolean verifyWorkGroupInReport(String workgroup) {
        try {
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 50);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(casepageobject.selectWorkgroup);
            WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
            if (workgroup.equalsIgnoreCase("Select all")) {
                afterWorkgroup();
                atc.PassSteps("User is able to select multiple workgroups");
                List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
                int list = wrkgrpList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                    String w = element.getText();
                    atc.InfoSteps("WorkGroup List : " + w);
                }
                goToTasks();
                atc.PassSteps("The selected workgroups are present in the report");
            } else {
                Click(casepageobject.allWorkgroupsSelected);
                selectwrkgrp.click();
                atc.PassSteps("User is able to select multiple workgroups");
                afterWorkgroup();
                goToTasks();
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is able to select multiple workgroups and the selected workgroup is present in the report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFunctionalityOfPieChartButton(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            atc.PassSteps("Report is generated");
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
            int list = wrkgrpList.size();
            String retNum = null;
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                String w = element.getText();
                atc.InfoSteps("WorkGroup : " + w);
                String[] tokens = w.split(" ");
                retNum = tokens[1];
                atc.InfoSteps("Task count : " + retNum);
                tu.waitFor(2);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Count of tasks is not displayed in Pie Chart Report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTaskCountInPieChartReport(String workgroup) {
        try {
            steps();
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
            int list = wrkgrpList.size();
            String retNum = null;
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                String w = element.getText();
                atc.InfoSteps("WorkGroup : " + w);
                String num = w.substring(w.lastIndexOf(" ")).trim();
                retNum = num;
                atc.InfoSteps("Task count : " + retNum);
                tu.waitFor(2);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Workgroup");
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + workgroup + "')])"));
            String e = element.getText();
            if (e.contains(workgroup)) {
                atc.PassSteps("Data is displayed correctly based on the filter");
            }
            tu.waitUntilVisible(casepageobject.taskCounts, 45);
            atc.InfoSteps("Verify whether the number of tasks are same");
            System.out.println(casepageobject.taskCounts.getText());
            if (casepageobject.taskCounts.getText().contains(retNum)) {
                atc.PassSteps("Task count in Report is matching with the task count displayed in Pie Chart");
            } else {
                Assert.fail("Number of tasks are mismatched");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Number of tasks are mismatched");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyFunctionalityOfChartViewButton(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            atc.PassSteps("Report is generated");
            atc.InfoSteps("Click on Chart View button");
            tu.waitUntilVisible(casepageobject.listOfWrkGrp, 45);
            tu.waitUntilVisible(casepageobject.selectBartView, 45);
            Click(casepageobject.selectBartView);
            tu.waitUntilVisible(casepageobject.yaxis, 45);
            tu.waitFor(2);
            WebElement s = getDriver().findElement(By.xpath("//*[contains(@aria-label, '" + workgroup + "')][contains(@class,'amcharts-graph')]"));
            String t = s.getAttribute("aria-label");
            System.out.println(t);
            String[] tokens = t.split(" ");
            String retNum = tokens[2];
            atc.InfoSteps("Task count : " + retNum);
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Count of tasks is not displayed in Chart View Report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void steps() {
        atc.InfoSteps("Click on Case Distribution");
        atc.InfoSteps("Select the workgroup");
        atc.InfoSteps("Select from date");
        atc.InfoSteps("Select to date");
        atc.InfoSteps("Click on Show Report button");
        atc.InfoSteps("Report is generated");
    }

    public boolean verifyTaskCountInChartViewReport(String workgroup) {
        try {
            steps();
            atc.InfoSteps("Click on Chart View button");
            WebElement s = getDriver().findElement(By.xpath("//*[contains(@aria-label, '" + workgroup + "')][contains(@class,'amcharts-graph')]"));
            String t = s.getAttribute("aria-label");
            System.out.println(t);
            String num = t.substring(t.lastIndexOf(" ")).trim();
            String retNum = num;
            atc.InfoSteps("Task count : " + retNum);
            tu.waitFor(2);
            Click(s);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.txtSearch, 45);
            tu.waitUntilVisible(casepageobject.taskCounts, 45);
            atc.InfoSteps("Verify whether the number of tasks are same");
            System.out.println(casepageobject.taskCounts.getText());
            if (casepageobject.taskCounts.getText().contains(retNum)) {
                atc.PassSteps("Task count in Report is matching with the task count displayed in Chart View");
            } else {
                Assert.fail("Number of tasks are mismatched");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Number of tasks are mismatched");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyChartViewAndPieChartAreMatching(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
            int list = wrkgrpList.size();
            String retNum = null;
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                String w = element.getText();
                atc.InfoSteps("WorkGroup : " + w);
                String num = w.substring(w.lastIndexOf(" ")).trim();
                retNum = num;
                atc.InfoSteps("Task count in Pie Chart: " + retNum);
                tu.waitFor(2);
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart View button");
            TestUtility.scrollTo(casepageobject.selectBartView, getDriver());
            Click(casepageobject.selectBartView);
            WebElement s = getDriver().findElement(By.xpath("//*[contains(@aria-label, '" + workgroup + "')][contains(@class,'amcharts-graph')]"));
            String t = s.getAttribute("aria-label");
            System.out.println(t);
            String num1 = t.substring(t.lastIndexOf(" ")).trim();
            String retNum1 = num1;
            atc.InfoSteps("Task count in Chart View: " + retNum1);
            tu.waitFor(2);
            if (retNum.equalsIgnoreCase(retNum1)) {
                atc.PassSteps("The data in Pie Chart and Chart View are matching");
            } else {
                Assert.fail("The data in Pie Chart and Chart View are not matching");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The data in Pie Chart and Chart View are not matching");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validatePDFReportInPieChart(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            tu.waitFor(2);
         /*  *//* tu.waitUntilVisible(casepageobject.exportbtn, 45);
            tu.mousehoverwithElement(casepageobject.exportbtn);
            tu.waitFor(1);
            tu.waitUntilVisible(casepageobject.download, 30);
            tu.mousehoverwithElement(casepageobject.download);*//*
            atc.InfoSteps("Click on Download");*/
            tu.waitUntilVisible(casepageobject.btnPDFPieChart, 30);
            tu.mousehoverwithElement(casepageobject.btnPDFPieChart);
            atc.InfoSteps("Click on PDF button");
            Click(casepageobject.btnPDFPieChart);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF is not generated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public String getDownloadedFileName() {
        String filepath = "";
        String path = System.getProperty("user.dir") + "/Download";
        path = path.replace("/", "\\");
        System.out.println(path);

        File dir = new File(path);
        String[] filenames = dir.list();
        if (filenames != null) {
            for (String filenam : filenames) {
                System.out.println(filenam);
                filepath = path + "\\" + filenam;
            }
        }
        return filepath;
    }

    public void deleteFile() {
        try {
            tu.waitFor(5);
            File directory = new File(System.getProperty("user.dir") + "\\Download");
            FileUtils.cleanDirectory(directory);
            tu.waitFor(5);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
    }

    public boolean validatePDFReportInChartView(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart View button");
            tu.waitUntilVisible(casepageobject.selectBartView, 45);
            Click(casepageobject.selectBartView);
            tu.waitFor(2);
               /* tu.waitUntilVisible(casepageobject.exportbtn2, 45);
                tu.mousehoverwithElement(casepageobject.exportbtn2);
                tu.waitFor(1);
                tu.waitUntilVisible(casepageobject.downloadbtn2, 30);
                tu.mousehoverwithElement(casepageobject.downloadbtn2);
                atc.InfoSteps("Click on Download");
                tu.waitUntilVisible(casepageobject.btnPDFChartView, 30);
                tu.mousehoverwithElement(casepageobject.btnPDFChartView);*/
            atc.InfoSteps("Click on PDF button");
            Click(casepageobject.btnPDFChartView);
            tu.waitFor(5);
            getDownloadedFileName();
            deleteFile();
            return true;
        } catch (Exception ex) {
            atc.FailSteps("PDF is not generated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateToggleFullscreenButton(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Toggle fullscreen button");
            tu.waitUntilVisible(casepageobject.btnToggleFullscreen, 30);
            IsEnabled(casepageobject.btnToggleFullscreen);
            Click(casepageobject.btnToggleFullscreen);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.btnToggleFullscreenMin, 30);
            tu.waitUntilClickable(casepageobject.btnToggleFullscreenMin, 30);
            clickOnJS(casepageobject.btnToggleFullscreenMin);
            tu.waitFor(3);
            clickOnJS(casepageobject.btnToggleFullscreenMin);
            tu.waitFor(30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Toggle Full screen button is not working");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }



    public boolean verifyFormIsSubmitted(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitUntilVisible(casepageobject.selectBartView, 30);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.selectPieChart, 30);
            TestUtility.scrollTo(casepageobject.listOfWrkGrp, getDriver());
            tu.waitFor(2);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("By clicking on Show Reports button after entering all the mandatory fields,the form is not submitted successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void validateData() {
        atc.InfoSteps("Click on Pie Chart button");
        tu.waitFor(2);
        atc.InfoSteps("Click on Workgroup");
        WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
        String a = firstWrkgrp.getText();
        String b = a.substring(0, a.indexOf(":"));
        TestUtility.setPropertyFileData("workgroupInPieChart", b);
        Click(firstWrkgrp);
        tu.waitFor(4);
        tu.waitUntilVisible(casepageobject.txtSearch, 45);
        WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + TestUtility.getPropertyFileData("workgroupInPieChart") + "')])"));
        atc.InfoSteps("Workgroup in Report : " + TestUtility.getPropertyFileData("workgroupInPieChart"));
        String e = element.getText();
        if (e.contains(TestUtility.getPropertyFileData("workgroupInPieChart"))) {
            atc.PassSteps("Data is displayed according to the workgroup selected by the user");
        } else {
            Assert.fail("Data is not displayed according to the workgroup selected by the user");
        }
    }

    /*public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup) {
        try {
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 45);
           // Click(casepageobject.lnkCaseDistribution);
            clickOnJS(casepageobject.lnkCaseDistribution);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Select the workgroup");
            Click(casepageobject.selectWorkgroup);
            if (workgroup.equalsIgnoreCase("Select all")) {
                atc.PassSteps("User is able to select multiple workgroups");
                afterWorkgroup();
                List<WebElement> wrkgrpList = getDriver().findElements(By.xpath("//*[@class='amcharts-pie-label']"));
                int list = wrkgrpList.size();
                for (int i = 1; i <= list; i++) {
                    WebElement element = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[" + i + "]"));
                    String w = element.getText();
                    atc.InfoSteps("WorkGroup : " + w);
                }
                validateData();
            } else {
                WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'" + workgroup + "')]"));
                Click(casepageobject.allWorkgroupsSelected);
                selectwrkgrp.click();
                afterWorkgroup();
                validateData();
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }*/

    public boolean verifyDataIsDisplayedForSelectedWorkGroup(String workgroup) {
        try {
            log.info("Navigating to Case Distribution report using generic JS Click");

            clickOnJS(casepageobject.lnkCaseDistribution);

            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);

            log.info("Select the workgroup: " + workgroup);
            Click(casepageobject.selectWorkgroup);

            if (workgroup.equalsIgnoreCase("Select all")) {
                atc.PassSteps("User is able to select multiple workgroups");
                afterWorkgroup();

                // SVG-aware XPath to ensure we find the labels inside the chart
                String labelXpath = "//*[local-name()='text' and contains(@class, 'amcharts-pie-label')]";
                tu.waitFor(5); // Wait for chart animation to complete

                List<WebElement> wrkgrpList = getDriver().findElements(By.xpath(labelXpath));
                int listSize = wrkgrpList.size();

                log.info("Total Workgroups found on chart: " + listSize);

                for (int i = 1; i <= listSize; i++) {
                    WebElement element = getDriver().findElement(By.xpath("(" + labelXpath + ")[" + i + "]"));
                    String w = element.getText().trim();
                    atc.InfoSteps("WorkGroup Label: " + w);
                }
                validateData();
            } else {
                // Logic for a single workgroup selection
                Click(casepageobject.allWorkgroupsSelected);
                WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(normalize-space(),'" + workgroup + "')]"));
                selectwrkgrp.click();

                afterWorkgroup();
                validateData();
            }
            return true;

        } catch (Exception ex) {
            log.error("Data verification failed for Workgroup: " + ex.getMessage());
            atc.FailSteps("Data is not displayed according to the 'Workgroup' selected by the user");
            Assert.fail(ex.getMessage());
            return false;
        }
    }

    public boolean verifyDataIsDisplayedForSelectedTimeFrame(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            atc.InfoSteps("Click on Workgroup");
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.txtSearch, 45);
            WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),'" + year + "')])"));
            atc.InfoSteps("Time Frame in Report : " + year);
            String e = element.getText();
            if (e.contains(year)) {
                atc.PassSteps("Data is displayed according to the time frame selected by the user");
            } else {
                Assert.fail("Data is not displayed according to the time frame selected by the user");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Data is not displayed according to the 'TimeFrame' selected by the user");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDuplicateFiltersInPieChart(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Pie Chart button");
            atc.InfoSteps("Click on Workgroup");
            WebElement firstWrkgrp = getDriver().findElement(By.xpath("(//*[@class='amcharts-pie-label'])[1]"));
            Click(firstWrkgrp);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("List of Filters : " + t);
            }
            if (list > 3) {
                Assert.fail("Duplicate filters are present");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Duplicate filters are present ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyDuplicateFiltersInChartView(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            atc.InfoSteps("Click on Chart View button");
            tu.waitUntilVisible(casepageobject.selectBartView, 45);
            Click(casepageobject.selectBartView);
            WebElement s = getDriver().findElement(By.xpath("//*[contains(@aria-label, '" + workgroup + "')][contains(@class,'amcharts-graph')]"));
            Click(s);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.txtSearch, 45);
            List<WebElement> List = getDriver().findElements(By.xpath("//a[contains(text(),':')]"));
            int list = List.size();
            for (int i = 1; i <= list; i++) {
                WebElement element = getDriver().findElement(By.xpath("(//a[contains(text(),':')])[" + i + "]"));
                String y = element.getText();
                String t = y.substring(0, y.indexOf(":"));
                atc.InfoSteps("List of Filters : " + t);
            }
            if (list > 3) {
                Assert.fail("Duplicate filters are present");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Duplicate filters are present ");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyNoDataToDisplayMessage(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            tu.waitUntilVisible(casepageobject.msgNoData, 30);
            return isDisplayed(casepageobject.msgNoData);
        } catch (Exception ex) {
            atc.FailSteps("No Data message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyTaskCountButtonInChartView(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            tu.waitFor(2);
            atc.InfoSteps("Click on Chart view");
            tu.waitUntilVisible(casepageobject.selectBartView, 30);
            Click(casepageobject.selectBartView);
            tu.waitUntilVisible(casepageobject.yaxis, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on Task count button");
            WebElement el = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label='TaskCount']"));
            Click(el);
            atc.InfoSteps("After clicking on the colored button, all the results of the Task count are hidden");
            tu.waitFor(4);
            WebElement element = getDriver().findElement(By.xpath("//*[contains(@class, 'amcharts-legend-item')][@aria-label='TaskCount']"));
            Click(element);
            tu.waitFor(2);
            atc.PassSteps("On clicking the button once more, the results of the task count are displayed again");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("The results of the task count are not hidden after clicking on the button");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateIncorrectDateValidationMessage(String workgroup, String year, String frommonth, String fromdate, String tomonth, String todate) {
        try {
            getReport(workgroup, year, frommonth, fromdate, tomonth, todate);
            extentTest.log(Status.INFO, "Incorrect date error message is displayed");
            Allure.step("Incorrect date error message is displayed ");
            log.info("Incorrect date error message is displayed");
            tu.waitUntilVisible(casepageobject.dateRangeValidationMessage, 45);
            IsEnabled(casepageobject.dateRangeValidationMessage);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "To date must be greater than From date error message is not displayed. Exception : " + ex.getMessage());
            Allure.step("To date must be greater than From date error message is not displayed : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());

            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpenedForFromDate() {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 45);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on from date calendar");
            Click(casepageobject.fromDate);
            extentTest.log(Status.INFO, "The From date calendar is opened");
            Allure.step("The From date calendar is opened");
            log.info("The From date calendar is opened");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The From date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosedForFromDate(String year, String frommonth, String fromdate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Select from date");
            selectDate(year, frommonth, fromdate);
            String datestring = casepageobject.fromDate.getAttribute("value");
            atc.InfoSteps("Selected date : " + datestring);
            atc.PassSteps("The selected date is displayed in the text box");
            extentTest.log(Status.INFO, "The calendar is closed");
            Allure.step("The calendar is closed");
            log.info("The calendar is closed");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertFalse(monthYearHeader.isDisplayed(), "Calendar is still opened");
            return false;
        } catch (Exception ex) {
            extentTest.log(Status.PASS, "The calendar is closed." + ex.getMessage());
            Allure.step("The calendar is closed: " + ex.getMessage(), io.qameta.allure.model.Status.PASSED);
            log.info(ex.getMessage());
            return true;
        }
    }

    public boolean validateDateSelectedFormatInFieldForFromDate(String year, String frommonth, String fromdate) {
        try {
            tu.waitFor(2);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitUntilVisible(casepageobject.fromDate, 45);
            extentTest.log(Status.INFO, "Verify whether the From date format is correct");
            Allure.step("Verify whether the From date format is correct");
            log.info("Verify whether the From date format is correct");
            Click(casepageobject.fromDate);
            selectDate(year, frommonth, fromdate);
            String datestring = casepageobject.fromDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            atc.InfoSteps("Selected date format: " + datestring);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The From date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The From date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsOpenedForToDate() {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Click on Case Distribution");
            tu.waitUntilVisible(casepageobject.lnkCaseDistribution, 45);
            Click(casepageobject.lnkCaseDistribution);
            tu.waitFor(4);
            tu.waitUntilVisible(casepageobject.btnShowReport, 45);
            tu.waitFor(2);
            atc.InfoSteps("Click on To date calendar");
            Click(casepageobject.toDate);
            atc.PassSteps("The To date calendar is opened");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertTrue(monthYearHeader.isDisplayed(), "Calendar is not invoked");
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date calendar is not opened. Exception : " + ex.getMessage());
            Allure.step("The To date calendar is not opened : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateCalendarIsClosedForToDate(String year, String tomonth, String todate) {
        try {
            tu.waitFor(2);
            atc.InfoSteps("Select To date");
            selectDate(year, tomonth, todate);
            String datestring = casepageobject.toDate.getAttribute("value");
            atc.InfoSteps("Selected date : " + datestring);
            atc.PassSteps("The selected date is displayed in the text box");
            extentTest.log(Status.INFO, "The calendar is closed");
            Allure.step("The calendar is closed");
            log.info("The calendar is closed");
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            Assert.assertFalse(monthYearHeader.isDisplayed(), "Calendar is still opened");
            return false;
        } catch (Exception ex) {
            extentTest.log(Status.PASS, "The calendar is closed." + ex.getMessage());
            Allure.step("The calendar is closed: " + ex.getMessage(), io.qameta.allure.model.Status.PASSED);
            log.info(ex.getMessage());
            return true;
        }
    }

    public boolean validateDateSelectedFormatInFieldForToDate(String year, String tomonth, String todate) {
        try {
            Click(casepageobject.lnkCaseDistribution);
            tu.waitUntilVisible(casepageobject.toDate, 45);
            tu.waitFor(2);
            atc.InfoSteps("Verify whether the To date format is correct");
            Click(casepageobject.toDate);
            tu.waitFor(2);
            selectDate(year, tomonth, todate);
            String datestring = casepageobject.toDate.getAttribute("value");
            Assert.assertTrue(tu.isValidFormat("MM/dd/yyyy", datestring), "Date format is correct");
            atc.InfoSteps("Selected date format: " + datestring);
            return true;
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "The To date format is not correct. Exception : " + ex.getMessage());
            Allure.step("The To date format is not correct : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    static int count = 0;

    public void selectDate(String yearvalue, String monthvalue, String dayvalue) {
        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            yearHeader.click();
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year active' or @class = 'year'][text() = '" + yearvalue + "']"));
            selectYear.click();
            tu.waitFor(1);
            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);
            selectDate(yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month active' or @class = 'month'][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }
}