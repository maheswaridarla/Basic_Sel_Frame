package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_CssselectorLocator {

	public static void main(String[] args) throws InterruptedException   {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		//find login butoon
		driver.findElement(By.cssSelector("img[alt='Login']")).click();
		Thread.sleep(3000);
		//identify text feild and enter text into that
		driver.findElement(By.cssSelector("input[class='r4vIwl BV+Dqf']")).sendKeys("9988664455");
		Thread.sleep(3000);
		//identify request otp button
		driver.findElement(By.cssSelector("button[class='QqFHMw twnTnD _7Pd1Fp']")).click();
	
		Thread.sleep(3000);
		
        //close the browser
		driver.quit();
		
	}

} 
