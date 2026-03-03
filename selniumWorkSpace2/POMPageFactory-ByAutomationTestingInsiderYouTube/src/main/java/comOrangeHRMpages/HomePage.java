package comOrangeHRMpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OrangeHRM.base.BaseClass;

public class HomePage extends BaseClass {
//WebElements
@FindBy(css="a[href='/web/index.php/admin/viewAdminModule']")
WebElement adminMenu;

//constructor for Initializing webelements 
public HomePage()
{
PageFactory.initElements(driver, this);
}

//Action methods 
public SystemUsersPage ClickOnAdmin() 
{
	adminMenu.click();
	return new SystemUsersPage();
}









	
	
	
}
