package com.tppro.core;

import org.openqa.selenium.WebElement;

import com.tppro.constants.Browser;
import com.tppro.constants.TestExecutionMode;

public interface IWebActionManager<T> {
	public void openWebApp(String url);
	//public WebElement Find(By element);
	public void Click(T element);

	public void clickOnIcon(WebElement element);

    public void Input(T element, String text);


    public void fileUpload(WebElement element, String filepath);

    public boolean isDisplayed(T element);
	public boolean selectValueFromDropDown(T element, String text);
//	public File takeScreenShot(ITestResult result);
	void Cleanup();
	void InitializeContext(Browser browser, Long waitduration, TestExecutionMode executionMode, String remoteURL);
	boolean IsDisabled(WebElement element);
	boolean IsEnabled(WebElement element);
}

