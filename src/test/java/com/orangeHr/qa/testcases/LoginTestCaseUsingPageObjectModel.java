package com.orangeHr.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseJSON;
import com.orangeHr.qa.pages.HomePage;
import com.orangeHr.qa.pages.LoginPage;

public class LoginTestCaseUsingPageObjectModel extends BaseJSON {

	WebDriver driver;
	LoginPage loginPage;
	HomePage homePage;

	LoginTestCaseUsingPageObjectModel() {
		super();
	}

	// setup --> login --> tearDown
	// setup--> invalid --> tearDown

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void setup() {
		driver = initialiseBrowser(configProp.getProperty("browser"));
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
	}

	@Test(priority = 0)
	public void loginWithValidCredentialUsingJsonFileAndPageObjects() {
		JsonNode jsonData = jsonNode.get("loginWithValidCredentialUsingJSON");
		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();

//		loginPage. enterUsername(username);
//		loginPage.enterPassword(password);
//		loginPage.clickOnLoginBtn(); // these 3 codes reduced to one code loginIntoOrangeHr method

		loginPage.loginIntoOrangeHr(username, password);

		boolean dropDownVisibleStatus = homePage.isAccountDropDownVisible();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed :");
	}

	@Test(priority = 1)
	public void loginWithInvalidCredentialsUsingJsonFileAndPageObjects() {
		JsonNode jsonData = jsonNode.get("loginWithInvalidCredentialUsingJSON");
		String expectedInvalidCredMsg = jsonData.get("invalidMsg").asText();

		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();
		String assertionFailedMsg = jsonData.get("assertionFailedMsg").asText();

		loginPage.loginIntoOrangeHr(username, password);

		String actaulInvalidCredMsg = loginPage.getInvalidCredentialMsg();
		Assert.assertEquals(actaulInvalidCredMsg, expectedInvalidCredMsg, assertionFailedMsg);
	}

}
