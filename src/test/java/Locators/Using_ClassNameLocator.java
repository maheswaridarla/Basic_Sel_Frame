package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_ClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//Launching the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigating to an application
		driver.get("https://www.facebook.com/");
		
		//identify the email textfeild
		driver.findElement(By.className("_55r1")).sendKeys("selenium");//remove spaces 
		//identify the password textfeild
		driver.findElement(By.className("_9npi")).sendKeys("abc123");//----->don't take full value
		//identify the lohgin button
		driver.findElement(By.className("_4jy0")).click();
		
		Thread.sleep(3000);
		
		
		driver.quit();
		
		
		
		
		
		
		
		
	}

}
