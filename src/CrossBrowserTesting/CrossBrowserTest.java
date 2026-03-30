package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {

	WebDriver driver;
	String browserName;
	
	@Parameters("Browser")
	@BeforeTest
	public void BrowerInitialize(String Browser) {
		this.browserName=Browser;

		if (Browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			System.out.println("chrome is launched");
			
		} else if (Browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			System.out.println("firefox is launched");
			
		} else if (Browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
			System.out.println("edge is launched");
		}

		else {
			System.out.println("Provide a valid Browsername");
		}

	}

	@Test
	public void VerifyTitle() {
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println("The title in " + browserName + " is: " + title);
		String actual = "Demo Web Shop";
		Assert.assertEquals(title, actual);
		System.out.println("PASSED: VerifyTitle");
		System.out.println("-------------------------");
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
