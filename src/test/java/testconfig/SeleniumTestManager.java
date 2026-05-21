package testconfig;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.tppro.constants.AutomationTool;
import com.tppro.constants.TestReportType;
import com.tppro.core.AllureResultManager;
import com.tppro.core.TestManager;
import com.tppro.utils.TestUtility;
import lombok.extern.log4j.Log4j2;
import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pageobject.LoginPageObject;
import testcomponents.ApplicationTestComponents;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.TimeUnit;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

@Log4j2
public class SeleniumTestManager extends TestManager<LoginPageObject, ApplicationTestComponents> {

    public ExtentTest extentTest;
    String reporter;
    static String path;
    TestReportType configuredReport;

    @BeforeSuite(alwaysRun = true)
    public void init(ITestContext context) {

        System.out.println(System.getProperty("user.dir") + "\\Download");
        File file = new File(System.getProperty("user.dir") + "\\Download");
        file.mkdir();
        File f = new File(".");
        path = f.getAbsolutePath().replace(".", "");
        System.out.println(path);
        log.info("Init");
        try {
            Thread.sleep(5000);
            Process process = Runtime.getRuntime().exec("cmd /c rd /s /q " + path + "allure-results");
            process.waitFor();
            tc = new ApplicationTestComponents();
            TestInitialization(context);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    @BeforeClass(alwaysRun = true)
    public void setDriver(ITestContext context) throws IOException {

        tc = new ApplicationTestComponents();
        startBrowser();
        if (Boolean.parseBoolean(props.getProperty("recordVideo")) == true) {
            getScreenRecorder();
            if (screenRecorder != null)
                screenRecorder.start();
        }
        tc.setPageobject(new LoginPageObject(tc.getDriver()));
        context.setAttribute("driver", tc.getDriver());
        context.setAttribute("props", props);
        context.setAttribute("AutomationTool", AutomationTool.SELENIUM);
        reporter = props.getProperty("testReporter");
    }

    @BeforeMethod(alwaysRun = true)
    public void InitTestMethod(ITestContext context, Method method) {
        tc = new ApplicationTestComponents();
        reporter = props.getProperty("testReporter");
        configuredReport = TestReportType.valueOf(reporter);
        switch (configuredReport) {
            case Extent: {
                extentTest = ((ExtentReports) tc.getTestResultManager().
                        getTestResultManager()).createTest(method.getName());
                tc.extentTest = extentTest;
                break;
            }
            case Allure: {
                // To be implemented
                break;
            }
            default: // set as extent report
                extentTest = ((ExtentReports) tc.getTestResultManager().
                        getTestResultManager()).createTest(method.getName());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void LogResult(ITestResult result) {
        reporter = props.getProperty("testReporter");
        configuredReport = TestReportType.valueOf(reporter);
        switch (configuredReport) {
            case Extent: {
                tc.getTestResultManager().LogResult(result, extentTest);
                if (result.getStatus() == 2) {
                    AllureResultManager allureResultManager = new AllureResultManager();
                    allureResultManager.capturescreenshot(tc.getDriver());
                }
                break;
            }
            case Allure: {
                // To be implemented
                break;
            }
            default: // set as extent report
                if (result.getStatus() == 2) {
                    AllureResultManager allureResultManager = new AllureResultManager();
                    allureResultManager.capturescreenshot(tc.getDriver());
                }
                tc.getTestResultManager().LogResult(result, extentTest);
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeApp() {
        tc.Cleanup();
    }

    @AfterSuite(alwaysRun = true)
    public void teardown() {

        if (Boolean.parseBoolean(props.getProperty("recordVideo")) == true) {
            try {
                screenRecorder.stop();
                while (screenRecorder.getState() != ScreenRecorder.State.DONE) {
                    System.out.println("AVI file is being prepared....");
                }
                System.out.println("AVI file is ready....");

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        tc.getTestResultManager().CloseReport();
        if (Boolean.parseBoolean(props.getProperty("sendMailUponTetsCompletion")) == true) {
            try {
                TestUtility.sendMail(props);
            } catch (Exception ex) {

            }
        }
        String src = TestManager.testResultDirectory;
        src = src + "\\Result.html";
        String des = System.getProperty("user.dir") + "\\Result.html";
        try {

            Thread.sleep(2000);
            Path src1 = Paths.get(src);
            Path dest1 = Paths.get(des);
            Files.copy(src1, dest1, StandardCopyOption.REPLACE_EXISTING);
            Thread.sleep(10000);
            Process process = Runtime.getRuntime().exec("cmd /c allure generate " + path + "allure-results --clean");
            process.waitFor();
            Thread.sleep(2500);
            Process process1 = Runtime.getRuntime().exec("cmd /c allure serve " + path + "allure-results --clean");
            process1.waitFor(30, TimeUnit.SECONDS);
            Thread.sleep(2500);
        } catch (Exception e) {
        }
    }

    ScreenRecorder screenRecorder;

    public ScreenRecorder getScreenRecorder() {
        try {
            if (Boolean.parseBoolean(props.getProperty("recordVideo")) == true) {
                try {
                    File movieFolder = new File(System.getProperty("user.dir"));

                    screenRecorder = new ScreenRecorder(
                            GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice()
                                    .getDefaultConfiguration(),
                            new Rectangle(0, 0, Toolkit.getDefaultToolkit().getScreenSize().width,
                                    Toolkit.getDefaultToolkit().getScreenSize().height),
                            new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                            new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey,
                                    ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE, CompressorNameKey,
                                    ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE, DepthKey, 24, FrameRateKey,
                                    Rational.valueOf(15), QualityKey, 1.0f, KeyFrameIntervalKey, 15 * 60),
                            new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey,
                                    Rational.valueOf(30)),
                            null, movieFolder);
                } catch (Exception e) {
                    e.printStackTrace();
                    screenRecorder = null;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            screenRecorder = null;
        }
        return screenRecorder;
    }
}