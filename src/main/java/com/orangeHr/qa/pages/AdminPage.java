package com.orangeHr.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {
	WebDriver driver;

	public AdminPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // it automatically initialize the elements which are in LoginPage
	}

	// creating adminpage web-elements

	@FindBy(xpath = "//button[text()=' Add ']")
	WebElement addButton;

	@FindBy(xpath = "//div[label[text()='User Role']]//following-sibling::div//div[@class='oxd-select-wrapper']")
	WebElement selectUserRole;

	@FindBy(xpath = "//div[@role='option']/span[text()='Admin']")
	WebElement adminRole;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	WebElement typeForHint;

//	@FindBy(xpath = "//div[@role='option']/span[text()='" +(jsonData.get("employee").asText())+ "']")
//	WebElement selectOrangeTest;

//	@FindBy(xpath = "//div[@class='oxd-select-text-input'])[2]")
	@FindBy(xpath = "//div[label[text()='Status']]//following-sibling::div//div[@class='oxd-select-wrapper']")
	WebElement selectStatus;

//	@FindBy(xpath = "//div[@role='option']/span[text()='Enabled']")
//	@FindBy(xpath = "//div[contains(text(),'Enabled')]")
	@FindBy(xpath = "//span[contains(text(),'Enabled')]")
	WebElement selectEnabled;

	@FindBy(xpath = "//div[label[text()='Username']]//following-sibling::div/input")
	WebElement userName;

	@FindBy(xpath = "//div[label[text()='Password']]//following-sibling::div/input[@type='password']")
	WebElement password;

	@FindBy(xpath = "//div[label[text()='Confirm Password']]//following-sibling::div/input[@type='password']")
	WebElement confirmPassword;

	@FindBy(xpath = "//button[text()=' Save ']")
	WebElement saveButton;

	// Actions

	public void clickOnAddBtn() {
		addButton.click();
	}

	public void clickOnSelectUserRole() {
		selectUserRole.click();
	}

	public void clickOnAdminRole() {
		adminRole.click();
	}

	public void enterTypeForHint(String hint) {
		typeForHint.sendKeys(hint);
	}

	public void clickOnEmployeeOption(String employeeName) {
	    WebElement selectEmployee = driver.findElement(
	        By.xpath("//div[@role='option']/span[text()='" + employeeName + "']")
	    );
	    selectEmployee.click();
	}

	public void clickOnSelectStatus() {
		selectStatus.click();
	}

	public void clickOnSelectEnabled() {
		selectStatus.click();
	}

	public void enterUserName(String uname) {
		userName.sendKeys(uname);
	}

	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}

	public void enterConfirmPwd(String confirmPwd) {
		confirmPassword.sendKeys(confirmPwd);
	}

	public void clickOnSaveButton() {
		saveButton.click();
	}

}
