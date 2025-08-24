package automationConcept1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		
		Thread.sleep(2000);
		
		String textvalue = driver.findElement(By.xpath("//p[contains(text(),' Registered Office Address ')]")).getText();
		System.out.println(textvalue);
		
	//	WebElement content = driver.findElement(By.tagName("body"));
	//	System.out.println(content.getText());
	
		 // Careers using linkText
		driver.findElement(By.linkText("Careers")).click();
		
		//verify logo is displayed on the page or not
		boolean status = driver.findElement(By.className("nav-logo__img")).isDisplayed();
		System.out.println(status);
		
		
		// read the text Myntra is proud to be an Equal Opportunity Employer
		String text = driver.findElement(By.className("footer-desc")).getText();
		System.out.println(text);
		
		Thread.sleep(2000);
		driver.navigate().back();
		
		driver.close();
	
		
		
	}

}
