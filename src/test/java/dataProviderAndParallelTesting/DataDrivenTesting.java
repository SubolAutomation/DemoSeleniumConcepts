package dataProviderAndParallelTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//@DataProvider annotation is used for Data Driven Testing it means same test will execute multiple sets of data




public class DataDrivenTesting
{
	
 WebDriver driver;
 
@BeforeClass
void setup() throws InterruptedException
{
      driver= new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
}
 	
 
@Test(dataProvider="subol") 
void testLogin(String email, String passward) throws InterruptedException
{
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
     driver.manage().window().maximize();
     driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
	 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(passward);
	 driver.findElement(By.xpath("//input[@value='Login']")).click();
	 Thread.sleep(2000);
	 Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
	 
}

 

                             
@DataProvider(name="subol")               
public Object[][] loginData()
{                     
		           
	Object data[][]= { {"subolkumar8822@gmail.com","John@123"}, 
			           {"selenium1111@gmail.com", "Test@123"}, 
			          };
		                
    return data;
        
}




@AfterClass
void tearDown()
{
	driver.quit();
}














}
