package com.tppro.executor;

import org.testng.TestListenerAdapter;
import org.testng.TestNG;

import com.tppro.core.TestMethodExtractor;
//import testScripts.testLogin;
//import testScripts.testMainCategory;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;

public class TestNGMethodExtractor {
	private static Logger logger = LogManager.getLogger(RunTESTNG.class.getName());
	
	public static void main(String argc[]) {
		try {

			TestNG tng = new TestNG();
			tng.setDefaultSuiteName("testNG Method Extractor Script by NXG");
			tng.setTestClasses(new Class[] { HelloTestNG.class }  );
			tng.setThreadCount(2);
			TestListenerAdapter tla = new TestListenerAdapter();
			TestMethodExtractor tle = new TestMethodExtractor();
			tng.addListener(tla);
			tng.addListener(tle);
			tng.run();
		} catch (Exception ex) {
			// System.out.println(ex.getMessage());
			logger.error("Error log message",ex);
			ex.printStackTrace();
		}

	}

	private static List<Class> GetAllTestClasses(String packageName) {
		 InputStream stream = ClassLoader.getSystemClassLoader()
				 //.getResource(packageName.replaceAll("[.]", "/"))
		          .getResourceAsStream(packageName.replaceAll("[.]", "/"));
		        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
		        return reader.lines()
		          .filter(line -> line.endsWith(".class"))
		          .map(line -> getClass(line, packageName))
		          .collect(Collectors.toList());
	}
	
	private static Class getClass(String className, String packageName) {
        try {
            return Class.forName(packageName + "."
              + className.substring(0, className.lastIndexOf('.')));
        } catch (ClassNotFoundException e) {
            // handle the exception
        }
        return null;
    }
	
	
}
