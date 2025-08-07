package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenPopups {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//launch the browser
				WebDriver driver=new ChromeDriver();
				
				//maximize the window
				driver.manage().window().maximize();
				
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				
				//navigate to an application
				driver.get("https://www.makemytrip.com/");
				
				driver.findElement(By.className("commonModal__close")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.id("fromCity")).click(); 
				driver.findElement(By.xpath("//input[@placeholder=\"From\"]")).sendKeys("Hyd");
				driver.findElement(By.xpath("//span[text()=\"Hyderabad\"]")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.id("toCity")).click();
				driver.findElement(By.xpath("//input[@placeholder=\"To\"]")).sendKeys("mang");
				driver.findElement(By.xpath("//span[text()=\"Mangalore\"]")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("//div[contains(text(),'July 2025')]/../../descendant::p[text()='27']")).click();
				Thread.sleep(3000);
				driver.quit();
		 
	}

}


