package ScrollthePageAndPerformTheAction;
//Find a book in scrooling a page
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FindABookInaScrollingPage {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.booksbykilo.in/new-books");
		
		
		
		
		
		//Ten Tall Tales book
		//failed using actions class method
		
		Actions act = new Actions(driver);
		//WebElement book= driver.findElement(By.xpath("//h3[normalize-space()='Ten Tall Tales']"));
		//act.scrollToElement(book).perform();
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		//WebElement book= driver.findElement(By.xpath("//h3[normalize-space()='Ten Tall Tales']"));
		//js.executeScript("window.scrollIntoView()", book);
		
		//Logic
		
		boolean found = false; // means page is still not found
		
		while (!found) { // if book not found
			List<WebElement> books = driver.findElements(By.xpath("//div[@class=\"book_display\"]//h3")); //capture all books
			for (WebElement book : books) { // read each and every book
				if (book.getText().equals("Ten Tall Tales")) { //capture the text and camapre with name
					System.out.println("Book found..!");
					found = true;  // if it is found means true
					break; // and brek the loop
				}
			}
			// using javaScriptExecutor also we can scrool the page both way we can do
			//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");  // if not found scrool the page 
			//using Actions class also we can scrool the page both way we can do
			act.sendKeys(Keys.END).perform(); 
		}
		
		driver.quit();
	}

}
