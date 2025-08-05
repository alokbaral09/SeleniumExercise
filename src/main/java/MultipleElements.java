import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	public static void main(String[] args) {
		//find all links and print the text,ignore blank links
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		List<WebElement> linksList = driver.findElements(By.tagName("a"));

		int totalLinks = linksList.size();
		System.out.println("total lonks==>" + totalLinks);

		for (int i = 0; i < totalLinks; i++) {
			String text = linksList.get(i).getText();
			if (text.length() != 0) {
				System.out.println(i + "=" + text);
			}
		}
		System.out.println("------------------");
		//for each loop
		int count=0;
		for(WebElement e:linksList) {
			String text=e.getText();
			if (text.length() != 0) {
				System.out.println(count+"="+text);
			}
			count++;
		}
		

	}

}
