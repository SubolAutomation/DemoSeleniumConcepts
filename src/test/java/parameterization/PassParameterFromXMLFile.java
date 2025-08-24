package parameterization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class PassParameterFromXMLFile
{
	
//@Parameters annotation in testNG is used to pass values from the testng.xml  file into your test methods.	
	
 
 @Parameters({"URL", "Email", "Password"}) 	
 @Test	
public void verifyUserLoginWithCredentials(String  appUrl, String userEmail, String  userPassword)
{
		
	    WebDriver driver= new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get(appUrl);
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(userEmail);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(userPassword);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		driver.close();
	 
}	

}
