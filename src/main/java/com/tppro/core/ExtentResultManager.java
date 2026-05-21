package com.tppro.core;

import java.nio.file.Path;
import java.util.Properties;

import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.ChartLocation;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.tppro.constants.ScreenShotFor;
import com.tppro.utils.TestUtility;

public class ExtentResultManager implements ITestResultManager {


    public static ExtentReports extentReporter;
    public static ExtentHtmlReporter extenthtmlReporter;
    public static ExtentTest extentTest;


    private ScreenShotFor requireScreenShot = ScreenShotFor.ScreenShotNotRequired;

    public static ExtentReports getExtentReporter() {
        return extentReporter;
    }

    @Override
    public Object getTestResultManager() {
        return extentReporter;
    }

    public static void setExtentReporter(ExtentReports extentReporter) {
        ExtentResultManager.extentReporter = extentReporter;
    }

    public ExtentResultManager(String testResultFileName) {
        configureExtentObjects(testResultFileName);
    }

    public void configureExtentObjects(String testResultFileName) {
        extentReporter = new ExtentReports();
        extenthtmlReporter = new ExtentHtmlReporter(testResultFileName);
        extenthtmlReporter.config().setChartVisibilityOnOpen(true);
        extenthtmlReporter.config().setDocumentTitle("Test Result");
        extenthtmlReporter.config().setReportName("DefaultReport");
        extenthtmlReporter.config().setTestViewChartLocation(ChartLocation.TOP);
        extenthtmlReporter.config().setTheme(Theme.DARK);
        extentReporter.attachReporter(extenthtmlReporter);

    }

    public void LogResult(ITestResult Result, Object obj) {
        try {
            extentTest = (ExtentTest) obj;
            int testExecutionStatus = Result.getStatus();
// extentTest = extentReporter.createTest(
// Result.getMethod().getDescription() + " :" + Result.getMethod().getMethodName());
            Properties props = (Properties) Result.getTestContext().getAttribute("props");
            Path destination;
            switch (testExecutionStatus) {

                case ITestResult.FAILURE: {
                    extentTest.log(Status.FAIL, MarkupHelper.createLabel(Result.getName(), ExtentColor.RED));
                    extentTest.fail(Result.getThrowable());
                 //   if (requireScreenShot.equals(ScreenShotFor.ScreenShotOnlyForFailedCases)) {
                    String path =   getScreenShot(Result, props);
                    extentTest.addScreenCaptureFromPath(path);
                   // }
                    break;

                }

                case ITestResult.SUCCESS: {
                    extentTest.log(Status.PASS, MarkupHelper.createLabel(Result.getName(), ExtentColor.GREEN));
                    if (requireScreenShot.equals(ScreenShotFor.ScreenShotforBothFailedAndPassedCases)) {
                        getScreenShot(Result, props);
                    }

                    break;
                }

                case ITestResult.SKIP: {
                    extentTest.log(Status.SKIP, MarkupHelper.createLabel(Result.getName(), ExtentColor.ORANGE));
                    break;

                }

            }

            if (requireScreenShot.equals(ScreenShotFor.ScreenShotforBothFailedAndPassedCases)) {
                getScreenShot(Result, props);
            }
        } catch (Exception ex) {
            System.out.println("Error while logging result / taking screenshot : " + ex.getMessage());
        }

    }

    /**
     * @param Result
     * @param props
     * @throws Exception
     */
    private String getScreenShot(ITestResult Result, Properties props) throws Exception {
        return TestUtility.getScreenShot(Result, props);

    }

    public void takeScreenShotFor(ScreenShotFor screenShotFor) {
        this.requireScreenShot = screenShotFor;

    }

    public void CloseReport() {
        extentReporter.flush();
    }
}
