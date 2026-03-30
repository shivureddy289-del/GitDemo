package Practice;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DuplicateOptionsinListBox {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		// 5. Locate the dropdown "box" (the select tag) on the webpage using its ID
		WebElement listBoxElement = driver.findElement(By.xpath("//select[@id=\"colors\"]"));
		
		
		Select listBox = new Select(listBoxElement);
		
		// 7. Create a HashSet to store names; it automatically rejects any duplicate text
		Set <String> UniqElements =new HashSet<String>();
		
		// 8. Initialize a memory switch (flag) to 'false' (assuming no duplicates yet)
		boolean flag = false;
		
		// 9. Start a loop to look at every individual option inside the dropdown
		for(WebElement options:listBox.getOptions()) {
			String optionText = options.getText();
			
			// 11. TRY to add the text to the Set. 
			// .add() returns 'true' if new, 'false' if it's already in the Set.
			// The '!' flips 'false' to 'true' so the code below runs ONLY for duplicates.
			if(!UniqElements.add(optionText)) {
				// 12. If a duplicate is caught, print its name to the console
				System.out.println("Duplicate option found "+optionText);
				// 13. Flip our memory switch to 'true' because we found a duplicate
				flag=true;
			}
		}
		// 14. After checking ALL items, see if the flag is still 'false'
        //flag = false means: "The list is clean. I found ZERO duplicates."
		if(!flag) {
			// 15. If the flag never became 'true', it means the list is clean
			System.out.println("No Duplicates Found in the listBox...");
		}
		
		driver.quit();
	}

}
