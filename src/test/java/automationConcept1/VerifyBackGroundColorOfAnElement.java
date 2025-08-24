package automationConcept1;

import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyBackGroundColorOfAnElement
{

public static void main(String[] args)
{
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    String expectedColor= "#333333";
	    
	    String rgbaColor = driver.findElement(By.xpath("//div[@id='cssmenu']/ul")).getCssValue("background-color");
	   
	   //now we will get rgba format we need to convert from rgba to Hex format
	    
	    Color color = Color.fromString(rgbaColor);
	    String actualColor = color.asHex();
	    Assert.assertEquals(actualColor, expectedColor);
	    
	    driver.quit();
	    
	    
}



}
