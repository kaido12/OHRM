package com.orangeHr.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // it automatically initialize the elements which are in LoginPage, 
	}// like xpath of username gets assigned to webelement username by Pagefactory statement 

	// creating loginpage web-elements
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
		username.sendKeys(uname);
	}

	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}

	public void clickOnLoginBtn() {
		login.click();
	}

	public void loginIntoOrangeHr(String uname, String pwd) {
		enterUsername(uname);
		enterPassword(pwd);
		clickOnLoginBtn();
	}
	
	public String getInvalidCredentialMsg() {
		String actualValue = invalidCredentialMsg.getText();
		return actualValue;
	}

}
