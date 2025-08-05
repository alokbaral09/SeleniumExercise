import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomXpath {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://app.hubspot.com/login");
		// relative xpath
		//htmltag[@attribute='value']
		
		//htmltag[@attribute1='value1' and @attribute2='value2']
		//htmltag[@attribute1='value1' or @attribute2='value2']  not recommended
		
		//text:
		//htmltag[text()='value']
		//a[text()='Register']
		//h2[text()='New Customer']
       //a---give all links
		//a[@href]--links with href attribute
		//a[not(@href)]--links without href attribute
	   //img--give all images
	   //input--give all input fields
		
		//contains():
		//htmltag[contains(@attribute,'value')]
		//input[contains(@id,'firstname')]
		
		//htmltag[contains(@attribute,'value') and contains(@attribute2,'value2')]
		//input[contains(@id,'firstname') and contains(@placeholder,'First')]
		//input[contains(@id,'firstname') and @placeholder='First Name')]
		
		//contains() with text():This is used for long text is present and we have to choose special value
		//htmltag[contains(text(),'value')]
		//h1[contains(text(),'Register')]
		
		//dynamic id
		//<input "id=firstname_123">
		//<input "id=firstname_456">
		//<input "id=firstname_789">
		
		//input[contains(@id,'firstname_')]
		//span[contains(text(),'your transaction id is')]
		
		//Starts-with():
		//htmltag[starts-with(@attribute,'value')]
		//input[starts-with(@placeholder,'First')]
		//h1[starts-with(text(),'Register')]
		
		//ends-with():NA
		
		//class:only one single class is allowed not multiple classes
		//By,className("form-control private-form_control login-email")
		//it will give exception InvalidSelectorException
		//but we make write in case of xpath
		//input[contains(@class,'login-email')]
		
		//driver.findElement(By.xpath("//input[@@@@id,text//testing/option]"));
		//InvalidSelectorException: invalid selector will throw for above statement,here xpath syntax is incorrect.
		
		driver.findElement(By.xpath("//input[@id='uermail11']")).sendKeys("test@gmail.com");
		//NoSuchElementException: no such element  will throw for above statement
		//here xpath syntax is correct
		
		
		//indexing in xpath:
		
		//(//a[text()='Forgotten Password'])[1]
		
		//(//a[text()='Forgotten Password'])[position()=1]
		//(//input[@class='form-control'])[6] 
		//(//a[text()='Forgotten Password'])[position()=6]
		//or  we can write with last() as follows
		//(//input[@class='form-control'])[last()]
		//To traverse back ward from last index as follows
		//  (//input[@class='form-control'])[last()-1]
		//  (//input[@class='form-control'])[last()-2]
		//  (//input[@class='form-control'])[last()-3]
		
	//	  ((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()]
		driver.findElement
		(By.xpath("((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()]"))
		.getText();
	}
	

}
