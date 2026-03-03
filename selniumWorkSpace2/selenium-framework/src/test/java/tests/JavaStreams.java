package tests;

import java.awt.List;
import java.util.ArrayList;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class JavaStreams {
	//count the number of names starting with alphabet A in list
	//@Test
	public void regular()
	{
		ArrayList<String> names=new ArrayList<String>();
		names.add("Abhijet");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Ram");
		int count=0;
		for(int i=0;i<names.size();i++)
		{
			String actualName=names.get(i);
			if(actualName.startsWith("A")) 
			{
				count++;
			}
		}
		
		System.out.println(count);
		
		
	}
//@Test
public void streamFilter()
{
	ArrayList<String> names=new ArrayList<String>();
	names.add("Abhijet");
	names.add("Don");
	names.add("Alekhya");
	names.add("Adam");
	names.add("Ram");
	
	Long c= names.stream().filter(s->s.startsWith("A")).count();
	//data type of count is long
	System.out.println(c);
	
	//print names whose length is >4
	//names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
	
	//to print a limited number out of the results , use method limit
	names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
	
}
public void streamMap()
{
	//print names which end with letter "a" with uppercase
Stream.of("Abhijet","Don","Alekya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));

//printing all elements of the arrayList
Stream.of("Abhijet","Don","Alekya","Adam","Rama").forEach(s->System.out.println(s));

//printing names which end with start with letter "A",in uppercase and sorted 
Stream.of("Abhijet","Don","Alekya","Adam","Rama").filter(s->s.startsWith("A")).map(s->s.toUpperCase()).sorted().forEach(s->System.out.println(s));

//to combine 2 arraylists  , sort them
ArrayList<String> subjects= new ArrayList<String>();
subjects.add("chemistry");
subjects.add("biology");
subjects.add("marthematics");

ArrayList<String> books= new ArrayList<String>();
books.add("rich Dad vs poor dad");
books.add("money");
books.add("Your Dreams are valid");
books.add("How to talk to anyone");
books.add("Atomic habits");

Stream<String> newStream=Stream.concat(subjects.stream(), books.stream());
//newStream.sorted().forEach(s->System.out.println(s));

//checking if money is present in newStream
boolean flag=newStream.anyMatch(s->s.equalsIgnoreCase("money"));
System.out.println(flag);
Assert.assertTrue(flag);


}
public void streamCollect()
{
	List ls=(List) Stream.of("Abhijet","Don","Alekya","Adam","Rama").filter(s->s.startsWith("A")).map(s->s.toUpperCase()).sorted().collect(Collectors.toList());
	System.out.println(((java.util.List<String>) ls).get(0));	


}

}
