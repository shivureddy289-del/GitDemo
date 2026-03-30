package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FindingMandatoryFields_psuedoElements2 {

	public static void main(String[] args) {

//		ChromeOptions options = new ChromeOptions();
//		options.setPageLoadStrategy(PageLoadStrategy.EAGER); // This makes it faster!
//		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.opencart.com/");
		driver.findElement(By.xpath("//a[contains(@class,'btn btn-black ') and text()='Register']")).click();
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		List<WebElement> elements = driver.findElements(By.xpath("//div[@class=\"form-group required\"]//label"));

		for (WebElement element : elements) {

			System.out.println(element.getText());
			String script = "return window.getComputedStyle(arguments[0],'::Before').getPropertyValue('content');";

			String content = js.executeScript(script, element).toString();

			System.out.println(content); // "*","*","*","*"

			if (content.contains("*")) {
				System.out.println(element.getText() + " Mandatory field");
			} else {
				System.out.println(element.getText() + " Not mandatory field");
			}
				
		}
		
		
		//---------------------------------------------------------------------------------------
		/*
		
		// ... inside main method ...

		driver.get("https://www.opencart.com/");

		// 1. Define a specific wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {
		    // 2. Wait until the Register link is not just present, but CLICKABLE
		    // This XPath targets the specific 'Register' button in the navbar
		    WebElement registerBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'btn btn-black ') and text()='Register']")));
		    
		    registerBtn.click();
		    System.out.println("Result: Clicked Register successfully!");

		} catch (Exception e) {
		    System.out.println("Result: Standard click failed. Trying JavaScript click...");
		    WebElement registerBtn = driver.findElement(By.xpath("//a[text()='Register']"));
		    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", registerBtn);
		}
		*/
	}

}
