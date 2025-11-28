package com.orangeHr.qa.testcases;


import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.BaseWithLoadingFile;
import com.orangeHr.qa.utils.Utilities;

public class AdminTestCaseWithLoadingFile extends BaseWithLoadingFile {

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
	

	@Test(priority = 1)
	public void verifyAddUserFunctionality() throws InterruptedException {
		String EmployeeName = "Robot  Framework";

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
		String userName = Utilities.generateRandom(); // Dynamic username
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
