import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendKeysWithPause {

	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By firstName = By.id("input-firstname");
		//WebElement firstEle = driver.findElement(firstName);

		/*
		 * Actions action = new Actions(driver);
		 * 
		 * String myName="Alok Baral";
		 * 
		 * char ch[]=myName.toCharArray();
		 * 
		 * for(char c:ch) { action.sendKeys(firstEle,
		 * String.valueOf(c)).pause(500).perform();
		 * 
		 * }
		 */
		doActionsSendkeysWithPause(firstName, "Alok Kumar", 300);

	}

	public static void doActionsSendkeysWithPause(By locator, String value, long pauseTime) {

		Actions action = new Actions(driver);

		char ch[] = value.toCharArray();

		for (char c : ch) {
			action.sendKeys(getElement(locator), String.valueOf(c)).pause(pauseTime).perform();

		}

	}
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}


}
