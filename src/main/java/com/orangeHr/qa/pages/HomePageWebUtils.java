package com.orangeHr.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangeHr.qa.utils.WebUtils;

public class HomePageWebUtils {
	WebDriver driver;
	WebUtils webUtils;

	public HomePageWebUtils(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // // it automatically initialize the elements which are in Homepage
		webUtils = new WebUtils(driver);
	}

	// creating homepage web-elements
	@FindBy(xpath = "//li[@class='oxd-userdropdown']")
	WebElement accountDropDown;

	@FindBy(xpath = "//span[text()='Admin']")
	WebElement adminLink;

	// Actions
	public boolean isAccountDropDownVisible() {
//		boolean status = accountDropDown.isDisplayed();
		boolean status = webUtils.isElementDisplayed(accountDropDown);
		return status;
	}

	public void clickOnAdminLink() {
//		adminLink.click();
		webUtils.clickOnElement(adminLink);
	}

}
