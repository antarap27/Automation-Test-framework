package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider="validLoginData", dataProviderClass = DataProviders.class)
	public void verifyValidLoginTest(String username, String password) {
//		ExtentManager.startTest("Valid login tested");-- This has been implemented in TestListener
		System.out.println("Running test method 1 on test: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to login page and entering username & Password");
		loginPage.login(username, password);
		ExtentManager.logStep("Verify Admin TAB is visible or not");
		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin should be visible after login successful");
		ExtentManager.logStep("Validation successfull");
		homePage.logout();
		ExtentManager.logStep("Logged out successfully");
		staticWait(2);			
	}
	
	@Test(dataProvider="inValidLoginData", dataProviderClass = DataProviders.class)
	public void invaliLoginTest(String username, String password) {
//		ExtentManager.startTest("Invalid login tested");-- This has been implemented in TestListener
		System.out.println("Running test method 2 on test: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to login page and entering username & Password");
		loginPage.login(username, password);
		String expectedErrorMessage = "Invalid credentials1";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage), "Test failed invalid error verification");
		ExtentManager.logStep("Validation successfull");
		ExtentManager.logStep("Logged out successfully");	
	}
	
}
