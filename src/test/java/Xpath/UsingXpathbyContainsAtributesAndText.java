package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathbyContainsAtributesAndText {

	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//identify the rigister element
		driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();
        //identify the  gender redio button and select it
		driver.findElement(By.xpath("//input[contains(@id,\"gender-f\")]")).click();
		//identify first name text feild
		driver.findElement(By.xpath("//input[contains(@id,'FirstName')]")).sendKeys("mahi");
		//identify last name text feild
		driver.findElement(By.xpath("//input[contains(@id,'LastName')]")).sendKeys("darla");
		//identify email text feild
		driver.findElement(By.xpath("//input[contains(@id,'Email')]")).sendKeys("abc@gmail.com");
		//identify pswd text feild
		driver.findElement(By.xpath("//input[contains(@data-val-length,'The password ')]")).sendKeys("abc123");
		//identify conform password
		driver.findElement(By.xpath("//input[contains(@id,'ConfirmPassword')]")).sendKeys("abc123");
		Thread.sleep(3000);
		//identify the register button
		driver.findElement(By.xpath("//input[contains(@class,'button-1 register')]")).click();
		Thread.sleep(3000);
		//close the browser
		driver.quit();
		
	}

}
