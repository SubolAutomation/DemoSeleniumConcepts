package automationConcept1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks
{
	
public static void main(String[] args) throws MalformedURLException, IOException 
{
	  WebDriver driver= new ChromeDriver();
	  driver.manage().window().maximize();

	  driver.get("https://tutorialsninja.com/demo/");
	
	  List<WebElement> links = driver.findElements(By.tagName("a"));
	
	  for(WebElement link: links)
	 {
		String url = link.getAttribute("href");     //The getAttribute() method is used to retrieve the value of a specific attribute of a web element.
		System.out.println(url);                   //String value = element.getAttribute("attributeName");
		
		if(url==null || url.isEmpty())
		{
			System.out.println("URL is empty");
			       continue;
		}
		
		
      //URL is a class in Java, not in Selenium.
     //	URLConnection connection = linkURL.openConnection();
	//  But URLConnection is a superclass. It doesn’t have methods like: getResponseCode(), setRequestMethod()
	  
		URL  linkURL = new URL(url);                                          
		HttpURLConnection  connection= (HttpURLConnection) linkURL.openConnection();
		connection.connect();
		           
		      if(connection.getResponseCode()>=400)
		      {
		    	  System.out.println(url+" is broken");
		      }
		      
		      else 
		      {
		    	  System.out.println(url+" is valid"); 
		      }
	    }
	
	           driver.quit();
	
}

}
