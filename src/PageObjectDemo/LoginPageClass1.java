package PageObjectDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//with pagefactory
public class LoginPageClass1 {

	WebDriver driver;
	
	public LoginPageClass1(WebDriver driver) {
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	//Webelement
	
	@FindBy(id="Email")
	WebElement email;
	
	@FindBy(id="Password")
	WebElement username;
	
	@FindBy(css = "input[value='Log in']")
	WebElement clickbtn;
	
	
	public void setusername(String uname) {
		email.sendKeys(uname);
	}
	
	public void setpassword(String pwd) {
		username.sendKeys(pwd);
	}
	
	public void clickLoginbtn() {
		clickbtn.click();
	}
	
}
