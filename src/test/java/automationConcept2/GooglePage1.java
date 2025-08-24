package automationConcept2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GooglePage1
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.google.com/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
	    List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
	    System.out.println(list.size());
	     
	    for(WebElement option: list)
	    {
	    	 String value = option.getText();
	    	 System.out.println(value);       // to print all the element on the console we have to comment out below if condition
	    	 
	    	 
	    	 if(value.equals("selenium download"))
	    	 {
	    		 option.click();
	    	 }
	    	       
	    }
	    

	}

}
