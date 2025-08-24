package automationConcept1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AutoSuggestMakeMyTripDropdown
{

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.makemytrip.com/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    
	 // Close the initial login/signup pop-up by clicking outside
        Thread.sleep(3000);  
        Actions action = new Actions(driver);
        action.moveByOffset(10, 10).click().build().perform(); // click somewhere on screen to close popup

	    
	    driver.findElement(By.xpath("//input[@id='fromCity']")).sendKeys("Ranchi");
	    Thread.sleep(3000);
	    action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
	    
	   
	    driver.findElement(By.xpath("//input[@id='toCity']")).sendKeys("Hyderabad");
	    Thread.sleep(3000);
	    action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
	    
	    driver.findElement(By.xpath("//div[@aria-label='Fri Aug 15 2025']//p[contains(text(),'15')]")).click();
	    
	    Thread.sleep(3000);
	   driver.findElement(By.xpath("//a[normalize-space()='Search']")).click();
	    

	}

}
