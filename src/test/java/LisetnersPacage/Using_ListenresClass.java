package LisetnersPacage;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseclassUtility.Baseclass;
@Listeners(ListenersUtility.Listeners.class)
public class Using_ListenresClass extends Baseclass{

	@Test

	public void listenersTest() {
	Reporter.log("Listeners test",true);	
	
	
	}
	
	
	
	
	
	
	
}
