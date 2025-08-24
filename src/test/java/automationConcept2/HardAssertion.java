package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class HardAssertion 
{

public static void main(String[] args) throws InterruptedException
{
	 WebDriver driver= new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	 
	 // Hard assertion- If Hard Assertion got failed then rest of the statements will not be executed.
	 Assert.assertTrue(driver.getTitle().equals("XYZ"));
	 
	 Thread.sleep(3000);
	 driver.findElement(By.xpath("//input[@id='input-email']]")).sendKeys("subolkumar721@gmail.com");
	 
	 Thread.sleep(3000);
	 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("12345");
	 
	 Thread.sleep(3000);
	 driver.findElement(By.xpath("//input[@value='Login']")).click();

	 
	 
}

}
