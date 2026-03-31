package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class GetTitle {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		String title = driver.getTitle();
		System.out.println(title);
		  String actual = "Demo Web Shop";
		  Assert.assertEquals(title, actual);
		  System.out.println("success");
		  
		  String curl = driver.getCurrentUrl();
		  System.out.println(curl);

	}

}
//<dependency>
//<groupId>org.seleniumhq.selenium</groupId>
//<artifactId>selenium-java</artifactId>
//<version>4.33.0</version>
//</dependency>
