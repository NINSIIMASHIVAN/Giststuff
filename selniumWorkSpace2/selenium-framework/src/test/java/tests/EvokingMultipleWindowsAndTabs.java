package tests;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class EvokingMultipleWindowsAndTabs {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		
		//Invoking multiple windows/Tabs from Selenium using one driver
		//Scenario => Navigate to https://rahulshettyacademy.com/angularpractice/ 
		//Fill the "name" field with the first course name available at https://rahulshettyacademy.com 
	
	driver.get("https://rahulshettyacademy.com/angularpractice/");
	driver.switchTo().newWindow(WindowType.TAB);

	Set<String> windows=driver.getWindowHandles();//[ParentId,childId]
	Iterator<String> it=windows.iterator();
	String parentId=it.next();
	String childId=it.next();
	
	//switching to the child window
	driver.switchTo().window(childId);
	driver.get("https://rahulshettyacademy.com");
	
	String courseName=driver.findElement(By.xpath("//h3[text()='Selenium WebDriver with Java - Basics to Advanced']")).getText();
	
driver.switchTo().window(parentId);

WebElement name=driver.findElement(By.name("name"));
name.sendKeys(courseName);

//Get height and width of name edit box 
System.out.println(name.getRect().getDimension().getHeight());
	
//width	
System.out.println(name.getRect().getDimension().getWidth());	
	
//taking screenshoot of a webElement 
File file=name.getScreenshotAs(OutputType.FILE);

//file is now an object, but to get a physical one in png or pdf, we use a method called fileUtils .This method anables us to copy the file from the source to our local machine  as follows
	
FileUtils.copyFile(file, new File("logo.png"));	
	
	
	//taking screenshot of an entire page //you download jar of apache.common.io add it to jars and also add its dependency
File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(src, new File("myScreenshot.png"));	

File src1=name.getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(src1, new File("screenshot.png"));

driver.switchTo().window(parentId);
File src2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(src2, new File("i got this.png"));
	
	
	
	
	
	
	}

}
