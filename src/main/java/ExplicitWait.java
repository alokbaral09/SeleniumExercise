import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
static WebDriver driver;
	public static void main(String[] args) {
             //      2.Explicit wait
	         //                    a.WebDriverWait
	        //                    b.FluentWait

		//Wait(I) method until();-implements-> FluentWait(C) until(){}+own methods(){}---Extended by-->WebDriverWait(C)-no methods
         driver = new ChromeDriver();
         driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
         
         By emailId=By.id("input-email");
         By password=By.id("input-password");
         By loginBtn=By.xpath("//input[@value='Login']");
         
//         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
//         WebElement email_ele= wait.until(ExpectedConditions.presenceOfElementLocated(emailId));
//         email_ele.sendKeys("alokbaral09@gmail.com");
//         
//         driver.findElement(password).sendKeys("Subhankari@8");
//         driver.findElement(loginBtn).click();
         waitForElementVisible(emailId,10).sendKeys("alokbaral09@gmail.com");
         getElement(password).sendKeys("test@123");
         getElement(loginBtn).click();
         
	
	}
	/**
	 * * An expectation for checking that an element is present on the DOM of a page. 
	 * This does not necessarily mean that the element is visible on the page.
	 * @param locator
	 * @param timeout
	 * @return
	 */
	 
	public static WebElement waitForElementPresent(By locator,int timeout) {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeout));
       return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	/**
	 * An expectation for checking that an element is present on the DOM of a page and visible on the page as well. 
	 * Visibility means that the element is not only displayed but also has a height and width that is greater than 0.
	 * @param locator
	 * @param timeout
	 * @return
	 */
	public static WebElement waitForElementVisible(By locator,int timeout) {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeout));
       return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
		
	}

}
