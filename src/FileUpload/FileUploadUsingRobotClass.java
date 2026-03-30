package FileUpload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadUsingRobotClass {

	public static void main(String[] args) throws AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// if it is not working go with action class to click the uploadfile
		// 1. Locate the upload button and click it to open the window
		WebElement fileupload = driver.findElement(By.xpath("//input[@id=\"uploadfile\"]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", fileupload);
		js.executeScript("arguments[0].click();", fileupload);

		//----------------------------------------------------
		
		// Using Robot class Upload the file 
		// 1. Store the file path in the Clipboard (Ctrl + C)
		// we need to use stringselection class becouse our path is in string
		StringSelection filepathselection = new StringSelection("D:\\Test.txt");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepathselection, null);

		// 2. Create Robot class Instance
		Robot rb = new Robot();
		rb.delay(3000); // Wait for the Windows popup to fully appear

		// 3. Press Ctrl + V to paste the path
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);

		// Release keys
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);

		// 4. Press Enter to confirm the upload
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);

		System.out.println("File uploaded using Robot Class successfully!");

		// driver.quit();
	}

}
