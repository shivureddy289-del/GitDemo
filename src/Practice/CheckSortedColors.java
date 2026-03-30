package Practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

// it checks wether the color box is sorted or not
public class CheckSortedColors {

	public static void main(String[] args) {
		
		WebDriver driver  = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		//un-sorted
		Select animalSelect = new Select(driver.findElement(By.xpath("//select[@id=\"colors\"]")));
				
		
		// 2. Create lists to compare
		ArrayList  originalList = new ArrayList();
		ArrayList  tempList = new ArrayList();
				
		// 3. Get all options
				List<WebElement> options = animalSelect.getOptions();
				
				for(WebElement option:options) {
					originalList.add(option.getText());
					tempList.add(option.getText());
					
				}
				
				System.out.println("Before sorting...");
				System.out.println("Original List:"+originalList);
				System.out.println("tempList:"+tempList);
				
				Collections.sort(tempList);
				
				System.out.println("After sorting...");
				System.out.println("Original List:"+originalList);
				System.out.println("tempList:"+tempList);
				

				if(originalList.equals(tempList)) {
					System.out.println("List box is sorted");
				}
				else {
					System.out.println("List box is not sorted");
				}
				
				driver.quit();
				
	}

}
