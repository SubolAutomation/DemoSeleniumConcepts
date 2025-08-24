package automationTutorialsPoint;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertFrameWindowPage2
{

public static void main(String[] args) throws InterruptedException
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@id='headingThree']")).click();
		// click on Browser window option
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Browser Windows')]")).click();
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
		
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String parentid =  it.next();
		String childid=    it.next();
		driver.switchTo().window(childid);
		String textValue = driver.findElement(By.xpath("//a[contains(text(),' Selenium Tutorial')]")).getText();
		System.out.println(textValue);
		driver.close();
		
		
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='New Window']")).click();
		Thread.sleep(2000);
		
		

	
		
		

	   
		}

}
