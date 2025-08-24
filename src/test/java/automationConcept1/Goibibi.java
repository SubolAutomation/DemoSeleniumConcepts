package automationConcept1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Goibibi 
{

public static void main(String[] args) throws InterruptedException 
{
	  WebDriver driver= new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.goibibo.com/flights/");
	  
	  
	  Thread.sleep(3000);      
	  driver.findElement(By.xpath("//span[@class='sc-gsFSXq bGTcbn']")).click();
	  Thread.sleep(3000);  
	  driver.findElement(By.xpath("(//p[text()='Enter city or airport'])[1]")).click();
	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Ranchi");
	  Thread.sleep(3000); 
	  driver.findElement(By.xpath("//span[text()='Ranchi, India']")).click();
      Actions action = new Actions(driver);
      action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
	  action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).build().perform();

}

}
