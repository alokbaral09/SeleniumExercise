
public class AmazonTest {

	public static void main(String[] args) {
		BrowserUtil bUtil= new BrowserUtil();
		bUtil.initDriver("chrome");
		bUtil.launchURL("https://www.amazon.com");
		
		String title=bUtil.getPageTitle();
		System.out.println(title);
		if(title.contains("Amazon")) {
			System.out.println("title pass");
		}else {
			System.out.println("title fail");
		}
		
		System.out.println(bUtil.getPageURL());
		bUtil.quitBrowser();
	}

}
