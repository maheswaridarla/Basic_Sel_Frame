package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Using_ParentAndChildAxesByXpath {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new EdgeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an aplliaction
		driver.get("https://www.amazon.in/");
		//identify search text feild
		Thread.sleep(3000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("toyes"+Keys.ENTER);
		Thread.sleep(3000);
		//identify the text present on the product
		

		driver.quit();
		
     }

}
