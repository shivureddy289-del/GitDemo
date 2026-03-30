package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragAndDrop {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions act = new Actions(driver);
		
		// Handle the Frame
		WebElement frame = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//iframe[@class=\"demo-frame\"]")));
		driver.switchTo().frame(frame);
		
		//Locate Elements inside the frame
		WebElement drag =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"draggable\"]")));
		WebElement drop = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"droppable\"]")));
		
		//Perform Action
		act.dragAndDrop(drag, drop).perform();
	
		// Optional: Verify the text changed to "Dropped!"
		System.out.println("Result: " + drop.getText());

		driver.quit();
		
		// seleinum cannot be automate captcha because that is not having any structure on dom
	}

}
