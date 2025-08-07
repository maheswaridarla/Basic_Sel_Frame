package pom_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_Utility {

	public class demo_App {
		
	//declaration	
		@FindBy(xpath = "//h1[text()=\"Register\"]")
         private WebElement header;
		
		@FindBy(id = "name")
        private WebElement usernametf;
		
		@FindBy(id = "email")
        private WebElement emailtf ;
		
		@FindBy(id = "password")
        private WebElement pswdtf;
  
		@FindBy(xpath ="//button[@type=\"submit\"]")
        private WebElement registerbutoon ;
		
	

		
	//intialization
	
	public demo_App(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}



	//utilization
	public void getHeader() {
		 header.getText();
	}




	public void getUsernametf(String user) {
		 usernametf.sendKeys(user);
	}




	public void getEmailtf(String email) {
		 emailtf.sendKeys(email);
	}




	public void getPswdtf(String pswd) {
		 pswdtf.sendKeys(pswd);;
	}




	public void getRegisterbutoon() {
		 registerbutoon.click();
	}
	
	
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
