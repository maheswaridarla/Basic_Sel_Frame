package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleAnsUrl {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Launch the browser
				WebDriver driver = new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//navigate to an application
				driver.get("https://www.facebook.com/");
				//fetch the title
				JavascriptExecutor js= (JavascriptExecutor)driver;
				System.out.println(js.executeScript("return document.title"));
				
				//fetch the url
				System.out.println(js.executeScript("return document.URL"));
				Thread.sleep(3000);
				
				//refersh the web page
				js.executeScript("history.go(0)");
				Thread.sleep(3000);
				driver.quit();
	}
	

}
