package tests;

import org.testng.annotations.Test;

import core.StepBase;
import pages.LoginPage;

public class TestCases extends StepBase{
	
	@Test
	public void validLoginTest() {
		LoginPage objLogin = new LoginPage(driver);
		
		test.info("Entering username & Password");
		objLogin.login("student", "Password123");
		test.info("Login action Successfull");
	}

}
