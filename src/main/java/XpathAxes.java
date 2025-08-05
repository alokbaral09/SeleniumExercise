import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxes {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		// label[normalize-space()='Yes']
		// here the text Yes has some spaces that can be normalized.

		// parent to direct child

		// select[@id='From_gtForm-Country']/option-->direct(233)
		// select[@id='From_gtForm-Country']//option-->direct(233)+indirect(0)-->descendant child elements
		// select[@id='From_gtForm-Country']/descendant::option

		// child to parent:
		// backward Traversing in DOM:
		// input[@id='username']/../../../../..(to go to immediate parent we will use
		// /..)

		// input[@id='username']/..
		// input[@id='username']/parent::div(preferable) immediate parent

		// Child to ancestor(not direct parent)
		// input[@id='username']/ancestor::div
		// input[@id='input-firstname']//ancestor::div[@id='content']
		
		//following:
		//input[@id='input-email']/following::input[@id='input-password']
		
		//preceding:
		//input[@id='input-password']/preceding::input[@id='input-email']
		
		//input[@id='input-email']/preceding-sibling::label
		
		// a[text()='Joe.Root']/ancestor::tr//input[@type='checkbox']--method1
		// //a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']--method2
		// //a[text()='Jasmine.Morgan']/parent::td/preceding-sibling::td/input[@type='checkbox']
		// driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
		
		//input[@id='input-firstname']-->it will search only for input tags,better performance
		//*[@id='input-firstname']-->it will search in whole DOM

		
		  selectUser("Joe.Root"); selectUser("Jasmine.Morgan");
		  
			/*
			 * List<WebElement> userDetails = driver .findElements(By.xpath(
			 * "//a[text()='Joe.Root']/parent::td/following-sibling::td")); for (WebElement
			 * e : userDetails) { String text = e.getText(); System.out.println(text); }
			 */
		//getUserDetails("Joe.Root");
	}
	
	public static List<String> getUserDetails(String username) {
		List<WebElement> userDetails = driver
				.findElements(By.xpath("//a[text()='"+username+"']/parent::td/following-sibling::td"));
		List<String> userDetailsList= new ArrayList<String>();
		for (WebElement e : userDetails) {
			String text = e.getText();
			//System.out.println(text);
			userDetailsList.add(text);
		}
		return userDetailsList;
	}

	public static void selectUser(String username) {
		driver.findElement(
				By.xpath("//a[text()='" + username + "']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
				.click();
	}
	// find the xpath for all elements present in one column on amazon.com site footer part
	//  //div[text()='Get to Know Us']/following-sibling::ul//a
	//  //div[text()='Make Money with Us']/following-sibling::ul//a
	//  //div[text()='Amazon Payment Products']/following-sibling::ul//a
	//  //div[text()='Let Us Help You']/following-sibling::ul//a

}
