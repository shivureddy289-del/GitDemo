package PageObjectDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Without page factory 
public class LoginPageClass {

	WebDriver driver;

	//The constructor ensures that the Page Class and the Test Class
	// are looking at the exact same browser window.
	
	LoginPageClass(WebDriver d) {
		driver = d;

	}

	By Email = By.id("Email");
	By Password = By.id("Password");
	By Login = By.cssSelector("input[value='Log in']");

	public void enterUserName(String Uname) {
		driver.findElement(Email).sendKeys(Uname);
	}

	public void enterPassWord(String pwd) {
		driver.findElement(Password).sendKeys(pwd);
	}

	public void clickOnLoginBtn() {
		driver.findElement(Login).click();
	}
}
