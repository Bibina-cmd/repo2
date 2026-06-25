package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtilities;

public class LogInPage {
public WebDriver driver;

@FindBy(xpath ="//input[@id='user-name']")WebElement userNameField;//web element declaration
@FindBy(xpath = "//input[@id='password']")WebElement passwordField;
@FindBy(xpath = "//input[@id='login-button']")WebElement loginButton;
//@FindBy(xpath=)WebElement dropdown;
public LogInPage(WebDriver driver) {//create constructor
	
this.driver=driver;//
PageFactory.initElements(driver, this);
}

public void enterUserName(String username) {//usename-parameter
	userNameField.sendKeys(username);

}


public void enterPassword(String password) {
	passwordField.sendKeys(password);
	
}

public void cliclOnLoginButton() {
loginButton.click();
	
}
//public void dropDown() {
	//PageUtilities page = new PageUtilities();
	//page.dropDounVisibleText("dropdown", india);
//}





}



