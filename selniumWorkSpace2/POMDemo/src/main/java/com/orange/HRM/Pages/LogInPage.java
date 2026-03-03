package com.orange.HRM.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogInPage {
	WebDriver driver;
	
	//constructor
	public LogInPage(WebDriver driver) 
	{
		this.driver=driver;
	}
	
	
//webelements
	By username=By.name("username");
	By password=By.name("password");
	By login=By.cssSelector(".oxd-button");
	By logo=By.cssSelector("img[alt='company-branding']");
	
	//actions
	//validate logo displays
	//login using username "Admin"and password	"admin123"
	
	public boolean validateLogo()
	
		{
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
		    return driver.findElement(logo).isDisplayed();
		}

	
	
	public void login(String user,String pass) 
	{
		driver.findElement(username).sendKeys(user);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(login).click();
	}
}
