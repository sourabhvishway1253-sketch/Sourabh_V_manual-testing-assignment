package Generic_Utility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Base_Class {
	
	
    @BeforeSuite
	public void BS()
	{
		System.out.println("DataBase Open");
	}
     @BeforeTest
	public void BT()
	{
		System.out.println("Parellel Execution");
	}
    @BeforeClass
	public void BC()
	{
		System.out.println("Launching Browser");
	}
    @BeforeMethod
	public void BM()
	{
		System.out.println("Login To APP");
	}
   @AfterMethod
	public void AM()
	{
		System.out.println("Log Out from App");
	}
  @AfterClass
	public void AC()
	{
		System.out.println("Close Browser");
	}

  @AfterTest
	public void AT()
	{
		System.out.println("Parellel Execution");
	}

  @AfterSuite
	public void AS()
	{
		System.out.println("DataBase Close");
	}

}
