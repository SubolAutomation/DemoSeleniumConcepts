package automationConcept1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//Auto Suggest (also called Auto Complete) is a feature in web applications where a dropdown list of suggestions appears as soon as you start typing in an input box.



public class AutoSuggestRedBus
{

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.redbus.com/online-tickets/bus-ticket-booking");
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	 // Enter "From" city
        WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("txtSource")));
        fromInput.sendKeys("Bangalore");
        Thread.sleep(1000);                      // wait for autosuggest
        fromInput.sendKeys(Keys.ENTER);

      // Enter "To" city
        WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("txtDestination")));
        toInput.sendKeys("Chennai");
        Thread.sleep(1000);                    // wait for autosuggest
        toInput.sendKeys(Keys.ENTER);

        
        // Select onward date
         driver.findElement(By.id("txtOnwardCalendar")).click();
        
        // Click a date (e.g., 15th of the current month)
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='onward']//span[contains(@class,'')][normalize-space()='15']"))).click();

      // Click Search Buses
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Search Buses']")));
        searchBtn.click();
        
       //  Wait for search results
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bus-items")));

        System.out.println("Bus search completed successfully.");

        // Close browser
        driver.quit();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
	    
	}

}