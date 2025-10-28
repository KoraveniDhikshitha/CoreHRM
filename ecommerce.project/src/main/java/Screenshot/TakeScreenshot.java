package Screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;


public class TakeScreenshot {
	WebDriver driver;
	void LoginTest() throws IOException
	
	{
		try {
			//open the firefox browser
			 driver = new FirefoxDriver();
			driver.manage().window().maximize();
			//navigate the current url
			 driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
			 // get the title
			 String  title = driver.getTitle();//OrangeHRM - New Level of HR Management
			 // print the title of webpage
			 System.out.println("title of the webpage:" +title);
			 
		     //----------------------------------------verification code. // verify  and get the welcomepage
			 
		     if(title.equals("OrangeHRM - New Level of HR Management")) {
			System.out.println("title verified successfully");
			
		       }else
		          {
			System.out.println("title  not verified successfully");

		      }
		    
			 // identify the username
			 
			 driver.findElement(By.name("txtUserName")).sendKeys("selenium");
	         // verify the password
			 
			 driver.findElement(By.name("txtPassword")).sendKeys("sselenium");
			 
			 // verify the loginbutton
			 driver.findElement( By.name("Submit")).click();
			 //get and print the "welcome to your store!" text
			String text = driver.findElement(By.xpath("/html/body/div[3]/ul/li[1]")).getText();
			System.out.println(text);
			 if(text.equals("Welcome selenium")) {
					System.out.println("Welcomepage verified successfully");
					
				       }else
				          {
					System.out.println("Welcomepage  not verified successfully");

				      }
			 		
		     // enter the logout button
			driver.findElement(By.xpath("/html/body/div[3]/ul/li[3]/a")).click();
		     
			
		}catch(Exception e) {
			File desired_location = new File("C:\\Users\\HP\\Documents\\failure1.png");
			File copy_screenshot =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(copy_screenshot, desired_location);
			
			System.out.println("Take Screenshot");
		}
	}
	
		
	public static void main(String[] args) throws IOException
	{
		 TakeScreenshot login = new TakeScreenshot();
		login. LoginTest();
		

	}

}
