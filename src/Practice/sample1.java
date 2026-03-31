package Practice;

import java.time.Duration;import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sample1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String title1 = driver.getTitle();
		System.out.println(title1);
		
		WebElement click = driver.findElement(By.xpath("(//div[@class=\"fareCardItem \"])[2]"));
		click.click();

		String title = driver.getTitle();
		System.out.println(title);
	}

}
