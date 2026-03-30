package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterTextAndSearch {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		Actions act = new Actions(driver);

		WebElement text = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id=\"twotabsearchtextbox\"]")));
		
		
		//act.moveToElement(text).click().keyDown(Keys.SHIFT).sendKeys("books").keyUp(Keys.SHIFT).keyDown(Keys.ENTER)
		//		.keyUp(Keys.ENTER).build().perform();
		//.build().perform(); these are ensuring that activity of action class perform
		
		//without using movetoelement we can perform action
		act.click(text).keyDown(Keys.SHIFT).sendKeys("books").keyUp(Keys.SHIFT).keyDown(Keys.ENTER)
		.keyUp(Keys.ENTER).build().perform();
		
		
		
		
		driver.quit();

	}

}
