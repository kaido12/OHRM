package com.orangeHr.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseJSON;
import com.orangeHr.qa.pages.AdminPage;
import com.orangeHr.qa.pages.HomePage;
import com.orangeHr.qa.pages.LoginPage;
import com.orangeHr.qa.utils.Utilities;

public class AdminTestCaseUsingPageObjectModel extends BaseJSON {

	WebDriver driver;
	LoginPage loginPage;
	AdminPage adminPage;
	HomePage homePage;

	AdminTestCaseUsingPageObjectModel() {
		super();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void setup() {
		driver = initialiseBrowser(configProp.getProperty("browser"));
		loginPage = new LoginPage(driver);
		adminPage = new AdminPage(driver);
		homePage = new HomePage(driver);
	}

	@Test(priority = 1)
	public void AddUserFunctionalityUsingJsonAndPageObjects() throws InterruptedException {
		JsonNode jsonData = jsonNode.get("addNewUserInAdminUsingJSONAndPageObject");

		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();
		loginPage.loginIntoOrangeHr(username, password);

		homePage.clickOnAdminLink();
		adminPage.clickOnAddBtn();
		Thread.sleep(1000);
		adminPage.clickOnSelectUserRole();
		Thread.sleep(2000);
		adminPage.clickOnAdminRole();
		adminPage.enterTypeForHint(jsonData.get("employee").asText());
		Thread.sleep(1000);
		adminPage.clickOnEmployeeOption(jsonData.get("employee").asText());
		Thread.sleep(2000);
		adminPage.clickOnSelectStatus();
		Thread.sleep(2000);
		adminPage.clickOnSelectEnabled();
		Thread.sleep(2000);
		String testUser = Utilities.generateRandom();
		adminPage.enterUserName(testUser);
		adminPage.enterPassword(jsonData.get("pwd").asText());
		adminPage.enterConfirmPwd(jsonData.get("confirmPwd").asText());
		adminPage.clickOnSaveButton();
		Thread.sleep(5000);
	}

}
