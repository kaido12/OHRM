package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.Base;
import com.orangeHr.qa.utils.Utilities;

public class AdminTestCaseUsingDataProvider extends Base {

	AdminTestCaseUsingDataProvider() {
		super();
	}

	WebDriver driver;

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void setup() {
		driver = initialiseBrowser(configProp.getProperty("browser"));
	}

	@DataProvider(name = "newAdminData")
	public Object[][] getAdminDataFromExcel() {
		Object[][] data = Utilities.getTestDataFromExcelSheet("AdminTestData");
		return data;
	}

	@Test(dataProvider = "newAdminData")
	public void addNewUserInAdminUsingDataProvider(String Employee, String Username, String PWD, String CPWD)
			throws InterruptedException {
//		
		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(configProp.getProperty("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(configProp.getProperty("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(2000);

		// Click on Admin Tab From Left-Side-Bar
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Add User Button
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();

		// Select User Role
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Admin')]")).click();

		// Employee Name

		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(Employee);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@role='option']/span[text()='" + Employee + "']")).click();

		// Status
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Enabled')]")).click();

		// Enter userName
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[label[text()='Username' ]]//following-sibling::div/input"))
				.sendKeys(Username);

		// Password
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys(PWD);

		// Confirm Password
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys(CPWD);

		// Click to Save Button
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(7000);

	}
}
