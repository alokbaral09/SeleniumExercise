import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlokTest {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("promptBtn")).click();
		Alert alert=driver.switchTo().alert();
		alert.sendKeys("Alok");
		alert.accept();
		By message=By.xpath("//div[@class='widget-content']/p[@id='demo']");
		
		System.out.println(driver.findElement(message).getText());
		driver.quit();

	}

}
