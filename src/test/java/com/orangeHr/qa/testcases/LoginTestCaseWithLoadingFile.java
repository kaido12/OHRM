package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.BaseWithLoadingFile;
import com.orangeHr.qa.utils.Utilities;

public class LoginTestCaseWithLoadingFile extends BaseWithLoadingFile {
	WebDriver driver;

	@AfterMethod
	public void tearDown() { // irrespective of method is passing or failing this method will quit the
								// browser.
		driver.quit();
	}

	@BeforeMethod
	public void setup() {
		loadProperties();
		driver = initialBrowser(prop.getProperty("browser"));
	}

	// Execution flow
	// setup --> loginWithValidCredential --> tearDown
	// setup --> loginWithInvalidCredential --> tearDown

	@Test(priority = 0)
	public void loginWithValidCredential() {

		driver.findElement(By.xpath("//input [@name='username' ]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password' ]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		boolean dropDownVisibleStatus = driver.findElement(By.xpath("//li[@class='oxd-userdropdown' ]")).isDisplayed();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed :");
	}

	@Test(priority = 1)
	public void loginWithInvalidCredentials() {
		String expectedInvalidCredMsg = "Invalid credentials";

		driver.findElement(By.xpath("//input[@name='username' ]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password' ]")).sendKeys(Utilities.generateRandom()); // random
																											// invalid
																											// password
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		String actaulInvalidCredMsg = driver
				.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text' ]")).getText();

		Assert.assertEquals(actaulInvalidCredMsg, expectedInvalidCredMsg, "Invalid Credential message validation: ");
	}

}
