package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	private ActionDriver actionDriver;

//	define locators using "By" class
	private By userNameField = By.xpath("//input[@name='username']");
	private By passwordField = By.cssSelector("input[type='password']");
	private By loginButton = By.xpath("//button[text()=' Login ']");
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

	
//	Initialize the actionDriver object by passing WebDriver instance
//	public LoginPage(WebDriver driver) {
//		this.actionDriver = new ActionDriver(driver);
//	}
	
	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	
//			Method to perform login
	public void login(String userName, String password) {
		actionDriver.enterText(userNameField, userName);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
	}

//	Method to check if error msg is displayed
	public boolean errorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}

//	Method to get text from errorMessage
	public String geterrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
//	verify if error msg displayed is correct or not 
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errorMessage, expectedError);
	}
}