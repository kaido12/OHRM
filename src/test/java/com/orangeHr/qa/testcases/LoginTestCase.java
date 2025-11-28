package com.orangeHr.qa.testcases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.Base;
import com.orangeHr.qa.utils.Utilities;

public class LoginTestCase extends Base {

	LoginTestCase() { // constructor is going to execute first then beforeMethod
		super(); // super always refers to parent class (Base class)
	}				// and in Base class, base constructor is going to execute.
	

	// setup --> loginWithValidCredential --> tearDown
//	setup --> loginWithInvalidCredential --> tearDown
	WebDriver driver;

	@AfterMethod
	public void tearDown() { // irrespective of method is passing or failing this method will quit the
								// browser.
		driver.quit();
	}

	@BeforeMethod
	public void setup() {
//		loadPropertiesFile(); // removed it from here and added in base class constructor
		driver = initialiseBrowser(configProp.getProperty("browser"));
	}

	@Test(priority = 0)
	public void loginWithValidCredential() {

		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(configProp.getProperty("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(configProp.getProperty("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		boolean dropDownVisibleStatus = driver.findElement(By.xpath("//li[@class='oxd-userdropdown']")).isDisplayed();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed ");
	}

	@Test(priority = 1)
	public void loginWithInvalidCredential() {

		driver.findElement(By.xpath("//input [@name='username' ]"))
				.sendKeys(testDataProp.getProperty("invalidUsername"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Utilities.generateRandom());
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		String ExpectedMessage = testDataProp.getProperty("invalidCredentailMsg");

		String ActualMessage = driver
				.findElement(By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']")).getText();
		Assert.assertEquals(ActualMessage, ExpectedMessage, "Invalid Credentials Message Validation ");
	}

//	public String generateRandom() {
//		Date date = new Date();
//		String timeStamp = date.toString().replace(" ", "_").replace(":", "_");
//		return "User_" + timeStamp;
//	}

}
