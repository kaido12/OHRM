package com.orangeHr.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // // it automatically initialize the elements which are in Homepage
		
	}

	// creating homepage web-elements
	@FindBy(xpath = "//li[@class='oxd-userdropdown']")
	WebElement accountDropDown;

	@FindBy(xpath = "//span[text()='Admin']")
	WebElement adminLink;

	// Actions
	public boolean isAccountDropDownVisible() {
		boolean status = accountDropDown.isDisplayed();
		return status;
	}

	public void clickOnAdminLink() {
		adminLink.click();
	}

}
