package test;

import org.testng.annotations.Test;
public class Day1 {

@Test

	public void Demo()
	{
		System.out.println("Hello");
		
	}
	
@Test(groups= {"Smoke"})
	public void Demo1()
	{
		System.out.println("bye");
	}
	
}
