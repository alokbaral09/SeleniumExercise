import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserMultipleWindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		 driver.get("https://www.orangehrm.com/en/30-day-free-trial");//parent window
		 String parntWindowId=driver.getWindowHandle();
		 
		 //if attribute  target="_blank" present,then that link will open in new window/tab
		 
		 WebElement executiveProfile= driver.findElement(By.xpath("//footer//a[contains(text(),'Executive Profile')]"));
		 WebElement pressReleases= driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
		 WebElement newsArticles= driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
		 WebElement csSupport= driver.findElement(By.xpath("//footer//a[contains(text(),'CS & Support')]"));
		 
		 
		 Actions act= new Actions(driver);
		 act.click(executiveProfile).perform();//child window
		 act.click(pressReleases).perform();//child window
		 act.click(newsArticles).perform();//child window
		 act.click(csSupport).perform();//child window
		 
		 //1.Fetch the window ids 
		 
			Set<String> handles= driver.getWindowHandles();
			Iterator<String> itr= handles.iterator();
			
			while(itr.hasNext()) {
				String windowId=itr.next();
				driver.switchTo().window(windowId);
				System.out.println(driver.getTitle());
				
				if(!windowId.equals(parntWindowId)) {
					driver.close();
				}
				Thread.sleep(1500);
			}
			driver.switchTo().window(parntWindowId);
			System.out.println("parent window title:" +driver.getTitle());
	}

}
