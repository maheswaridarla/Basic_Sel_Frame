package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingRightclickButton {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		//launch the browser
				WebDriver driver = new EdgeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//navigate to an application
				driver.get("https://demo.guru99.com/test/simple_context_menu.html");
				
				//identify the element
				WebElement rightclickbutton = driver.findElement(By.xpath("//span[text()=\"right click me\"]"));
				//perform action
				Actions act = new Actions(driver);
				act.contextClick(rightclickbutton).perform();
				Thread.sleep(3000);
				
				//refresh the web page
				driver.navigate().refresh();
				//identify double click elemeny
				WebElement doubleclick = driver.findElement(By.xpath("//button[text()=\"Double-Click Me To See Alert\"]"));
				
				//perform action
				act.doubleClick(doubleclick).perform();
				Thread.sleep(3000);
				driver.quit();
	}

}

