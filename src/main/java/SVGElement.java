import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGElement {
	//browser-->page-->iframe-->svg-->g-->path
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();

		driver.get("https://petdiseasealerts.org/forecast-map#/");
		Thread.sleep(5000);

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));

		String svgXpath = "//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='regions']//*[name()='g' and @class='region']//*[name()='path']";
		List<WebElement> stateList = driver.findElements(By.xpath(svgXpath));
		System.out.println(stateList.size());
		
		Actions act= new Actions(driver);
		for(WebElement e:stateList) {
			act.moveToElement(e).perform();
			//System.out.println(e.getAttribute("name"));
			//Thread.sleep(1000);
			
			String nameAttr= e.getAttribute("name");
			if(nameAttr.contains("California")) {
				act.click().perform();
			}
			Thread.sleep(1000);
			
			
			//SVG:special xpath is used
			//parent svg:local-name() is used
			//child:g,path: name() is used
			
		}

	}

}
