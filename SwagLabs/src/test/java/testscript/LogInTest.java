package testscript;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LogInPage;
import utilities.ExcelUtility;

public class LogInTest extends Base {
	@Test (retryAnalyzer=retry.Retry.class)//if this test case is failed the reanalyser will re execute 
	
	public void verifyUserIsAbleToLoginWithValidCredencials() throws IOException {
	//String Username = "standard_user";// 	
	//String Password ="secret_sauce";
		
	String Username = ExcelUtility.getStringData(1, 0, "loginpage"); //to get exel username
	String Password = ExcelUtility.getStringData(1, 1, "loginpage");
		
	LogInPage loginpage = new LogInPage(driver);
	loginpage.enterUserName(Username);
     loginpage.enterPassword(Password);
     loginpage.cliclOnLoginButton();
	}
	@Test
public void verifyUserIsAbleToLoginWithInValidUserNameAndvalidPassword() {
	String Username = "standard_us";	
	String Password ="secret_sauce";
	LogInPage loginpage = new LogInPage(driver);
	
     loginpage.enterUserName(Username);
     loginpage.enterPassword(Password);
     loginpage.cliclOnLoginButton();
	
}
@Test
public void verifyUserIsAbleToLoginWithValidUserNameAndInvalidPassword() {
	String Username = "standard_user";	
	String Password ="secret_sau";
	LogInPage loginpage = new LogInPage(driver);
	
     loginpage.enterUserName(Username);
     loginpage.enterPassword(Password);
     loginpage.cliclOnLoginButton();
	
}
@Test
public void verifyUserIsAbleToLoginWithInValidUserNameAndInvalidPassword() {
	String Username = "standard_us";	
	String Password ="secret_sau";
	LogInPage loginpage = new LogInPage(driver);
	
     loginpage.enterUserName(Username);
     loginpage.enterPassword(Password);
     loginpage.cliclOnLoginButton();
}
}

