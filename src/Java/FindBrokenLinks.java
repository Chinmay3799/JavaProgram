package Java;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class FindBrokenLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		
        ChromeDriver  driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/broken-links.php");
		driver.manage().window().maximize();
	
		List <WebElement> links = driver.findElements(By.xpath("//div[@class='col-md-8 col-lg-8 col-xl-8']/p/a"));
		
		for(WebElement e: links) {
			
			String url = e.getAttribute("href");
			
			if(url!=null && !url.isEmpty()) {
			try {	
				URL u = new URL(url);
				HttpURLConnection huc = (HttpURLConnection) u.openConnection();
				huc.setRequestMethod("HEAD");
				huc.setConnectTimeout(2000);
				huc.setReadTimeout(2000);
				huc.connect();
				
				int response = huc.getResponseCode();
				
				if(response>300) {
					System.out.println(url +" "+ "is not valid");
				}else {
					System.out.println(url +" "+ "is valid");
				}
			}catch(Exception e1) {
				e1.printStackTrace();
			}
			}
		//	
		}

		driver.quit();
	}

}
