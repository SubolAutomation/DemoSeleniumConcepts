package automationConcept2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RefreshThePageAndGetTextValue 
{

public static void main(String[] args) throws InterruptedException
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	Thread.sleep(3000);
	driver.navigate().refresh();
		
	String text = driver.findElement(By.xpath("//div[@id='content']/h3")).getText();
	System.out.println(text);
	driver.quit();

}

}
