package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataDrivenTesting {
	
   WebDriver driver;
	
    @Test(dataProvider="getLoginData") 
   	public void testLogin(String email,String password)
   	{	 
    	 
    driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Login")).click();
	driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("email");
	driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("password");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
	
   	}
     
     
   @DataProvider 
   public Object[][] getLoginData() 
   {
	   
	Object[][]  data= {{"subolkumar8822@gmail.com","John@123"},{"kumargoogle@gmail.com","12345"}};
			             
       return data; 
	     
   }
	   
   
    @AfterMethod
	public void tearDown()
	{
		driver.quit();	
	}
	
   
}
