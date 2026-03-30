package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
		WebElement all=driver.findElement(By.xpath("//select[@title=\"Search in\"]"));
		Select sc = new Select(all);
		
		/*
		 * use findElements when you want to handle a list of options inside the dropdown. This is useful for:
		 * 1)Counting how many options are available.
		 * 2)Looping through options to find a specific text.
		 * 3)Checking if a specific value exists before clicking.
		 */
		
		List<WebElement> option = driver.findElements(By.xpath("//select[@title='Search in']/option"));
		
		int count =option.size();
		System.out.println("Size is:"+count);
		
		/*
		for(int i=0; i<count; i++) {
			
			sc.selectByIndex(i);
			//String textvalue = option.get(i).getText();
			//System.out.println(textvalue);
			
			String optionvalue = option.get(i).getDomAttribute("value");
			System.out.println(optionvalue);
			*/
		
		//------------------------------------
		for (WebElement e1 : option) {

			String textvalue = e1.getText();
			System.out.println(textvalue);
			sc.selectByVisibleText(textvalue);
		
		}
		
		driver.quit();
	}

}
