package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndexingXpath {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigat to an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		//identify name text feild
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter your name')]")).sendKeys("selenium");
		//identify email id text feild
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter Your Email')]")).sendKeys("abc@gmail.com");
		//identify pswd text feild
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter your password')]")).sendKeys("abc1232");
		//identify  register button
		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
		driver.quit();
		

	}

}
