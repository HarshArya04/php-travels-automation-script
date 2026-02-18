package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public WebDriver driver; 
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//button[@click = 'activeTab = '3'']")
	WebElement FlightTab;
	
	@FindBy(xpath = "input[@x-model = 'fromSearch']")
	WebElement fromCity;
	
	
}
