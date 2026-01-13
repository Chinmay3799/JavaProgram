package Java;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DuplicateFromWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		driver.manage().window().maximize();
		List <WebElement> row = driver.findElements(By.xpath("//table/tbody/tr"));
		
		List <WebElement> col = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr/td[3]"));
		
		List <String> list = new ArrayList<>();
		for(WebElement cell: col) {
		String name=cell.getText();
		list.add(name);
		}
		
		HashMap<String, Integer> map= new HashMap<>();
		for(String s: list) {
			if(!map.containsKey(s)) {
				map.put(s, 1);
			}else
			{
				map.put(s, map.get(s)+1);
			}
		}
		System.out.println("Duplicate Numbers:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("Number: " + entry.getKey() + ", Count: " + entry.getValue());
            }
        }
        
        driver.quit();
		
	}

}
