package automationConcept1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BootstrapDropdown
{

public static void main(String[] args) throws InterruptedException
{
	
//To handle "Show Notifications" pop-ups (browser-level permission prompts) in Selenium automation. 
//you must disable them using browser options before the browser opens.

	 // Create ChromeOptions to disable notifications
       ChromeOptions options = new ChromeOptions();
       options.addArguments("--disable-notifications");
    
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		driver.get("https://www.hdfcbank.com/");
	
		//click on search product type
		driver.findElement(By.xpath("//div[@class='drp1']")).click();
	
		
		//capture all the elements in a List and store in a variable  
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class='dropdown1 dropdown-menu']/li"));
		System.out.println("total no of element is: " +list.size());
		           
		   for(WebElement option: list)
		   {
		        String value = option.getText();
		        if(value.equals("Accounts"))
		        {
		    	    option.click();	    
		        }
		      
		   }
		   
		    
		   //click on select product
		   driver.findElement(By.xpath("//div[@class='drp2']")).click();
		  
		   
		   //capture all the elements in a List and store in a variable 
		   List<WebElement> list1 = driver.findElements(By.xpath("//ul[@class='dropdown2 dropdown-menu']/li"));
		   System.out.println("total no of element is: " + list1.size());
		   
		   for(WebElement option1: list1)
		   {
			     String value1 = option1.getText();
		         if(value1.equals("Savings Accounts"))
			     {
				     option1.click();
			     }
			  
		   }
		       
		     Thread.sleep(2000);
		     driver.findElement(By.xpath("//a[text()='Apply online']")).click();
		     
		           
  }
	
}