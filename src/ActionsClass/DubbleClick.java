package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DubbleClick {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		Actions act = new Actions(driver);
		
		WebElement NextSlide = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Next slide\"]")));
		
		//act.doubleClick(NextSlide).build().perform();
		act.doubleClick(NextSlide).build().perform();
		
		//for right click
		//act.contextClick(NextSlide).build().perform();
		

	}

}
