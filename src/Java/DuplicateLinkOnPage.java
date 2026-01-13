package Java;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DuplicateLinkOnPage {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeOptions co = new ChromeOptions();
	//	co.addArguments("--disable-notifications");
     	co.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		URL huburl = URI.create("http://localhost:4444/ui/#").toURL();
		WebDriver driver = new ChromeDriver(co);
	//WebDriver driver = new RemoteWebDriver(huburl,co);	
		driver.get("https://makemytrip.com");
		driver.manage().window().maximize();
		String mainwindow = driver.getWindowHandle()
;		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='commonModal__close']")));
		
	Set<String> windows=	driver.getWindowHandles();
	
	for(String s : windows) {
		if(!s.equals(mainwindow)) {
			driver.switchTo().window(s);
			driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		}
	}
		
		
		Thread.sleep(3000);
	//	js.executeScript("document.body.style.zoom='75%'");
	WebElement color =	driver.findElement(By.xpath("//h2[@class='fontFamilyHeading allCardsHeader']"));
String c=	color.getCssValue("color");
 String ac = Color.fromString(c).asHex() ;
	System.out.println("actual color is "+ac);
		List <WebElement> links = driver.findElements(By.tagName("a"));
		
		Set <String> UElement = new HashSet<>();
		
		Set <String> DElement = new HashSet<>();
		
		for(WebElement e:links) {
			String name = e.getText();
			if(!UElement.add(name)) {
				DElement.add(name);
			}
		}
		System.out.println(DElement);
		driver.quit();
	}
 
}
