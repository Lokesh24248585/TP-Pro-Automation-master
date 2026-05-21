package com.tppro.selenium;


import com.tppro.constants.Browser;
import com.tppro.constants.TestExecutionMode;
import com.tppro.core.IWebActionManager;
import com.tppro.utils.TestUtility;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

public  class SeleniumWebActionManager implements IWebActionManager<WebElement> {

	private static WebDriver driver;
	public static WebDriverWait wait;
	//private long timeoutSec = 10;

	@Override
	public void InitializeContext(Browser browser, Long waitduration, TestExecutionMode executionMode,
								  String remoteURL) {
		this.driver = TestUtility.getWebDriver(browser, executionMode, remoteURL);
		wait = new WebDriverWait(driver, Duration.ofSeconds(waitduration));

	}

	public WebDriver getDriver() {
		return driver;
	}

	@Override
	public void openWebApp(String url) {
		System.out.println(url);
		driver.get(url);

	}

//	@Override
//	public WebElement Find(By element) {
//		return driver.findElement(element);
//	}

	@Override
	public void Click(WebElement element) {
		try {
			element.click();
		}catch(Exception e){
			element.click();
		}
	}
	@Override
	public void clickOnIcon(WebElement element){
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			String scrpt = "arguments[0].click();";
			js.executeScript(scrpt, element);
		} catch (Exception e) {
			System.out.println("Not working11");
		}
	}
	@Override
	public void Input(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}

	public void InputViaJS(WebElement element, String text) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// Wait & focus


			// Scroll + click via JS (avoids overlay issues)
			js.executeScript("arguments[0].scrollIntoView(true);", element);
			js.executeScript("arguments[0].click();", element);

			// Clear using JS (important)
			js.executeScript("arguments[0].value='';", element);

			// Type text
			element.sendKeys(text);

			// Trigger onchange event
			element.sendKeys(Keys.TAB);

			//.info("Entered value : " + text);

		} catch (Exception e) {
		//	log.error("Unable to enter text", e);
			Assert.fail("Input failed: " + e.getMessage());
		}
	}

	public void enterEmailField(WebElement element, String value, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].value = arguments[1];" +
						"arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
						"arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
						"arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));",
				element, value
		);

		// Force validation (VERY IMPORTANT for your app)
		element.sendKeys(Keys.TAB);

		// Hard assertion that text is actually present
		wait.until(d -> element.getAttribute("value") != null &&
				element.getAttribute("value").contains(value));
	}

	public void selectAssigneeByVisibleText(String optionText) {
		try {
			WebElement selectElement = driver.findElement(By.id("ddlAssignee")); // hidden <select>
			Select select = new Select(selectElement);

			// Optional: clear previous selections first
			// select.deselectAll();

			select.selectByVisibleText(optionText);  // e.g., "qauser1 qauser1"

			System.out.println("Selected '" + optionText + "' successfully");

		} catch (Exception e) {
			System.out.println("Not working!! " + e.getMessage());
			// Rare fallback - force click on the button to refresh UI
			driver.findElement(By.id("ddlAssignee")).click();
		}
	}

	public void hoverAndClick(WebElement element) {
		Actions actions = new Actions(driver);
		actions
				.moveToElement(element)                  // Move mouse to the element (hover)
				.pause(Duration.ofMillis(500))           // Optional: wait a bit for hover effects (adjust if needed)
				.click(element)                          // Then perform the click
				.build()
				.perform();

		// Optional: small wait after click for UI to react
		// You can remove this if you handle waits elsewhere
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	@Override
	public void fileUpload(WebElement element, String filepath) {

		try {
			filepath = System.getProperty("user.dir")+filepath;
			filepath = filepath.replace("/","\\");

			StringSelection s = new StringSelection(filepath);
			// Clipboard copy
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
			//identify element and click
			element.click();
			// Robot object creation
			System.out.println(filepath);
			Thread.sleep(15000);
			Robot r = new Robot();
			//pressing enter
			r.keyPress(KeyEvent.VK_ENTER);
			//releasing enter
			r.keyRelease(KeyEvent.VK_ENTER);
			//pressing ctrl+v
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_V);
			//releasing ctrl+v
			r.keyRelease(KeyEvent.VK_CONTROL);
			r.keyRelease(KeyEvent.VK_V);
			//pressing enter
			r.keyPress(KeyEvent.VK_ENTER);
			//releasing enter
			r.keyRelease(KeyEvent.VK_ENTER);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}


	@Override
	public boolean IsDisabled(WebElement element) {
		if (element.isEnabled())
			return false;
		return true;
	}

	@Override
	public boolean IsEnabled(WebElement element) {
		//element.click();
		if (element.isEnabled())
			return true;
		return false;

	}



	/*@Override
	public boolean isDisplayed(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (TimeoutException ex) {
			return false;
		}
		return true;
	}*/

	public boolean isDisplayed(WebElement element) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(3))
					.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (TimeoutException ex) {
			return false;
		}
	}



//	@Override
//	public File takeScreenShot(ITestResult result) {
//		try {
//			ITestContext context = result.getTestContext();
//			WebDriver driver = (WebDriver) context.getAttribute("driver");
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			File screenshotfile = ts.getScreenshotAs(OutputType.FILE);
//			return screenshotfile;
//		} catch (WebDriverException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return null;
//		}
//	}
//	


	@Override
	public boolean selectValueFromDropDown(WebElement element, String text) {
		try
		{
		Select selectControl = new Select(element);
		selectControl.selectByVisibleText(text);
		return true;
		} catch(Exception ex)
		{
			ex.printStackTrace();
			return false;
		}
	}


	public void clickOnJS(WebElement element){
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			String scrpt = "arguments[0].click();";
			js.executeScript(scrpt, element);
		} catch (Exception e) {
			System.out.println("Not working11");
		}
	}
	
	/*public boolean selectmultipleValuesFromDropDown(WebElement element, List<String> text) {
		try
		{
			for(String txt:text) {
				Select selectControl = new Select(element);
				selectControl.selectByVisibleText(txt);
				selectControl.getAllSelectedOptions();
			}
			return true;
		} catch(Exception ex)
		{
			ex.printStackTrace();
			return false;
		}
	} */
	
	@Override
	public void Cleanup()
	{
		driver.quit();
	}

}
