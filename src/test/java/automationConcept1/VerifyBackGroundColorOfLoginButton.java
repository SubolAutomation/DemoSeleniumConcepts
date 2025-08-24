package automationConcept1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class VerifyBackGroundColorOfLoginButton
{

public static void main(String[] args)
{
	WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://retail.onlinesbi.sbi/retail/login.htm");
    
    WebElement element = driver.findElement(By.linkText("CONTINUE TO LOGIN"));
    String bgColor = element.getCssValue("background");
    System.out.println("BackGround Color is: " + bgColor);
    
   Color color = Color.fromString(bgColor);
   String actualColor = color.asHex();
   
   
    
    

}

}
