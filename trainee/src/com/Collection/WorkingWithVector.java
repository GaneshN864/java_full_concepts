package com.Collection;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class WorkingWithVector {
public static void main(String[] args) {
	Vector<String> names = new Vector<>();
	
	names.add("kamal");
	names.add("kamala");
	names.add("sumal");
	names.add("vamal");
	names.add("vamal");
	names.add("vamal");
	names.add("vamal");
	names.add("vamal");
	names.add("vamal");
	names.add("vamal");names.add("vamal");
	names.add("vamal");
	
	System.out.println("Vector Elements: "+names);
	
	System.out.println("Element at indext 2: "+names.get(2));
	
	names.set(1, "Balan");
	
	names.remove("sumal");
	
	System.out.println("After removal: "+names);
	
	System.out.println("size: "+names.size());
	
	System.out.println("Capacity: "+names.capacity());
	
	System.out.println("\nIterating using for-each:");
	
	for(String x: names) {
		System.out.println(x);
	}
	
	Iterator<String> iter = names.iterator();
	
	while(iter.hasNext()) {
		String name = iter.next();
		System.out.println("names: "+name);
		if(name.startsWith("B")) {
			iter.remove();
		}
	}
	
	Enumeration<String> enumerate = names.elements();
	
	System.out.println("\n\nGetting data by using Enumeration");
	
	while(enumerate.hasMoreElements()) {
		System.out.println(enumerate.nextElement());

	}
	
}
}
