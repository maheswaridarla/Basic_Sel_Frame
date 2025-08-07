package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PassTheTextUsingJavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Launching the browser
				WebDriver driver = new ChromeDriver();
		//maximize the window
				driver. manage().window().maximize();
		//implicitwait 
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
				driver.get("https://www.flipkart.com/");
		//identify search textfeild
			WebElement ele = driver.findElement(By.name("q"));
		//pass the text using javascript executor
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].value=arguments[1]",ele,"mobiles");
			Thread.sleep(3000);
		//click on an element
			WebElement searchbutton = driver.findElement(By.xpath("//a[@title=\"Cart\"]"));
			js.executeScript("arguments[0].click()",searchbutton);
			Thread.sleep(3000);
		//close the browser
		  driver.quit();
	}

}
