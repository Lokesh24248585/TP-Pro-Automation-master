package com.tppro.executor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NXGTestExecutor {

	public static void main(String[] argc ) throws IOException
	{
		XmlSuite suite = new XmlSuite();
		suite.setName("NXG - Demo App Test Suite");
		suite.setVerbose(1);
		suite.setThreadCount(2);
		
		XmlTest test = new XmlTest(suite);
		test.setName("Demo App - Test");
		List<XmlClass> classes = new ArrayList<XmlClass>();
		//classes.add(new XmlClass("test.failures.Child"));
		
		BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\PIM_TCOE_ADM\\eclipse-workspace\\NXG\\src\\test\\java\\TestExecutor\\TestSelector.csv"));  
		String line;
		while ((line = br.readLine()) != null)   //returns a Boolean value  
		{ 
			System.out.println("testScripts."+line);
			classes.add(new XmlClass("testScripts."+line));
			
		}
				
//			new XmlClass("testScripts.testLogin"),
//			new XmlClass("testScripts.testMainCategory")
		
		test.setXmlClasses(classes) ;  
		TestNG tng = new TestNG();
		tng.setXmlSuites(Arrays.asList(new XmlSuite[] { suite }));
		tng.run();
		
		
		
	}

}
