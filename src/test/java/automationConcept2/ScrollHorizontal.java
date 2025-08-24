package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollHorizontal {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.amazon.in/");
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[contains(text(), ' Electronics ')]")).click();
	    
	    Thread.sleep(3000);
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    jse.executeScript("window.scrollBy(0,200)");
	    
	    WebElement element = driver.findElement(By.xpath("(//img[@alt='Promate'])[2]"));
	    jse.executeScript("arguments[0].scrollIntoView();", element);
	     element.click();

	}

}
