package testscript;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LogInPage;
import pages.LogoutPage;
import utilities.ExcelUtility;

public class LogoutTest extends Base {
	@Test
	public void varifySuccessfullLogout() throws IOException {// call login details
		String Username = ExcelUtility.getStringData(1, 0, "loginpage"); //to get exel username
		String Password = ExcelUtility.getStringData(1, 1, "loginpage");
			
		LogInPage loginpage = new LogInPage(driver);
		loginpage.enterUserName(Username);
	     loginpage.enterPassword(Password);
	     loginpage.cliclOnLoginButton();
	     
	     LogoutPage logoutpage = new LogoutPage(driver);
	     logoutpage.clickMenuButton();
	     logoutpage.clickLogout();
		
	}
	
	
	
	

}
