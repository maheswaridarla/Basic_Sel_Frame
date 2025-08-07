package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_ActionsMethod {

	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		WebDriver driver=new ChromeDriver();
		//maximize the wondow
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify gthe searc feild
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("mobiles");
		search.clear();
		
		Thread.sleep(3000);
		search.sendKeys("mobiles");
		
		//click on search button
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		
		//identify the login buton
		driver.findElement(By.xpath("//a[text()=\"Log in\"]")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
