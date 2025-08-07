package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingNotificationPopups {

	public static void main(String[] args) throws InterruptedException {
		//disabling the popups
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");//---->to do some internal settings on browser
		opt.addArguments("--disable-geolocations");//---->to do disable locatoin popups

//Launch the browser
		WebDriver driver = new ChromeDriver(opt);
		//maximiz the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to ana application
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		
		//identify notification popup
		driver.findElement(By.id("browNotButton"));
		
		Thread.sleep(3000);		
		
		//close the browser
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
