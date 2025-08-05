import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrameHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-scenario/");//page
		Thread.sleep(3000);

//		driver.switchTo().frame("pact1").switchTo().frame("pact2")
//		.switchTo().frame("pact3").findElement(By.id("glaf")).sendKeys("Good package");
		
//		driver.switchTo().frame("pact1").switchTo().frame("pact2")
//		.switchTo().frame("pact3").switchTo().parentFrame().switchTo().parentFrame()
//		.findElement(By.id("inp_val")).sendKeys("Testing");
		
		String header=driver.switchTo().frame("pact1").switchTo().frame("pact2")
		.switchTo().frame("pact3").switchTo().parentFrame().switchTo().parentFrame()
		.switchTo().defaultContent().findElement(By.tagName("h3")).getText();
		
		System.out.println(header);
		
//		driver.switchTo().frame("pact1");//F1
//		driver.findElement(By.id("inp_val")).sendKeys("Testing");
//		driver.switchTo().frame("pact2");//F2
//		driver.findElement(By.id("jex")).sendKeys("Automation");
//		driver.switchTo().frame("pact3");//F3
//		driver.findElement(By.id("glaf")).sendKeys("Good package");
		//F3-->F2
		//introduced in selenium 4.0
		//driver.switchTo().parentFrame();//F2
		//driver.findElement(By.id("jex")).sendKeys(" Selenium");
		
		//F2-->F1
		//driver.switchTo().parentFrame();//F1
		//driver.findElement(By.id("inp_val")).sendKeys(" with passion");
		
		//F1-->main page we can use defaultContent or parentFrame
		//driver.switchTo().defaultContent();
		/*
		 * driver.switchTo().parentFrame();//if parent is browser then it will switch to
		 * browser page String header= driver.findElement(By.tagName("h3")).getText();
		 * System.out.println(header);
		 */
		
		//F1-->F2
		//driver.switchTo().frame("pact2");//F2
		//driver.findElement(By.id("jex")).sendKeys(" Task");
		
		//F1-->F3 : will not work.Because we have to follow the sequence as all frames are nested
		//driver.switchTo().frame("pact3");//F3
		//driver.findElement(By.id("glaf")).sendKeys("Good package");
		
		
		//page-->F1: yes
		//F1-->F2:yes
		//F2-->F3:yes
		//page-->F2:no
		//page-->F3:no
		//page-->F1--->F2-->F3 :yes
		//F3-->F2:yes(PF)
		//F2-->F1:yes(PF)
		//F1-->page:yes(PF/DC)
		//F3-->F2-->F1 :yes(PF)
		
		//If the driver is at F3 and we want to go to default page/main page,
//		driver.switchTo().defaultContent();
//	    String header= driver.findElement(By.tagName("h3")).getText();
//		System.out.println(header);
	}

}
