package automationConcept1;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra 
{

public static void main(String[] args)  throws InterruptedException
{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		
		Thread.sleep(2000);
		WebElement menElement = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[@data-group='men']"));
		Actions action = new Actions(driver);
		action.moveToElement(menElement).build().perform();
		
		Thread.sleep(2000);
		WebElement sweatshirt = driver.findElement(By.linkText("Sweatshirts"));
		action.moveToElement(sweatshirt).click().build().perform();
		
		
		Thread.sleep(2000);
		List<WebElement>  brandList =  driver.findElements(By.xpath("//ul[@class='brand-list']/li"));
		System.out.println("SweatShirt Brand:" +brandList.size());
		
		for(WebElement option : brandList)
		{
			String value = option.getText();
			System.out.println(value);
			if(value.equalsIgnoreCase("The Indian Garage Co(604)"))
			{
				option.click();
			}
			
		}
		
		 Thread.sleep(2000);
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		 jse.executeScript("window.scrollBy(0,400)"); 
		
		 Thread.sleep(2000);
		 List<WebElement> colorlist = driver.findElements(By.xpath("//li[@class='colour-listItem']"));
		 System.out.println(colorlist.size());
		
		for(WebElement color :colorlist)
		{
			String colortype = color.getText();
			System.out.println("ColorsType of SweatShirt:" +colortype);
			if(colortype.equalsIgnoreCase("Navy Blue (36)"))
			{
				color.click();
			}
		}
		
		 Thread.sleep(2000);
		 driver.quit();	 
		
		
		
	}

}
