import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMethodChainingRegisterPage {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement firstName= driver.findElement(By.id("input-firstname"));
		Actions action= new Actions(driver);
		action.sendKeys(firstName, "Ayan")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys("Baral")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys("Baral@gmail.com")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys("34442424444")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys("Ayan@123")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys("Ayan@123")
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys(Keys.SPACE)
		.pause(200)
		.sendKeys(Keys.TAB)
		.pause(200)
		.sendKeys(Keys.ENTER)
		.build().perform();
	}
}
