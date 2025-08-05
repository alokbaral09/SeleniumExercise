import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		Thread.sleep(3000);
		
		int framecount= driver.findElements(By.tagName("frame")).size();
		System.out.println(framecount);
		
		//frame:deprecated
		//iframe:W3C standard
		
		//driver.switchTo().frame(2);
		//driver.switchTo().frame("main");
		driver.switchTo().frame(driver.findElement(By.name("main")));
		
		String header= driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);

	}

}
