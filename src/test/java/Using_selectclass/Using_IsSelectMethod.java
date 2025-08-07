package Using_selectclass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Using_IsSelectMethod {

	public static void main(String[] args) throws InterruptedException {

		
		//Launch the browser
		WebDriver driver=new EdgeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
       //navigate to application
		driver.get("https://www.amazon.in/");
	
		//identify the dropdown
		
		WebElement ele = driver.findElement(By.id("searchDropdownBox"));
		//ele.click();
		
		//create an object of select class
	    Select s= new Select(ele);
	    
        //select an option by using select index
	     s.selectByIndex(7);
	     
	     Thread.sleep(3000);
	     
		//select an option by using visibility
           s.selectByVisibleText("Books");
           
	     Thread.sleep(3000);
	     
		//select an option by using value attribute
	    s. selectByValue("search-alias=computers");
	    Thread.sleep(3000);
	    
		//get list of webelements
		List<WebElement> list = s.getOptions();
		for(WebElement ele1:list) {
			System.out.println(ele1.getText());
		}
		//check the dd wether it is single select or multi select dd
		if(s.isMultiple()) {
			System.out.println("Multi select dd");
			
		}
		else{
			System.out.println("single select dd");
		}
		//fetch the first selected options
		String text = s.getFirstSelectedOption().getText();
		System.out.println("first selected options:"+text);
		
		//fetch all selected options
		List<WebElement> selectdopt = s.getAllSelectedOptions();
		for(WebElement ele1:selectdopt) {
			System.out.println("selected options:"+ele.getText());
		}
		//close the browser
		driver.quit();
	}
}
