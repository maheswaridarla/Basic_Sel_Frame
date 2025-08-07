package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToAnApplication {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//Launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		String url="https://www.flipkart.com/";
		
		//javascript code
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.loaction=arguments[0]",url);
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
	}

}
