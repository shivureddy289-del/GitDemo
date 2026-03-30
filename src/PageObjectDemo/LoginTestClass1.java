package PageObjectDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestClass1 {

	public static void main(String[] args) {
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		
		
		LoginPageClass1 lp = new LoginPageClass1(driver);
		lp.setusername("samson123@gmail.com");
		lp.setpassword("sam123");
		lp.clickLoginbtn();
		
		
	}

}
