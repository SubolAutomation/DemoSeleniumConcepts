package automationTutorialsPoint;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Interaction1 {

	public static void main(String[] args) throws InterruptedException {
	 
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
			
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[@id='headingFive']")).click();
		
		// Sortable
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Sortable']")).click();
		
		// Total no of Row and Colums
		int rows = driver.findElements(By.xpath("//table[@class='table table-sortable']//tr")).size();
		System.out.println("Total no of row:" +rows);
	    int colums = driver.findElements(By.xpath("//table[@class='table table-sortable']//th")).size();
		System.out.println("Total no of col:" +colums);
		
		
		
		// To get a particular data in a Webtable
		String value = driver.findElement(By.xpath("//table[@class='table table-sortable']//tr[2]//td[2]")).getText();
		System.out.println(value);
		
		// selectable
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Selectable']")).click();
		
		
		// select all the check boxes using for loop
		List<WebElement> checkbox = driver.findElements(By.xpath("//ul[@class='list-group rounded mt-4']/li"));
//		System.out.println("Total No of checkboxes is:" +checkbox.size());
//		
//		for(int i=0;i<checkbox.size();i++)
//		{
//			checkbox.get(i).click();
//		}
	
       // using for0-each loop
		
		 for(WebElement chk: checkbox)
		 {
			 chk.click();
		 }
		  
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='nav-profile-tab']")).click(); 
		
		Thread.sleep(2000);
		List<WebElement> checkbox1 = driver.findElements(By.xpath("//ul[@class='list-group rounded mt-4 box-wrap']/li"));
		System.out.println("Total No of checkboxes is:" +checkbox1.size());
		
		for(WebElement chk1: checkbox1)
		 {
			 chk1.click();
		 }
		
		
		// Resizable
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Resizable']")).click();
		
		Thread.sleep(2000);
		WebElement resizableElement = driver.findElement(By.xpath("//div[@class='both selector']"));
		Actions action = new Actions(driver);
		action.dragAndDropBy(resizableElement, 295, 192).perform();  // doubt
		
		
		//Droppable
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Droppable']")).click();
		
		Thread.sleep(2000);
		WebElement sourceElement = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement targetElement = driver.findElement(By.xpath("//div[@id='droppable']"));
		action.dragAndDrop(sourceElement, targetElement).build().perform();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='nav-profile-tab'][@data-bs-target='#nav-profile']")).click();
		
		Thread.sleep(2000);
		WebElement source = driver.findElement(By.xpath("//div[@id='div2']"));
		WebElement target = driver.findElement(By.xpath("//div[@id='div1']"));
		action.dragAndDrop(source, target).build().perform();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='nav-profile-tab'][@data-bs-target='#nav-prevent']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='nav-profile-tab'][@data-bs-target='#nav-revert']")).click();
		
		
		//Dragabble
		JavascriptExecutor jse = (JavascriptExecutor) driver;
	    jse.executeScript("window.scrollBy(0,800)"); 
		
	    Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=' Dragabble']")).click();
		
	   Thread.sleep(2000);
	   WebElement source1 = driver.findElement(By.xpath("//div[@id='draggables']"));
	   WebElement target1 = driver.findElement(By.xpath("//div[@id='draggables']"));
	   action.dragAndDrop(source1, target1).build().perform();
	   
	}

}
