package mytests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGFeatures {
	
//	BS--connectWithDB
//	BT--createUser
//	BC--openBrowser
//	
//			BM--logintoApp
//			Cart Test
//			AM--logout
//	
//			BM--logintoApp
//			payment Test
//			AM--logout
//	
//			BM--logintoApp
//			Search Test
//			AM--logout
//	
//	AC--close browser
//	AT--deleteUser
//	AS--disconnectWithDB
	
	
	
	@BeforeSuite//1
	public void connectWithDB() {
		System.out.println("BS--connectWithDB");
	}
	@BeforeTest//2
	public void createUser() {
		System.out.println("BT--createUser");
	}
	@BeforeClass//3
	public void openBrowser() {
		System.out.println("BC--openBrowser");
	}
	@BeforeMethod//4  //7 //10
	public void logintoApp() {
		System.out.println("BM--logintoApp");
	}
	@Test//11
	public void searchTest() {
		System.out.println("Search Test");
	}
	@Test//5
	public void cartTest() {
		System.out.println("Cart Test");
	}
	@Test//8
	public void paymentTest() {
		System.out.println("payment Test");
	}
	
	@AfterMethod//6 //9 //12
	public void logout() {
		System.out.println("AM--logout");
	}
	@AfterClass//13
	public void closeBrowser() {
		System.out.println("AC--close browser");
	}
	@AfterTest//14
	public void deleteUser() {
		System.out.println("AT--deleteUser");
	}
	@AfterSuite//15
	public void disconnectWithDB() {
		System.out.println("AS--disconnectWithDB");
	}
	

}
