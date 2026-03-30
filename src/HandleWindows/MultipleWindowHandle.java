package HandleWindows;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class MultipleWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parentWind = driver.getWindowHandle();
		System.out.println("Parent Window is :" +parentWind);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		WebElement ele =driver.findElement(By.xpath("//button[@id='windowButton']"));
		
		js.executeScript("arguments[0].click()", ele);
		
		Set<String> allwindow = driver.getWindowHandles();
		
		int count = allwindow.size();
		System.out.println("Total Window "+count);
		
		for(String wind: allwindow) {
			if(!wind.equalsIgnoreCase(parentWind)) {
				driver.switchTo().window(wind);
				String text = driver.findElement(By.xpath("//h1[@id=\"sampleHeading\"]")).getText();
				System.out.println("Test inside Child Window is: "+ text);
				driver.close();
			}
		}
		
		driver.switchTo().window(parentWind);
		System.out.println("Title of Parent page is:"+driver.getTitle());
	}

}
