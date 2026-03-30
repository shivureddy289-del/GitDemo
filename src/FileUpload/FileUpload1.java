package FileUpload;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload1 {

	public static void main(String[] args) {

		// 1. Define the path where your file is located
		String filePath = "D:\\Test.txt";

		// 2. Create a File object (This is like pointing your finger at the file)
		File file = new File(filePath);

		// 3. The Logic: Check if the file actually exists on your hard drive
		if (file.exists()) {

			// If file is there, start the browser and upload
			WebDriver driver = new ChromeDriver();
			driver.get("https://omayo.blogspot.com/");
			driver.manage().window().maximize();

			driver.findElement(By.xpath("//input[@id=\"uploadfile\"]")).sendKeys(filePath);

			System.out.println("Success: File has been uploaded!");

			// driver.quit(); // Uncomment this to close browser automatically
		} else {
			// If file is NOT there, don't even open the browser
			System.out.println("Error: The file '" + filePath + "' was not found on your computer.");
		}

	}

}
