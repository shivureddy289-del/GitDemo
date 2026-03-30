package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNgCrossBowser {

	WebDriver driver;
	String Browsername;
	
	@Parameters("Browser")
	@BeforeTest
	public void BrowserInitialize(String Browser) {
		this.Browsername=Browser;
		
		if(Browser.equalsIgnoreCase("Chrome")) {
			driver=new ChromeDriver();
			System.out.println("ChromeDriver lauched");
		}
		
		else if(Browser.equalsIgnoreCase("Firefox")) {
			driver =new FirefoxDriver();
			System.out.println("FireFoxDriver launched");
		}
		
		else if(Browser.equalsIgnoreCase("Edge")) {
			driver =new EdgeDriver();
			System.out.println("Edgedriver launched");
		}
		
	}
	
	@Test
	public void VerifyTitle() {
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		String title =driver.getTitle();
		
		if(title.equals("Demo Web Shop")) {
			System.out.println("Verifed Title");
		}
		else {
			System.out.println("Not Verified Title");
		}
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
