import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CricInfoScorCardWebTable {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get(
				"https://www.espncricinfo.com/series/india-in-england-2025-1445348/england-vs-india-1st-test-1448349/full-scorecard");
		// String wkTakerName=
		//driver.findElement(By.xpath("//span[text()='KL Rahul']/ancestor::td/following-sibling::td/span")).getText();

		// System.out.println(wkTakerName);

		// System.out.println(getWicketTakerName("KL Rahul"));
		// System.out.println(getWicketTakerName("Karun Nair"));

		/*
		 * List<WebElement> scoreList = driver.findElements(By.xpath(
		 * "//span[text()='KL Rahul']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"
		 * )); for (WebElement e : scoreList) { String text = e.getText();
		 * System.out.println(text); }
		 */
		System.out.println(getPlayerScoreCard("KL Rahul"));
		
	}

	public static List<String> getPlayerScoreCard(String playerName) {
		List<WebElement> scoreList = driver.findElements(By.xpath("//span[text()='" + playerName
				+ "']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
		
		List<String> scoreCardList= new ArrayList<String>();
		for (WebElement e : scoreList) {
			String text = e.getText();
			scoreCardList.add(text);
		}
		return scoreCardList;
	}

	public static String getWicketTakerName(String playerName) {

		return driver
				.findElement(By.xpath("//span[text()='" + playerName + "']/ancestor::td/following-sibling::td/span"))
				.getText();

	}

}


//parent to direct child:/
//parent to child: form/child::div
//parent to indirect child://
//parent to child: form//child::div
//child to parent: parent::name or /..
//child to ancestor:ancestor::name or /../../..
//to preceding sibling: preceding::name
//to following sibling:following::name
