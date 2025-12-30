package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Mylisteners implements ITestListener {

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
