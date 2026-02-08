package Selenium.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import automation.resources.ExtentReportsNG;

public class Listeners extends BaseTest implements ITestListener{
	
	ExtentTest test;
	ExtentReports extent= ExtentReportsNG.getReport();
	ThreadLocal<ExtentTest> thread= new ThreadLocal<ExtentTest>();
	
	public void onTestStart(ITestResult result)
	{
		test= extent.createTest(result.getMethod().getMethodName());
		thread.set(test);	//Unique Thread Id
	}
	
	public void onTestSuccess(ITestResult result)
	{
		thread.get().log(Status.PASS, "Test Passed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		thread.get().fail(result.getThrowable());
		
		try {
			driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String file=null;
		try {
			file = getScreenShot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		thread.get().addScreenCaptureFromPath(file, result.getMethod().getMethodName());
	}
	
	public void onFinish(ITestResult result)
	{
		extent.flush();
	}
}
