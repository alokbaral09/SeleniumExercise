import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorConcept {
    static WebDriver driver;
	public static void main(String[] args) {
		// JavascriptExecutor is an interface in Selenium
		//JS code is executed by the method executeScript()
		
		driver= new ChromeDriver();//top casting
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://classic.crmpro.com/");
		//interface casting:
		
		/*
		 * JavascriptExecutor js= (JavascriptExecutor)driver; String
		 * title=js.executeScript("return document.title;").toString();
		 * System.out.println(title);
		 * 
		 * String url=js.executeScript("return document.URL;").toString();
		 * System.out.println(url);
		 */
		
		JavaScriptUtil jsUtil= new JavaScriptUtil(driver);
		//System.out.println(jsUtil.getPageTitle());
		//jsUtil.generateJsAlert("I am logged in");
		
		
		String pageText=jsUtil.getPageInnerText();
		System.out.println(pageText);
		if(pageText.contains("Companies & Contacts")) {
			System.out.println("PASS");
		}

	}
	
	public static String getTitle() {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		String title=js.executeScript("return document.title;").toString();
		return title;
	}
	
	public static String getURL() {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		String URL=js.executeScript("return document.URL;").toString();
		return URL;
	}
//document.documentElement.innerText
}
