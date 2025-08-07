package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//Launching the browser
		WebDriver driver = new ChromeDriver();
//maximize the window
		driver. manage().window().maximize();
//implicitwait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//navigate to an application
		driver.get("https://www.swiggy.com/restaurants");
//scroll the web page using hardcoded co-oredinates		
	JavascriptExecutor js= (JavascriptExecutor)driver;
	
	js.executeScript("window.scrollBy(100,1000)");//----> hardcodede code for scroll bar
//waithing statment for see the execution
//	Thread.sleep(3000);
//scroll the web page using element reference
	WebElement ele = driver.findElement(By.xpath("//h2[text()='Best Places to Eat Across Cities']"));
	//js.executeScript("arguments[0].scrollIntoView(true)", ele);
	//Thread.sleep(3000);
//scroll the web page usingelement co-ordinates
	int xAxis = ele.getLocation().getX();
	int yAxis = ele.getLocation().getY();
	//js.executeScript("window.scrollBy("+xAxis+","+yAxis+")");//---> 
	//Thread.sleep(3000);
	
//scroll till bottom of the web page
	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	Thread.sleep(3000);
//scroll till top of the web page	
	js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	Thread.sleep(3000);
//close the browser 
	driver.quit();
	}

}
