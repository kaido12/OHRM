package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.Base;
import com.orangeHr.qa.utils.Utilities;

public class AdminTestCase extends Base {

	WebDriver driver;
	String userName = Utilities.generateRandom();
	String userNameCopy = userName;
	
	
	AdminTestCase(){ // constructor is going to execute first then beforeMethod
		super(); // super always refers to parent class (Base class)
	} // and in Base class, base constructor is going to execute.

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void initialSetup() {
//		loadPropertiesFile(); // removed it from here and added in base class constructor
		driver = initialiseBrowser(configProp.getProperty("browser"));

		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(configProp.getProperty("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(configProp.getProperty("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Test(priority = 0)
	public void addNewUserInAdmin() throws InterruptedException {
//		String employeeName = "ram  kumar";

		// Click on Admin Tab From Left-Side-Bar
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Add User Button
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();

		// Select User Role
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Admin')]")).click();

		// Employee Name

		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(testDataProp.getProperty("employeeName"));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@role='option']/span[text()='" + testDataProp.getProperty("employeeName") + "']")).click();

		// Status
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Enabled')]")).click();

		// Enter userName
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[label[text()='Username' ]]//following-sibling::div/input"))
				.sendKeys(userNameCopy);

		// Password
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys(testDataProp.getProperty("password"));

		// Confirm Password
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys(testDataProp.getProperty("confirmPassword"));

		// Click to Save Button
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(userNameCopy);
		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);

		String actualUsername = driver.findElement(By.xpath("//div[@class='oxd-table-card']/div/div[2]/div")).getText();

		if (userName.equals(actualUsername)) {
			System.out.println("Congratulations..User Found");
		} else {
			System.out.println("Oops... Not Found");
		}

	}

}
