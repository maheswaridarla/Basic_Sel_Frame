package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Using_explictWait {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//navigate to an application
		driver.get("https://shoppersstack.com/");
		WebElement button = driver.findElement(By.id("loginBtn"));
		
		//explicit wait using visibilty of method
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(button));
		
		button.click();
		
		//explicit wait using visibilty of method
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
	
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("selenium");
		WebElement pswd = driver.findElement(By.id("Password"));
	    pswd.sendKeys("abc@123");
	    WebElement login = driver.findElement(By.xpath("//span[text()=\"Login\"]"));
        Thread.sleep(3000);
        driver.quit();
	}

}
