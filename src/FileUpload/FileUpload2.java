package FileUpload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload2 {

	public static void main(String[] args) {

		// Suppose File is Not their in my system or computer, rather it is their in my
		// project workspace how can we upload the file

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		// Get the location of your current project (or) get the project path
		String projectPath= System.getProperty("user.dir"); //This statement retrieves the path of the project
		
		
		
		driver.findElement(By.xpath("//input[@id=\"uploadfile\"]")).sendKeys(projectPath+"\\Files\\sample1.txt");
		
		driver.quit();
		
	}

}
