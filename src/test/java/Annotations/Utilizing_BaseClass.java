package Annotations;

import org.testng.Reporter;
import org.testng.annotations.Test;

import BaseclassUtility.Baseclass;

public class Utilizing_BaseClass extends Baseclass {
	@Test
	public void testScript() {
		Reporter.log("Create a Product",true);
	}
@Test
public void modify() {
Reporter.log("Modify the data",true);	
}
}
