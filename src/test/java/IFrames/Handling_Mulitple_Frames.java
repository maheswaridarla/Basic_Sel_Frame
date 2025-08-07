package IFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Mulitple_Frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// Launche the browser
				WebDriver driver = new ChromeDriver();
				// Maximize the window
				driver.manage().window().maximize();
				// implicitly wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				// navigate to an application
				driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
				Thread.sleep(3000);
				//identify frame
				WebElement frame1 = driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
				Thread.sleep(3000);
               //
				driver.switchTo().frame(frame1);
				driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
				driver.findElement(By.id("password")).sendKeys("Admin@1234");
				driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
                Thread.sleep(3000);
                
				driver.findElement(By.id("submitButton")).click();
				Thread.sleep(3000);
				
			    //
				driver.navigate().refresh();
				driver.switchTo().frame(1);
				Thread.sleep(3000);
				//
				driver.findElement(By.id("username")).sendKeys("SuperAdmin@gmail.com");
				driver.findElement(By.id("password")).sendKeys("SuperAdmin@1234");
				driver.findElement(By.id("submitButton")).click();
				Thread.sleep(3000);
				driver.quit();
				
				

		}

		
	}


