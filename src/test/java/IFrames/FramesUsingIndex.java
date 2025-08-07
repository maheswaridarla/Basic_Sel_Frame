package IFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesUsingIndex {

	public static void main(String[] args) throws InterruptedException {
		// Launche the browser
		WebDriver driver = new ChromeDriver();
		// Maximize the window
		driver.manage().window().maximize();
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		Thread.sleep(3000);
		
		//identify the outerframe
	    WebElement outer_frame = driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
		//switch driver control to frame using farme element
	    driver.switchTo().frame(outer_frame);
	    WebElement email = driver.findElement(By.xpath("//p[@class=\"para\" and contains(text(),'com')]"));
	    System.out.println(email.getText());
	    //switch  driver controle to frame using index
	    driver.switchTo().frame(0);
	    //identify the email text feild
	    driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
	    //identify password text feild
	    driver.findElement(By.id("password")).sendKeys("abc123");
	    //identify conform password
	    driver.findElement(By.id("confirm-password"));
	    //identify sign up button
	    driver.findElement(By.id("submitButton")).click();
	    
		Thread.sleep(3000);
		
		driver.quit();
	
	}

}
