import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthPopUp {

	public static void main(String[] args) {
		
		String username="admin";
		String password="admin";
		WebDriver driver= new ChromeDriver();
		//driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		//here admin:admin are userid and password,this auth pop is not a JS popup
		//here popup will not display rather it will be handled in the backend
		//Limitation is we can not user 2 @ in url
		driver.get("https://"+username +":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
		
		//Selenium 4.x:HasAuthenticated interface solve this @ problem
		//only for Chromiumdriver :chrome/edge browser
		((HasAuthentication)driver).register(() -> new UsernameAndPassword(username,password));
		
		
	}

}
