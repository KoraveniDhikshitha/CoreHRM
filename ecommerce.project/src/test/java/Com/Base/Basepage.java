package Com.Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Com.Util.CommonUtils;

public class Basepage {
  WebDriver driver;
  @BeforeTest
  public void beforeTest() {
	  CommonUtils.readPropertiesFile();
	  CommonUtils.openbrowserandnavigateurl();
  }

  @AfterTest
  public void afterTest() {
	  //driver.quit();
  }

}
