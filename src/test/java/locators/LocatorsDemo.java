package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

public static void main(String[] args) 
{
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");	
	
	//locator using name 
	//driver.findElement(By.name("search")).sendKeys("Mac");
	
	//using id
//	boolean displaylogo = driver.findElement(By.id("logo")).isDisplayed();
//	System.out.println(displaylogo);
	
	//linkText and PartialLinkText locating links only if TagName is a  with  href
//	driver.findElement(By.linkText("Tablets")).click();
	
	// PartialLinkText no need to pass complete text value just pass some partial value, always go with LinkText
//	driver.findElement(By.partialLinkText("Tab")).click();
	
	
	//className and TagName used to locate multiple web element
	
//	List<WebElement> headerlink = driver.findElements(By.className("dropdown"));
//	System.out.println(headerlink.size());
	
	//Using Tagname
//	List<WebElement> alllinks = driver.findElements(By.tagName("a"));
//	System.out.println("Total no of links:"+alllinks.size());
	
	//Find total no of images in a webpage
	List<WebElement> images = driver.findElements(By.tagName("img"));
	System.out.println("Total no of links:"+images.size());
	

}

}
