import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomCssSelector {

	public static void main(String[] args) {
		// CSS-cascaded style sheet

		//cssSelector: is a locator
		//if id="input-email" then cssSelector will be as follows
		//  #id value or input#input-email
		//By.cssSelector("#input-email");
		//By.cssSelector("input#input-email");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://app.hubspot.com/login/legacy");
		
		
		//class:
		//   .classname or tag.classname
		//   .form-control  
		//  input.form-control 
		// c1.c2.c3..cn
		// .form-control.private-form_conrtol.login-email
		// input.form-control.private-form_conrtol.login-email
		// input.form-control.login-email
		// input.login-email
		
		//id and class together
		
		//  #id.classname  or .class#id
		// #input-email.login-email
		// .login-email#input-email
		// input.login-email#input-email  we can change the sequence
		
		
		//for any attribute in cssSelector syntax is as follows
		//    tagname[attribute='value']
		//    input[name='email']
		//    input[id='input-email']--css
		//    //input[@id='input-email']--xpath
		//    input[name='email']#input-email
       //	  input#input-email[name='email']
		//    input#input-email[name='email'].form-control
		
		//  tagname[attr1='value'][attr2='value'][attr3='value']
		//  input[name='email'][placeholder='E-Mail Address'][type='text']
		
		//text in css: No support
		
		//contains:
		//   tagname[attribute *='value']
		//   input[placeholder *='E-Mail']
		//   input[placeholder *='Address']
		
		
		//starts-with:
		// tagname[attribute ^='value']
	//   input[placeholder ^='E-Mail']
		
		//ends-with:
		// tagname[attribute $='value']
	//   input[placeholder $='Address']
		
		//parent to child:
		//  parenttag childtag:--direct + indirect child elements
		//  form#hs-login input#username
		
		// parenttag > childtag: --direct child elements
	   //  form#hs-login >div --8
	   //  form#hs-login >div --23
	   // select#Form_getForm_Country >option	
		
		//child to parent:backward traversing not applicable with css
		//sibling in css:only forward(following) is allowed
		// label[for='input-email'] + input-->immediate following sibling
		
		// select#Form_getForm_Country >option[value='Afghanistan'] ~ option--> used for all following siblings
		
		
		//   index in CSS:
		//   select#Form_getForm_Country>option:nth-of-type(2)-->it gives the second element of  option type
	   //   select#Form_getForm_Country>option:nth-of-type(n)-->it gives all elements of option type
		//  select#Form_getForm_Country>option:first-child->it gives first child
		//  select#Form_getForm_Country>option:last-child -->it gives last child
		//  select#Form_getForm_Country>option:nth-child(5)-->it gives 5th child
	    //  select#Form_getForm_Country>option:nth-last-child(5)-->it gives 5th child from the last index
	    //  select#Form_getForm_Country>option:nth-last-child(n)--> all elements will get
		//  select#Form_getForm_Country>option:nth-child(odd)-->it will give all odd index elements
		//  select#Form_getForm_Country>option:nth-child(even)-->it will give all even index elements
		//  select#Form_getForm_Country>option:nth-child(n+4)-->count starts from 4th element
		//  select#Form_getForm_Country>option:nth-child(4n)-->count for each 4 elements
		
		//odd-even in xpath:
		// 10 % 2=0
		// 9 % 2=1
		//  //select[@id='Form_getForm_Country']/option[position() mod 2=0]-->it gives even indexed elements
	   //  //select[@id='Form_getForm_Country']/option[position() mod 2=1]-->it gives odd indexed elements
		
		// comma is  CSS:
		// input#username , input#password , buttton#loginBtn ,input#remember
		int loginImpElmentsCount=driver.findElements(By.cssSelector("input#username , input#password , buttton#loginBtn ,input#remember")).size();
		System.out.println(loginImpElmentsCount);
		
		
		//not in CSS:
		//   input.form-control:not(input[name='search'])--> it will exclude the not element
	   //   input.form-control:not(input[name='search']):not(#input-password)
		
		//                xpath       vs      CSS
		
	    //1.syntax         complex             easy
		//2.performance     good               good
		//3.text             yes               no
		//4.sibling          yes               limited(only forward)
		//5.child to parent  yes               no
		//6.child to ancestors yes             no
		//7.index               yes            yes
		//8.not                yes             yes
		//9.comma/union       limited          yes
		//10.space            yes              no
		//11.SVG              yes              no
		//12.SHADOW DOM       no               yes
		//13.endswith         no               yes
		
		//Relative locators :selenium 4.x
		
	}

}
