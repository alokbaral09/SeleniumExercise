import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebTablePagination {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(3000);
//		Actions act= new Actions(driver);
//		act.scrollToElement(driver.findElement(By.xpath("//h2[@id='tablepress-1-name']"))).click().perform();
//		Thread.sleep(3000);

		// single selection

//		while(true) {
//			//if element is present on the first page
//			if(driver.findElements(By.xpath("//td[text()='Ukraine11']")).size()>0) {
//				selectCountry("Ukraine11");
//				break;
//			}else {
//				//pagination and click on next button
//				WebElement next= driver.findElement(By.xpath("//button[@aria-label='Next']"));
//				
//				if(next.getAttribute("class").contains("disabled")) {
//					System.out.println("Pagination is over...Country is not found...");
//					break;
//				}
//				
//				next.click();
//				Thread.sleep(1000);
//			}
//		}

		// Multiple selection
		while (true) {
			// if element is present on the first page
			if (driver.findElements(By.xpath("//td[text()='India']")).size() > 0) {
				selectMultipleCountry("India");
				}
			//pagination logic
			WebElement next= driver.findElement(By.xpath("//button[@aria-label='Next']"));
			
			if(next.getAttribute("class").contains("disabled")) {
				System.out.println("Pagination is over...Country is not found...");
				break;
			}
			next.click();
			Thread.sleep(1000);
		}
	}

	public static void selectMultipleCountry(String countryName) {
		List<WebElement> eles = driver.findElements(
				By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"));
		for (WebElement e : eles) {
			e.click();
		}
	}

	public static void selectCountry(String countryName) {
		driver.findElement(By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"))
				.click();
	}

}
