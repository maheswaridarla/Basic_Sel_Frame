package Using_selectclass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingautoSugessions {

	public static void main(String[] args) throws InterruptedException   {
		// TODO Auto-generated method stub
		//Launch the browser
				WebDriver driver =new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//implicitly wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//navigat to the application
				driver.get("https://demowebshop.tricentis.com/");
				//identify the search textfield
				driver.findElement(By.id("small-searchterms")).sendKeys("comp");
				Thread.sleep(3000);
			   List<WebElement> list = driver.findElements(By.xpath("//a[contains(text(),'comp')]"));
			   for(WebElement ele:list) {
				   System.out.println(ele.getText());
			   }
				Thread.sleep(3000);
				driver.quit();
				
				//element ni find chesetappudu vake line lo anni elements vunte daninini find cheyyadaniki contains use chesi manam ichina parcial text ni xpath ga tesukonte elements ni find chestamu
	}

}
