package automationConcept1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Crickbuzz {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.cricbuzz.com/");
		
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		WebElement element = driver.findElement(By.linkText("Series"));
		act.moveToElement(element).build().perform();
		
		Thread.sleep(3000);
		WebElement element1 = driver.findElement(By.xpath("//a[text()='India tour of Australia, 2024-25']"));
		act.moveToElement(element1).click().build().perform();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'Schedule & Results')]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'Squads')]")).click();
		
		
		Thread.sleep(3000);
		WebElement button = driver.findElement(By.linkText("Teams"));
		act.moveToElement(button).build().perform();
		
		Thread.sleep(3000);
		WebElement button1 = driver.findElement(By.xpath("//a[contains(text(), 'More...')]"));
		act.moveToElement(button1).click().build().perform();
		
		Thread.sleep(3000);
		WebElement	button2 = driver.findElement(By.linkText("Rankings"));
		act.moveToElement(button2).build().perform();
		
		WebElement button3 = driver.findElement(By.xpath("//a[contains(text(),'ICC Rankings - Men')]"));
		act.moveToElement(button3).click().build().perform();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'ODI')]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='bowlers-tab']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='bowlers-odis-tab']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='bowlers-t20s-tab']")).click();
		
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='all-rounders-tab']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='allrounders-odis-tab']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='allrounders-t20s-tab']")).click();
		
		
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[@id='teams-tab']")).click();
	    
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[@id='teams-odis-tab']")).click();
	    
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[@id='teams-t20s-tab']")).click();
	    
		
	    Thread.sleep(3000);
		WebElement	ranking = driver.findElement(By.linkText("Rankings"));
		act.moveToElement(ranking).build().perform();
		
		Thread.sleep(3000);
		WebElement ranking1 = driver.findElement(By.xpath("//a[contains(text(),'ICC Rankings - Women')]"));
		act.moveToElement(ranking1).click().build().perform();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@id='batsmen-t20s-tab']")).click();
		
		driver.findElement(By.xpath("//a[@id='bowlers-tab']")).click();
		driver.findElement(By.xpath("//a[@id='bowlers-t20s-tab']")).click();
		
		driver.findElement(By.xpath("//a[@id='all-rounders-tab']")).click();
		driver.findElement(By.xpath("//a[@id='allrounders-t20s-tab']")).click();
		
		driver.findElement(By.xpath("//a[@id='teams-tab']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.linkText("Schedule")).click();		
		
		
		WebElement link = driver.findElement(By.linkText("News"));
		act.moveToElement(link).build().perform();

		WebElement link1 = driver.findElement(By.xpath("//a[contains(text(),'Latest News')]"));
		act.moveToElement(link1).click().build().perform();
		
	    WebElement link2 = driver.findElement(By.xpath("//div[contains(text(),'More')]"));
	    act.moveToElement(link2).build().perform();
	    
	    WebElement  link3=driver.findElement(By.linkText("Careers"));
	    act.moveToElement(link3).click().build().perform();
	    
	    driver.findElement(By.xpath("//a[@id='match-dropdown']")).click();
	    
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//a[@id='match-dropdown']")).click();
	    
	    
	    
		
		
			
	}

}
