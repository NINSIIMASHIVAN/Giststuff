package tests.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ecommerceAutomation.AbstractValues.AbstractComponents;
import ecommerceAutomation.pageobjects.LandingPage1;
import ecommerceAutomation.pageobjects.productCatelogue;

public class productCatelogueTests {
	WebDriver driver;
	LandingPage1 landingPage;
	productCatelogue productsCatalogue;
	
	@BeforeMethod
	  public void setUp() {

        driver = new ChromeDriver();
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        landingPage = new LandingPage1(driver);
        productsCatalogue=new productCatelogue(driver);
        landingPage.goTo();
    }
	

	@Test
	public void productsList() 
	{
		List<WebElement>products=productsCatalogue.getProductList();
		productCatelogue.
	}
	
}


