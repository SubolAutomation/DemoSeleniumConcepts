package automationConcept1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAuthenticatePopup {

	public static void main(String[] args) {
     WebDriver driver= new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	 
	 
	 // verify the text   Congratulations! You must have the proper credentials  is displayed or not
	 boolean value = driver.findElement(By.xpath("//div[@class='example']/p")).isDisplayed();
	 System.out.println(value);
	 
	 // capture the text Congratulations! You must have the proper credentials.
	 
	 String text = driver.findElement(By.xpath("//div[@class='example']/p")).getText();
	 System.out.println(text);
	 
	 
	 driver.quit();

	}

}
