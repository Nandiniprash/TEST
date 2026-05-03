package Reusable_GenericUtilities;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Connect to DB");
	}
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Reading data from external resources");
	}
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Launching the browser");
	}
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Login to application");
	}

	@AfterSuite
	public void afterSuite()
	{
		System.out.println("Close the DB connection");
	}
	@AfterTest
	public void afterTest()
	{
		System.out.println("Close external files");
	}
	@AfterClass
	public void afterClass()
	{
		System.out.println("Close the browser");
	}
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("Logout from application");
	}
	
	
}
