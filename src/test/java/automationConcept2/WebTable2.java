package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable2
{

public static void main(String[] args) throws InterruptedException
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demo.guru99.com/test/web-table-element.php");
	    
	     int rows = driver.findElements(By.xpath("//table[@class='dataTable']//tbody//tr")).size();
         System.out.println("total no of rows:" +rows);
         
         int colums = driver.findElements(By.xpath("//table[@class='dataTable']//tr//th")).size();
         
         
         System.out.println("total no of cols:" +colums);
         Thread.sleep(3000);
         
         
         
         //header value 
         String headervalue = driver.findElement(By.xpath("//table[@class='dataTable']/thead/tr[1]/th[2]")).getText();
         System.out.println(headervalue);
         
         //body value
         String bodyvalue = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[18]/td[1]")).getText();
         System.out.println(bodyvalue);
         
         String getRowValue = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[20]")).getText();
         System.out.println(getRowValue);
         
       

}


}
