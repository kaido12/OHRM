package com.orangeHr.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangeHr.qa.utils.WebUtils;

public class AdminPageWebUtils {
	WebDriver driver;
	WebUtils webUtils;


	public AdminPageWebUtils(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // it automatically initialize the elements which are in LoginPage
		webUtils = new WebUtils(driver); // It sets up a helper class WebUtils to perform common web actions.

	}

	// creating web-elements

	@FindBy(xpath = "//button[text()=' Add ']")
	WebElement addButton;

	@FindBy(xpath = "//div[label[text()='User Role']]//following-sibling::div//div[@class='oxd-select-wrapper']")
	WebElement selectUserRole;

	@FindBy(xpath = "//div[@role='option']/span[text()='Admin']")
	WebElement adminRole;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	WebElement typeForHint;

//	@FindBy(xpath = "//div[@role='option']/span[text()='" +(jsonData.get("employee").asText())+ "']")
	@FindBy(xpath="//span[text()='Ranga  Akunuri']")
	WebElement selectEmployee;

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
	
	@FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']")
	WebElement user;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement submitButton;	
	
	@FindBy(xpath = "//div[@class='oxd-table-card']/div/div[2]/div")
	WebElement getNewUser;
	

	// Actions

	public void clickOnAddBtn() {
//		addButton.click();
		webUtils.clickOnElement(addButton);
	}

	public void clickOnSelectUserRole() {
//		selectUserRole.click();
		webUtils.clickOnElement(selectUserRole);
	}

	public void clickOnAdminRole() {
//		adminRole.click();
		webUtils.clickOnElement(adminRole);
	}

	public void enterTypeForHint(String hint) {
//		typeForHint.sendKeys(hint);
		webUtils.enterText(typeForHint, hint);
	}

	public void clickOnEmployeeOption() {
//	    WebElement selectEmployee = driver.findElement(
//	        By.xpath("//div[@role='option']/span[text()='" + employeeName + "']")
//	    );
//	    selectEmployee.click();
		webUtils.clickOnElement(selectEmployee);
	}

	public void clickOnSelectStatus() {
//		selectStatus.click();
		webUtils.clickOnElement(selectStatus);
	}

	public void clickOnSelectEnabled() {
//		selectStatus.click();
		webUtils.clickOnElement(selectEnabled);
	}

	public void enterUserName(String uname) {
//		userName.sendKeys(uname);
		webUtils.enterText(userName, uname);
	}

	public void enterPassword(String pwd) {
//		password.sendKeys(pwd);
		webUtils.enterText(password, pwd);
	}

	public void enterConfirmPwd(String confirmPwd) {
//		confirmPassword.sendKeys(confirmPwd);
		webUtils.enterText(confirmPassword, confirmPwd);
	}

	public void clickOnSaveButton() {
//		saveButton.click();
		webUtils.clickOnElement(saveButton);
	}	
	
	public void enterUser(String uname) {
		webUtils.enterText(user, uname);
	}
	
	public void clickOnSubmitBtn() {
		webUtils.clickOnElement(submitButton);
	}
	
	public String getNameOfUser() {
		String newUser = getNewUser.getText();
		return newUser;
	}	
	
}
