package com.orangeHr.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.JsonNode;
import com.orangeHr.qa.base.BaseWebUtilsJSON;
import com.orangeHr.qa.utils.Utilities;

public class AdminTestCaseWebutils extends BaseWebUtilsJSON {
	
	WebDriver driver;	

	AdminTestCaseWebutils() {
		super();
	}	

	@Test(priority = 1)
	public void AddUserFunctionalityUsingJsonAndPageObjects() throws InterruptedException {
		JsonNode jsonData = jsonNode.get("addNewUserInAdminUsingJSONAndPageObject");

		String username = jsonData.get("username").asText();
		String password = jsonData.get("password").asText();
		loginPageWebUtils.loginIntoOrangeHr(username, password);

		homePageWebUtils.clickOnAdminLink();
		adminPageWebUtils.clickOnAddBtn();
		adminPageWebUtils.clickOnSelectUserRole();
		Thread.sleep(1000);
		adminPageWebUtils.clickOnAdminRole();
		adminPageWebUtils.enterTypeForHint(jsonData.get("employee").asText());
		Thread.sleep(1000);
		adminPageWebUtils.clickOnEmployeeOption();
		Thread.sleep(2000);
		adminPageWebUtils.clickOnSelectStatus();
		Thread.sleep(2000);
		adminPageWebUtils.clickOnSelectEnabled();
		Thread.sleep(2000);
		String testUser = Utilities.generateRandom();
		adminPageWebUtils.enterUserName(testUser);
		adminPageWebUtils.enterPassword(jsonData.get("pwd").asText());
		adminPageWebUtils.enterConfirmPwd(jsonData.get("confirmPwd").asText());
		adminPageWebUtils.clickOnSaveButton();
		Thread.sleep(5000);
		adminPageWebUtils.enterUser(testUser);
		adminPageWebUtils.clickOnSubmitBtn();
		Thread.sleep(5000);
		adminPageWebUtils.getNameOfUser();
	}

}
