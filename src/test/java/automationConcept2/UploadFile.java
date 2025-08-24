package automationConcept2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoqa.com/upload-download");
	
 //  using sendkeys method(sendkeys method only used when type="file" is there in html)
	
	 driver.findElement(By.xpath("//input[@id='uploadFile']")).sendKeys("G:\\AUTOMATION\\Subol_Kumhar_Profile.pdf");
	
	// To  click on  choose file
	WebElement element = driver.findElement(By.xpath("//input[@id='uploadFile']"));
	Actions act = new Actions(driver);
	act.moveToElement(element).click().perform();
	
	// using Robot class
	Robot rb = new Robot();
	
	//  copy file to  clipboard
	StringSelection filepath = new StringSelection("G:\\AUTOMATION\\Subol_Kumhar_Profile.pdf");
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepath, null);
	
	// press CTRL  and  V   
	rb.keyPress(KeyEvent.VK_CONTROL);
	rb.keyPress(KeyEvent.VK_V);
	
	// Release  CTRL  and  V  
	rb.keyRelease(KeyEvent.VK_CONTROL);
	rb.keyRelease(KeyEvent.VK_V);
	
  // press enter	
	rb.keyPress(KeyEvent.VK_ENTER);
	
//  Release enter	
	rb.keyRelease(KeyEvent.VK_ENTER); 
	
	}

}

