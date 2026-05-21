package com.tppro.core;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.UUID;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import com.tppro.constants.ScreenShotFor;
import com.tppro.utils.TestUtility;

import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.TestResult;


public class AllureResultManager implements ITestResultManager {

	private ScreenShotFor requireScreenShot = ScreenShotFor.ScreenShotNotRequired;
	private AllureLifecycle alc = new AllureLifecycle();


	public void capturescreenshot(WebDriver driver) {
		// byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		try {
			File screenshotfile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Allure.addAttachment("Screenshot", new FileInputStream(screenshotfile));
		} catch (Exception e) {

		}
	}

	public void allureAttachScreenShot(byte[] screenshot) {

	}

	@Override
	public void takeScreenShotFor(ScreenShotFor screenShotFlag) {
		this.requireScreenShot = screenShotFlag;
	}

	@Override
	public void LogResult(ITestResult Result, Object obj) {
		try {
			var testName = Result.getName();
			int testExecutionStatus = Result.getStatus();
			Properties props = (Properties) Result.getTestContext().getAttribute("props");

			switch (testExecutionStatus) {
				case ITestResult.FAILURE: {

					if (requireScreenShot.equals(ScreenShotFor.ScreenShotOnlyForFailedCases)) {
						Path destination = Paths.get(
								props.getProperty("testResultOutputDirectory") + Result.getName() + "_" + "screenshot.png");
						getScreenShot(Result, props);
						writeAllureResult(testName, Status.FAILED);

					}
					break;

				}

				case ITestResult.SUCCESS: {

					if (requireScreenShot.equals(ScreenShotFor.ScreenShotOnlyForPassedCases)) {
						Path destination = Paths.get(
								props.getProperty("testResultOutputDirectory") + Result.getName() + "_" + "screenshot.png");
						getScreenShot(Result, props);
						writeAllureResult(testName, Status.PASSED);
					}

					break;
				}

				case ITestResult.SKIP: {
					writeAllureResult(testName, Status.SKIPPED);
					break;

				}

			}

			if (requireScreenShot.equals(ScreenShotFor.ScreenShotforBothFailedAndPassedCases)) {
				Path destination = Paths.get(
						props.getProperty("testResultOutputDirectory") + Result.getName() + "_" + "screenshot.png");
				getScreenShot(Result, props);
				// writeAllureResult(testName);
			}
		} catch (Exception ex) {
			System.out.println("Error while loggine result / taking screenshot : " + ex.getMessage());
		}
	}

	/**
	 * @param testName
	 */
	private void writeAllureResult(String testName, Status status) {
		String testCaseUUID = UUID.randomUUID().toString();
		alc.scheduleTestCase(new TestResult().setUuid(testCaseUUID).setStatus(status).setFullName(testName));
		alc.startTestCase(testCaseUUID);
		alc.writeTestCase(testCaseUUID);
	}

	private void getScreenShot(ITestResult Result, Properties props) throws Exception {
		TestUtility.getScreenShot(Result, props);
	}

	@Override
	public void CloseReport() {

//    Runtime.getRuntime().addShutdownHook(new Thread(() -> {
//    try {
//       new AllureReportBuilder("1.5.4", new File("Rajallure-results1")).unpackFace();
//       new AllureReportBuilder("1.5.4", new File("Rajallure-results1")).processResults(new File("allure-results"));
//    } catch (AllureReportBuilderException e) {
//       // TODO Auto-generated catch block
//       e.printStackTrace();
//    }
//    }));
	}

	@Override
	public Object getTestResultManager() {
		return null;
	}

}
//https://stackoverflow.com/questions/55133944/using-allure-report-in-java-without-any-test-framework
//https://github.com/allure-framework/allure-java/blob/master/allure-java-commons/src/main/java/io/qameta/allure/Allure.java
//https://www.youtube.com/watch?v=d5gjK6hZHE4