package testscript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base {

	
	public WebDriver driver;//
    @BeforeMethod // give ths annotation to be exicuted before the testcase(sample program)
    
    @Parameters("browser") // 'parameters' is used for parameterization ie, for crossbrowser testing,multibrowser testing we use parameterization anotation is parameters
    
   	public void browserInitialization(String browser) throws Exception {
       	
       if(browser.equalsIgnoreCase("Chrome")) {
       	driver = new ChromeDriver();
       	
       	 }
       else if (browser.equalsIgnoreCase("Edge")) {
       	driver = new EdgeDriver();
       }
       else {
       	throw new Exception("Invalid Exception");
       }

		 //driver = new ChromeDriver();//to launch browser
		driver.get("https://www.saucedemo.com/");// used to launch url
		driver.manage().window().maximize();//maximise used to maximase page,
		//manage is used to access browser settings
	}
   // @AfterMethod //give ths annotation to be exicuted before the testcase
		public void browserQuitAndClose() {
		driver.quit();//closes all the browser windows or tabs
		//driver.close();//
			
		
}
}
