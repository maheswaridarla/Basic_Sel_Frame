package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledElements {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("file:///C:/Users/laksh/OneDrive/Desktop/login.html");
		
		//identify the element
		WebElement un = driver.findElement(By.id("UN"));
		//handling disabled textfeild
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",un,"selenium" );
		Thread.sleep(3000);
		//handling disabled button
		WebElement button = driver.findElement(By.id("Login"));
		js.executeScript("arguments[0].disabled=false",button);
		button.click();
		Thread.sleep(3000);
		
		driver.quit();
	}

}
