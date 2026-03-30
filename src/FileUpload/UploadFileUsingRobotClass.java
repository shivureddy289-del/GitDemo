package FileUpload;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UploadFileUsingRobotClass {

	public static void main(String[] args) throws AWTException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement fileupload = driver.findElement(By.xpath("//input[@id=\"uploadfile\"]"));
		// Using Actionclass we can perform click action
		// The Actions class in Selenium uses the Builder Pattern
		Actions ac = new Actions(driver);
		ac.moveToElement(fileupload).click().perform();
		
		//----------------------------------------
		
		//using Robot class
		// 2. Store the file path in the Clipboard (Ctrl + C)
		// we need to use stringselection class becouse our path is in string
		StringSelection filepathselection = new StringSelection("D:\\Test.txt");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepathselection, null);

		// 3. Create Robot class Instance
		Robot rb = new Robot();
		rb.delay(3000); // Wait for the Windows popup to fully appear

		// 4. Press Ctrl + V to paste the path
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);

		// Release keys
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);

		// 5. Press Enter to confirm the upload
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);

		System.out.println("File uploaded using Robot Class successfully!");
		
		driver.quit();

	}

}


//-----------------------------------------------------------------------------

/*if suppose file is in our current project directory then we should go with
 * 
 * // 1. Get the dynamic path of your project
    String projectPath = System.getProperty("user.dir");

// 2. Combine it with the relative path to your file
// Use File.separator to make it work on both Windows and Mac/Linux
   String fullPath = projectPath + "\\files\\Test.txt"; 

// 3. Store the dynamic path in the Clipboard
   StringSelection filepathselection = new StringSelection(fullPath);
   Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepathselection, null);

 */
 
