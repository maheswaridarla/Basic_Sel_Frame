package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAtribute {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
				WebDriver driver = new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//navigate to an application
				driver.get("https://www.facebook.com/");
				//identify the email text feild
				driver.findElement(By.xpath("//input[@data-testid='royal-email']")).sendKeys("selenium");
				//identify the pswd text feild
				driver.findElement(By.xpath("//input[@data-testid='royal-pass']")).sendKeys("abc123");
				//identify login button
				driver.findElement(By.xpath("//button[@type='submit']")).click();
				
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();
				
				
	}

}
