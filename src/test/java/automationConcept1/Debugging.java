package automationConcept1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Debugging
{

public static void main(String[] args) throws InterruptedException
{
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	
	//navigating to login page
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Login")).click();
	
	
	//login to application with valid credentials
	driver.findElement(By.id("input-email")).sendKeys("seleniumtest20@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("test@101");
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	
	//verify Account page is displayed or not 
	System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Account']")).isDisplayed());	
	
   	
	
   //searching for iPhone
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@name='search']")).sendKeys("HP LP3065");
	driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
	System.out.println(driver.findElement(By.xpath("//div[@class='product-thumb']//a[text()='HP LP3065']")).isDisplayed());
	
	//Adding the item from product display page to Cart
	driver.findElement(By.xpath("//div[@class='product-thumb']//a[text()='HP LP3065']")).click();
	System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='HP LP3065']")).isDisplayed());
	WebElement quantity = driver.findElement(By.xpath("//input[@id='input-quantity']"));
	quantity.clear();
	quantity.sendKeys("2");
	
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@id='button-cart']")).click();
	System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText().contains("Success: You have added HP LP3065 to your shopping cart!"));
	
	//navigating to shopping cart page
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']//a[text()='shopping cart']")).click();
	System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Shopping Cart']")).isDisplayed());
	
	
	//navigating to checkout page
	driver.findElement(By.xpath("//a[text()='Checkout']")).click();
	driver.findElement(By.xpath("//input[@id='input-payment-firstname']")).sendKeys("Test");
	driver.findElement(By.xpath("//input[@id='input-payment-lastname']")).sendKeys("Test1");
	driver.findElement(By.xpath("//input[@id='input-payment-address-1']")).sendKeys("Hyderabad");
	driver.findElement(By.xpath("//input[@id='input-payment-city']")).sendKeys("Hyderabad");
	driver.findElement(By.xpath("//input[@id='input-payment-postcode']")).sendKeys("500016");
	
	WebElement countryDrp = driver.findElement(By.xpath("//select[@id='input-payment-country']"));
	Select select = new Select(countryDrp);
	select.selectByVisibleText("India");
	
	WebElement stateDrp = driver.findElement(By.xpath("//select[@id='input-payment-zone']"));
	Select select1 = new Select(stateDrp);
	select1.selectByVisibleText("Telangana");
	driver.findElement(By.xpath("//input[@id='button-payment-address']")).click();
	driver.findElement(By.xpath("//input[@id='button-shipping-address']")).click();
	driver.findElement(By.xpath("//input[@id='button-shipping-method']")).click();
	driver.findElement(By.xpath("//input[@name='agree']")).click();
	driver.findElement(By.xpath("//input[@id='button-payment-method']")).click();
	driver.findElement(By.xpath("//input[@id='button-confirm']")).click();
	
	System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Success']")).isDisplayed());
	System.out.println(driver.findElement(By.xpath("//div[@id='content']//h1[text()='Your order has been placed!']")).isDisplayed());
    
	driver.quit();
	
	
}



}
