package ecommerce.project;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
  @Test
  public void f() {
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("connecting to the database");
  }

  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("run the beforemethod");
	  
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("run the  afterMethod ");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("run the beforeclass");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("run the afterclass");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("run the beforetest");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("run the aftertest");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("disconnecting to the database");
  }

}
