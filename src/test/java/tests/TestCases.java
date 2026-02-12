package tests;

import org.testng.annotations.Test;

import core.StepBase;
import pages.LoginPage;

public class TestCases extends StepBase{
	
	@Test
	public void validLoginTest() {
		LoginPage objLogin = new LoginPage(driver);
		objLogin.login("student", "Password123");
	}

}
