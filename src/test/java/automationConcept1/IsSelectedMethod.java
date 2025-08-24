package automationConcept1;

//IsSelected method is used to confirm  checkbox is selected or not it return true if selected else false 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("http://omayo.blogspot.com/");
	    
	    boolean value = driver.findElement(By.id("checkbox1")).isSelected();
	    System.out.println(value);
	    
	    driver.quit();

	}

}
