package com.orangeHr.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orangeHr.qa.pages.AdminPageWebUtils;
import com.orangeHr.qa.pages.HomePageWebUtils;
import com.orangeHr.qa.pages.LoginPageWebUtils;
import com.orangeHr.qa.utils.Utilities;

public class BaseWebUtilsJSON {
//	WebDriver driver;
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>(); // local variable will have object of webdriver
	public Properties configProp;
	public JsonNode jsonNode;

	public LoginPageWebUtils loginPageWebUtils;
	public AdminPageWebUtils adminPageWebUtils;
	public HomePageWebUtils homePageWebUtils;

	public BaseWebUtilsJSON() {
		configProp = loadProperties("configs\\config.properties");
		jsonNode = getJsonTestData();
	}

	@AfterMethod
	public void tearDown() {
//		driver.quit();
		getDriver().quit();
		driver.remove(); // clears the thread local variables, cleaning the driver objects
	}
	
	public static WebDriver getDriver() {
		return driver.get();
	}

//	@BeforeMethod
//	public void setup() {
//		driver = initialiseBrowser(configProp.getProperty("browser"));
//		this.loginPageWebUtils = new LoginPageWebUtils(driver);
//		this.adminPageWebUtils = new AdminPageWebUtils(driver);
//		this.homePageWebUtils = new HomePageWebUtils(driver);
//	}

	@BeforeMethod
	public void setup() {
		WebDriver webDriver = initialiseBrowser(configProp.getProperty("browser"));
		driver.set(webDriver);
		this.loginPageWebUtils = new LoginPageWebUtils(webDriver);
		this.adminPageWebUtils = new AdminPageWebUtils(webDriver);
		this.homePageWebUtils = new HomePageWebUtils(webDriver);
	}

	public WebDriver initialiseBrowser(String browserName) {
		WebDriver driver = null;
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("No such browser");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
		driver.get(configProp.getProperty("url"));
		return driver;
	}

	public Properties loadProperties(String filePath) {
		Properties prop = new Properties();
		File file = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\" + filePath);
		try {
			FileInputStream fis = new FileInputStream(file);
			prop.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return prop;
	}

	// to read json file
	public JsonNode getJsonTestData() {
		JsonNode jsonNode = null;
		File filePath = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\testData\\testData.json");
		try {
			ObjectMapper objMap = new ObjectMapper(); // create a object for a ObjectMapper class
			jsonNode = objMap.readTree(filePath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return jsonNode;
	}

}
