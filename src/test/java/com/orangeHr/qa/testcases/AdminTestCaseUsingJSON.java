package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseJSON;

public class AdminTestCaseUsingJSON extends BaseJSON {

	AdminTestCaseUsingJSON() {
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

	@Test
	public void addNewUserInAdminUsingJSON() throws InterruptedException {
		JsonNode jsonData = jsonNode.get("addNewUserInAdminUsingJSON");

		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(configProp.getProperty("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(configProp.getProperty("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		// Click on Admin Tab From Left-Side-Bar
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Add User Button
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();

		// Select User Role
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Admin')]")).click();

		// Employee Name

		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
				.sendKeys(jsonData.get("employee").asText());
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@role='option']/span[text()='" +(jsonData.get("employee").asText())+ "']")).click();
//		driver.findElement(By.xpath("//span[text()='Orange  Test']")).click(); // Orange Test data has some bug
		

		// Status
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Enabled')]")).click();

		// Enter userName
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[label[text()='Username' ]]//following-sibling::div/input"))
				.sendKeys(jsonData.get("username").asText());

		// Password
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys(jsonData.get("password").asText());

		// Confirm Password
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys(jsonData.get("confirmPwd").asText());

		// Click to Save Button
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"))
				.sendKeys(jsonData.get("username").asText());
		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);

		String actualUsername = driver.findElement(By.xpath("//div[@class='oxd-table-card']/div/div[2]/div")).getText();

		if ((jsonData.get("username").asText()).equals(actualUsername)) {
			System.out.println("Congratulations..User Found");
		} else {
			System.out.println("Oops... Not Found");
		}

	}

}
