package automationConcept1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles1
{

public static void main(String[] args) throws InterruptedException 
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://omayo.blogspot.com/");
	driver.findElement(By.xpath("//a[text()='SeleniumTutorial']")).click();
		
    Set<String>  windowIds = driver.getWindowHandles();
    
    for(String windowid: windowIds )
    {
    	driver.switchTo().window(windowid);
    	Thread.sleep(3000);
    	driver.findElement(By.xpath("//a[text()='What is Selenium?']")).click();
    	driver.switchTo().window(windowid);
    	Thread.sleep(3000);
    	driver.findElement(By.xpath("//input[@id='alert1']")).click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
        driver.quit(); 		

    }
    
        
}
}
