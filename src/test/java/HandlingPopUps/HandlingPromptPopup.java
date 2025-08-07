package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPromptPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		//identify prompt popup and click on it
		driver.findElement(By.xpath("//button[text()=\"Click for JS Prompt\"]")).click();
		Alert al = driver.switchTo().alert();
		al.sendKeys("selenium");
		al.accept();
		Thread.sleep(3000);
		//capture the conformation message
		WebElement result = driver.findElement(By.id("result"));
		System.out.println(result.getText());
		Thread.sleep(3000);
		//close the browser
		driver.quit();
		
		
	}

}
