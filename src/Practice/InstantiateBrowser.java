package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class InstantiateBrowser {

	public static void main(String[] args) {
		
		ChromeOptions copt = new ChromeOptions();
		copt.addArguments("--start-maximized"); // bydefoult it will open maximize
		copt.addArguments("--incognito");
		copt.addArguments("--headless"); // we go for headless mood  when our script and application statble
		copt.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"}); // it will not print "Chrome is being controlled by automated test software"
		
		WebDriver driver = new ChromeDriver(copt);
		driver.get("https://www.amazon.in/");

	}

}

// what chromoption class will do what is the benifits of chromeoption class why we use it
/* 1) i can open my browser in headless mood
 * 2) i can open my browser in maximize by defoult
 * 3) i can remove the automation message (when i launch the browser i get "Chrome is being controlled by automated test software"
 */
 
