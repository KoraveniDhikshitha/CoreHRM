package Com.Util;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CommonUtils  {
	 static WebDriver driver;
	 static Properties config;
	 WebElement element=null;
	 public static void readPropertiesFile() {
		 
		 try {
			 //Access the config.properties file into working environment 
			 FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Downloads\\selenium software dump\\ecommerce.project\\src\\main\\java\\ecommerce\\properties\\config.properties");
			 //create the memory space for that config.properties file 
			 Properties config = new  Properties();
			 //store the config.properties file in an memory space
			 config.load(fis);
		 }catch(Exception e)
		 {
			System.out.println("not verify the page"); 
		 }
	 }
	 public static void openbrowserandnavigateurl() {
		 try {
			 String browser = config.getProperty("login");
			 if(browser.equals("firefox")){
				 driver=new FirefoxDriver();
			 }else if(browser.equalsIgnoreCase("chrome")){
				WebDriver  driver=new ChromeDriver();
				 
			 }else
			 {
				 System.out.println("unable to open the browser");
			 }
		
				driver.get(config.getProperty("url"));
			
		 }catch(Exception e)
		 {
			System.out.println(e.getMessage()) ;
		 }
	 }
	 
	
	 WebElement findElement( By by)  {
		
		 WebElement element=null;
		try {
			


 element = driver.findElement(by);
			
		}catch(Exception e)
		{
		TestNGUtils.assertFail(e.getMessage());
		}
		return element;	
	}
	
	   void clearWholeText(By by) {
	   
	   try {
		   // identify the username and clear it
	   

		   driver.findElement(by).clear();
	   }catch(Exception e) {
	   TestNGUtils.assertFail(e.getMessage());
	   }
   }
  public String  getElementText(By by, String string) {
	  String  elementText=null;

	 
	   try {
		   elementText = driver.findElement(by).getText();//Welcome selenium
			   }catch(Exception e) {
	   TestNGUtils.assertFail(e.getMessage());
	   }
	   return  elementText;
   }
   
    public void enterValue(By by,String value,boolean eClear) {
	   try {
		   //identify the username and enter the username
		   driver.findElement(by).sendKeys(value);
		   
		   
	   }catch(Exception e)
	   {
		   
	   }
	   }
	   public static void clickElement(By by) {
		   try {
			   driver.findElement(by). click();
		   }catch(Exception e)
		   {
			   TestNGUtils.assertFail(e.getMessage());
			   
		   }
	   
	   
   }
   
   }
	   
	   
   

