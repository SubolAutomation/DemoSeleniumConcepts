package automationConcept1;

// IsDisplayed method is used to if a particular webElement is displayed on that web page or not ex button web Element
import org.openqa.selenium.By;

// IsDisplayed method we can check is particular webElement is displayed on that web page or not ex button webElement

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedMethod 
{

public static void main(String[] args)
{
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    boolean value = driver.findElement(By.xpath("//input[@class='gsc-search-button'][@value='Search']")).isDisplayed();
	    System.out.println(value);
	    
	    driver.quit();

}


}
