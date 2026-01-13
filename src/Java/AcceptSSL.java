package Java;



import org.openqa.selenium.Dimension;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AcceptSSL {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//   WebDriverManager.chromedriver().setup();
	      
	        ChromeOptions options = new ChromeOptions();
	        options.setAcceptInsecureCerts(true);
 
	        WebDriver driver = new ChromeDriver(options);
	      
	        Dimension d = new Dimension(300,1080);
	        Point p = new Point(0,3000);
	        driver.manage().window().setPosition(p);
	        driver.manage().window().setSize(d);
	        driver.get("https://expired.badssl.com/");
	        Thread.sleep(4000);
	        driver.quit();
	        
	        
	        
	        	}

}
