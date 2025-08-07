package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TsakOnJavascriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		
//Launching the browser
		WebDriver driver = new ChromeDriver();
//maximize the window
		driver. manage().window().maximize();
//implicitwait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//navigate to an application
		driver.get("https://www.facebook.com/");
//identify username textfeild
		WebElement un = driver.findElement(By.id("email"));
//pass the text using javascript executor
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].value=arguments[1]",un,"selenium");
        
        
//identify the passwarod text feild
        WebElement pswd = driver.findElement(By.name("pass"));
        js.executeScript("arguments[0].value=arguments[1]",pswd,"abc123");
      
        
  //identify the login button and click on it
        WebElement login = driver.findElement(By.name("login"));
        js.executeScript("arguments[0].click()",login);
        Thread.sleep(3000);
        
        
	}

}
