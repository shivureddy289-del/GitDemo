package HandleWindows;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandles {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/");
		driver.manage().window().maximize();
		String tab1 = driver.getWindowHandle();
		System.out.println(driver.getTitle());

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		String tab2 = driver.getWindowHandle();

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://learning.postman.com/docs/tests-and-scripts/write-scripts/variables-list/");
		driver.manage().window().maximize();
		String tab3 = driver.getWindowHandle();
	
		
		Set<String> allwind = driver.getWindowHandles();
		
		
		//1st Approach
		/*
		Iterator<String> it =allwind.iterator();
		String parent =it.next();
		String child1 = it.next();
		String child2 = it.next();
		
		System.out.println("Parent window id:"+parent);
		System.out.println("child1 ID:"+child1);
		System.out.println("child2 ID:"+child2);
		*/
		

		//Aproach2
		
		List<String> WindowIdList = new ArrayList<>(allwind);
		/*
		String Parent1 = WindowIdList.get(0);
		String child1 = WindowIdList.get(1);
		String child2 = WindowIdList.get(2);
		
		System.out.println("Parent Window ID: "+Parent1);
		System.out.println("Child Window1 ID: "+child1);
		System.out.println("Child Window2 ID: "+child2);
		
		
		driver.switchTo().window(Parent1);
		System.out.println("Parent Window title: "+driver.getTitle());
		
		driver.switchTo().window(child1);
		System.out.println("Child Window1 title: "+driver.getTitle());
		
		driver.switchTo().window(child2);
		System.out.println("Child Window2 title: "+driver.getTitle());
		*/

		for (String winid : WindowIdList) {

			String title = driver.switchTo().window(winid).getTitle();
		//	System.out.println(title);
			if(title.equals("Demo Web Shop")||title.equals("DEMOQA")) {
				driver.close();
			}
			
		}
		
		driver.switchTo().window(tab3);
	

	}

}
