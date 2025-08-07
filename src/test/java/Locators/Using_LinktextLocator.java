package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_LinktextLocator {

	public static void main(String[] args) {
		
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//find forgote password link
		driver.findElement(By.linkText("Forgotten password?")).click();
		//close the browser
		driver.quit();
		
		}

}
