package DataProviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Using_MultiplesetOfData {

	@Test(dataProvider = "data")
	public void loginTestScript(String user,String password) {
		System.out.println(user+password);
	}
	@DataProvider
	public Object[][] data() {
		Object[][] obj= new Object[3][2];
		obj[0][0]="user1";
		obj[0][1]="password";
		
		obj[1][0]="user2";
		obj[1][1]="password2";
		
		obj[2][0]="user3";
		obj[2][1]="password3";
		
		return obj;
		
	}
	
}
