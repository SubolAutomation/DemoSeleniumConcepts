package automationConcept1;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


//A hyperlink is a clickable element (usually text or image) on a webpage that takes you to another web page, file, or location when clicked.
//A broken link is a hyperlink that does not work — clicking on it.  leads to:

//Page not found (404 error)
//Server error (500, 403, etc.)
//Timeout
//Invalid URL format


public class Hyperlink
{

	public static void main(String[] args)
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");
		
		List<WebElement> hyperlink = driver.findElements(By.tagName("a"));
		System.out.println(hyperlink.size());
		driver.quit();
		
	}

}
