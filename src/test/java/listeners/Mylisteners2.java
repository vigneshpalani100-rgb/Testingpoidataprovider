package listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


import base.Base;

public class Mylisteners2 extends Base implements ITestListener {

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Tests execution completed");	
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("Tests execution started");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		String testName=result.getName();
		System.out.println(testName +" failed with timeout");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName=result.getName();
		System.out.println(testName +" failed");
		
		WebDriver driver=null;
		try {
			driver=(WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		takeScreenshot(driver, testName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName=result.getName();
		System.out.println(testName +" skipped");
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName=result.getName();
		System.out.println(testName +" started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName=result.getName();
		System.out.println(testName +" passed");
	}
	

}
