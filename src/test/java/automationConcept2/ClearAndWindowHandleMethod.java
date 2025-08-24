package automationConcept2;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClearAndWindowHandleMethod
{

public static void main(String[] args) throws InterruptedException 
{
	    WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("textbox1")).clear();
		Thread.sleep(3000);
		driver.findElement(By.id("textbox1")).sendKeys("subol kumar");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//textarea[@id='ta1']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//textarea[@id='ta1']")).sendKeys("Hi this is subol");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='link1']")).click();
		driver.findElement(By.linkText("What should I know prior to learning Selenium?")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.linkText("What is Automation Testing?")).click();
		
		Set<String>  windowid = driver.getWindowHandles();
		Iterator<String> itr = windowid.iterator();
		String parentid = itr.next();
		String childid = itr.next();
		driver.switchTo().window(childid);
		Actions act = new Actions(driver);
		WebElement button = driver.findElement(By.xpath("(//a[@class='sf-with-ul'])[6]"));
		act.moveToElement(button).build().perform();
		  
		Thread.sleep(3000);
		WebElement button1 = driver.findElement(By.xpath("(//a[text()='Selenium Java'])[2]"));
		act.moveToElement(button1).click().build().perform();
		Thread.sleep(3000);
		  
}

}
