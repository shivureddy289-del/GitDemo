package ScrollthePageAndPerformTheAction;
//How to count elements on Scrolling page
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FindBooksUsingActionClass {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.booksbykilo.in/new-books");
		driver.manage().window().maximize();
		
		Actions ac = new Actions(driver);
		

		// Logic
		// 1. Create two containers: one to hold the old count and one for the new count
		int previouscount = 0;
		int currentcount = 0;

		// 2. Start a loop that repeats forever until we manually tell it to 'break'(stop) 
		while (true) {

			List<WebElement> Books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3"));

			currentcount = Books.size();

			if (currentcount == previouscount) { // if currentcount and previouscount same it will stop
				break; // "If the number is the same, stop everything!"
			}

			// assigning currentcount to previouscount
			previouscount = currentcount;
			ac.sendKeys(Keys.END).perform();
			Thread.sleep(2000);
		}

		System.out.println("Total number of books:" + previouscount);
		driver.quit();

	}

}
