package automationConcept2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable 
{
	
public static void main(String[] args)
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    
	   //Total No of rows and columns in a table
	    int rows = driver.findElements(By.xpath("//table[@id='table1']//tbody//tr")).size();
	    System.out.println("Total no of rows:" +rows);   //4
	    
	    int rowss = driver.findElements(By.xpath("//table[@id='table1']//tr")).size();
		System.out.println("tota no of rows:" +rowss);  //5, bcoz including header part also 
	    
		
	    int cols = driver.findElements(By.xpath("//table[@id='table1']//thead//tr//th")).size();
	    System.out.println("Total no of cols:" +cols);    //3 
	   
	    int colss = driver.findElements(By.xpath("//table[@id='table1']//th")).size();
		System.out.println("tota no of cols:" +colss); //3
		 
	    
		//Print All header value only 
		String allHeaderValue = driver.findElement(By.xpath("//table[@id='table1']//thead")).getText();
		System.out.println(allHeaderValue);   // Name  Age  Place
		
	    //Particular header value
	     String headervalue = driver.findElement(By.xpath("//table[@id='table1']//thead//tr//th[2]")).getText();
	     System.out.println(headervalue);   //Age
	    
	     // Approach 1.Print All Data value only
	     String allDataValue = driver.findElement(By.xpath("//table[@id='table1']//tbody")).getText();
	     System.out.println(allDataValue);
	     
	     
	     //Approach 2.Print All Data value only by using for loop
	     for(int r=1; r<=rows; r++)
	     {
	        String value1 = driver.findElement(By.xpath("//table[@id='table1']//tbody//tr["+r+"]")).getText();
    	    System.out.println(value1);
    	    
    	 }
	    
	     
	     
	     //print Particular data value
		    String data = driver.findElement(By.xpath("//table[@id='table1']//tr[4]//td[3]")).getText();
		    System.out.println(data);   // Mumbai
		  
	    
	    
	  //To get all the Data from  the table 
	    
	     for(int r=1; r<=rows; r++)
	     {
	    	for(int c=1; c<=cols; c++)
	    	 {
	    		String value1 = driver.findElement(By.xpath("//table[@id='table1']//tr["+r+"]//td["+c+"]")).getText();
	    	    System.out.println(value1);	
	    	 }
        }
	    
	    
	        driver.quit();   
	    

	}

}
