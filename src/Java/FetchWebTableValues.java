package Java;


import java.io.Serializable;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FetchWebTableValues{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		ChromeOptions co = new ChromeOptions();
		//co.addArguments("--disable-notifications");
		co.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		WebDriver driver = new ChromeDriver(co);
		
		JavascriptExecutor js = JavascriptExecutor (driver);
	//	js.executeScript("arguements[0].value='text'", row);
		
		driver.get("https://cosmocode.io/automation-practice-webtable/");
		Dimension dim = new Dimension(1200,800);
		driver.manage().window().setSize(dim);
		List <WebElement> row = driver.findElements(By.xpath("//table/tbody/tr"));
		
		List <WebElement> col = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		
		System.out.println("row size is "+ row.size());
		System.out.println("col size is "+ col.size());
		
		for(int i=2;i<=row.size();i++) {
			for(int j=1;j<=col.size();j++) {
			String text =	driver.findElement(By.xpath("//table/tbody/tr["+i+"]/td["+j+"]")).getText();
			System.out.print(text+"  ");
			}
			System.out.println();
		}
		driver.quit();
		
	}

	private static JavascriptExecutor JavascriptExecutor(WebDriver driver) {
		// TODO Auto-generated method stub
		return null;
	}

}
