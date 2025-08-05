import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		Thread.sleep(3000);

		driver.findElement(By.cssSelector("div#imageTemplateContainer img")).click();
		Thread.sleep(3000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("Alok Baral");
		
		//need to come out the iframe,or come to main page
		
		driver.switchTo().defaultContent();
		
		//this element is on main page not inside the frame
		String header=driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
		System.out.println(header);
	}

}
