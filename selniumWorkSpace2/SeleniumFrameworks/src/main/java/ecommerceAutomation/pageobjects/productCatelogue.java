package ecommerceAutomation.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ecommerceAutomation.AbstractValues.AbstractComponents;

public class productCatelogue extends AbstractComponents{

	WebDriver driver;


	public productCatelogue(WebDriver driver) 
	
	{
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	////adding products to the cart
	//WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(5)); 
	//w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	//List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	//WebElement myProd=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);

	

	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	By productsBy = By.cssSelector(".mb-3");
	
	//actions
	public List<WebElement> getProductList() 
	{
		waitForElementsToAppear(productsBy); 
		return products;
	}
	public WebElement products(String productName)
	{
		WebElement myprod=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
		return myprod;
	}
	
	public void addProductToCart(String productName)
	{WebElement myProd=getProductByName(productName);
		myProd.findElement(addToCart).click();
	}
	
	
	
	
	
}
