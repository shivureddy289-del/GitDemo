package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTestUsingDataProvider {

	
		
		@Test(dataProvider = "loginData")
		public void loginTest(String email,String password) {
			WebDriver driver = new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			
			driver.findElement(By.xpath("//input[@id=\"Email\"]")).sendKeys(email);
			driver.findElement(By.xpath("//input[@id=\"Password\"]")).sendKeys(password);
			driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
			 
			driver.quit();
		}
	 
		// 2. The DataProvider Method
		
	    @DataProvider(name = "loginData",parallel = true,indices = {0,1})
	    public Object[][] getData() {
	        return new Object[][] {
	            {"shiva.test1@gmail.com", "Pass123"},
	            {"shiva.test2@gmail.com", "Pass456"},
	            {"shiva.test3@gmail.com", "Pass457"},
	            {"invalid.user@gmail.com", "WrongPass"}
	        };
		
	} // DATAPROVIDER METHOD ENDS HERE

} // CLASS ENDS HERE (Final curly bracket)
