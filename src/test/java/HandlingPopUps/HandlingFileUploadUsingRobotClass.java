package HandlingPopUps;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingFileUploadUsingRobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//copy the path and store it in clip bpoard
		StringSelection str= new StringSelection("C:\\Users\\laksh\\OneDrive\\Desktop\\Darla-Maheswari[1].docx");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		//navigat to an applicaton
	    driver.get("https://the-internet.herokuapp.com/upload");
	    
	    //identifying the choose file element
	    WebElement upload = driver.findElement(By.id("file-upload"));
		
		//doing click action using actions class
	    Actions act = new Actions(driver);
	    act.click(upload).click();
	    Thread.sleep(3000);
	    
		//using robot class for pasting the path
	    Robot r = new Robot();
	    r.keyPress(KeyEvent.VK_CONTROL);
	    r.keyPress(KeyEvent.VK_V);
	    Thread.sleep(3000);
	    
	    r.keyRelease(KeyEvent.VK_CONTROL);
	    r.keyRelease(KeyEvent.VK_V);
	    Thread.sleep(3000);
	    
	    
	    r.keyPress(KeyEvent.VK_ENTER);
	    r.keyRelease(KeyEvent.VK_ENTER);
	    Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
	}

}
