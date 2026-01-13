package Java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Priority {

	@Test(priority=0)
	void Atesta() {
		System.out.println("zero and A");
	}
	@Test
	void Atest() {
		System.out.println("no prio and A");
	}
	
	@Test
	void atest() {
		System.out.println("no prio and a");
	}
	@Test(priority=-1)
	void Atesting() {
		System.out.println("minus prio and A");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	}

}
