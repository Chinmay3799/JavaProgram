package Java;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkOpenInNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.irctc.co.in/nget/train-search");
		 driver.manage().window().maximize();
	//	 WebElement search = driver.findElement(By.name("search_query"));
	//	 search.sendKeys("mobiles" + Keys.ENTER);
		 
		 List <WebElement> links = driver.findElements(By.xpath("//div[@class='iconsection']/ul/li/a"));
		 System.out.println("total links on page are "+ links.size());
		 
		 
		 String mainWindow = driver.getWindowHandle();
		
		 for (int i = 0; i < links.size(); i++) {
             WebElement link = links.get(i);
             String href = link.getAttribute("href");

             if (href != null && !href.isEmpty()) {
                 // Open link in a new tab using Ctrl + Click (or Cmd + Click on macOS)
                 Keys openInNewTab = Keys.CONTROL; // Use Keys.COMMAND for macOS
                 link.sendKeys(openInNewTab, Keys.RETURN);

                 // Wait for the new tab to open
                 Set<String> allWindows = driver.getWindowHandles();
                 for (String window : allWindows) {
                     if (!window.equals(mainWindow)) {
                         driver.switchTo().window(window);
                         break;
                     }
                 }

                 // Get and print the title of the opened webpage
                 System.out.println("Link " + (i) + " Title: " + driver.getTitle());

                 // Close the current tab
                 driver.close();
                 

                 // Switch back to the main window
                 driver.switchTo().window(mainWindow);

				}
				}
		 
		 
	}

}
