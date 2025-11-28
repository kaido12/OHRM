package com.orangeHr.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangeHr.qa.utils.WebUtils;

public class LoginPageWebUtils {

	WebDriver driver;
	WebUtils webUtils;

	public LoginPageWebUtils(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // it automatically initialize the elements which are in LoginPage
		webUtils = new WebUtils(driver);
	}

	// creating web-elements
	@FindBy(xpath = "//input[@name='username']")
	WebElement username; // web-element variable is attached to locator which you passed in x-path

	@FindBy(xpath = "//input[@name='password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement login;

	@FindBy(xpath = "//div[@class='oxd-alert-content oxd-alert-content--error']")
	WebElement invalidCredentialMsg;

	// Actions
	public void enterUsername(String uname) {
//			username.sendKeys(uname);
		webUtils.enterText(username, uname);

	}

	public void enterPassword(String pwd) {
//			password.sendKeys(pwd);
		webUtils.enterText(password, pwd);

	}

	public void clickOnLoginBtn() {
//			login.click();
		webUtils.clickOnElement(login);
	}

	public void loginIntoOrangeHr(String uname, String pwd) {
		enterUsername(uname);
		enterPassword(pwd);
		clickOnLoginBtn();
	}

	public String getInvalidCredentialMsg() {
//		String actualValue = invalidCredentialMsg.getText();
		String actualValue = webUtils.getText(invalidCredentialMsg);
		return actualValue;
	}

}
