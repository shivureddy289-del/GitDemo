package PageObjectDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestClass {

	public static void main(String[] args) {
		
		//lounch chromebrowser
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		
		//create a object of LoginPage
		
		LoginPageClass Loginpage = new LoginPageClass(driver);
		
		Loginpage.enterUserName("samson123@gmail.com");
		Loginpage.enterPassWord("sam123");
		Loginpage.clickOnLoginBtn();
		
	}

}
