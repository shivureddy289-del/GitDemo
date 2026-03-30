package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowser {
		
	public static void main(String[] args) {
		
		 WebDriver driver = null;
		
		String Browsername ="edge";
		
		if(Browsername.equalsIgnoreCase("chrome")){
			driver = new ChromeDriver();
		}
		
		else if(Browsername.equalsIgnoreCase("firefox")) {
			driver =new FirefoxDriver();
		}
		
		else if(Browsername.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		
		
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

}
