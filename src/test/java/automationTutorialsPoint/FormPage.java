package automationTutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormPage
{

 public static void main(String[] args) throws InterruptedException
 {
	    WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");	
		
		// Register page
		driver.findElement(By.xpath("//a[contains(text(), 'Register')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='firstname']")).sendKeys("selenium");
		
		driver.findElement(By.xpath("//input[@id='lastname']")).sendKeys("testing");
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("selenium@gmail.com");
		
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Selenium@123");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Register']")).click();	
		
		
		// Login Page
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@id='headingTwo']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Login')]")).click();
		   
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("selenium@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Selenium@123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		
		 // Practice Form page
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//h2[@id='headingTwo']")).click();
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//a[contains(text(),' Practice Form')]")).click();
	     
	     driver.findElement(By.xpath("//input[@id='name']")).sendKeys("john");	
			
	     driver.findElement(By.xpath("//input[@id='email']")).sendKeys("selenium@gmail.com");
	     driver.findElement(By.xpath("//input[@id='gender']")).click();
	     driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("0123456789");
	        
	        
	        // doubt about date of birth
	         driver.findElement(By.xpath("//*[@id=\"dob\"]")).sendKeys("25");
	         driver.findElement(By.xpath("//*[@id=\"dob\"]")).sendKeys("01");
	         driver.findElement(By.xpath("//*[@id=\"dob\"]")).sendKeys("2022");
	        
            driver.findElement(By.xpath("//input[@id='subjects']")).sendKeys("biology");
	        driver.findElement(By.xpath("//input[@id='hobbies']")).click();
	        driver.findElement(By.xpath("//input[@id='picture'][@type='file']")).sendKeys("G:\\Java Automation\\test.txt");
	        driver.findElement(By.xpath("//textarea[@id='picture']")).sendKeys("Hyderabad");
	        
	        WebElement drp = driver.findElement(By.xpath("//select[@id='state']"));
	        Select select = new Select(drp);
	        select.selectByVisibleText("Rajasthan");
	        
	        WebElement dropdown1 = driver.findElement(By.xpath("//select[@id='city']"));
	        Select select1 = new Select(dropdown1);
	        select1.selectByVisibleText("Meerut");
	        
	        Thread.sleep(3000);
	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	        driver.close();
	     
	}

}
