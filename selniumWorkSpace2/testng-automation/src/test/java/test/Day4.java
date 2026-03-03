package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day4 {

	@Test(groups= {"Smoke"})
	public void Demo6()
	{ 
		System.out.println("weblogin2");
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("I will run before all the methods in the class");
	}
	
	@AfterClass
	
	public void afterClass()
	{
		System.out.println("I will run after all the methods in the class");
	}
	
	@Parameters({"URL"})
	@Test
	
	public void Demo7(String urlname)
	{ 
		System.out.println("mobilelogin2");
		System.out.println(urlname);
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("I will execute last");
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("I am number one");
	}
	@Test
	public void Demo8()
	{ 
		System.out.println("APIlogin2");
	}
	
	
	
	
	
	
	
}
