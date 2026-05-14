package com.Collection.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import trainee.thread.Volatile;

public class WaysToCreatingArrayList {
	public static void main(String[] args) {
		
		//1st way
		List<String> arr=new ArrayList<String>(100);
//		System.out.println(arr.size());
		List<String> link=new LinkedList<String>();
		
		//2nd way
		List<String> list=new ArrayList<>(Arrays.asList("a","b"));//modifiable list
		
		//3rd way
		List<String> list2=Arrays.asList("a","b");  //Fixed Size
		
		//4th Way
		List<String> list3=List.of("a","b");  //Immutable list (since java 9)
//		list3.remove(0);
		
		//5th Way(List Copy)
		List<String> list4=new ArrayList<>();
		list4.add("AA");
		list4.add("BB");
		List<String> list5=List.copyOf(list4);
		
		System.out.println(list4);
		System.out.println(list5);
		
		list4.add("c");
		list4.set(0, "D");
		System.out.println("After Updating: ");
		System.out.println(list4);
		System.out.println(list5);
		
		
		//Singleton List
		List<String> list6=Collections.singletonList("A");//one Element, Immutable List  
														//useful for Third Party method
		
		
		
		//Empty List(It take list Memory) some cases we want to return the list as per the return type but the for example none of the condition is correct we cannot return the null value so we should use the empty list 
		List<String> list7=Collections.emptyList();  //Immutable Empty Class
		List<String> list8=List.of();//Immutable Empty class
		
		
		System.out.println(list7.size());
		System.out.println(list8.size());
		
		
		for (String string : list7) {
			System.out.println("LIST 7");
		}
		
//		List<String> list10=null;
//		System.out.println(list10.size());
//		for (String string : list10) {
//			
//		}
		
		//checkAndIterateListValues();
		
		//List with PlaceHolder
		List<String> list9=Collections.nCopies(10, ",");
		System.out.println(list9);
		
		//Thread Safe
		List<String> list10=Collections.synchronizedList(new ArrayList<>());
		list10.add("KAMAL");
		
		
		
 	}

}
