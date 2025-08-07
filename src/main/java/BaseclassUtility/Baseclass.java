package BaseclassUtility;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Baseclass {
	
@BeforeSuite
public void bs() {
	Reporter.log("BS- Connect with the database",true);
}
@AfterSuite
public void as() {
	Reporter.log("AS- Disconnect with the database",true);
}
@BeforeTest
public void bt() {
	Reporter.log("BT- Configure the parallel Execution",true);
}
@AfterTest
public void at() {
	Reporter.log("AT- Close the parallel Execution",true);
}
@BeforeClass
public void bc() {
	Reporter.log("BC- Launch The Browser",true);	
}
@AfterClass
public void ac() {
	Reporter.log("AC- Quit The Browser",true);	
}
@BeforeMethod
public void bm() {
	Reporter.log("BM- LOGIN TO APPLICATION",true);
}
@AfterMethod
public void am() {
	Reporter.log("AM- Logout",true);
}
	
}
