package Testng;

import org.testng.annotations.Test;

public class UsingInvocationCount {

@Test(priority = 1)
public void count() {
	System.out.println("count");
}
	
@Test(priority = 2)
public void b (){
	System.out.println("b");
}
	
@Test(invocationCount = 3,priority = 3)
public void c() {
	System.out.println("c");
}
	
	
	
	
	
}
