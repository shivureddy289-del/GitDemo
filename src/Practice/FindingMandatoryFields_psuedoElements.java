package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FindingMandatoryFields_psuedoElements {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\hello\\eclipse-workspace\\Selenium\\Driver\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.opencart.com/index.php?route=account/register");
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		
//		List<WebElement> elements = driver.findElements(By.xpath("//div[@class=\"form-group required\"]//label"));
//		
//		for(WebElement element : elements) {
//			
//			System.out.println(element.getText());
			//js.executeScript("return window.getComputedStyle(arguments[0],'::Before'). args)
			
		//}

	}

}
