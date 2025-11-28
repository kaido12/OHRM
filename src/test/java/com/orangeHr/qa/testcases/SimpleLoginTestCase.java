package com.orangeHr.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SimpleLoginTestCase {
	WebDriver driver;
	
	@AfterMethod
	public void tearDown() { // irrespective of method is passing or failing this method will quit the browser.
		driver.quit();
	}
	
	@BeforeMethod
	public void setup() {
		String browserName = "chrome";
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	// Execution flow
	// setup --> loginWithValidCredential --> tearDown
    // setup --> loginWithInvalidCredential --> tearDown

	@Test (priority = 0)
	public void loginWithValidCredential() {
		
		driver.findElement(By.xpath("//input [@name='username' ]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password' ]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		boolean dropDownVisibleStatus = driver.findElement(By.xpath("//li[@class='oxd-userdropdown' ]")).isDisplayed();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed :");
	}
	
	@Test (priority = 1)
	public void loginWithInvalidCredentials() {
		String expectedInvalidCredMsg = "Invalid credentials";
		
		driver.findElement(By.xpath("//input[@name='username' ]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password' ]")).sendKeys("admin"); 
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String actaulInvalidCredMsg = driver
				.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text' ]")).getText();
		
		Assert.assertEquals(actaulInvalidCredMsg, expectedInvalidCredMsg, "Invalid Credential message validation: ");
	}

}
