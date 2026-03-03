package com.orange.HRM.test;


	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	import com.orange.HRM.Pages.LogInPage;

	public class minimizedLoginCodeTest {

	    WebDriver driver;
	    LogInPage logInPage;

	    @BeforeMethod
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	        logInPage = new LogInPage(driver);
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }

	    @Test
	    public void verifyLogo() {
	        Assert.assertTrue(logInPage.validateLogo());
	    }

	    @Test
	    public void verifyLogin() {
	        logInPage.login("Admin", "admin123");
	        String expectedURL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
	    }
	}


