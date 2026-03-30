package Handle_Alert;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Handling_Alart {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		WebElement el1 = driver.findElement(By.xpath("//button[normalize-space()='Simple Alert']"));
		el1.click();
		
		Thread.sleep(2000);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		
		//2-Approach -Using Explicit wait we can handle the Alert, Explicit Wait allows you to "handle" the timing issue efficiently.
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		//alert.accept();
		
		//3-Approach -Using JavaScriptExecutor
		/*JavascriptExecutor js = (JavascriptExecutor)driver;
		try {
		js.executeScript("window.alert=function{};");
		}
		catch(Exception e) {
			//System.out.println(e.getMessage());
		}
		
		*/
		//driver.quit();
	}

}
