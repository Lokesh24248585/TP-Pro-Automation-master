package com.tppro.core;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;

import org.testng.IMethodSelector;
import org.testng.IMethodSelectorContext;
import org.testng.ITestNGMethod;
import org.testng.annotations.Test;
import org.testng.internal.ConstructorOrMethod;

public class TestMethodSelector implements IMethodSelector {

	@Override
	public boolean includeMethod(IMethodSelectorContext context, ITestNGMethod method, boolean isTestMethod) {
		ConstructorOrMethod constructorormethod = method.getConstructorOrMethod();
		Method tm = constructorormethod.getMethod();
		Annotation a = tm.getAnnotation(Test.class);
		String[] mySelectedMethods = new String[] {"testSuccessfulLogoff" };
		String myGroup = "Negative";
		context.setStopped(isTestMethod);
		if(a != null)
		{
			Test test = (Test) a;
//			var depGroups = test.dependsOnGroups();
//			var depMethods = test.dependsOnMethods();
			String[] groups = test.groups();
			System.out.println("Method name : " + test.testName());
//			System.out.println("Dependent Groups are ");
//			Arrays.stream(depGroups).forEach(x -> System.out.println(x));
//			System.out.println("Dependent Methods are ");
//			Arrays.stream(depMethods).forEach(x -> System.out.println(x));
			
//			
//			if (tm.getName().equals("testSuccessfulLogoff") || 
//					test.dependsOnGroups().length > 0
//					) {
//				return true;
//			}
			for(String g: groups)
			{
				if(g.equals(myGroup))
				{
					return true;
				}
			}
			
//			if(Arrays.stream(groups).anyMatch(x -> x.toUpperCase().equals(myGroup)))
//			{
//				return true;
//			}
		}
		return false;
	}

	@Override
	public void setTestMethods(List<ITestNGMethod> testMethods) {
		// TODO Auto-generated method stub
		
	}

	
	
}
