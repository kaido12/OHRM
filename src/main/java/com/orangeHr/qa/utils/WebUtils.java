package com.orangeHr.qa.utils;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebUtils {
	public WebDriver driver;
	public WebDriverWait wait; // WebDriverWait in Selenium is an explicit wait mechanism that allows
//  the test script to pause execution until a specific condition is met, or a defined timeout period expires.
	public static final Logger logger = Logger.getLogger(WebUtils.class.getName());
//  The logger is tied to the class name so logs are easy to trace back to the source.

	public WebUtils(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// exception handling, explicit wait, typing-operation, logger
	public void enterText(WebElement element, String text) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.sendKeys(text);
			logger.log(Level.INFO, "Entered " + text + " on element: " + element);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// exception handling, explicit wait, clicking-operation, logger
	public void clickOnElement(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
			logger.log(Level.INFO, "Clicked on element: " + element);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean isElementDisplayed(WebElement element) {
		boolean status = false;
		try {
			WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
			status = visibleElement.isDisplayed();
			logger.log(Level.INFO, "Clicked on element: " + element);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public String getText(WebElement element) {
		String text = "";
		try {
			WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
			text = visibleElement.getText();
			logger.log(Level.INFO, "Clicked on element: " + element);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return text;
	}
}
