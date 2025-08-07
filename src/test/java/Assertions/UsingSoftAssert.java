package Assertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UsingSoftAssert {

@Test
public void softAssert() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.facebook.com/");
	//fetch the title
	
	String actualtitle = driver.getTitle();
	
	String expectedtitle="Facebook – log out";
	
	//verify title using soft assert
	SoftAssert soft = new SoftAssert();
	//soft.assertEquals(actualtitle, expectedtitle);
	//soft.assertNotEquals(actualtitle, expectedtitle);
	//soft.assertNull(expectedtitle);
	//soft.assertNotNull(expectedtitle);
	soft.assertTrue(actualtitle.contains(expectedtitle));
	System.out.println("verify title");
	driver.quit();
	soft.assertAll();
	}
	
}
