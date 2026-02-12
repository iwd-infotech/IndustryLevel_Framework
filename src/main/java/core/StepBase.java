package core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utility.ConfigReader;

public class StepBase {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() {
		ConfigReader.loadConfig();
		driver = DriverFactory.initDriver();

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
