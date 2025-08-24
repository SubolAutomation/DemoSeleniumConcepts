package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

public static void main(String[] args)
{
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.nopcommerce.com/");
	
	
	    //tag#id  here tag is optional 
//	driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Iphone");
	
	      //without tag
//	driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Iphone");
	
	   //  using tag.classname  something class attribute is so long so we need to add first 1-2 word only 
//	driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Iphone");
	
	// tag[attribute="value"]
//	driver.findElement(By.cssSelector("input[placeholder=\"Search store\"]")).sendKeys("Iphone");
//	driver.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("Iphone");
	
	//tag.classname[attribute="value"]   
	driver.findElement(By.cssSelector("input.search-box-text[name=\"q\"]")).sendKeys("Iphone");
	
	
	

}

}
