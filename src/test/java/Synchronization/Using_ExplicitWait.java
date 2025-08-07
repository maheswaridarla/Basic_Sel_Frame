package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Using_ExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver= new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
		
		// navigate to an application
		driver.get("https://shoppersstack.com");
		
		//identify the login button
		WebElement ele = driver.findElement(By.id("loginBtn"));
		
		//ecplicit wait
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));
		
		ele.click();
		
		
		driver.findElement(By.id("Email")).sendKeys("selenium");
		driver.findElement(By.id("Password")).sendKeys("abc@123");
		WebElement login_button = driver.findElement(By.xpath("//span[text()=\"Login\"]"));
		
		//explicit waot using for visibility of method
		
		wait.until(ExpectedConditions.elementToBeClickable(login_button));
		
		login_button.click();
		
		Thread.sleep(3000);
		
		
		
		driver.quit();
		

	}

}
