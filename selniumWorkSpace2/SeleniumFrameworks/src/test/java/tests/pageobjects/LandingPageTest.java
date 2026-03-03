package tests.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ecommerceAutomation.pageobjects.LandingPage1;
import ecommerceAutomation.pageobjects.productCatelogue;

public class LandingPageTest{
	
	 WebDriver driver;
	    LandingPage1 landingPage;	
	    
	    
	@BeforeMethod
	public void setup() 
	{driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.manage().window().maximize();
	landingPage=new LandingPage1(driver);
	landingPage.goTo();		
	}
	    	
@Test
public productCatelogue loginTest() 
{
	landingPage.loginApplication( "rsaqauser@gmail.com", "Test@1234");
	//verify that you land on products page using expected url
	String expectedUrl="https://rahulshettyacademy.com/client/#/dashboard/dash";
	String currentUrl=driver.getCurrentUrl();
	Assert.assertEquals(currentUrl, expectedUrl);
	return new productCatelogue(driver);
}

	@AfterMethod
	public void teardown() 
	{
		driver.close();
	}
	
}
