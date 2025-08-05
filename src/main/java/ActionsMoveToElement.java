import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://www.spicejet.com/");

		// Actions class:default
		// user actions: mouse or keyboard

		By addons = By.xpath("//div[text()='Add-ons']");
		By visaServices = By.xpath("//div[text()='Visa Services']");

		/*
		 * Actions action = new Actions(driver);
		 * action.moveToElement(driver.findElement(addons)).perform();
		 * 
		 * Thread.sleep(3000);
		 * 
		 * driver.findElement(visaServices).click();
		 */
		// parentChildMenu("Add-ons","Visa Services");

		By parentMenu = By.xpath("//div[text()='SpiceClub']");
		By childMenu = By.xpath("//div[text()='Benefits']");
		parentChildMenu(parentMenu, childMenu);
	}

	public static void parentChildMenu(By parentMenu, By childMenu) throws InterruptedException {

		Actions action = new Actions(driver);
		action.moveToElement(getElement(parentMenu)).perform();

		Thread.sleep(3000);
		getElement(childMenu).click();

	}

	public static void parentChildMenu(String parentMenu, String childMenu) throws InterruptedException {

		Actions action = new Actions(driver);
		action.moveToElement(getElement(By.xpath("//*[text()='" + parentMenu + "']"))).perform();

		Thread.sleep(3000);
		getElement(By.xpath("//*[text()='" + childMenu + "']")).click();

	}

	public static WebElement getElement(By loactor) {
		return driver.findElement(loactor);

	}

}
