package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException {
		//creating webdriver instance
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//input[@id=\"uploadfile\"]")).sendKeys("D:\\Test.txt");
		
		
		/*
		//using javaScriptExecutor we can use click() method
		WebElement fileupload = driver.findElement(By.xpath("//input[@id=\"uploadfile\"]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", fileupload);
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", fileupload);
		*/
		
		driver.quit();
		
		
	}

}
