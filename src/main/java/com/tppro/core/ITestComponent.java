package com.tppro.core;

import com.tppro.constants.Browser;
import com.tppro.constants.TestExecutionMode;

public interface ITestComponent {
	public void InitializeContext(Browser browser, Long waitduration, TestExecutionMode executionMode, String remoteURL);
	public <P> void setPageobject(P pageobject);
	//public <T> T getDriver();
	public void setTestResultManager(ITestResultManager ResultManager);
	public <R extends ITestResultManager> R getTestResultManager();
}
