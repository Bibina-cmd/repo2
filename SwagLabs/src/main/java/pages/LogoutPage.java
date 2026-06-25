package pages;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class LogoutPage {
	@FindBy(xpath = "//button[@id='react-burger-menu-btn']")WebElement  menubutton;
	@FindBy(xpath = "//a[@id='logout_sidebar_link']") WebElement logoutbutton;
	
	public WebDriver driver;
	PageUtilities pageutilities = new PageUtilities();//not repete create object many times in pageutilities just globaly declaire and call object.method
	
	public LogoutPage(WebDriver driver) {
		this.driver=driver;//
		PageFactory.initElements(driver, this);
	}
	public void clickMenuButton() {
		menubutton.click();
		
	}
	public void clickLogout() {
		//when normal not click try action class/ javascript
		PageUtilities pageutilities = new PageUtilities();
		//pageutilities.click(driver, logoutbutton);
		pageutilities.javaScriptClick(driver, logoutbutton);
		
		
	}
	

}
