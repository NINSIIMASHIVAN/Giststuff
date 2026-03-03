package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisation {
@Parameters({"URL1"})	
@Test	
public void Demoo(String appURL) 
{
WebDriver driver=new ChromeDriver();
driver.get(appURL);


}
}
