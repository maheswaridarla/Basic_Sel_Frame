package Using_selectclass;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Using_MultiSelectDropdow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        //launch the browser
		WebDriver driver= new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://demoqa.com/select-menu");
		//identify multi select drop down
		WebElement multidd = driver.findElement(By.name("cars"));
		Select s = new Select(multidd);
		//check the dd is multi selected or single select
		System.out.println("multi select dd:"+s.isMultiple());
		
		s.selectByIndex(2);
		s.selectByValue("volvo");
		s.selectByVisibleText("Opel");
		
		//fetch all the options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options) {
			System.out.println("all the options:"+ele.getText());
			
		}
      //fetch the first selected option
		 String text = s.getFirstSelectedOption().getText();
		System.out.println("first selected option:"+text);
		
		
	//fetch all the selected options
		List<WebElement> selectdopt = s.getAllSelectedOptions();
		for(WebElement ele:selectdopt) {
			System.out.println("selected options:"+ele.getText());
			
		}
		//deselect the options
		s.deselectByIndex(2);
		Thread.sleep(3000);
		
		s.deselectByValue("volvo");
		Thread.sleep(3000);
		
		s.deselectByVisibleText("Opel");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}
	
	
	

}
