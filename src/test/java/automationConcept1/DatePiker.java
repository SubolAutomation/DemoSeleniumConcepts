package automationConcept1;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePiker 
{

public static void main(String[] args)      
{
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
     driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
 
     // using sendKeys() method
	//  driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("06/09/2025");   //mm//dd//yyyy
	 
	// using date picker 
     String year= "2026";
     String month= "April";
     String date= "25";
     
     driver.findElement(By.xpath("//input[@id='datepicker']")).click();    // open date picker 
     
     // select month & year
     while(true)
     {
    	 String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();    // return actual month
    	 String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();      //  return actual year
    	 
    	 if(currentMonth.equals(month) && currentYear.equals(year) )
    	 {
    		 break;
    	 }
    	 
    	 driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();   // next buttton
     }
     
     
      // select date
      List<WebElement>  dates  = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
      for(WebElement dt: dates)
      {
    	  String value = dt.getText();
    	  if(value.equals(date))
    	  {
    		  dt.click();
    		  break;
    	  }
      }
      
         driver.close();
     
         
         
}
	
}
