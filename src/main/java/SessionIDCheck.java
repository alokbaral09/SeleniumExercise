import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIDCheck {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getCurrentUrl());
		driver.quit();
		System.out.println(driver.getCurrentUrl());//This line will give following exception.
		//NoSuchSessionException: Session ID is null. Using WebDriver after calling quit()?
		

	}

}
