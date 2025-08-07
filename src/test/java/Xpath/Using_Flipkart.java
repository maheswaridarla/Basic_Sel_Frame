package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Flipkart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
			  // Launch the browser
			WebDriver driver = new ChromeDriver();
			
			   // Maximize the window
			driver.manage().window().maximize();
			
			     // Navigate to an application
			driver.get("https://www.flipkart.com/");
			Thread.sleep(3000);
			      //Identify search TF
					driver.findElement(By.xpath("//input[@name=\"q\"]")).sendKeys("mobiles"+Keys.ENTER);				
					//Identify static element
					driver.findElement(By.xpath("//div[text()='POCO C71 (Cool Blue, 128 GB)']")).click();
					//identify common parent
			WebElement dynamic_ele = driver.findElement(By.xpath("//div[text()='POCO C71 (Cool Blue, 128 GB)']/../../div/div//span[@class='Y1HWO0']//div[@class='XQDdHH']"));
					System.out.println(dynamic_ele.getText());
					
					//close the Browser
					driver.quit();


		}

	
	}


