package failedTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RerunFailedTestCase
{

@Test(retryAnalyzer = MyRetry.class)
public void loginTest()
{
	
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Login")).click();
	driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("subolkumar8822@gmail.com");
	driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("John@123");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
	driver.close();
	Assert.fail();
	
}

}
