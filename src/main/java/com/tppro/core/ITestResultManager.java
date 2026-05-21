package com.tppro.core;

import org.testng.ITestResult;

import com.tppro.constants.ScreenShotFor;

public interface ITestResultManager {

	public void  takeScreenShotFor(ScreenShotFor screenShotFlag);
	public void LogResult(ITestResult Result, Object obj);
	public void  CloseReport();
	public Object getTestResultManager();
	
}
