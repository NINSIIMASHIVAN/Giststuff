package comOrangeHRMpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OrangeHRM.base.BaseClass;

public class LogInPage extends BaseClass {

	//-in each class,declare all the web elements as variable using @FindBy
@FindBy(name="username")
WebElement userName;

@FindBy(name="password")
WebElement passWord;

@FindBy(css="button[type='submit']")
WebElement LoginBtn;

@FindBy(xpath="//img[@alt='company-branding'])")
WebElement logo;
	
//add constructor to initialize the webElements."initElements"  method
public LogInPage() 
{
	PageFactory.initElements(driver, this);
}


//-Implement corresponding methods acting on the variables	
	
public boolean validateLogo()
{
	logo.isDisplayed();
	return true;

}

public 	HomePage login(String Uname,String Pwd) 
{
	userName.sendKeys(Uname);
	passWord.sendKeys(Pwd);
	LoginBtn.click();
	return new HomePage();
	
}
	
}
