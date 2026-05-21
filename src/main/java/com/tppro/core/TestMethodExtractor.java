package com.tppro.core;

import org.testng.ISuite;
import org.testng.ISuiteListener;

import com.tppro.utils.TestUtility;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class TestMethodExtractor implements ISuiteListener {
	@Override
	public void onStart(ISuite suite) {
//		testNGMethodsFile=C:/Users/PIM_TCOE_ADM/eclipse-workspace/NXG/src/test/java/TestExecutor/TestMethodsSelector.csv
//				testNGClassFile=C:/Users/PIM_TCOE_ADM/eclipse-workspace/NXG/src/test/java/TestExecutor/TestClassSelector.csv
				
		Object userdir = System.getProperty("user.dir");
		String propertyFile = userdir + "\\src\\test\\java\\testconfig\\test.properties";
		var props = TestUtility.getTestConfig(propertyFile);
		
        try (PrintStream out = new PrintStream(new FileOutputStream(props.getProperty("testNGMethodsFile")))) {
                suite.getAllMethods().stream()
                .map(m -> m.getMethodName())
                //.map(m -> m.getTestClass().getName() + "." + m.getMethodName())
                .forEach(out::println);

                PrintStream out1 = new PrintStream(new FileOutputStream(props.getProperty("testNGClassFile"))); 
                    suite.getAllMethods().stream()
                    //.map(m -> m.getMethodName())
                    .map(m -> m.getTestClass().getName())
                    .forEach(out1::println);
                
        } catch (IOException e) {
            System.err.println("FAILED TO WRITE List of Test Methods in " + props.getProperty("testNGMethodsFile"));
            throw new RuntimeException(e);
        }
	}

	@Override
	public void onFinish(ISuite suite) {
	}
}
