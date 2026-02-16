package core;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import reports.ExtentReport;
import utility.ConfigReader;
import utility.ScreenshotUtils;

public class StepBase {

	protected WebDriver driver;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	public void setup(java.lang.reflect.Method method) {
		ConfigReader.loadConfig();
		driver = DriverFactory.initDriver();
		
		extent = ExtentReport.getInstace();
		test = extent.createTest(method.getName());
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			String path = ScreenshotUtils.capture(driver, result.getName());
			test.addScreenCaptureFromPath(path);
			
		}else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test case Passed Successfully");
		}
		
		extent.flush();
		driver.quit();
	}

}
