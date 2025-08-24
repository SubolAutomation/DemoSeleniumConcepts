package automationConcept2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectSingleDropDownElementAtATime {

	public static void main(String[] args) throws InterruptedException {
		
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("http://omayo.blogspot.com/");
    
    
    // select single element in a Dropdown at a time 
    WebElement element = driver.findElement(By.id("drop1"));
    Select select = new Select(element);
    select.selectByVisibleText("doc 1");
    Thread.sleep(3000);
       
       
       
       
       // Print all the dropdown webElement from a Web Page
       List<WebElement>  drplist = driver.findElements(By.xpath("//select[@id='drop1']/option"));
       System.out.println(drplist.size());
                
       for(WebElement link : drplist)
       {
           String value = link.getText();
           System.out.println(value);
       }
                         
     
              driver.quit();
     
     
     
	}

}
