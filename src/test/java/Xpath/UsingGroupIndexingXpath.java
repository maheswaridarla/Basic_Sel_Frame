package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGroupIndexingXpath {

	public static void main(String[] args) {
		//launching the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify email text feild
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		//identify pswd text feild
		driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc231");
		//identify login button 
		driver.findElement(By.xpath("(//button)")).click();
		
		driver.quit();
	}

}
