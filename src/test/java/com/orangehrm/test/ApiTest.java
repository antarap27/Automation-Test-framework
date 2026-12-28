package com.orangehrm.test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.utilities.ApiUtility;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiTest {

	@Test
	public void verifyGetUserAPI() {
		
		SoftAssert softAssert = new SoftAssert();
//		Step1: Define API Endpoint
		String endPoint = "https://jsonplaceholder.typicode.com/users/1";

		ExtentManager.logStep("API Endpoint:" + endPoint);

//		Step2: Send GET request 
		ExtentManager.logStep("Sending GET Request to the API");
		Response response = ApiUtility.sendGetRequest(endPoint);

//		Step3: Validate status code 
		ExtentManager.logStep("Validating API response status code");
		boolean isStatusCodeValid = ApiUtility.validateStatusCode(response, 201);

		softAssert.assertTrue(isStatusCodeValid, "Status code is not as expected");

		if (isStatusCodeValid) {
			ExtentManager.logStepValidationForAPI("Status code validation Passed");
		} else {
			ExtentManager.logFailureAPI("Status code validation Failed");
		}

//		Step4:validate username
		ExtentManager.logStep("Validating response for username");
		String userName = ApiUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);
		softAssert.assertTrue(isUserNameValid, "Username not valid");
		if (isUserNameValid) {
			ExtentManager.logStepValidationForAPI("username validation passed");
		} else {
			ExtentManager.logFailureAPI("Username validation Failed");
		}

//		Step4:validate Email
		ExtentManager.logStep("Validating response body for email");
		String userEmail = ApiUtility.getJsonValue(response, "email");
		boolean isEmailValid = "Sincere@april.biz".equals(userEmail);
		softAssert.assertTrue(isEmailValid, "Email not valid");
		if (isEmailValid) {
			ExtentManager.logStepValidationForAPI("email validation passed");
		} else {
			ExtentManager.logFailureAPI("email validation Failed");
		}
		
		softAssert.assertAll();
	}
}
