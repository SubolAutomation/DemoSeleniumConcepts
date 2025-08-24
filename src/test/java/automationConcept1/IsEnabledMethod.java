package automationConcept1;

//IsEnabled method is used wheather this particular element is enabled or not if enabled then return true else false

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    boolean value = driver.findElement(By.id("but2")).isEnabled();
	    System.out.println(value);
	    
	    driver.quit();

	}

}
