package com.orangeHr.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseWebUtilsJSON;

public class LoginTestCaseWebutils extends BaseWebUtilsJSON {

	WebDriver driver;
	

	LoginTestCaseWebutils() {
		super();
	}

	// setup --> login --> tearDown
	// setup--> invalid --> tearDown

	
	@Test(priority = 0)
	public void loginWithValidCredentialUsingJsonFileAndPageObjects() {
		JsonNode jsonData = jsonNode.get("loginWithValidCredentialUsingJSON");
		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();
		loginPageWebUtils.loginIntoOrangeHr(username, password);


		boolean dropDownVisibleStatus = homePageWebUtils.isAccountDropDownVisible();
		Assert.assertTrue(dropDownVisibleStatus, "Login functionality failed :");
	}

	@Test(priority = 1)
	public void loginWithInvalidCredentialsUsingJsonFileAndPageObjects() {
		JsonNode jsonData = jsonNode.get("loginWithInvalidCredentialUsingJSON");
		String expectedInvalidCredMsg = jsonData.get("invalidMsg").asText();

		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();
		String assertionFailedMsg = jsonData.get("assertionFailedMsg").asText();

		loginPageWebUtils.loginIntoOrangeHr(username, password);

		String actaulInvalidCredMsg = loginPageWebUtils.getInvalidCredentialMsg();
		Assert.assertEquals(actaulInvalidCredMsg, expectedInvalidCredMsg, assertionFailedMsg);
	}

}
