package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// Launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();
		// implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// navigate to an application
		driver.get("https://www.flipkart.com/");
		// identify the search textfeild
		driver.findElement(By.name("q")).sendKeys("mobiles" + Keys.ENTER);
		// fetch parent window id
		String pwid = driver.getWindowHandle();
		// identify product link and click on it
		driver.findElement(By.xpath("//div[contains(text(),'Motorola g45 5G (Brilliant G')]")).click();
		// fetch all the windows ids
		Set<String> wids = driver.getWindowHandles();
		String Title = "MOTOROLA g45 5G ( 128 GB Storage, 8 GB RAM ) Online at Best Price On Flipkart.com";
		for (String s : wids) {
			driver.switchTo().window(s);
			if (driver.getTitle().contains(Title)) {
				// identify the add to cartbutton and click on it
				driver.findElement(By.xpath("//button[text()='GO TO CART']")).click();
                Thread.sleep(3000);
                break;
			}
		}
		driver.switchTo().window(pwid);
		// close the browser
		driver.quit();

	}

}
