package com.orangeHr.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangeHr.qa.base.Base;
import com.orangeHr.qa.utils.Utilities;

public class LoginUsingDataProvider extends Base {

	LoginUsingDataProvider() {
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
	
	// reading data from dataProvider with hard-coded data
//	@DataProvider
//	public Object[][] getData() {
//		Object[][] data = { { "Admin", "admin123" }, { "Admin1", "admin1234" }, { "Admin2", "admin12345" } };
//		return data;
//	}
	
//	 reading data from dataProvider with excel sheet
		@DataProvider (name = "validLoginCredentialsData")
		public Object[][] getLoginDataFromExcel() {
			Object[][] data = Utilities.getTestDataFromExcelSheet("LoginTestData");
			return data;
		}
	
	//(dataProvider = "getData") //for hard-coded data
		
	@Test (dataProvider = "validLoginCredentialsData")
	public void loginWithValidCredentialUsingDataProvider(String username, String pwd) {
		driver.findElement(By.xpath("//input [@name='username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		boolean dropDownVisibleStatus = driver.findElement(By.xpath("//li[@class='oxd-userdropdown' ]")).isDisplayed();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed ");
	}
}
