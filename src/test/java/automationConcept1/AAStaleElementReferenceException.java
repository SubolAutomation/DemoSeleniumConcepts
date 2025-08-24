package automationConcept1;

// StaleElementReferenceException in Selenium occurs when the element you are trying to interact with is no longer attached to the DOM
// 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AAStaleElementReferenceException
{

public static void main(String[] args)
{
	
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    WebElement textarea = driver.findElement(By.id("ta1"));
	    textarea.sendKeys("Automation Testing");
	    
	    driver.findElement(By.linkText("onlytestingblog")).click();
	    
	    driver.navigate().back();
	    
	      textarea = driver.findElement(By.id("ta1"));    // again need to mention here bcoz getting  StaleElementReferenceException
	      textarea.clear();
	    
	    driver.quit();

}

}
