package TestPracties;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Negativepasswordtest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
//launch the browser
		WebDriver driver = new ChromeDriver();
//maximize the window
		driver.manage().window().maximize();
//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//navigate to application
		driver.get("https://practicetestautomation.com/practice-test-login/");
//identify the username textfeild
		WebElement un = driver.findElement(By.name("username"));
		un.sendKeys("student");
//identify the password textfeild
		WebElement pswd = driver.findElement(By.name("password"));
		pswd.sendKeys("incorrectPassword");
//identify submit button and click on it
		WebElement button = driver.findElement(By.id("submit"));
		button.click();		
//identify the error message
		WebElement error = driver.findElement(By.id("error"));
		
		if(error.isDisplayed()) {
			System.out.println(error.getText());
		}
		else {
			System.out.println("Your username is invalid!is not displayed");
		}
//close the browser
		driver.quit();
		
	}

}
