package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

//	Define locators using By class for Homepage
	private By adminTab = By.xpath("//span[text()='Admin']");
	private By userIdButton = By.className("oxd-userdropdown-name");
	private By logoutButton = By.xpath("//a[text()='Logout']");
	private By orangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']/img");
	private By pimTab = By.xpath("//span[text()='PIM']");
	private By empSearch = By.xpath("//input[@placeholder='Type for hints...']");
	private By searchButton = By.xpath("//button[@type='submit']");
	private By empFirstAndMiddleName = By.xpath("//div[@class='oxd-table-card']/div/div[3]");
	private By emplastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");

//	Initialize the actionDriver object by passing WebDriver instance
//	public HomePage(WebDriver driver) {
//		this.actionDriver = new ActionDriver(driver);
//	}

	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}

//	Method to verify if admin tab is visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}

	public boolean verifyOrangeHRMLogo() {
		return actionDriver.isDisplayed(orangeHRMLogo);
	}

//	Method to navigate to pim tab
	public void clickOnPIMTab() {
		actionDriver.click(pimTab);
	}

//	Employee search
	public void employeeSearch(String value) {
		actionDriver.enterText(empSearch, value);
		actionDriver.click(searchButton);
		actionDriver.scrollToElement(empFirstAndMiddleName);
	}

//	verify employee first and middle name
	public boolean verifyEmployeeFirstAndMiddleName(String empFirstAndMiddleNameFromDB) {
		return actionDriver.compareText(empFirstAndMiddleName, empFirstAndMiddleNameFromDB);
	}
	
//	verify last name
	public boolean verifylastName(String emplastNameFromDB) {
		return actionDriver.compareText(emplastName, emplastNameFromDB);
	}

//	Method to perform logout operation
	public void logout() {
		actionDriver.click(userIdButton);
		actionDriver.click(logoutButton);
	}
}
