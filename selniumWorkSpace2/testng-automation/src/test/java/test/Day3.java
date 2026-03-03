package test;

import org.testng.annotations.Test;

public class Day3 {

	@Test
	public void Demo3()
	{ 
		System.out.println("weblogin");
	}
	
	
	@Test
	public void Demo4C()
	{ 
		System.out.println("mobileloginC");
			}
	@Test(dependsOnMethods= {"Demo5"})
	public void Demo4B()
	{ 
		System.out.println("mobileloginB");
	}
	public void Demo4A()
	{ 
		System.out.println("mobileloginA");
	}
	public void Demo5()
	{ 
		System.out.println("APIlogin");
	}
	
	
	
	
	
	
}
