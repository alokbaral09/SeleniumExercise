package mytests;

import org.testng.annotations.Test;

public class DependsOnMethodConcept {
	@Test()
	public void loginTest() {
		System.out.println("login Test");
		int i=9/0;
	
	}
	
	@Test(dependsOnMethods = "loginTest")
	public void homePageTest() {
		System.out.println("homepage Test");
	
	}
	@Test(dependsOnMethods="homePageTest")
	public void searchTest() {
		System.out.println("search Test");
	
	}
}
