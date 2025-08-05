package uitests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;

public class OpenCartLoginPageTest extends BaseTest{
	
	//data driven approach:fetch the test data from data providers:testng DP,excel.csv,json
	//parameterization of test cases
	@DataProvider
	public Object[][] getSearchData() {
		return new Object[][] {
			{"macbook","MacBook Pro"},
			{"imac","iMac"},
			{"samsung","Samsung Galaxy Tab 10.1"},
			{"samsung","Samsung SyncMaster 941BW"},
		};
		
		
		
	}
	
	@Test(dataProvider="getSearchData")
	public void searchTest(String serachKey,String productName) {
		driver.findElement(By.xpath("//input[@placeholder='Search']")).clear();
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(serachKey);
		driver.findElement(By.xpath("//div[@id='search']/span/button")).click();
		driver.findElement(By.linkText(productName)).click();
		String header= driver.findElement(By.tagName("h1")).getText();
		System.out.println(header);
		Assert.assertEquals(header, productName);
		
	}
	/*
	 * @Test public void searchTest() {
	 * driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(
	 * "macbook");
	 * driver.findElement(By.xpath("//div[@id='search']/span/button")).click();
	 * driver.findElement(By.linkText("MacBook Pro")).click(); String header=
	 * driver.findElement(By.tagName("h1")).getText(); System.out.println(header);
	 * Assert.assertEquals(header, "MacBook Pro");
	 * 
	 * }
	 */
}
