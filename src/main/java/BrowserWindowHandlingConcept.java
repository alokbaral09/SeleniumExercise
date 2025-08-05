import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandlingConcept {

	public static void main(String[] args) {
	 WebDriver driver= new ChromeDriver();
	 driver.get("https://www.orangehrm.com/en/30-day-free-trial");//parent window
	 
	 //if attribute  target="_blank" present,then that link will open in new window/tab
	 
	 WebElement executiveProfile= driver.findElement(By.xpath("//footer//a[contains(text(),'Executive Profile')]"));
	 
	 //executiveProfile.click();//child window
	 
	 Actions act= new Actions(driver);
	 act.click(executiveProfile).perform();//child window
	 
	 //1.Fetch the window ids parent and child  windows
	 
	Set<String> handles= driver.getWindowHandles();
	Iterator<String> itr= handles.iterator();
	String parentWindowId= itr.next();
	System.out.println("parent window id:" +parentWindowId);
	String childWindowId= itr.next();
	System.out.println("child window id:" +childWindowId);
	
	
	//2.Switching work
	
	driver.switchTo().window(childWindowId);
	System.out.println("child window title:" +driver.getTitle());
	driver.close();//close the child window
	driver.switchTo().window(parentWindowId);
	System.out.println("parent window title:" +driver.getTitle());
	driver.quit();//quit the parent window
	
	

	}

}
