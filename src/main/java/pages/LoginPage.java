package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.CommonFunction;

public class LoginPage {
	
	WebDriver driver;
	CommonFunction functions;
	
	@FindBy(xpath = "//*[@id='username']")
	WebElement username_textBox;
	
	@FindBy(xpath = "//*[@name='password']")
	WebElement password_textBox;
	
	@FindBy(xpath = "//*[@id='submit']")
	WebElement login_button;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		functions = new CommonFunction(driver);
	}
	
	public void login(String username, String pass) {
		functions.isDisplayed(login_button);
		functions.enterText(username_textBox, username);
		functions.enterText(password_textBox, pass);
		functions.clickOnWebelement(login_button);
//		functions.selectByVisibleText(login_button, "India");
	}

}
