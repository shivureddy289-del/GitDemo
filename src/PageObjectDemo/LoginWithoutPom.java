package PageObjectDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginWithoutPom {

	public static void main(String[] args) {
		
		//instantiate webdriver
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.findElement(By.id("Email")).sendKeys("samson123@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("sam123");
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
	}

}
