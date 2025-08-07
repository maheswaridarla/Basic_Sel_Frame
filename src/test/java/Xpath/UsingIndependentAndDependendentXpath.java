package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndependentAndDependendentXpath {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		//identify search text feild
		driver.findElement(By.name("q")).sendKeys("toyes"+Keys.ENTER);
		//identify dynamic element
		WebElement dynamic_ele = driver.findElement(By.xpath("//a[text()='CLICKEDIA Toy-Monster Truck-Pack of 4']/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		
		System.out.println(dynamic_ele.getText());
		
		driver.quit();
		
	}

}
