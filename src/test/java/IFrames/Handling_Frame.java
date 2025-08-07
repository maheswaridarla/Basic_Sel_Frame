package IFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Frame {

	public static void main(String[] args) throws InterruptedException {
		//Launche the browser
		WebDriver driver = new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.zomato.com/india");
		//identify the login link and click on it
		driver.findElement(By.linkText("Log in")).click();
		
		Thread.sleep(3000);
		
		
		//switch to driver controle to frame
		driver.switchTo().frame("auth-login-ui");
		
		//identify mobile number text feild
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("6895423754");
		
		//insted of clicking cross button we can refersh the page
		//refersh the page
		driver.navigate().refresh();
//		
//		//identify cross button and click
//		driver.findElement(By.xpath("//i[@aria-label=\"close Modal\"]")).click();
//		Thread.sleep(3000);
		//switch driver controle to main web page
		driver.switchTo().defaultContent();
		
		//identify sign up link
		driver.findElement(By.linkText("Sign up")).click();
		Thread.sleep(3000);
		//close the browser
		driver.quit();
		
	}

}
