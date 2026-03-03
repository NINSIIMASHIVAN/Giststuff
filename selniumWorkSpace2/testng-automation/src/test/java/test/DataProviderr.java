package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class DataProviderr {
	// here we pass different data sets for just one test , meaning the tests 
	//will run as many times as the sets of data provided
	
	@Test(dataProvider="dataSupplier")
	public void sampleLoginTest(String username,String password)
	{
	System.out.println("Loggedin using"+username+ "and" +password);	
	}

	@DataProvider(name="dataSupplier")
	public Object [][]SupplyDataMethod()
	{
		Object[][] data= {{"Shivan","123"},{"Babirye","234"},{"Asher","345"}};
		return data;
		
	}
	

		
	
	{
		
	}
}
