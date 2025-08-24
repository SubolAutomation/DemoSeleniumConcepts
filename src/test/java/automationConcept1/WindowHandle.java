package automationConcept1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {

public static void main(String[] args) throws InterruptedException
{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://retail.onlinesbi.sbi/retail/login.htm");
		
		driver.findElement(By.xpath("//a[contains(text(), 'How Do I (Help)')]")).click();
		
		 Set<String>  windowId = driver.getWindowHandles();
		 Iterator<String> itr = windowId.iterator();
		 String parentid = itr.next();
		 String childid = itr.next();
		 driver.switchTo().window(childid);
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//span[text()='Sitemap'])[3]")).click();
		 driver.switchTo().window(parentid);
		
		driver.findElement(By.xpath("(//a[contains(text(),'CONTINUE TO LOGIN')])[1]")).click();
		driver.findElement(By.id("username")).sendKeys("subol123");
		driver.findElement(By.id("label2")).sendKeys("Subol@123");
		Thread.sleep(2000);
		driver.findElement(By.name("optionOfCaptcha")).click();
		

		
	// using for-each loop	
		
/*		
		String parent = driver.getWindowHandle();
		Set<String> handles = driver.getWindowHandles();

		for (String h : handles) 
		{
		    if (!h.equals(parent))
		    {
		        driver.switchTo().window(h);
		    }
		}
*/		 

		
		
		
}

}
