package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTest1 {

	// GLOBAL AREA: Declared outside methods
    // We use 'static' so the static main method can use it
  //  public static WebDriver driver;
	
	public static void main(String[] args) {
	
		String Browsername = "firefox";
		
		//Local variable
		// Initialized as null so it is "in scope" for the whole method..it will check browser name is correct or not
		WebDriver driver = null;
		
		if(Browsername.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(Browsername.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(Browsername.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			System.out.println("Provide a valid Browsername");
		}

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String title =driver.getTitle();
		if(title.equals("Demo Web Shop")) {
			System.out.println("verified title successfully");
		}
		else {
			System.out.println("Title not verified");
		}
		
		driver.close();
	}

}
