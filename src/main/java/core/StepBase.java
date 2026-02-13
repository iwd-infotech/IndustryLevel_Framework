package core;

import org.apache.hc.core5.http.Method;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import reports.ExtentReport;
import utility.ConfigReader;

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
	public void tearDown() {
		driver.quit();
	}

}
