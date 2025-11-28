package com.orangeHr.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.orangeHr.qa.utils.Utilities;

public class BaseWithPropertiesFile {

	WebDriver driver;
	public Properties configProp;
	public Properties testDataProp;
	
	public BaseWithPropertiesFile(){
		loadConfigPropertiesFile();
		loadTestDataPropertiesFile();
	}

	public WebDriver initialBrowser(String browserName) {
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

	public void loadConfigPropertiesFile() {
		configProp = new Properties();
		File filePath = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\configs\\config.properties");
		// object for File

		try {
			FileInputStream fis = new FileInputStream(filePath); // fileInputStream to read data from external file
			configProp.load(fis);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void loadTestDataPropertiesFile() {
		testDataProp = new Properties();
		File filePath = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\testData\\testData.properties");
		// object for File

		try {
			FileInputStream fis = new FileInputStream(filePath); // fileInputStream to read data from external file
			testDataProp.load(fis);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
