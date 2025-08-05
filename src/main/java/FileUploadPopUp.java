import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUp {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("need url here");
		//type=file --This is mandatory.
		
		WebElement chooseFile= driver.findElement(By.xpath(""));
		chooseFile.sendKeys("path of the file");
		

	}

}
