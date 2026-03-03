package comOrangeHRMTestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.OrangeHRM.base.BaseClass;

import comOrangeHRMpages.HomePage;
import comOrangeHRMpages.LogInPage;

public class LoginPageTest extends BaseClass{
  
	LogInPage logInPage;
	HomePage homePage;
	
	@Test(priority=1)
	public void VerifyLogo()
	{
		boolean flag=logInPage.validateLogo();
		Assert.assertTrue(flag);
	}
		
		@Test(priority=2)
		public void loginTest()
		{
			logInPage.login("Admin","admin123");	
			String actualUrl=driver.getCurrentUrl();
			String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
			Assert.assertEquals(actualUrl, expectedUrl);
			
         }
}
