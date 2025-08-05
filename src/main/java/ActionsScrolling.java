import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		//driver.get("https://www.freshworks.com/");
		//partial scrolling:
		Actions action= new Actions(driver);
		//action.sendKeys(Keys.PAGE_DOWN).perform();
		//Thread.sleep(2000);
		//action.sendKeys(Keys.PAGE_UP).perform();
		
		
		//full scrolling to footer and top of the page
		
		//action.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
		//Thread.sleep(2000);
		//action.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
		
		//scroll to element:
		action.scrollToElement(driver.findElement(By.linkText("OpenCart"))).pause(200)
		.click(driver.findElement(By.linkText("OpenCart"))).perform();
	}

}
