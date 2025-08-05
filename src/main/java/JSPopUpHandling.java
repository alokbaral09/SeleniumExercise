import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
		 //JS alerts
		//1.alert
		//2.confirmation
		//3.prompt
		
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		//1.alert:
		/*
		 * driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click()
		 * ; Thread.sleep(3000); 
		 * Alert alert=driver.switchTo().alert(); String
		 * text=alert.getText(); 
		 * System.out.println(text); 
		 * alert.accept();//click on ok button 
		 * alert.dismiss();//click on cancel button
		 */
		//2.confirmation
		/*
		 * driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click
		 * (); Thread.sleep(3000); Alert alert=driver.switchTo().alert(); String
		 * text=alert.getText(); System.out.println(text); //alert.accept();//click on
		 * ok button alert.dismiss();//click on cancel button
		 */		
		//3.prompt:only one text field
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
		Alert alert=driver.switchTo().alert();
		String text=alert.getText();
		System.out.println(text);
		alert.sendKeys("alokbaral");
		alert.accept();//click on ok button
		//alert.dismiss();//click on cancel button
		
		
		//NoAlertPresentException: no such alert in case of no javascript popup on the page
	}

}
