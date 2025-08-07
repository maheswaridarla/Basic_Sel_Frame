package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_GetterMethods {

	public static void main(String[] args) {
		// launching the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an appliaction
		driver.get("https://www.flipkart.com/");
		//identify  web element 
	WebElement ele = driver.findElement(By.xpath("//span[text()=\"Appliances\"]"));
	//fetch the text
	System.out.println(ele.getText());
	//fetch the atribute
	System.out.println(ele.getAttribute("Appliances"));
	//fetch the tagname
	System.out.println(ele.getTagName());
	//fetch the size
	Dimension dim = ele.getSize();
	System.out.println("dimention:"+dim);
	System.out.println("hieght:"+dim.getHeight());
	System.out.println("width:"+dim.getWidth());
	
	//fetch the location
	Point loc = ele.getLocation();
	System.out.println("point:"+loc);
	System.out.println("x acces:"+loc.getX());
	System.out.println("y acces:"+loc.getY());
	//fetch the rect
	Rectangle rect = ele.getRect();
	System.out.println(rect.getDimension());
	System.out.println(rect.getPoint());
	//fetch the css value
	System.out.println("css value:"+ele.getCssValue("text-align"));
	
	
	
	
	//close the browser
	driver.quit();
	

	}

}
