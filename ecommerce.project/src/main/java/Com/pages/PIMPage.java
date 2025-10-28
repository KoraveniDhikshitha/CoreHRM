package Com.pages;


import Com.Base.BasePage;

public class PIMPage extends BasePage {
     static LoginPage loginpage=new LoginPage();

	public static void main(String[] args) {
	
		//log in to the application using the login page method
		loginpage.login();
		


	}

}
