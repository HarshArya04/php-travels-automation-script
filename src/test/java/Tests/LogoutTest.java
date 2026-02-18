package Tests;

import org.testng.annotations.Test;

import Pages.LoginPage;

public class LogoutTest extends BaseTest{
	@Test
	public void successfulLogout() {
		LoginPage login = new LoginPage(driver);
		login.userdropdown();
		login.logout();
		
	}
}
