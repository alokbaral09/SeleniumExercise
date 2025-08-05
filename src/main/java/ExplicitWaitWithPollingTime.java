import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitWithPollingTime {

	
		static WebDriver driver;
		public static void main(String[] args) {
	          
	         driver = new ChromeDriver();
	         driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	         
	         By emailId=By.id("input-email");
	         
	       //  WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));//default polling time or interval time between request is 500 miliseconds
	         WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofSeconds(2));
	         //here we are explicitly mention the sleep time/polling time/interval time as 2 seconds
	         //The duration in milliseconds to sleep between polls.
	         wait.until(ExpectedConditions.visibilityOfElementLocated(emailId)).sendKeys("test@123");
	         
	         By terms=By.linkText("Terms & Conditions");
	 		ElementUtil elUtil= new ElementUtil(driver);
	 		elUtil.waitForElementAndClick(terms, 10);
	}

}
