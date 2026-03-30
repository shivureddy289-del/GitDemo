package SelectClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sample1 {

	public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//You use findElement when you want to identify the entire dropdown menu so you can wrap it in Selenium’s Select class
		
		WebElement all=driver.findElement(By.xpath("//select[@title=\"Search in\"]"));
		
		
		// Wraps it in the Select class to access helper methods
			Select sc = new Select(all);
		
		//1)-----------SelectByindex
		//sc.selectByIndex(5); 
		//System.out.println("Changed to: " + sc.getFirstSelectedOption().getText());
		
		//Thread.sleep(2000);
		/*
		  //The reason selectByIndex(0) doesn't "working" at first is simply because Index 0 is the default value already selected when the page loads.
		  sc.selectByIndex(0);
		  
		  //getFirstSelectedOption() method is used to retrieve the currently selected value in a dropdown.
		  System.out.println("Changed back to: " + sc.getFirstSelectedOption().getText());
		
		*/
		
		//2)-----------SelectByValue
			
		//sc.selectByValue("search-alias=nowstore");
		//System.out.println("Current element: " + sc.getFirstSelectedOption().getText());
		
		//3)---------SlectByVisisbleText
		
		sc.selectByVisibleText("Electronics");
		System.out.println("Current element: " + sc.getFirstSelectedOption().getText());
		
		
			driver.quit();
		
	}

}
