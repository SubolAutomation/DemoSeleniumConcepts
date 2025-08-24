package automationConcept2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Amazon 
{

public static void main(String[] args) throws InterruptedException 
{
	
	   WebDriver driver = new   ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://www.amazon.in/");
		 
	   List<WebElement> lists = driver.findElements(By.xpath("//select[@id='searchDropdownBox']/option"));
	   System.out.println("Total item in the list:" +lists.size());
		 
	   
	   for(WebElement  value:  lists)
	   {
		   String option = value.getText();
		   System.out.println(option);
	   }

	   
	   WebElement drp = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
	   Select select = new Select(drp);
	   select.selectByVisibleText("Sports, Fitness & Outdoors");
	   driver.findElement(By.xpath("//div[@class='nav-div']//a[text()='Mobiles']")).click();
	   driver.findElement(By.xpath("//span[contains(text(),'Apple')][@dir='auto']")).click();
	   
}


}
