package locators;

import java.util.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OmayoApp 
{

public static void main(String[] args)  throws InterruptedException 
{
	
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://omayo.blogspot.com/");
	
	Thread.sleep(2000);
	driver.findElement(By.linkText("onlytestingblog")).click();
	driver.findElement(By.id("text1")).sendKeys("Testing");
	driver.findElement(By.id("check2")).click();
	driver.findElement(By.id("radio1")).click();
	driver.findElement(By.xpath("//input[@name='img'][@type='file']")).sendKeys("G:\\Java Automation\\test.txt");
	WebElement drplist = driver.findElement(By.id("Carlist"));
	Select select = new Select(drplist);
	select.selectByVisibleText("BMW");
	
	List<WebElement> countrylist = driver.findElements(By.xpath("//form[@name='combo_box']/table/tbody/tr/td/select/option"));
	System.out.println(countrylist.size());
	 
	 for(WebElement  value: countrylist)
	 {
		 
		String option = value.getText();
		System.out.println(option);
		
		if(option.equals("Germany"));
		{
		     value.click();
		}	  break;
		
     }
	 
	   driver.findElement(By.xpath("//input[@onclick='move(this.form.FromLB,this.form.ToLB)']")).click();
	   driver.findElement(By.xpath("//button[text()='Show Me Confirmation']")).click();
	   Alert alert = driver.switchTo().alert();
	   alert.accept();
	 
	   driver.findElement(By.xpath("//input[@onclick='myFunction1()']")).click();
	   Alert alert1 = driver.switchTo().alert();
	   alert1.accept();
	 
	   driver.findElement(By.xpath("//button[@onclick='myFunctionf()']")).click();
       Alert alert2 = driver.switchTo().alert();
       alert2.accept(); 
       
       driver.navigate().back();
       
       
       // select single selection box
       WebElement drpvalues = driver.findElement(By.xpath("//select[@id='multiselect1']"));
       Select s = new Select(drpvalues);
       s.selectByVisibleText("Hyundai");
       
       // select multiple radiobutton together
       List<WebElement> radiobutton = driver.findElements(By.xpath("//input[@name='accessories']"));
       System.out.println(radiobutton.size());
       for(WebElement x: radiobutton)
       {
    	   x.click();
    	   
       }
       
       String value = driver.findElement(By.xpath("//input[@id='rotb']")).getText();
       System.out.println(value);
       
      
       
       
     
     
     
	 
	 
	 
}
}
