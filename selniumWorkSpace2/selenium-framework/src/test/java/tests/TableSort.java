package tests;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class TableSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

//click on the vegie column
driver.findElement(By.xpath("//tr/th[1]")).click();

//capture all the webElements into list
//inspect all the webelements and identify the locator that is common to all of them. use it to find Elements
List<WebElement> elementsList=driver.findElements(By.xpath("//tr/td[1]"));

//capture text of all webelements into a new list =original list 
List<String> originalList=elementsList.stream().map(s->s.getText()).collect(Collectors.toList());
System.out.println(originalList);

//apply sort to  the list from the previous step to get sorted list
List<String> sortedList=originalList.stream().sorted().collect(Collectors.toList());
System.out.println(sortedList);

// compare the sorted list with the original list
Assert.assertTrue(originalList.equals(sortedList));

//BUILDING CUSTOM METHODS USING JAVA STREAMS
//Print the price of beans APPROACH->scan the name of the column with 
//getText,when you get beans, then print its price 
List<String>price=elementsList.stream().filter(s->s.getText().contains("Beans")).
map(s->getPriceVeggie(s)).collect(Collectors.toList());
price.forEach(a->System.out.println(a));



	}

	private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String priceValue= s.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return priceValue;
		

}}
