package Com.tests;

import org.testng.annotations.Test;

import Com.Util.CommonUtils;
import Com.Util.TestNGUtils;
import Com.pages.LoginPage;

public class TestPIMPage {
	
	LoginPage loginpage = new LoginPage();
  @Test(description="verify that an employee can be added successfully")
  public void addEmployeeThenVerify() {
	  //log in to the apllication using the login page method
	  
	  loginpage.login();
	
	TestNGUtils.assertTrue(CommonUtils. getElementText(loginpage.getWelcomePage(),"Welcome selenium"));
	 System.out.println("Welcome to github");
	  
  }
}
