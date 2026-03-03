package ecommerceAutomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecommerceAutomation.AbstractValues.AbstractComponents;

public class LandingPage1 extends AbstractComponents{
WebDriver driver;

public LandingPage1(WebDriver driver)
{   super(driver);
	//initialization
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
//driver.findElement(By.id("userEmail")).sendKeys("rsaqauser@gmail.com");
	//driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
	//driver.findElement(By.id("login")).click();

//WebElement userEmail=driver.findElement(By.id("userEmail"));//POM


// ===== Web Elements =====
// The following is the syntax for Page factory 
@FindBy(id="userEmail")
WebElement email;

@FindBy(id="userPassword")
WebElement pwd;

@FindBy(id="login")
WebElement submit;


//action methods  oe what has to be done , sendkeys ,printout,click and many others 

public void goTo() 
{
	driver.get("https://rahulshettyacademy.com/client");
}


public void loginApplication(String emaili, String pass) 
{
	email.sendKeys(emaili);
	pwd.sendKeys(pass);
	submit.click();
}








}
