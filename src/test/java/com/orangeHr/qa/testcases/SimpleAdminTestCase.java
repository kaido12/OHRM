package com.orangeHr.qa.testcases;

import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SimpleAdminTestCase {

	WebDriver driver;

	@AfterMethod
	public void tearDown() { // irrespective of method is passing or failing this method will quit the
								// browser.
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
	
	public static String generateRandomUser() {
		Date date = new Date();
		String timeStamp = date.toString().replace(" ", "_").replace(":", "_");
		return "User_" + timeStamp;
	}

	@Test(priority = 1)
	public void verifyAddUserFunctionality() throws InterruptedException {
		String EmployeeName = "Victoria  Smitha";

		driver.findElement(By.xpath("//input[@name='username' ]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password' ]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='Admin']")).click();		
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		
		List<WebElement> dropdowns = driver.findElements(By.xpath("//div[@class='oxd-select-wrapper' ]"));
		dropdowns.get(0).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' ]/span[text()='Admin']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(EmployeeName);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' ]/span[text()='"+ EmployeeName +"']")).click();
		dropdowns.get(1).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' ]/span[text()='Enabled']")).click();
		
//		String userName = "TestUser1334";
		String userName = generateRandomUser(); // Dynamic username
		String passWord = "admin23";
		driver.findElement(By.xpath("//div[label[text()='Username' ]]//following-sibling::div/input"))
		.sendKeys(userName);
		driver.findElement(
				By.xpath("(//input[@type='password'])[1]"))
				.sendKeys(passWord);
		driver.findElement(
				By.xpath("(//input[@type='password'])[2]"))
				.sendKeys(passWord);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(userName);
		driver.findElement(By.xpath("//button[@type='submit' ]")).click();

		boolean status = driver.findElement(By.xpath("//div[contains(text(), '" + userName + "')]")).isDisplayed();
		Assert.assertTrue(status, "Add user functionality");
	}

}
