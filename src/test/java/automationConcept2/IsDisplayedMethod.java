package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedMethod 
{

public static void main(String[] args) throws InterruptedException 
{
	 WebDriver driver= new ChromeDriver();
	 driver.manage().window().maximize();
	 Thread.sleep(3000);    
	 driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	 Thread.sleep(3000);  
     System.out.println(driver.findElement(By.xpath("//input[@value='Login']")).isDisplayed());
     Thread.sleep(3000);  
     System.out.println(driver.findElement(By.xpath("//input[@value='Login']")).isEnabled());
     Thread.sleep(3000);  
     driver.quit();
}

	
}
