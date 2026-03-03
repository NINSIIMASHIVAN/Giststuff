package comOrangeHRMTestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.OrangeHRM.base.BaseClass;

import comOrangeHRMpages.HomePage;

public class HomePageTest extends BaseClass{
HomePage homePage;
@Test(priority=3)
public void adminMenuTest()
{
	homePage.ClickOnAdmin();
	String currentUrl=driver.getCurrentUrl();
	String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";
	Assert.assertEquals(currentUrl, expectedUrl);
}
	
	
}
