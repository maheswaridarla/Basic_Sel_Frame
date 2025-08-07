package Testng;

import org.testng.annotations.Test;

public class Using_TreadpullSize {

	@Test
	public void shinchan() {
		System.out.println("manual");
	}
	
	@Test(threadPoolSize = 3,invocationCount = 4 )
	public void doremon() {
		System.out.println("doremon");
	}
	
	
	
	
	
	
	
	
}
