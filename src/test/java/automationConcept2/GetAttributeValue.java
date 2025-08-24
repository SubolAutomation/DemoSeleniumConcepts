package automationConcept2;

//getAttribute method will find the value of text from HTML code
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class GetAttributeValue
{

	public static void main(String[] args) {
     WebDriver driver= new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("http://omayo.blogspot.com/");
	 
	 String text = driver.findElement(By.id("textbox1")).getAttribute("value");
     System.out.println(text);
     driver.quit();

	}

}
