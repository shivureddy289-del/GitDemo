package Practice;

/*
 * 	Dynamic Table page for Automation Testing Practice
	Below you see a table where columns and rows change their position upon page reload.
	Values in cells are random
	Scenario:
	For Chrome process get value of CPU load.
	Compare it with value in the yellow label.
 */

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_DynamicTable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		System.out.println("Number of rows:" + rows.size());

		for (int r = 1; r <= rows.size(); r++) {
			// identifying 4th row 1st colomn insted of hardcoding like tr[4] we are passing
			// tr["+r+"]
			WebElement name = driver
					.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr[" + r + "]//td[1]"));
			//System.out.println(name.getText());

			if (name.getText().equals("Chrome")) {
				String cpuLoad = driver			//we can use= //td[text()="Chrome"]//following-sibling::*[4] 
						.findElement(By.xpath("//td[text()=\"Chrome\"]//following-sibling::*[contains(text(),\"%\")]"))
						.getText();
				String value = driver.findElement(By.xpath("//p[@id=\"chrome-cpu\"]")).getText();

				if (value.contains(cpuLoad)) {
					System.out.println("cpuLoad of Chrome is equal.");
				} else {
					System.out.println("cpuLoad of Chrome is Not equal.");
				}
				break;
			}

		}
		
		driver.quit();

	}

}
