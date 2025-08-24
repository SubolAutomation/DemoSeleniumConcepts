package automationConcept1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AjaxCall
{

public static void main(String[] args)
{
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    driver.findElement(By.className("dropbtn")).click();
	    
	    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    
	     WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Facebook")));
	     element.click();
	     driver.quit();
	   
	    
//How do you handle asynchronous web applications (AJAX calls)?  Asynchronous JavaScript And XML.   
//Use Explicit Wait
	    
//It allows a webpage to update parts of the page without reloading the whole page.
//Example: When you type in Google search, suggestions drop down dynamically without reloading the page → that’s AJAX.	    
//So in Selenium, the problem is:
//Page doesn’t reload, but elements may take time to appear/update after an AJAX request.
//If you try to interact immediately, Selenium may throw NoSuchElementException or StaleElementReferenceException.	    
	    
	    
	    
	    

	}

}
