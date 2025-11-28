package com.orangeHr.qa.listeners;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.orangeHr.qa.base.BaseWebUtilsJSON;
import com.orangeHr.qa.utils.ExtentReportUtility;

public class MyListeners implements ITestListener {

	ExtentReports extentReports;
	ExtentTest extentTest;

	// when execution of project start
	@Override
	public void onStart(ITestContext context) {
//		System.out.println("Execution of project test started");
		extentReports = ExtentReportUtility.generateExtentReport();
	}

	// when @Test method start executing, this method will get invoked
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getName();
//		System.out.println(testName + "starts executing");
		extentTest = extentReports.createTest(testName);
		extentTest.log(Status.INFO, testName + " started executing");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getName();
//		System.out.println(testName + "got successfully executed");
		extentTest.log(Status.PASS, testName + " got executed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getName();
		WebDriver driver = BaseWebUtilsJSON.getDriver();
//		System.out.println(testName + "got failed");
//		System.out.println("Take the screenshot");

		if (driver != null) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String destPath = System.getProperty("user.dir") + "/Screenshots/" + testName + ".png";

			try {
				FileHandler.copy(screenshot, new File(destPath));
				extentTest.addScreenCaptureFromPath(destPath);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.FAIL, testName + " Test Execution failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getName();
//		System.out.println(testName + "got skipped");
		extentTest.log(Status.SKIP, testName + " Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
//		System.out.println("project execution finished");
		extentReports.flush();
	}

}
