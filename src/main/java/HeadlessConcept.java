import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessConcept {

	public static void main(String[] args) {
		// headless : no browser activity
		// no browser is visible means testing is happening behind the scene
		// It is slightly faster as browser is launching in backend

		// we use is cloud environment :linux maahine where browser is not
		// available,jenkins server(linux)
		// not recomended
		// to perform the headless we have to use following classes
		// chrome: ChromeOptions
		// firefox:FirefoxOptions
		// edge:EdgeOptions
		// safari doesnot support

//		FirefoxOptions fo= new FirefoxOptions();
//		fo.addArguments("--headless");
//		WebDriver driver= new FirefoxDriver(fo);

//		EdgeOptions eo= new EdgeOptions();
//		eo.addArguments("--headless");
//		co.addArguments("--Inprivate");

		ChromeOptions co = new ChromeOptions();
		// co.addArguments("--headless");
		co.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(co);

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println("title:" + driver.getTitle());
		driver.findElement(By.linkText("Forgotten Password")).click();
		System.out.println("title:" + driver.getTitle());
		driver.quit();

	}

}
