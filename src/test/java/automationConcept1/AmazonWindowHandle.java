package automationConcept1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.id("twotabsearchtextbox")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("hp");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='s-heavy'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(), ' Electronics ')]")).click();
		
		 Actions action = new Actions(driver);
		 WebElement element = driver.findElement(By.xpath("(//span[contains(text(), 'Mobiles & Accessories')])[1]"));
		 action.moveToElement(element).build().perform();
		 Thread.sleep(2000);
		 WebElement element1 = driver.findElement(By.xpath("(//a[text()='Apple'])[1]"));
		 action.moveToElement(element1).click().build().perform();
		 
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//img[@alt='Apple iPhone 13 (128GB) - Starlight']")).click();
		 
		
		 Set<String> handles = driver.getWindowHandles();
		 Iterator it= handles.iterator();
		 String parentid = (String) it.next();
		 String childid= (String) it.next();
		 driver.switchTo().window(childid);
	     driver.findElement(By.xpath("//a[contains(text(),'apple')]")).click(); 
	     
	     // scroll the page until your account
	     element = driver.findElement(By.xpath("//a[contains(text(), 'Your Account')]"));
	     JavascriptExecutor jse = (JavascriptExecutor) driver;
		 jse.executeScript("arguments[0].scrollIntoView(true);",element);
	     
		 Thread.sleep(2000);
	     driver.findElement(By.xpath("//a[contains(text(), 'Your Account')]")).click();
	     driver.findElement(By.xpath("//span[text()='Track, return, or buy things again']")).click();
	     
	     
	     Thread.sleep(2000);
		 driver.findElement(By.id("ap_email")).sendKeys("8809959072");
		 driver.findElement(By.id("continue")).click();
		 driver.findElement(By.id("ap_password")).sendKeys("subol@12345");
		 driver.findElement(By.id("signInSubmit")).click();
		 
		 driver.findElement(By.xpath("//span[@class='a-dropdown-prompt'] ")).click();
		 driver.findElement(By.xpath("(//a[@class='a-dropdown-link'])[4]")).click();
	}

}

