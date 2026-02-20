package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonFunction {
	
	WebDriver driver;
	WebDriverWait wait;
	
	// Loose coupling
	public CommonFunction(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public void clickOnWebelement(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}
	
	/* This function is used to send keys in text box
	 * Return type: void
	 * Parameters:[2]- User has to send the Web element & text as a string.
	 */
	public void enterText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}
	
	/**
	 * Checks if element is displayed
	 * @param WebElement element
	 * @return boolean
	 */
	public boolean isDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	/**
	 * Select dropdown by using visible text
	 * @param WebElement element
	 * @param visibleText text to select
	 */
	public void selectByVisibleText(WebElement element, String visibleText) {
		Select select = new Select(element);
		select.selectByVisibleText(visibleText);
		
	}
	

}
