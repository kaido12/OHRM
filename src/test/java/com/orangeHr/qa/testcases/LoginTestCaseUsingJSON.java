package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseJSON;
import com.orangeHr.qa.utils.Utilities;

public class LoginTestCaseUsingJSON extends BaseJSON {
	
	LoginTestCaseUsingJSON(){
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
	
	@Test (priority = 0)
	public void loginWithValidCredentialUsingJSON() {
		JsonNode jsonData = jsonNode.get("loginWithValidCredentialUsingJSON");
		
		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(jsonData.get("username").asText());
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(jsonData.get("password").asText());
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		boolean dropDownVisibleStatus = driver.findElement(By.xpath("//li[@class='oxd-userdropdown' ]")).isDisplayed();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed ");
	}
	
	@Test(priority = 1)
	public void loginWithInvalidCredentialUsingJSON() {
		
		JsonNode jsonData = jsonNode.get("loginWithInvalidCredentialUsingJSON");
		
		driver.findElement(By.xpath("//input [@name='username' ]"))
				.sendKeys(jsonData.get("username").asText());
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(jsonData.get("password").asText());
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		String ExpectedMessage = jsonData.get("invalidMsg").asText();

		String ActualMessage = driver
				.findElement(By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']")).getText();
		Assert.assertEquals(ActualMessage, ExpectedMessage, "Invalid Credentials Message Validation ");
	}

}
