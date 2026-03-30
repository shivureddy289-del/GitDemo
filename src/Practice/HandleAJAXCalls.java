package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*An ajax call is a web development technique that allows a website to update part of its content without reloading the entire page
AJAX allows a webpage to update specific parts (like a "State" dropdown after you pick a "Country") without refreshing the whole page.
AJAX stands for Asynchronus JavaScript and xml
 Example = As you type the letter "S," a list of suggestions (like "Sports" or "Stocks") appears instantly below the box.
 Using ExplicitWait we can handle AjaxCall
*/
public class HandleAJAXCalls {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
		driver.manage().window().maximize();
		
		
		
		driver.findElement(By.xpath("//button[normalize-space()=\"Load AJAX Content\"]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement	LoaddedElement=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"ajaxContent\"]//h2")));
		
		System.out.println(LoaddedElement.getText());
	}

}
