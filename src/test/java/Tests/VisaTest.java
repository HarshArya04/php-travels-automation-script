package Tests;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listeners.ITListenersDemo;

@Listeners(ITListenersDemo.class)

public class VisaTest {
	WebDriver driver;
	@Test
	public void testVisa() {
		System.out.println("Executing Visa Test");
	}
}
