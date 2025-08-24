package automationConcept1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFilesUsingRobotClass
{

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		//  using sendkeys method(sendkeys method only used when type="file" is there in html)
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//input[@id='uploadfile']")).sendKeys("G:\\Java Automation\\test.txt");
//		Thread.sleep(3000);
		
		
		
  
    // using Robot class 
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();" , driver.findElement(By.xpath("//input[@id='uploadfile']")));
	StringSelection filePath = new StringSelection("G:\\\\Java Automation\\\\test.txt");
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
    Robot robot = new Robot();
    
    
    robot.keyPress(KeyEvent.VK_CONTROL);
    robot.keyPress(KeyEvent.VK_V);
    robot.keyRelease(KeyEvent.VK_V);
    robot.keyRelease(KeyEvent.VK_CONTROL);
    
    Thread.sleep(3000);
    robot.keyPress(KeyEvent.VK_ENTER);
    robot.keyRelease(KeyEvent.VK_ENTER);
    
  //  driver.close();
  	
		
		

	}

}
