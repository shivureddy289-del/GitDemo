package HandleWindows;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultipleWindow {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String ParentWin = driver.getWindowHandle();
		System.out.println("Parent windowID:"+ParentWin);
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();
		
		Set<String> handles = driver.getWindowHandles();
		
		for(String handle : handles) {
			System.out.println(handle);
			if(!handle.equals(ParentWin)) {
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("shiva");
				Thread.sleep(4000);
				driver.close();
				driver.switchTo().window(ParentWin);
			}
		}
		
		

	}

}
