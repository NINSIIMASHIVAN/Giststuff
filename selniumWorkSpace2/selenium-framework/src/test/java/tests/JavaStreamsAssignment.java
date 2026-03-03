package tests;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class JavaStreamsAssignment {
@Test

public void StreamFilter()	
{

	ArrayList<String> names=new ArrayList<String>();
	names.add("Abhijet");
	names.add("Don");
	names.add("Alekhya");
	names.add("Adam");
	names.add("Ram");	

//count the number of names that start with alphabet "A"
	Long c=names.stream().filter(s->s.startsWith("A")).count();
	System.out.println(c);
	
	//print the names that start with "A"
	names.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
	
	//print names whose length >4
	names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
	
	//sort the names and print the first 2 names
	names.stream().sorted().limit(3).forEach(s->System.out.println(s));
	
	//sort the names and print  in uppercase
	names.stream().sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	
	//sort the names and print the first 2 names  in uppercase
	names.stream().sorted().limit(2).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	
//print names which end with letter "a" with uppercase
names.stream().filter(s->s.endsWith("a")).forEach(s->System.out.println(s));


}
	
	
	
	
	
	
	
	
	
	
	
}
