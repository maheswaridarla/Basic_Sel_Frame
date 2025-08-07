package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShotOfAWebpage {

	public static void main(String[] args) throws InterruptedException, IOException   {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		//downcast tks with wb(driver reference variable)
		TakesScreenshot ts =(TakesScreenshot) driver;
	    //take screenshot storing in temp file
		File src = ts.getScreenshotAs(OutputType.FILE);
		//create  a new  empty file
        File dest = new File("./SCREENSHOT/Flipkartwebpage.png");
        //copy the screenshot from src to dest
        FileUtils.copyFile(src, dest);
       //close the browser
        driver.quit();
		
	}

}
