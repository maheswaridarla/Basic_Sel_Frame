package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_TagnameLocator {

	public static void main(String[] args) {
		
		//Launch the web page
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigat to an apllication
		driver.get("https://demowebshop.tricentis.com/");
		
		//find and fetch the all links pesent in web page
		List<WebElement> link = driver.findElements(By.tagName("a"));
		
		for(WebElement ele:link) {
			
			System.out.println(ele.getText());
		}
		
		driver.quit();
		
		
		
		
		
	}

}
