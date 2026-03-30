package HandleFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Handling_iframe {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		

		// 1. Switch to Frame 3
		// This frame is usually index 2 or can be found by its src attribute
		//WebElement outerFrame = driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
		//driver.switchTo().frame(outerFrame);
		
		// Type into the text box in Frame 3
		//driver.findElement(By.xpath("//input[@name=\"mytext3\"]")).sendKeys("testing");

		// 2. Switch to the inner iframe (the white form area)
		// There is only one iframe inside frame 3
		//driver.switchTo().frame(0); 

		// 3. Now you can click the "I am a human" radio button
		//WebElement humanRadioButton = driver.findElement(By.xpath("//div[@id=\"i9\"]"));
		//humanRadioButton.click();
		
		// 4. (Optional) Switch back to the main page content if you need to access other frames
		//driver.switchTo().defaultContent();
	
		//-------------------------------------------------------------
		
		//Approach-2 using ExplicitWait


		        // Initialize WebDriverWait (Wait up to 10 seconds)
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // 1. Wait for Frame 3 to be available and switch to it
		        // frameToBeAvailableAndSwitchToIt handles both finding the frame and switching
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src=\'frame_3.html\']")));

		        // 2. Wait for the text box and type
		        WebElement textBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("mytext3")));
		        textBox.sendKeys("testing");

		        // 3. Wait for the inner iframe (the Google Form) and switch to it
		        // Since it's nested inside Frame 3, we wait for it here
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.tagName("iframe")));

		        // 4. Wait for the radio button to be clickable and click it
		        // Using the text 'I am a human' or the ID
		        WebElement humanRadioButtonn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"i9\"]")));
		        humanRadioButtonn.click();

		        // 5. Switch back to main content
		        driver.switchTo().defaultContent();

		        // Result: Successfully navigated nested frames using synchronized waits
		        System.out.println("Selection completed successfully.");
		        
		        driver.quit();
		    
		
	}

}
