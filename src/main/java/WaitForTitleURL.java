import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForTitleURL {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://classic.crmpro.com/");
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * boolean flag = false; try { flag = wait.until(ExpectedConditions
		 * .titleIs("Free CRM software for customer relationship management, sales,"));
		 * } catch (TimeoutException e) { System.out.println("Title is not matched"); }
		 * if (flag) { System.out.println("PASS"); } else { System.out.println("FAIL");
		 * }
		 */
		//String title=getPageTitleIs("Alok",5);
		//System.out.println(title);
		
		String title=getPageTitleContains("customer relationship management",5);
		System.out.println(title);
	}
	
	public static String getPageTitleIs(String expectedTitle,int timeout) {
		if(waitForTitleIs(expectedTitle,timeout)) {
			return driver.getTitle();
		}else {
			return "-1";
		}
		
	}
	
	public static String getPageTitleContains(String expectedTitle,int timeout) {
		if(waitForTitleContains(expectedTitle,timeout)) {
			return driver.getTitle();
		}else {
			return "-1";
		}
		
	}
	
	public static boolean waitForTitleIs(String expectedTitle,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		boolean flag = false;
		try {
			return wait.until(ExpectedConditions.titleIs(expectedTitle));//if title not matched it will throw Timeout exception
		} catch (TimeoutException e) {
			System.out.println("Title is not matched");
			return flag;
		}
	}
	
	public static boolean waitForTitleContains(String fractionTitle,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		boolean flag = false;
		try {
			return wait.until(ExpectedConditions.titleContains(fractionTitle));
		} catch (TimeoutException e) {
			System.out.println("Title is not matched");
			return flag;
		}
	}

}
