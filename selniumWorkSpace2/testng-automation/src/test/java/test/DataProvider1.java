package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {

	
@Test(dataProvider="dataSupplier")
public void internetHerokuApploginin(String username, String password)
{
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	driver.findElement(By.id("username")).sendKeys(username);
	driver.findElement(By.id("password")).sendKeys(password);
	driver.findElement(By.className("fa-sign-in")).click();
	System.out.println("Logged in using "+username+ "and" +password);
}
	@DataProvider(name="dataSupplier")
	public Object[][]Logins() 
	{
		Object[][] data= {{"tomsmith","SuperSecretPassword!"},{"Emily","qwe345"},{"Josiline","qw234tr5"}};
		return data;
	}
		
	
	









	
	
	
	
	
}
