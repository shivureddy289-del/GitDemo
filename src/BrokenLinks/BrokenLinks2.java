package BrokenLinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrokenLinks2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Thread.sleep(3000);
		
		// 2. Wait until the links are actually present in the DOM
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.tagName("a")));
		
		// Now you can safely find the links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		//Prints the total count of link elements found on the page
		System.out.println("No of Links: "+links.size());
		
		List<String>urlList =new ArrayList<>();
		
		//Loops through every individual link found in the links list one by one.
		for(WebElement link : links) {
			String url = link.getAttribute("href"); // "extract the URL
			urlList.add(url);
		//	VerifyBrokenLink(url); //Cheking each link alive or ded
		}
		
		urlList.parallelStream().forEach(link-> VerifyBrokenLink(link));
		
	}
	
	public static void VerifyBrokenLink(String linkUrl) {
		try {
			URL url = new URI(linkUrl).toURL();//Converts the link string into a URI..and then a URL object to handle network connections.
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection(); //Creates a connection object to communicate with the server without using the browser.
			httpUrlConnection.setConnectTimeout(5000); //establishing a connection timeout
			httpUrlConnection.connect(); //Sends the actual request to the server to check the link's status.
			
			// 1. Capture the status code
	        int statusCode = httpUrlConnection.getResponseCode();
	        
	        // 2. Print the status code along with the message
	        if (statusCode >= 400) {
	            System.out.println(linkUrl + " ---> Status Code: " + statusCode + " (" + httpUrlConnection.getResponseMessage() + ") is a Broken Link");
	        } else {
	            System.out.println(linkUrl + " ---> Status Code: " + statusCode + " (" + httpUrlConnection.getResponseMessage() + ")");
	        }
		}
		catch(Exception e) {
			
		}
		
	}

}
