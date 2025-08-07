package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShotofAnWebelement {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		//Launch the browser
				WebDriver driver = new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//implicitly wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//navigate to an application
				driver.get("https://www.flipkart.com/");
				Thread.sleep(3000);
				//identify the title 
				WebElement flipkarticon = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
				//
				File src = flipkarticon.getScreenshotAs(OutputType.FILE);
				//create a new file
				File dest = new File("./screenshot/flipkartEle.png");
				//copy the screenshot from src to dest
				FileUtils.copyFile(src, dest);
				//close the browser
				driver.quit();
	}

}
