package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_AncesterandDesendentXpath {

	public static void main(String[] args) {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an appliacton
		
		driver.get("https://www.amazon.in/");
		//identify search textfeild
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptops"+Keys.ENTER);
		//identify the element
		WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'ASUS Vivobook 15')]/ancestor::div[@class=\"a-section a-spacing-small a-spacing-top-small\"]/descendant::span[@class=\"a-price-whole\"]"));
		System.out.println(ele.getText());
		driver.quit();
		
		//Using Following sibling and preceding sibling axes
		//link/following-sibling::link/following-sibilng::sctript/preceding-siblink::meta
	}

}
