package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest {
	protected WebDriver driver;

	@Parameters({ "url", "browser" })
	@BeforeTest
	
	//public void setUp(@Optional("https://google.com") String url, @Optional("chrome")String browserName)
	//if we want to run direct from java class not from testng.xml file then we can use @optional to ignore xml file
	
	
	
	public void setUp(String url, String browserName) throws IllegalAccessException  {
		System.out.println("browser is :" + browserName);
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("please supply right browser:" + browserName);
			throw new IllegalAccessException("WRONG browser :" + browserName);

		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
