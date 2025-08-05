import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarHandling {
	static WebDriver driver;

	public static void main(String[] args) {
		 driver= new ChromeDriver();
		 driver.get("http://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		 driver.findElement(By.id("datepicker")).click();
		 
			/*
			 * String
			 * actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText
			 * (); System.out.println(actMonYear);
			 * 
			 * while(!actMonYear.equalsIgnoreCase("January 2026")) {
			 * driver.findElement(By.xpath("//span[text()='Next']")).click();
			 * actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText
			 * (); } selectDate("25");
			 */
		 selectFutureDate("February 2026",30);
	}
	/*
	 * public static void selectPastDate(String expMonthYear,int day) {
	 * if(expMonthYear.contains("February") && day>29) { System.out.
	 * println("wrong date is passed..please pass the right date for February"+day);
	 * return; } if(day<1 || day>31) {
	 * System.out.println("wrong date is passed..please pass the right date.."+day);
	 * return; }
	 * 
	 * String
	 * actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText
	 * (); System.out.println(actMonYear);
	 * 
	 * while(!actMonYear.equalsIgnoreCase(expMonthYear)) {
	 * driver.findElement(By.xpath("//span[text()='Prev']")).click();
	 * actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText
	 * (); } selectDate(day); }
	 */
	
	public static void selectFutureDate(String expMonthYear,int day) {
		//for 30 days months April,june,sept.nov
		//ArrayList.contains(April) && day>30--return;
		if(expMonthYear.contains("February") && day>29) {
			System.out.println("wrong date is passed..please pass the right date for February"+day);
			return;
		}
		
		if(day<1 || day>31) {
			System.out.println("wrong date is passed..please pass the right date.."+day);
			return;
		}
		String actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		 System.out.println(actMonYear);
		 
		 while(!actMonYear.equalsIgnoreCase(expMonthYear)) {
			 driver.findElement(By.xpath("//span[text()='Next']")).click();
			 actMonYear=driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		 }
		 selectDate(day);
	}
	
	public static void selectDate(int day) {
		driver.findElement(By.xpath("//a[text()='"+day+"']")).click();
	}

}
