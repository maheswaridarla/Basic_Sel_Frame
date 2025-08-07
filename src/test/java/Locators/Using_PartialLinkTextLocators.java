package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_PartialLinkTextLocators {

	public static void main(String[] args) {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an appliaction
		driver.get("https://www.facebook.com/");
		//find forgot pswd link 
        driver.findElement(By.partialLinkText("Forgotten")).click();
        
        driver.quit();
	}

}
