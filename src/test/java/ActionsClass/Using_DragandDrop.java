package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Using_DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();

				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

				driver.get("https://demo.guru99.com/test/drag_drop.html");

				WebElement dragele = driver.findElement(By.id("fourth"));
				WebElement droploc = driver.findElement(By.id("amt7"));

				WebElement dragele1 = driver.findElement(By.id("fourth"));
				WebElement droploc1 = driver.findElement(By.id("amt8"));

				WebElement dragele2 = driver.findElement(By.id("credit2"));
				WebElement droploc2 = driver.findElement(By.id("bank"));

				WebElement dragele3 = driver.findElement(By.id("credit1"));
				WebElement droploc3 = driver.findElement(By.id("loan"));

				Actions act = new Actions(driver);

				act.dragAndDrop(dragele, droploc).perform();
				act.dragAndDrop(dragele1, droploc1).perform();
				act.dragAndDrop(dragele2, droploc2).perform();
				act.dragAndDrop(dragele3, droploc3).perform();

				Thread.sleep(3000);

				WebElement perfect = driver.findElement(By.xpath("//a[text()='Perfect!']"));
				System.out.println(perfect.getText());
				Thread.sleep(3000);

				driver.quit();

			}

		
	}


