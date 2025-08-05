package mytests;

import org.testng.annotations.Test;

public class PriorityTest {
	@Test(priority=1)
	public void searchTest() {
		System.out.println("Search Test");
	}
	@Test(priority=3)
	public void cartTest() {
		System.out.println("Cart Test");
	}
	@Test(priority=2)
	public void paymentTest() {
		System.out.println("payment Test");
	}
	
	@Test(priority=0)
	public void ATest() {
		System.out.println("A Test");
	}
	@Test(priority=4)
	public void BTest() {
		System.out.println("B Test");
	}
	@Test(priority=5)
	public void CTest() {
		System.out.println("C Test");
	}
	
	@Test(priority=Integer.MIN_VALUE)//minimum priority
	public void minTest() {
		System.out.println("min Test");
	}
	@Test(priority=Integer.MAX_VALUE)//maximum priority
	public void maxTest() {
		System.out.println("max Test");
	}
	
}
//we can give negative priority also.nut it is not a good practice
//if we dont give any priority the default value is 0.The it will execute first the 0 priority TC
//is it a good practice to define priority:ans is NO
//We should follow AAA pattern :Arrange Act Assert
