package TestPracties;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Xpath.UsingXpathbyContainsAtributesAndText;

public class PositiveLoginTest {

	public static void main(String[] args) throws InterruptedException {
		//LAUNCH THE BROWSER
		WebDriver driver= new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://practicetestautomation.com/practice-test-login/");
		//identify the username textfeild
		WebElement usernametf = driver.findElement(By.name("username"));
		usernametf.sendKeys("student");
		//identify the password tf
		WebElement passwordtf = driver.findElement(By.name("password"));
		passwordtf.sendKeys("Password123");
		//identify submit button and click on it
		WebElement button = driver.findElement(By.id("submit"));
		button.click();
		//verify the page contains sucsessfull logged in url
		String url = driver.getCurrentUrl();
	     if(url.contains("https://practicetestautomation.com/logged-in-successfully/")) {
		 System.out.println(" logged in url is verified");
	 }
	 else {
		 System.out.println("looged in url is not verified");
	 }
	 //identify the Congratulations student. You successfully logged in!
	 
	  String successfully = driver.findElement(By.tagName("strong")).getText();
	 if(successfully.contains(successfully)) {
		 System.out.println("Congratulations student. You successfully logged in! is displayedd");
	 }
	 else {
		System.out.println("Congratulations student. You successfully logged in! is not displayedd");
	}
	 //identify the log out button on web page
	 WebElement logout = driver.findElement(By.linkText("Log out"));
	 if(logout.isDisplayed()) {
		 System.out.println("log out button is displayedd");
	 }
	 else {
		 System.out.println("log out button is not displayed");
	 }
	 
		Thread.sleep(3000);
		driver.quit();
		
	}

}
