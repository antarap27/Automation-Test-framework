package com.orangehrm.test;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DBConnection;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class DBVerificationTest extends BaseClass {
	private LoginPage loginPage;
	private HomePage homePage;
	
//	private final ThreadLocal<LoginPage> loginPage = new ThreadLocal<>();
//	private final ThreadLocal<HomePage> homePage = new ThreadLocal<>();

	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider="empVerification", dataProviderClass = DataProviders.class)
	public void verifyEmployeeNameVerificationFromDB(String empID, String empName) {
		
		SoftAssert softAssert = getSoftAssert();
		
		ExtentManager.logStep("Login with credentials");
		loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		
		ExtentManager.logStep("click on pim tab");
		homePage.clickOnPIMTab();
		
		ExtentManager.logStep("search for employees");
		homePage.employeeSearch(empName);
		
		ExtentManager.logStep("Get employee name from DB");
		String employee_id=empID;
		
//		Fetch data from map
		Map<String, String> employeeDetails = DBConnection.getEmployeeDetails(employee_id);
		String empFirstName = employeeDetails.get("firstName");
		String empMiddleName = employeeDetails.get("middleName");
		String empLastName = employeeDetails.get("lastName");
		
		String empFirstNameAndMiddleName = (empFirstName+ "Test" + empMiddleName).trim().replaceAll("\\s+", " ");
		
//		verify the first name and middle name 
		ExtentManager.logStep("Verify employee first name and middle name");
		softAssert.assertTrue(homePage.verifyEmployeeFirstAndMiddleName(empFirstNameAndMiddleName), "First and Middle Name are not matching");
		
		ExtentManager.logStep("Verify the employee last name");
		softAssert.assertTrue(homePage.verifylastName(empLastName));
		
		ExtentManager.logStep("DB validation completed");
		softAssert.assertAll();  //Calling the method here is mandatory to get all the assertions at the end.
	}
}
