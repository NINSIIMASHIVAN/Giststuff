package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

import org.openqa.selenium.By;
public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
	driver.get("https://rahulshettyacademy.com/angularpractice/");
	//locating the label name=>first locate the element below it  and then use it to locate the desired element
	WebElement nameEditBox= driver.findElement(By.cssSelector("[name='name']"));
		
	System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());	
	
	//using" Below"to locate date of birth edit box- if the date of birth edit box is not unique
	//first locate the element above it ie the date of birth label
WebElement DateOfBirth=	driver.findElement(By.cssSelector("[for='dateofBirth']"));
	driver.findElement(with(By.tagName("input")).below(DateOfBirth)).click();
	
	//using "left of" to check the check me out if you love ice creams
	WebElement LoveIceCream=driver.findElement(By.className("form-check-label"));
	driver.findElement(with(By.tagName("input")).toLeftOf(LoveIceCream)).click();
	
	//using "Right of" to get the text on the first radio button
	WebElement studentRadioButton=driver.findElement(By.id("inlineRadio1"));
	System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(studentRadioButton)).getText());
	
	
	
	}

}
