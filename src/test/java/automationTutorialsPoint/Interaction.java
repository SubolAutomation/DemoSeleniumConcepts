package automationTutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Interaction {

	public static void main(String[] args) throws InterruptedException {

     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		
     Thread.sleep(2000);
	 driver.findElement(By.xpath("//h2[@id='headingFive']")).click();
	 
	 // Sortable
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//a[text()=' Sortable']")).click();
	 
	  int rows = driver.findElements(By.xpath("//table[@class='table table-sortable']/tbody/tr")).size();
	  System.out.println("Total no of row:" +rows);
	  
	  int colums = driver.findElements(By.xpath("//table[@class='table table-sortable']/thead/tr/th")).size();
	  System.out.println("Total no of col:" +colums);
	  
	  String value = driver.findElement(By.xpath("//table[@class='table table-sortable']//tr[2]//td[2]")).getText();
	  System.out.println(value);
	  
	   for(int i=1;i<=rows;i++)
	   {
		  for(int j=1;j<=colums;j++)
		  {
			String value1 = driver.findElement(By.xpath("//table[@class='table table-sortable']//tr["+i+"]//td["+j+"]")).getText();    
			System.out.println(value1+" ");
		  }
		  
		      System.out.println();
	    }
	  
//	   Thread.sleep(2000);
//	   driver.findElement(By.xpath("//a[text()=' Selectable']")).click();
	  
	}

}
