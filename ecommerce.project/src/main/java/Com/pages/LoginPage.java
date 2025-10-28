package Com.pages;

import org.openqa.selenium.By;

import Com.Util.CommonUtils;
import Com.Util.TestNGUtils;
public class LoginPage {
	public final String  = null;

	//By username means By is data type username is reference variable
	// create a variable for username 
	 private final By by_username=By.xpath("//input[@name='txtUserName']");
	// create a variable for password
	 
	 private final By by_password=By.xpath("//input[@name='txtPassword']");
	 //create a variable for login
	 
	 private final By by_signin=By.xpath("//input[@name='Submit']");
	 //create a variable for welcomePage
	 
	 private final By by_welcomePage=By.xpath("//li[text()='Welcome selenium']");

	
	 
	 public void login()  {
		 try {
			// CommonUtils commonUtils = new CommonUtils();
			CommonUtils commonUtils = new CommonUtils();
			commonUtils.enterValue(getUsername(), "selenium", true);
			
			commonUtils.enterValue(getPassword(), "selenium", true);
			 
			 commonUtils.clickElement(getSignIn()); 
			 
		 }catch(Exception e)
		 {
			 TestNGUtils.assertFail(e.getMessage());
		 }
	 }

//calling the username by  creating method
public By getUsername() {
	return  by_username;
}
//calling the password by  creating method
public By getPassword() {
	return by_password;
}
//clicking the login by  creating method
public By getSignIn() {
	return   by_signin;
}
//verifying the WelcomePage by  creating method
public By getWelcomePage() {
	return  by_welcomePage;
}

}


