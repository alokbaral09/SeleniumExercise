package mytests;

import org.testng.annotations.Test;

public class InvocationCountConcept {
	
	
	
	@Test(invocationCount=10,priority=1)//this test will run 10 times,mostly we use this for performance testing
	public void paymentTest() {
		System.out.println("payment Test");
	}
	
	@Test(invocationCount=10,priority=2)//this test will run 10 times,mostly we use this for performance testing
	public void cartTest() {
		System.out.println("cart Test");
	}

}
