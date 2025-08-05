import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CarouselHandling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.noon.com/uae-en/");
		Thread.sleep(3000);
		getCrouselItems();
	}

	public static void getCrouselItems() {
		String xpath = "//h2[text()='Recommended for you']/../..//following-sibling::div//h2[@data-qa='product-box-name']";
		String nextXpath="//h2[text()='Recommended for you']/../..//following-sibling::div/div/button[contains(@class,'embla__button--next')]";

		List<WebElement> productList = driver.findElements(By.xpath(xpath));
		System.out.println(productList.size());
		
		//List<String> productNamesList= new ArrayList<>();
		Set<String> productSet= new HashSet<String>();
		while(!driver.findElement(By.xpath(nextXpath)).getAttribute("type").contains("disabled")) {
			for(WebElement e:productList) {
				String productName=e.getAttribute("title");
				productSet.add(productName);
			}
			
			driver.findElement(By.xpath(nextXpath)).click();
		}
//print the products
		for(String e:productSet) {
			System.out.println(e);
		}
	}

}
