package automationConcept1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AutomationTestCase
{

public static void main(String[] args)  throws InterruptedException 
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://omayo.blogspot.com/");
    driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Automation Testing");
    driver.findElement(By.xpath("//input[@id='radio1']")).click();
    driver.findElement(By.xpath("//input[@id='alert1']")).click();
    Alert alert=driver.switchTo().alert();
    alert.accept();
        
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@id='checkbox2']")).click();
    String textValue = driver.findElement(By.xpath("//input[@id='rotb']")).getText();
    System.out.println(textValue);
    
    
    driver.findElement(By.xpath("//input[@id='prompt']")).click();
    Alert alert1=driver.switchTo().alert();
    alert1.sendKeys("Selenium with java");
    Thread.sleep(3000);
    alert1.accept();
    
    
    driver.findElement(By.xpath("//input[@id='confirm']")).click();
    Alert alert2=driver.switchTo().alert();
    Thread.sleep(3000);
    alert2.accept();
    
    driver.findElement(By.xpath("//input[@id='textbox1']")).click();
    driver.findElement(By.xpath("//input[@id='textbox1']")).clear();
    driver.findElement(By.xpath("//input[@id='textbox1']")).sendKeys("selenium");
    Thread.sleep(3000);
    driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@value='Car']")).click();
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@value='Laptop']")).click();
    
    
	WebElement doubleclick = driver.findElement(By.xpath("//p[@id='testdoubleclick']"));
	Actions  action = new Actions(driver);
	action.doubleClick(doubleclick).perform();
	driver.close();
		 
		
}

}
