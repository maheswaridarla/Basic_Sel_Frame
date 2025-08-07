package Testng;

import org.testng.annotations.Test;

import net.bytebuddy.build.Plugin.Factory.UsingReflection.Priority;

public class Using_PriorityFlag {

	@Test()
	public void Login() {
		System.out.println("Login");
	}
	
	@Test()
	public void create() {
		System.out.println("create");
	}
	
	
	@Test()
	public void register() {
		System.out.println("register");
	}
	
	
	
}
