package com.Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WorkingWithList {
	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		
		names.add("kamal");
		names.add("rajini");
		names.add("vijay");
		
		//printing
		System.out.println("size: "+names.size());
		System.out.println("Contains: "+names.contains("rajini"));
		
		//removing
		names.remove("vijay");
		
		//Method for List (not from collection)
		names.set(1, "dhanush");
		
		List<String> names2 =  Arrays.asList("Dev","Eng");
		
		//adding to another list full bag
		names.addAll(names2);
		
		System.out.println("After addAll:"+names);
		
		//lambda removing with condition
		names.removeIf(n -> n.startsWith("r"));
		
		
		System.out.println("\nElement at index 0: "+names.get(0));
		
		//Iterating through List
		System.out.println("\nIterating using");
		for(String name:names) {
			System.out.println(name);
		}
		names.clear();
		System.out.println("\nIs Empty: "+names.isEmpty());
		
		
		List l = new ArrayList();
		l.add(new WorkingWithList());
		List l2 =  new ArrayList();
		l2.addAll(l);
		
		
		
		
	}
}
