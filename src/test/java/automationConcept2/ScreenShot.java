package automationConcept2;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot
{

public static void main(String[] args) throws IOException
{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    
	    // taking full  screenshot
	    TakesScreenshot ts= (TakesScreenshot)driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(source, new File("./screenshots/index.png"));
	    
	    
	    driver.close();
	    
	 
	    
}

}
