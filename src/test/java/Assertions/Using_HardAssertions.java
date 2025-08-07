package Assertions;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Using_HardAssertions {

	@Test
	public void hardAssert() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		//fetch the title
		
		String actualtitle = driver.getTitle();
		
		String expectedtitle ="Facebook – log out";
		
		//validating title using hard assert
		//Assert.assertEquals(actualtitle, expectedtitle);
		
		//Assert.assertFalse(actualtitle.contains(expectedtitle));
		
		Assert.assertNotEquals(actualtitle, expectedtitle);
		
		//Assert.assertNull(expectedtitle);
		
		//Assert.assertTrue(actualtitle.contains(expectedtitle));
		
		//Assert.assertNotNull(expectedtitle);
		
		System.out.println("verify title");
		Assert.fail();
		
		driver.quit();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
