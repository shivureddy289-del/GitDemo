package BrokenLinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Thread.sleep(3000);
		
		//Finds all anchor tags on the page and stores them in a list.
		List<WebElement>links =driver.findElements(By.tagName("a"));
		
		//Prints the total count of link elements found on the page
		System.out.println("No of Links: "+links.size());
		
		//Loops through every individual link found in the links list one by one.
		for(WebElement link : links) {
			String url = link.getAttribute("href"); // "extract the URL
			VerifyBrokenLink(url); //Cheking each link alive or ded
		}
		
	}
	
	public static void VerifyBrokenLink(String linkUrl) {
		try {
			URL url = new URI(linkUrl).toURL();//Converts the link string into a URI..and then a URL object to handle network connections.
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection(); //Creates a connection object to communicate with the server without using the browser.
			httpUrlConnection.setConnectTimeout(5000); //establishing a connection timeout
			httpUrlConnection.connect(); //Sends the actual request to the server to check the link's status.
			
			if(httpUrlConnection.getResponseCode()>=400) {
				System.out.println(linkUrl + " ---> "+httpUrlConnection.getResponseMessage()+" is Broken Link");
			}
			else {
				System.out.println(linkUrl + " ---> "+httpUrlConnection.getResponseMessage());
			}
		}
		catch(Exception e) {
			
		}
		
	}

}
