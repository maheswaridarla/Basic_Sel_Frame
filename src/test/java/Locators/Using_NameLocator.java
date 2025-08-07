package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_NameLocator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
       //Launche the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate an application
		driver.get("https://www.facebook.com/");
		//identify email textfeild
		driver.findElement(By.name("email")).sendKeys("selenium");
		//identify pswd textfeild
		driver.findElement(By.name("pass")).sendKeys("abc123");
		//identify login button
		driver.findElement(By.name("login")).click();
		//wait statment
		Thread.sleep(3000);
		//close the browser
		driver.quit();
	}

}
  