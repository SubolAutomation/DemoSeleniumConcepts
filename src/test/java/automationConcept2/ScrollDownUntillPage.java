package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownUntillPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		
		  driver.manage().window().maximize();
		  driver.get("http://omayo.blogspot.com/");
		  Thread.sleep(3000);
		  
		  WebElement element = driver.findElement(By.id("myBtn"));
		  JavascriptExecutor jse = (JavascriptExecutor) driver;
		  jse.executeScript("arguments[0].scrollIntoView();", element);
		  
		  
		  
		  
		  
	}

}
