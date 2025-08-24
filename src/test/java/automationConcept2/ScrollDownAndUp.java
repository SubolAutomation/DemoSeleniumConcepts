package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownAndUp
{

public static void main(String[] args) throws InterruptedException
{
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
    driver.get("http://omayo.blogspot.com/");
	Thread.sleep(3000);
    JavascriptExecutor jse = (JavascriptExecutor)driver;
    jse.executeScript("window.scrollBy(0,800)");   // page is scroll down
    Thread.sleep(3000);
    jse.executeScript("window.scrollBy(0,-800)");  // page is scroll up
     
    
    // scroll down to an element using Selenium until it is visible  
    Thread.sleep(5000);
    WebElement element = driver.findElement(By.xpath("//input[@id='dte']"));
    jse.executeScript("arguments[0].scrollIntoView();",  element);
      
    
    // to scroll from top to botton
    jse.executeScript("window.scrollBy(0,document.body.scrollHeight)");
      
}

}
