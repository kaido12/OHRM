package com.orangeHr.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orangeHr.qa.utils.Utilities;


public class BaseJSON {
	WebDriver driver;
	public Properties configProp;
	public JsonNode jsonNode;
//	public Properties testDataProp;
	
	public BaseJSON(){
		configProp = loadProperties("configs\\config.properties");
		jsonNode = getJsonTestData();
		
//		testDataProp = loadProperties("testData\\testData.properties"); // this is replaced by getJsonTestData method
	}
	
	public WebDriver initialiseBrowser(String browserName) {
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
