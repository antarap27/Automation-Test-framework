package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
//	protected static WebDriver driver;
//	private static ActionDriver actionDriver;

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static final ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	protected ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);

//	getter method for soft assert
	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

	@BeforeSuite(alwaysRun = true)
	// Load the configuration file
	public void loadConfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config.properties");

		prop.load(fis);
		logger.info("config.properties file loaded");

//		start the extent report 
//		ExtentManager.getReporter(); -- This has been implemented in TestListener
	}

	@BeforeMethod(alwaysRun = true)
	public void setup() throws IOException {
		System.out.println("Setting up Webdriver for: " + this.getClass().getSimpleName());
		launchbrowser();
		configureBrowser();
		staticWait(2);
		logger.info("WebDriver initialized and Browser Maximized");
		logger.trace("Trace message");
//		logger.error("Error message");
		logger.debug("Error message");
//		logger.fatal("Fatal message");
		logger.warn("Warn message");

		/*
		 * // Initialize the actionDriver object only once if (actionDriver == null) {
		 * actionDriver = new ActionDriver(driver());
		 * logger.info("ActionDriver instance is created. "+
		 * Thread.currentThread().getId()); }
		 */

//		Initialize ActionDriver for the current Thread
		actionDriver.set(new ActionDriver(getDriver()));
		logger.info("Actiondriver initialized for Thread:" + Thread.currentThread().getId());
	}

	// Initialize the webDriver based on config.properties file.
	private void launchbrowser() {
		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			
			// Create ChromeOptions
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless"); //Run Chrome in headless mode
			options.addArguments("--disable-gpu"); //Disable GPU for headless mode
			options.addArguments("--window-size=1920,1080"); //Set window size
			options.addArguments("--disable-notifications");
			options.addArguments("--no-sandbox"); //CI env
			options.addArguments("--disable-dev-shm-usage");
			
//			driver = new ChromeDriver();
			driver.set(new ChromeDriver(options));
			ExtentManager.registerdriver(getDriver());
			logger.info("ChromeDriver instance is created");
		} else if (browser.equalsIgnoreCase("firefox")) {
//			driver = new FirefoxDriver();
			driver.set(new FirefoxDriver());
			ExtentManager.registerdriver(getDriver());
			logger.info("FirefoxDriver instance is created");
		} else if (browser.equalsIgnoreCase("edge")) {
//			driver = new EdgeDriver();
			driver.set(new EdgeDriver());
			ExtentManager.registerdriver(getDriver());
			logger.info("EdgeDriver instance is created");
		} else {
			throw new IllegalArgumentException("Browser not Supported:" + browser);
		}
	}

//	Configure browser setting such as waits, maximize, browser and navigate to URL
	private void configureBrowser() {
		// Implicit wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// maximize the browser
		getDriver().manage().window().setSize(new Dimension(1920, 1080));

		// Navigate to URL
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("failed to navigate to url: " + e.getMessage());
		}
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		WebDriver currentDriver = driver.get();
		if (currentDriver != null) {
			try {
				currentDriver.quit();
			} catch (Exception e) {
				System.out.println("unable to quit broswer: " + e.getMessage());
			}finally {
				driver.remove();// Prevents memory leaks across parallel runs
				actionDriver.remove();
				softAssert.remove();
			}
		} else {
			actionDriver.remove();
			softAssert.remove();
		}

		logger.info("Webdriver instance is closed");
		
//		driver = null;
//		actionDriver = null;
//		ExtentManager.endTest();-- This has been implemented in TestListener
	}

////	Getter method for prop
	public static Properties getProp() {
		return prop;
	}

//	Driver getter method
//	public WebDriver getDriver() {
//		return driver;
//	}

//	Getter method for webDriver
	public static WebDriver getDriver() {

		if (driver.get() == null) {
			System.out.println("WebDriver is not initialized");
			throw new IllegalStateException("WebDriver is not initialized");
		}
		return driver.get();
	}

//	Getter method for ActionDriver
	public static ActionDriver getActionDriver() {

		if (actionDriver.get() == null) {
			System.out.println("ActionDriver is not initialized");
			throw new IllegalStateException("ActionDriver is not initialized");
		}
		return actionDriver.get();
	}

//	Driver setter method
	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver = driver;
	}

//	static wait for pause 
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}
