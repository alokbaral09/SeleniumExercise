package mytests;

import org.testng.annotations.Test;

public class ExpectedExceptionConcept {
	int age;
	@Test(expectedExceptions=ArithmeticException.class)//use it for negative scenarios
	public void paymentTest() {
		System.out.println("payment Test");
		int i=9/0;
	}

	@Test(expectedExceptions= {ArithmeticException.class,NullPointerException.class})//use it for negative scenarios
		
	public void paymentTest1() {
		
		System.out.println("payment Test");
		int i=9/2;
		ExpectedExceptionConcept obj= null;
		
		obj.age=20;
		
	}
}
