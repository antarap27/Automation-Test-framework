package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class HomePageTest extends BaseClass {
	private LoginPage loginPage;
	private HomePage homePage;

	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}

	@Test(dataProvider="validLoginData", dataProviderClass = DataProviders.class)
	public void verifyOrangeHRMLogo(String username, String password) {
//		ExtentManager.startTest("Home Page LOGO test verified");-- This has been implemented in TestListener
		ExtentManager.logStep("Navigating to login page and entering username & Password");
		loginPage.login(username, password);
		ExtentManager.logStep("Verify LOGO is visible or not");
		Assert.assertTrue(homePage.verifyOrangeHRMLogo(), "Test failes to verify the OrangeHRMLogo");
		ExtentManager.logStep("Validation successfull");
		ExtentManager.logStep("Logged out successfully");
	}


}
