package automationTutorialsPoint;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ElementPage
{

public static void main(String[] args) throws InterruptedException
{
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		
		driver.findElement(By.xpath("//h2[@id='headingOne']/button")).click();
		
		// TextBox field
		Thread.sleep(3000);
		driver.findElement(By.xpath("//ul[@id='navMenus']/descendant::a[1]")).click();
        
		driver.findElement(By.xpath("//input[@id='fullname']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Selenium@gmail.com");
		driver.findElement(By.xpath("//textarea[@id='address']")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Testing");
		
		// CheckBox field
		Thread.sleep(3000);
		driver.findElement(By.xpath("//ul[@id='navMenus']/descendant::a[2]")).click();
		driver.findElement(By.xpath("//li[@id='bs_1']/span[1]")).click();
		driver.findElement(By.xpath("//li[@id='bf_1']/span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='c_io_3']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[@id='bf_2']/span[1]")).click();
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,800)"); 
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[@id='io_8']/input")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[@id='bs_2']/span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[@id='bf_3']/span[1]")).click();
		
		jse.executeScript("window.scrollBy(0,800)"); 
		driver.findElement(By.xpath("//li[@id='io_10']/input")).click();
		 
		WebElement element = driver.findElement(By.xpath("//li[@id='bf_4']/span[1]"));
		jse.executeScript("arguments[0].scrollIntoView();", element);
		
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//li[@id='bf_4']/span[1]")).click();
		
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@id='c_io_13']")).click();
	    
	   // select all the checkbox
	    
	    
	    
		
	    
	    // Radio Button
	   
	    jse.executeScript("window.scrollBy(0,-2100)");
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/descendant::a[3]")).click();
	    driver.findElement(By.xpath("//input[@value='igottwo']")).click();
	     
	   // webTable  
	    
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[4]")).click();
	    driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@id='firstname'][@placeholder='First Name']")).sendKeys("john");
	    driver.findElement(By.xpath("//input[@id='lastname'][@placeholder='Last Name']")).sendKeys("wick");
	    driver.findElement(By.xpath("//input[@id='email'][@placeholder='Enter Email']")).sendKeys("johnwick@gmail.com");
	    driver.findElement(By.xpath("//input[@id='age'][@placeholder='Enter Age']")).sendKeys("Thirty two");
	    driver.findElement(By.xpath("//input[@id='salary'][@placeholder='Enter Salary']")).sendKeys("Seventy Five Thousand Rupees only");
	    driver.findElement(By.xpath("//input[@id='deparment'][@placeholder='Enter Department']")).sendKeys("Engineering");
	    driver.findElement(By.xpath("//input[@value='Login']")).click();
	    
	   // How many  rows and columns in a table
	    
	    int rows = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr")).size();
	    System.out.println("Total no of rows:" +rows);
	    
	    int cols = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/thead/tr/th")).size();
	    System.out.println("Total no of cols:" +cols);
	    
	    // To get a particular data from  webtable
	    
	    String value = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']//tr[4]//td[2]")).getText(); 
	    System.out.println(value);
	    
	    String value1 = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']//tr[5]//td[4]")).getText();
	    System.out.println(value1);
	    
	    // To get all the Data from  the  WebTable table 
	    
	    for(int r=1;r<=rows;r++)
	    {
	    	for(int c=1;c<=cols;c++)
	    	{
	    		String value3 = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']//tr["+r+"]//td["+c+"]")).getText();
	    		System.out.print(value3+ "  ");
	    	}
	    	
	    	System.out.println();
	    }
	    
	    
	   // print Age, Email and Salary of Kierra
	    
	    for(int i=1;i<=rows;i++)
	    {
	    	
	    	String value4 = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+i+"]/td[1]")).getText();
	    	 if(value4.equals("Kierra"))
	    	 {
	    		 String age = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+i+"]/td[3]")).getText(); 
	    	     String Email = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+i+"]/td[4]")).getText();
	    	     String Salary = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+i+"]/td[5]")).getText();
	    	     
	    	     System.out.println(value4+ " "+ age+ Email+ Salary);
	    	 }
	   
	     }
	    
	    
	   // To get Data from all the rows
	    
	    for(int s=1;s<=rows;s++)
	    {
	    	String value2 = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+s+"]")).getText();
	    	System.out.println(value2);
	    }
	    
	    
	    // Buttons
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//h2[@id='headingOne']")).click();
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[5]")).click();
	    
	    // normal click
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//button[text()='Click Me']")).click();
	    
	    // double click
	    Actions action = new Actions(driver);
	    WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double Click Me']"));
	    action.doubleClick(doubleclick).build().perform();
	    
	    // Right click
	    WebElement rightclick = driver.findElement(By.xpath("//button[text()='Right Click Me']"));
	    action.contextClick(rightclick).build().perform();
	    
	    driver.findElement(By.xpath("//button[text()='Click Me']")).click();
	    
	    // Links
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[6]")).click();
	    
	    jse.executeScript("window.scrollBy(0,800)"); 
	    driver.findElement(By.linkText("Created")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("No Content")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Moved")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Bad Request")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Unauthorized")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Forbidden")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Not Found")).click();
	   
	    
	    // Broken links images
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[7]")).click();
	    
	    driver.findElement(By.linkText("Click Here for Valid Link")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Click Here for Broken Link")).click();
	    
	    driver.findElement(By.xpath("//a[contains(text(),' Go Back')]")).click();
	    
	    // Upload and Download
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[8]")).click();
	    
	    //Upload
	    driver.findElement(By.xpath("//input[@id='uploadFile']")).sendKeys("G:\\Java Automation\\test.txt");
	    
	    // download
	    
	    //Dynamic propeties
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//ul[@id='navMenus']/li[9]")).click();
	    driver.findElement(By.xpath("//button[@id='colorChange']")).click();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//button[@id='visibleAfter']")).click();
	  
	    driver.close();
	    
	}
	
       
	
	
}
