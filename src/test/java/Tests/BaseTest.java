package Tests;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import Utilities.Read_Property_File;

public class BaseTest {
	
	public WebDriver driver;
	public WebDriverWait wait;
	
	@BeforeSuite
	public void setup() throws IOException {
		
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get(Read_Property_File.readProperty().getProperty("Base_URL"));
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@AfterSuite
	public void teardown() {
//		driver.quit();
	}
}
