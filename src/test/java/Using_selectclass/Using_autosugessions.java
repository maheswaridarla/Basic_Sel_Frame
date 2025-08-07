package Using_selectclass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_autosugessions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      
		//Launch the browser
		WebDriver driver =new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigat to the application
		driver.get("https://www.google.com/");
		//identify the search textfield
		driver.findElement(By.name("q")).sendKeys("sele");
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.xpath("//span[text()='sele']"));
		
		for(WebElement ele:list) {
			System.out.println(ele.getText());
		}
		
		Thread.sleep(3000);
		driver.quit();
	}

}
