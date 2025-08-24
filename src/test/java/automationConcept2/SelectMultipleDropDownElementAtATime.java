package automationConcept2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectMultipleDropDownElementAtATime
{

public static void main(String[] args) throws InterruptedException
{
		
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("http://omayo.blogspot.com/");
    
    
    // select Multiple element from Dropdown at a time 
    WebElement element = driver.findElement(By.xpath("//select[@id='multiselect1']"));
    Select select = new Select(element);
    select.selectByVisibleText("Volvo");
    select.selectByVisibleText("Swift");
    select.selectByVisibleText("Hyundai");
    select.selectByVisibleText("Audi");
    Thread.sleep(3000);
       
       
      driver.quit();
     
     
     
	}

}
