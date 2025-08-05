import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVGHandle {

	public static void main(String[] args) throws InterruptedException {
		//SVG:Scalable Vector Graphics,SVG files are made up of vector graphics. 
		//That means they can be scaled to any size without losing quality.

   WebDriver driver= new ChromeDriver();
   driver.get("https://www.flipkart.com/");
   Thread.sleep(3000);
   
   driver.findElement(By.name("q")).sendKeys("macbook pro");
   driver.findElement(By.xpath("//form[contains(@class,'header-form-search')]//*[local-name()='svg' and @fill='none']")).click();


	}

}
