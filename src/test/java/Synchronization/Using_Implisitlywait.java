package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Implisitlywait {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
		//navigate to an application
		driver.get("https://shoppersstack.com/");
		
		//Thread.sleep(50000);
		
		//identify the login button
		driver.findElement(By.id("loginBtn")).click();
	}

}

