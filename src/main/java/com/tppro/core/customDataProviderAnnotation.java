package com.tppro.core;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Properties;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import com.tppro.utils.TestUtility;

public class customDataProviderAnnotation implements IAnnotationTransformer {
	
	Properties props;

	public customDataProviderAnnotation()
	{
		Object userdir = System.getProperty("user.dir");
		props = new Properties();
		String propertyFile = userdir + "\\src\\test\\java\\testconfig\\test.properties";
		props = TestUtility.getTestConfig(propertyFile);
	}
	
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) 
	{
		annotation.setDataProvider(props.getProperty("testDataManager"));
	
	}
		
}
