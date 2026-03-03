package ecommerceAutomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ecommerceAutomation.AbstractValues.AbstractComponents;

public class LandingPage extends AbstractComponents {
	WebDriver driver;
	//build a constructor as follows 
	public LandingPage(WebDriver driver) {
		super(driver);
		//initialisation
		this.driver=driver;
	}
//Page Object Model is constructed as follows 
	//WebElement UserEmail=driver.findElement(By.id("userEmail"));

	
	//page factory uses @FindBy annotation
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	//actions-what action do you want to perform?-log in 
	public void loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		
	}
	
//page url
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
	}


