package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_XpathKeywords {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an appliaction
		driver.get("https://www.facebook.com/");
		//identify us name textfeild
		driver.findElement(By.xpath("//input[@type=\"text\" and @name=\"email\"]")).sendKeys("selenium");
		//identify pswd textfeild
		driver.findElement(By.xpath("//input[@type=\"password\" or class=\"inputtext _55r1 _6luy _\"]")).sendKeys("abc123");
		//identify the login button
		driver.findElement(By.xpath("//button[contains(@class,\"_42\") and text()='Log in']")).click();
		
		driver.quit();
		
		
		
		
	}

}
