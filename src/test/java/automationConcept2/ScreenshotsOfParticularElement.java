package automationConcept2;

import java.io.File;
import java.io.IOException;

import org.apache.commons.compress.archivers.dump.DumpArchiveEntry.TYPE;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

  public class ScreenshotsOfParticularElement {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://tutorialsninja.com/demo/");
	    
	    // taking particular element screenshot
	    
	    File source = driver.findElement(By.name("search")).getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(source, new File(System.getProperty("user.dir")+"\\Screenshots.png"));
	   
	    driver.quit();
	    
	}
}
