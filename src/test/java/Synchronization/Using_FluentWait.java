package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Using_FluentWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		//fluentwait
		FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver);
		
		//mentionaning time duration to wait
		wait.withTimeout(Duration.ofSeconds(10));
		
		//customize the poling period
		wait.pollingEvery(Duration.ofSeconds(1));
		
		//ignore the expetion eithin the time duration
		wait.ignoring(Exception.class);
		
		//identify username textfeild
		WebElement email = driver.findElement(By.id("email"));
		//condetion
		wait.until(ExpectedConditions.visibilityOf(email));
		
		email.sendKeys("selenium");
		
		driver.quit();
		
		}

}
