package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
       //launch the browser
		WebDriver driver = new EdgeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.amazon.in/");
		//scroll the web page
		//create actoins onject
		Actions act=new Actions(driver);
		act.scrollByAmount(100,1800).perform();
		System.out.println(" web page is scrolled");
		//identify the element
		WebElement backtotop = driver.findElement(By.xpath("//span[contains(text(),'Back to top')]"));
		act.scrollToElement(backtotop).perform();
		System.out.println("element is visibile");
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
	}

}
