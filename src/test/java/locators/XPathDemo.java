package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class XPathDemo {

public static void main(String[] args) throws InterruptedException 
{
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	
	   //XPath with single attribute
//	driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Iphone");
	
	
	//XPath with multiple 
//     driver.findElement(By.xpath("//input[@placeholder='Search'][@name='search']")).sendKeys("Iphone");
	
	
	//XPath with and  or  Operator In and operator both should be true or operator any of them should be true
//	driver.findElement(By.xpath("//input[@placeholder='Search'  and   @name='search']")).sendKeys("Iphone");
//	driver.findElement(By.xpath("//input[@placeholder='Search'  or   @name='xyz']")).sendKeys("Iphone");
	
	
	//XPath with text() method inner text
//	driver.findElement(By.xpath("//a[text()='MacBook']")).click();
	
//	String textvalue = driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
//	System.out.println(textvalue);
	
	
	// whenever we locate dynamic web element we are using contains() and  start-with() method
	
	//XPath with contains() method no need to provide complete value of the attribute provide partial value of attribute
//	driver.findElement(By.xpath("//input[contains(@placeholder,  'Sea')]")).sendKeys("Iphone");
	
	
	//XPath with start-with() method
//	driver.findElement(By.xpath("//input[starts-with(@placeholder,  'Sea')]")).sendKeys("Iphone");
	
	boolean status = driver.findElement(By.xpath("//div[@id='logo']/h1/a")).isDisplayed();
	System.out.println(status);
	
	
	
}

}
