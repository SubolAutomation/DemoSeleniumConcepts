package automationTutorialsPoint;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Winget {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		
		Thread.sleep(2000);
        driver.findElement(By.xpath("//h2[@id='headingFour']")).click();
        
    	Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Accordion']")).click();
        
    	Thread.sleep(2000);
        driver.findElement(By.xpath("//h2[@id='headingTwentyOne']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//h2[@id='headingFour']")).click();
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Auto Complete']")).click();
       
        // Auto complete
        driver.findElement(By.xpath("//input[@id='tags']")).click();  
        WebElement textfield = driver.findElement(By.xpath("//input[@id='tags']"));
        textfield.sendKeys("JavaScript");
        Actions action = new Actions(driver);
        action.sendKeys(textfield,Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
        
        // Date picker
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Date Picker']")).click();
       
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='datetimepicker1']")).click();
        
        
        WebElement monthdrp = driver.findElement(By.xpath("(//select[@class='flatpickr-monthDropdown-months'])[1]")); 
        Select select = new Select(monthdrp);
        select.selectByVisibleText("August");
        
        WebElement yeardrp = driver.findElement(By.xpath("(//span[@class='arrowDown'])[1]"));
        action.moveToElement(yeardrp).build().perform();
        
        WebElement yeardropdown = driver.findElement(By.xpath("(//span[@class='arrowDown'])[1]"));
        action.moveToElement(yeardropdown).click().build().perform();
         
        
        
        // slider
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Slider']")).click();
        
        WebElement slider = driver.findElement(By.xpath("//input[@id='ageInputId']"));
        System.out.println("location is:" +slider.getLocation());
        
        action.dragAndDropBy(slider, 629, 320).build().perform();
        
        // Progress bar
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Progress Bar']")).click();
        
        driver.findElement(By.xpath("//button[@id='startProgressTimer']")).click();

        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='startProgressTimer']")).click();
        
        
        // Tabs
        JavascriptExecutor jse = (JavascriptExecutor) driver;
	    jse.executeScript("window.scrollBy(0,800)"); 
        
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[text()=' Tabs']")).click();
   
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='nav-profile-tab']")).click();
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='nav-contact-tab']")).click();
        
        Thread.sleep(2000);
        jse.executeScript("window.scrollBy(0,860)"); 
        
        
        // tooltips
        driver.findElement(By.xpath("//a[text()=' Tool Tips']")).click();
        
        // Menu
        WebElement element = driver.findElement(By.xpath("//a[text()=' Menu']"));
        jse.executeScript("arguments[0].scrollIntoView();", element);
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()=' Menu']")).click();
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Dropdown']")).click();
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//ul[@class='dropdown-menu show']/li[2]")).click();
        
        
        WebElement element2 = driver.findElement(By.xpath("//a[text()=' Menu']"));
        jse.executeScript("arguments[0].scrollIntoView();", element2);
       
        // select menu
         Thread.sleep(2000);
         driver.findElement(By.xpath("//a[text()=' Select Menu']")).click();
        
         
         Thread.sleep(2000);
         driver.findElement(By.xpath("//span[text()='Please select...']")).click();
         Thread.sleep(2000);
         driver.findElement(By.xpath("//div[text()='Clothing & Jewelry']")).click();
       
         
         
         
        
		Thread.sleep(2000);
	    WebElement selecttitle = driver.findElement(By.xpath("//select[@id='inputGroupSelect03']"));
		Select select1 = new Select(selecttitle);
		select1.selectByVisibleText("Mr.");
		
		
      // selecting option from dropdown without using methods
         
         List<WebElement> AllOptions = select1.getOptions();
         System.out.println(AllOptions.size());
         for(WebElement Option : AllOptions)
         {
        	 String value = Option.getText();
        	        
        	 if(value.equals("Mr."))
        	 {
        		 Option.click();
        		 
        	 }
        	 System.out.println(value);   // to print all the dropdown values
         }
		
		 
         // 2nd Approach
         // printing all the options from dropdown
         
         for(int i=0;i<AllOptions.size();i++)
         {
        	 String value = AllOptions.get(i).getText();
        	 System.out.println(value);
         }
		
		
         // Menu
         WebElement element1 = driver.findElement(By.xpath("//a[text()=' Menu']"));
         jse.executeScript("arguments[0].scrollIntoView();", element1);
         
         
         
         // scroll Top
         Thread.sleep(2000);
         driver.findElement(By.xpath("//a[text()= 'Scoll Top']")).click();
         
         
         
         
		
		
	}

} 
