package automationConcept1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandler 
{

public static void main(String[] args) throws InterruptedException
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://omayo.blogspot.com/");
	driver.findElement(By.xpath("//a[text()='SeleniumTutorial']")).click();
		
    Set<String>   windowId = driver.getWindowHandles();
    Iterator<String>  itr = windowId.iterator();
    String parentID = itr.next();
    String childID = itr.next();
    
    driver.switchTo().window(childID);
    Thread.sleep(3000);
    driver.findElement(By.xpath("//a[text()='What is Selenium?']")).click();
    
    driver.switchTo().window(parentID);
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@id='alert1']")).click();
    Alert alert = driver.switchTo().alert();
    alert.accept();
    driver.quit();     
             

}

}
