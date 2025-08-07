package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Launching the browser
		WebDriver driver= new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an appliaction
		driver.get("https://www.facebook.com/");
		
		//identify email textfeild
		 driver.findElement(By.id("email")).sendKeys("selenium");
		//identify pasword text feild
		driver.findElement(By.id("pass")).sendKeys("abe123");
	    // identify login button
		driver.findElement(By.name("login")).click();
		
		//close the browser
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
