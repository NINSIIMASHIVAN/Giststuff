/**
 * 
 */
package com.orange.HRM.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.orange.HRM.Pages.LogInPage;

/**
 * 
 */
public class LogInPageTest {
	
@Test

public void verifyLogo() 
{
	
	WebDriver driver=new ChromeDriver(); 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
LogInPage logInPage=new LogInPage(driver);
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	boolean flag=logInPage.validateLogo();
	Assert.assertTrue(flag);
driver.close();
}
@Test
public void verifyLogin() 
{WebDriver driver=new ChromeDriver(); 
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
LogInPage logInPage=new LogInPage(driver);
driver.manage().window().maximize();
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
logInPage.login("Admin", "admin123");
String currURL=driver.getCurrentUrl();
String expectedURLAfterLogIN="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
Assert.assertEquals(currURL,expectedURLAfterLogIN);
	driver.close();
}




}
