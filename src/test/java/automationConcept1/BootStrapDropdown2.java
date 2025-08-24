
package automationConcept1;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropdown2
{

public static void main(String[] args)
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	    driver.findElement(By.xpath("//div[@class='single_tab_div resp-tab-content resp-tab-content-active']/p/select")).click();
	    List<WebElement> list = driver.findElements(By.xpath("//div[@class='single_tab_div resp-tab-content resp-tab-content-active']/p/select/option"));
	    System.out.println("Total No of Country:" +list.size());
	    
	    
	    for(WebElement  option: list)
	    {
	    	 String value = option.getText();
	    	 System.out.println(value);
	    	 if(value.equals("Brazil"))
	    	 {
	    		 option.click();
    	     }
	     }
	    
	         driver.close();
	   
}

}
