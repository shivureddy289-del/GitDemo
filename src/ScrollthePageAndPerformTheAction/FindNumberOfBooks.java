package ScrollthePageAndPerformTheAction;
//How to count elements on Scrolling page
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindNumberOfBooks {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.booksbykilo.in/new-books");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		/* Failed = because without scrolling I am counting the number of books on the current page.
		List<WebElement> Books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3"));
		System.out.println("Number of books:" + Books.size()); // Number of books:20
		*/

		//Using JavaScriptExecutor 
		//Failed because pages are keep loading so it will take time 
		/* if the page is constant this approach will work
		js.executeScript("window.scrollBy(0,document.body.scrollHeight"); // it will move upto the end of the page
		List<WebElement> Books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3"));
		System.out.println("Number of books:" + Books.size());
		*/
		
		
		//Logic
		// 1. Create two containers: one to hold the old count and one for the new count
		int previouscount = 0;
		int currentcount = 0;
		
		// 2. Start a loop that repeats forever until we manually tell it to 'break' (stop)
		while(true) {
			
			List<WebElement> Books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3"));
		
			currentcount = Books.size();
			
			if(currentcount==previouscount) { //if currentcount and previouscount same it will stop
				break; // "If the number is the same, stop everything!"
			}
			
			//assigning currentcount to previouscount
			previouscount=currentcount;
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			Thread.sleep(2000);
		}
		
		System.out.println("Total number of books:"+previouscount);
		driver.quit();
	}

}

/*
currentcount = 20 (first 20 books)

previouscount = 0

Result: 20 == 0 is False. The code ignores the break and continues to scroll.

//1. Create two containers: one to hold the old count and one for the new count
		int previouscount = 0;
		int currentcount = 0;
		
		// 2. Start a loop that repeats forever until we manually tell it to 'break' (stop)
		while(true) {
			// 3. Look at the screen and find all the book elements using the XPath
			List<WebElement> Books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3"));
			// 4. Count how many books are currently visible in the list and save it to 'currentcount'
			currentcount = Books.size();
			
			if(currentcount==previouscount) { //if currentcount and previouscount same it will stop
				break; // "If the number is the same, stop everything!"
			}
			
			//assigning currentcount to previouscount
			previouscount=currentcount;
			// 7. Use JavaScript to jump to the very bottom of the page to trigger "infinite loading"
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			// 8. Pause for 2 seconds to let the website's database send the new books to your screen
			Thread.sleep(2000);
		}
		// 9. After the loop stops, print the final number of books saved in your notebook
		System.out.println("Total number of books:"+previouscount);
*/