package tests.pageobjects;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import ecommerceAutomation.pageobjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();

//applying implicit wait 
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//landing on the page 
driver.get("https://rahulshettyacademy.com/client");
LandingPage landingPage=new LandingPage(driver);

//logging in 
driver.findElement(By.id("userEmail")).sendKeys("rsaqauser@gmail.com");
driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
driver.findElement(By.id("login")).click();

//adding products to the cart
WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(5)); 
w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
WebElement myProd=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);

//clicking on add to cart

myProd.findElement(By.cssSelector(".card-body button:last-of-type")).click();


w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".toast-message")));

//adding iphone 13 pro to the cart
List<WebElement> s=driver.findElements(By.cssSelector(".col-sm-10"));

//filtering the list to get iphone 13 pro
WebElement iphonep13ro=s.stream().filter(z->z.findElement(By.cssSelector("h5 b")).getText().equals("IPHONE 13 PRO")).findFirst().orElse(null);
//clicking add to cart for iphone13

iphonep13ro.findElement(By.cssSelector("div button:last-of-type")).click();


w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".toast-container")));
//clicking on cart button
w.until(ExpectedConditions.invisibilityOfElementLocated(
	    By.cssSelector(".ngx-spinner-overlay")));

driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
	
	
//finding the products that were added to cart
List<WebElement> cartProducts=driver.findElements(By.cssSelector("div[class='cartSection'] h3"));
Boolean match=cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase("ZARA COAT 3"));	
Assert.assertTrue(match);
driver.findElement(By.cssSelector(".totalRow button")).click();

//returning all the products in cart ,
//Convert WebElements → List<String> (product names)
List<String> productNames = cartProducts.stream().map(product -> product.getText()) .collect(Collectors.toList());
productNames.forEach(product->System.out.println(product));

//checking out and selecting India as the country	
driver.findElement(By.cssSelector(".btn-primary")).click();
Thread.sleep(2000);
Actions a= new Actions(driver);
a.sendKeys(driver.findElement(By.cssSelector(".form-group")), "india").build().perform();
//applying explicit wait 
w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
driver.findElement(By.cssSelector(".btn.btn-primary.mt-1")).click();
	
	
	
	
	}

}
