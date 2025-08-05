import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		// driver.findElement(By.name("q")).sendKeys("selenium");
		/*
		 * driver.findElement(By.name("q")).sendKeys("naveen automation labs");
		 * Thread.sleep(3000);
		 * 
		 * By suggessions=By.xpath("//ul/li//div[@class='wM6W7d']/span");
		 * List<WebElement> suggList= driver.findElements(suggessions);
		 * 
		 * System.out.println(suggList.size());
		 * 
		 * 
		 * for(WebElement e:suggList) { String text=e.getText();
		 * System.out.println(text); if(text.contains("selenium")) { e.click();
		 * break;//if you don't want to go further suggestion once training is found } }
		 */

		By searchField = By.name("q");
		By suggestions = By.xpath("//ul/li//div[@class='wM6W7d']/span");
		// doSearch(searchField, suggestions, "naveen automation labs", "selenium");
		//doSearch(searchField, suggestions, "selenium", "python");
		ElementUtil elUtil= new ElementUtil(driver);
		elUtil.doSearch(searchField, suggestions, "selenium", "cypress");
	}

	public static void doSearch(By searchField, By suggestions, String SearchKey, String matchValue)
			throws InterruptedException {
		driver.findElement(searchField).sendKeys(SearchKey);
		Thread.sleep(3000);

		List<WebElement> suggList = driver.findElements(suggestions);

		System.out.println(suggList.size());

		for (WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(matchValue)) {
				e.click();
				break;// if you don't want to go further suggestion once training is found
			}
		}
	}

}
