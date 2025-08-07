package WebElementMethods;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_ValidationMethods {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to application
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify the element
		WebElement search = driver.findElement(By.id("small-searchterms"));
		System.out.println(search.isDisplayed());
		if(search.isDisplayed()) {
			search.sendKeys("mobiles");
			
		}
		else {
			System.out.println("not displayed");
		}
         Thread.sleep(3000);
         
		WebElement radiobutton =driver.findElement(By.id("pollanswers-1"));
	    radiobutton.click();
		System.out.println(radiobutton.isSelected());
		if (radiobutton.isSelected()) {
			
			System.out.println("radiobutton is selected");
		}
		
		else {
			System.out.println("radiobutton is not selected");
		}
		
		Thread.sleep(3000);
		
		 WebElement sub_btn= driver.findElement(By.id("newsletter-subscribe-button"));
	       System.out.println(sub_btn .isDisplayed());
	      
	       if (sub_btn.isEnabled()) {
	         sub_btn.click();
	         System.out.println("sub btn is displayed");
		}
	         else {
	        	 System.out.println("sub btn is not displayed");
	         } 
	        Thread.sleep(3000);
	        
		driver.quit();
	}

}
