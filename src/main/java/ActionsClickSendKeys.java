import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {

	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		Actions action= new Actions(driver);
		action.sendKeys(driver.findElement(By.id("input-firstname")), "alok").perform();
		action.click(driver.findElement(By.name("agree"))).perform();
		 
		
		//webelement.sendkeys-->sendkeys
		//Action.sendkeys---move-->click-->sendkeys (user action)
		
		//webelement.click-->click
		//Action.click---move-->click (user action)
		
		//two ways of entering the value into text field:
		//WE.sk
		//AC.sk
		//JS.sk not frequently used.

	}
	
	public static void doActionClick(By locator) {
		Actions action= new Actions(driver);
		action.click(getElement(locator)).perform();
		
	}
	public static void doActionSendKeys(By locator,String value) {
		Actions action= new Actions(driver);
		action.sendKeys(getElement(locator), value).perform();
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
