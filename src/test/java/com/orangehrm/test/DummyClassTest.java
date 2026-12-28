package com.orangehrm.test;

import org.testng.SkipException;
import org.testng.annotations.Test;
import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClassTest extends BaseClass {

	@Test
	public void dummyTest() {
//		ExtentManager.startTest("Dummy Test 1"); -- This has been implemented in TestListener

		String title = getDriver().getTitle();
		ExtentManager.logStep("verifying the title");
		assert title.equals("OrangeHRM") : "Test failed.";
		
		System.out.println("Test Passed- Title is matching");
		throw new SkipException("Skipping the Test as part of Testing");
	}
}
