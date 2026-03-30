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

public class Brokenlinks {

	public static void checkBrokenLink(String linkurl) {
		try {
			URL url = new URI(linkurl).toURL();
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(5000);
			httpUrlConnection.connect();

			if (httpUrlConnection.getResponseCode() >= 400) {
				System.out.println(linkurl + " ---> " + httpUrlConnection.getResponseMessage() + " is a Broken Link ");
			}
			else {
				System.out.println(linkurl + " ---> " + httpUrlConnection.getResponseMessage());
			}
		} catch (Exception e) {

		}
	}

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Thread.sleep(3000);
		

		List<WebElement> links = driver.findElements(By.tagName("a"));

		System.out.println("No of Links are: " + links.size());
		
		List<String>urlList =new ArrayList<>();

		for (WebElement link : links) {
			String url = link.getAttribute("href");
			urlList.add(url);
		}
		
		urlList.parallelStream().forEach(link-> checkBrokenLink(link));

		
		driver.quit();
	}
	
}
