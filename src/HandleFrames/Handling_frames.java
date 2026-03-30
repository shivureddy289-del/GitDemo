package HandleFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Handling_frames {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		
		//Approach-1 identify using webelement
		/*
		WebElement frame = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame);
		WebElement ele = driver.findElement(By.xpath("//input[@type='text']"));
		ele.sendKeys("testing");
		*/
		
		//Approach-2 using Explicit wait
		/*
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src='frame_1.html']")));
	    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("testing");
		*/
		
		//The index is the position of the frame on the page, starting from 0.
		//Best for: When there is only one frame or a very simple layout.
		// if there is multiple frames we should pass 0,1,2,3 like this
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("testing");
		
		

	}

}
