package automationConcept1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	    public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//input[@name='q']")).sendKeys("cameras");
	    Actions act= new Actions(driver);
	    act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[text()='SONY Alpha ILCE-6100Y APS-C Mirrorless Camera with Dual...']")).click();
	    Thread.sleep(3000);
	     Set<String> handles = driver.getWindowHandles();
		 Iterator it= handles.iterator();
		 String parentid = (String) it.next();
		 String childid= (String) it.next();
		 driver.switchTo().window(childid);
	    
	    WebElement value = driver.findElement(By.xpath("//div[@class='_1kidPb']/span[3]"));
	    act.moveToElement(value).build().perform();
	    
	    WebElement value1 = driver.findElement(By.xpath("//a[text()='T-Shirts']"));
	    act.moveToElement(value1).click().build().perform();
	    
	    
	   
	}
}
