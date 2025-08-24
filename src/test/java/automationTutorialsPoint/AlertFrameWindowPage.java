package automationTutorialsPoint;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertFrameWindowPage
{

public static void main(String[] args) throws InterruptedException
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@id='headingThree']")).click();
		
		
		// Browser window
        Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Browser Windows')]")).click();
		
		
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String parentid =  it.next();
		String childid=    it.next();
		driver.switchTo().window(childid);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(), 'Selenium Tutorial')]")).click();
		driver.switchTo().window(childid);
		driver.close();
		
		
	    driver.switchTo().window(parentid);
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='New Window']")).click();
		
		Thread.sleep(2000);
		driver.switchTo().window(childid);
		Thread.sleep(2000);
		driver.close();
		
	    driver.switchTo().window(parentid);
	
		//Handling Alerts	
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Alerts')]")).click();
		Thread.sleep(2000);
		
		

	   // simple alert
		driver.findElement(By.xpath("//button[text()='Alert']")).click();
		Alert alert=driver.switchTo().alert();
		String textOnAlert = alert.getText();
		System.out.println(textOnAlert);
	    alert.accept();
	    
		
		// Alert appear after 5 second
	     Thread.sleep(2000);
		 driver.findElement(By.xpath("//button[@class='btn btn-primary'][@onclick='myMessage()']")).click();
		 Thread.sleep(6000);
		 Alert alert1=driver.switchTo().alert();
		 String textOnAlert1 = alert1.getText();
		 System.out.println(textOnAlert1);
		 Thread.sleep(2000);
		 alert1.accept();
		
		
		// confirmation alert
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-primary'][@onclick='myDesk()']")).click();
		Alert alert2=driver.switchTo().alert();
		alert2.accept();
		System.out.println(driver.findElement(By.xpath("//div[@id='desk']")).getText());
		
		
	    // prompt box alert
		driver.findElement(By.xpath("//button[@class='btn btn-primary'][@onclick='myPromp()']")).click();
		Alert alert3 = driver.switchTo().alert();
		String textOnAlert2 = alert3.getText();
		System.out.println(textOnAlert2);
		alert3.sendKeys("Automation Testing");
		Thread.sleep(2000);
		alert3.accept();
		
		
		// Frames
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Frames']")).click();
		
	   // driver.switchTo().frame("new-tab-sample.php");
		Thread.sleep(2000);
	    driver.findElement(By.partialLinkText("Selenium Tutori")).click();
	    
	    Thread.sleep(2000);
	    driver.findElement(By.partialLinkText("Selenium Tutori")).click();
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[text()=' Nested Frames']")).click();
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[text()=' Modal Dialogs']")).click();
		
	    driver.switchTo().window(parentid);
		
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'Small Modal')]")).click();
	    
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'Close')][@data-bs-target='#exampleModalToggle2']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'Large Modal')]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'Close')][@data-bs-target='#exampleModalLg']")).click();
		
		}

}
