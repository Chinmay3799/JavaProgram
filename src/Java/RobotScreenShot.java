package Java;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;


import io.github.bonigarcia.wdm.WebDriverManager;

public class RobotScreenShot {

	public static void main(String[] args) throws AWTException, IOException {
		// TODO Auto-generated method stub
        WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Robot rb = new Robot();
	Dimension dm =	Toolkit.getDefaultToolkit().getScreenSize();
		Rectangle reac = new Rectangle(dm);
	BufferedImage bufferedimage = rb.createScreenCapture(reac);
	String sspath = System.getProperty("user.dir")+"//target//robo.png";
	ImageIO.write(bufferedimage,"png", new File(sspath));
	
	
	WebElement e = driver.findElement(By.id("login"));
	// TO SCROLLPAGE	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguements[0].scrollIntoView();",e);
	
		
	}

}
