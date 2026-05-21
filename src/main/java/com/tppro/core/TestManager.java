package com.tppro.core;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

import com.tppro.constants.Browser;
import com.tppro.constants.ScreenShotFor;
import com.tppro.constants.TestExecutionMode;
import com.tppro.constants.TestReportType;
import com.tppro.dataprovider.ExcelDataProviderCustom;
import com.tppro.utils.TestUtility;
import com.aventstack.extentreports.ExtentReports;
import org.apache.commons.io.FileUtils;
import org.testng.ITestContext;
import org.testng.TestRunner;

public abstract class TestManager<P, T extends ITestComponent> extends ExcelDataProviderCustom {

	protected P pageobject;
	protected T tc;
	public static Browser browser;
	public static TestExecutionMode testExecutionMode;
	public static String remoteURL;
	public static String testResultDirectory;
	public static String testResultFile;
	public static Properties props;
	public static long webDriverWaitDuration;
	public static ExtentReports extentReporter;

	public void setPageobject(P pageobject) {
		this.pageobject = pageobject;
	}

	public T getTc() {
		return tc;
	}

//	public void setTc(T tc) {
//		this.tc = tc;
//	}

	public P getPageobject() {
		return pageobject;
	}

	public void TestInitialization(ITestContext context) {
		loadProperties(); // Load test.properties file
		setupTestResult(context); // setup Test Result Directory & Screenshot requirement
		//setupTestExecutionMode(); // Configure Test Execution mode
		//setupWebDriver(); // Setup WebDriver & Inject Page object
	}

	public void startBrowser(){
		setupTestExecutionMode(); // Configure Test Execution mode
		setupWebDriver(); // Setup WebDriver & Inject Page object
	}

	protected void loadProperties() {
		try {
			Object userdir = System.getProperty("user.dir");
			System.out.println("userdir = " + userdir);
			String propertyFile = userdir + "\\src\\test\\java\\testconfig\\test.properties";
			System.out.println("propertyFile = " + propertyFile);
			props = TestUtility.getTestConfig(propertyFile);
			System.out.println("---------------------------------------------------");
			System.out.println("              Test configuration Details            ");
			System.out.println("----------------------------------------------------");
			for (var propkey : props.keySet()) {
				System.out.println(propkey.toString() + " :" + props.getProperty(propkey.toString()));

			}
			System.out.println("---------------------------------------------------");
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

	protected void setupWebDriver() {
		webDriverWaitDuration = Long.parseLong(props.getProperty("webDriverTimeDuraiton"));
		tc.InitializeContext(browser, webDriverWaitDuration, testExecutionMode, remoteURL);
		// Inject page object
		// tc.setPageobject(new SeleniumPageObject(tc.getDriver()));
		// tc.setPageobject((tc.getDriver()));

	}

	protected void setupTestExecutionMode() {

		try {
			var stringBrowser = props.getProperty("browser");
			browser = Browser.valueOf(stringBrowser);
			remoteURL = props.getProperty("remoteURL");
			testExecutionMode = TestExecutionMode.valueOf(props.getProperty("testExecutionMode"));
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

	public static String reportDirectpath = "";
	protected void setupTestResult(ITestContext context) {
		// setup test result directory
		try {
			Calendar calendar = Calendar.getInstance();
			SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");

			testResultDirectory = System.getProperty("user.dir")+props.getProperty("testResultOutputDirectory");
			testResultFile = props.getProperty("extentResultMainHtmlFileName");
			testResultDirectory = testResultDirectory+ "Result_"+formater.format(calendar.getTime());
			reportDirectpath = testResultDirectory;
			System.out.println(testResultDirectory);
			// Setup TestNGReport
			var testNGResultDirectory = System.getProperty("user.dir")+props.getProperty("testNGReportDir");
			var allureResultDirectory = props.getProperty("allureTestResultOutputDirectory");
			File testResultdirectory = new File(String.valueOf(testResultDirectory));
			File testNGDirectory = new File(String.valueOf(testNGResultDirectory));
			File allureResultDir = new File(System.getProperty("user.dir")+String.valueOf(allureResultDirectory));
			if (!allureResultDir.exists()) {
				allureResultDir.mkdir();
			}

			if (!testResultdirectory.exists()) {
				testResultdirectory.mkdir();
			}
//			} else {
//
//				FileUtils.cleanDirectory(testResultdirectory);
//				FileUtils.cleanDirectory(testNGDirectory);
//				FileUtils.cleanDirectory(allureResultDir);
//			}

			//	FileUtils.cleanDirectory(testResultdirectory);
			//	FileUtils.cleanDirectory(testNGDirectory);
			FileUtils.cleanDirectory(allureResultDir);

			TestRunner testNGrunner = (TestRunner) context;
			testNGrunner.setOutputDirectory(testNGResultDirectory);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		String reporter = props.getProperty("testReporter");
		TestReportType configuredReport = TestReportType.valueOf(reporter);
		switch (configuredReport) {
			case Extent: {
				tc.setTestResultManager(new ExtentResultManager(testResultDirectory + "\\" + testResultFile));
				extentReporter = (ExtentReports) tc.getTestResultManager().getTestResultManager();
				break;
			}
			case Allure: {
				tc.setTestResultManager((new AllureResultManager()));
				break;
			}
			default:
				tc.setTestResultManager(new ExtentResultManager(testResultDirectory + "/" + testResultFile));
		}
		var screenShotconfig = props.getProperty("takeScreenShotFor");
		ScreenShotFor configuredScreenShotParam = ScreenShotFor.valueOf(screenShotconfig);
		tc.getTestResultManager().takeScreenShotFor(configuredScreenShotParam);
	}

}
