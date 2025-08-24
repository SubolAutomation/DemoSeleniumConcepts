package automationConcept2;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResizeBrowserWindow
{

public static void main(String[] args) throws InterruptedException
{
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		Dimension d = new Dimension(700, 1100);
		driver.manage().window().setSize(d);
		
		 Thread.sleep(3000);
		 driver.quit();

}

}
