package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Using_KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		//maximize the winodw
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://www.flipkart.com/");
		//identify search textfeild
		WebElement searchtf = driver.findElement(By.name("q"));
		//create object action class
		Actions act = new Actions(driver);
		act.moveToElement(searchtf).click(searchtf).sendKeys("mobiles").keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
		
		Thread.sleep(3000); 
		
		driver.quit();
	}

}
