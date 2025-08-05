import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropConcept {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://jqueryui.com/droppable/");
		 //drag and drop
		//element to element
		WebElement iframe = driver.findElement(By.className("demo-frame"));
		driver.switchTo().frame(iframe);
		By sourceElement=By.xpath("//div[@id='draggable']");
		By targetElement=By.xpath("//div[@id='droppable']");
		
		Actions action= new Actions(driver);
		/*
		 * action.clickAndHold(driver.findElement(sourceElement))
		 * .moveToElement(driver.findElement(targetElement))
		 * .release().build().perform();// build will arrange the action sequence
		 */		//builder pattern method having same return type
		
		/*
		 * Action dragAndDropAction
		 * =action.clickAndHold(driver.findElement(sourceElement))
		 * .moveToElement(driver.findElement(targetElement)) .release().build();// build
		 * will arrange the action sequence dragAndDropAction.perform();
		 */
		
		//only build()---no work
		//build method return Action that can be reused.
		//only perform()---will work
     //Actions is a class --used to achieve builder pattern using methods chaining to perform various actions in a sequence
      //Action is an Interface build() will return Action(Single or composite action) which can be used to later perform
		
		action.dragAndDrop(driver.findElement(sourceElement), driver.findElement(targetElement)).perform();
		
	}

}
