import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
public class RelativeLocatorsConcept {

	public static void main(String[] args) throws InterruptedException {
		
		//selenium 4.x:
//		          above
//		           |
//		           |
//		left<-- element -->right
//		           |
//		           |
//		near      below
 //(near is used with 50 pixels distance)
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.aqi.in/dashboard/canada");

		Thread.sleep(3000);
		
		WebElement ele=driver.findElement(By.linkText("Prince George, Canada"));
		String rank=driver.findElement(with(By.tagName("p")).toLeftOf(ele)).getText();
		System.out.println(rank);
		 
		String aqi=driver.findElement(with(By.tagName("p")).toRightOf(ele)).getText();
		System.out.println(aqi);

		String belowcity=driver.findElement(with(By.tagName("p")).below(ele)).getText();
		System.out.println(belowcity);
		
		String abovecity=driver.findElement(with(By.tagName("p")).above(ele)).getText();
		System.out.println(abovecity);
		
		String nearcity=driver.findElement(with(By.tagName("a")).near(ele)).getText();
		System.out.println(nearcity);// nearest link with element.
		
	}

}
