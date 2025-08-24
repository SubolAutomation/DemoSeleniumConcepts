package automationConcept1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutoSuggestFlightBooking
{

public static void main(String[] args)
{
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.goibibo.com/flights/");
	
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    Actions actions = new Actions(driver);
    
    
  // Close login popup if it appears
    try
    {
        WebElement closeLoginPopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='logSprite icClose']")));
        closeLoginPopup.click();
    } catch (Exception e)
    {
        // ignore if popup not present
    }
    
    
 // Click on "From" input
    WebElement fromCityBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'From')]")));
    fromCityBox.click();
    
 // Type and select source city (Ranchi)
    WebElement inputFrom = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));
    inputFrom.sendKeys("Ranchi");
    WebElement ranchiOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Ranchi, India']")));
    ranchiOption.click();
    
    // Type and select destination city (Delhi)
    WebElement inputTo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));
    inputTo.sendKeys("Delhi");
    WebElement delhiOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='New Delhi, India']")));
    delhiOption.click();
    
 // Pick departure date (e.g., 15th of next month)
    WebElement datePick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Fri Aug 15 2025']//p[@class='fsw__date'][normalize-space()='15']"))); 
    datePick.click();

 // Click on Search button
    WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.className("//span[@class='sc-12foipm-72 ezNmSh']")));
    searchButton.click();
    
 // Wait for flight results to load
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Fare Summary')]"))); // or any element from results page

    System.out.println("Flight search completed successfully.");

    // Close browser
      driver.quit();
    
	  
}

}
