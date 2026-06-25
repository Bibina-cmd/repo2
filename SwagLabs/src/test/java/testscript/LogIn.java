package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;



public class LogIn extends Base{
	@Test
public void verifyUserIsAbleToLoginWithValidCredencials() {
	WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
	username.sendKeys("standard_user");
	WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
	password.sendKeys("secret_sauce");
	WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));
	login.click();
	
	
}
	@Test
	public void verifyUserIsAbleToLoginWithValidUserNameAndInvalidPassword() {
		WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
		username.sendKeys("standard_user");
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("secret_sauce55");
		WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
		
	}
	@Test
	public void verifyUserIsAbleToLoginWithInValidUserNameAndvalidPassword() {
		WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
		username.sendKeys("standard_usertt");
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("secret_sauce");
		WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
		
	}
	@Test
	public void verifyUserIsAbleToLoginWithInValidUserNameAndInvalidPassword() {
		WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
		username.sendKeys("standard_userttww");
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("secret_sauceff");
		WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
		
	}

}
