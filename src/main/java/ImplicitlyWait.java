import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWait {

	public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	//driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);// Sel 3.x code
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//Sel 4.x code
	//global wait:it will applied on all the web elements by default
	//it can not be applied for the specific web elements
	//it can not be applied for non web elements:title,url,pop ups,windows
	}

}
