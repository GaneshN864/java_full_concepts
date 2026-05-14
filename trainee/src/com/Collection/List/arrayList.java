package com.Collection.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arrayList {
	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();
		list.add("KAMAL");
		list.add("Ganesh");
		list.add("Vicky");
		
		System.out.println("Size of the list is: "+list.size());
		System.out.println("KAMAL is present or not: "+list.contains("KAMAL"));
		
		list.remove("KAMAL");
		System.out.println(list);
		
		list.set(1, "KAMAL");
		System.out.println(list);
		
		list.add(1,"VICKY");
		System.out.println(list);
		
		List<String> list2=Arrays.asList("kudasai","ARIKATHO","Konishiva");
		list.addAll(list2);
		
		System.out.println(list);
		System.out.println(list2);
		
		list.removeIf(n->n.startsWith("k"));
		System.out.println("After Remove"+list);
		
		System.out.println("Element at index 0:"+list.get(0));
		
		System.out.println("Iteration using for each loop");
		for (String string : list2) {
			System.out.println(string);
		}
		list.clear();
		System.out.println("IS EMpty: "+list.isEmpty());
		System.out.println("Is Empty: "+ list2.isEmpty());
		
		System.out.println(list2);
		System.out.println(list);
		
//		ArrayList<String> a=(ArrayList<String>)list;
//		a.checkInvariants();
		
		ArrayList<Integer>arrlist=new ArrayList<Integer>();
		arrlist.add(1);
		arrlist.add(2);
		arrlist.add(3);
		arrlist.add(4);
		arrlist.add(5);
		
		arrlist.remove((Integer)1);
		System.out.println(arrlist);
//		arrlist.remove(1);
//		arrlist.remove(Integer.valueOf(1));
		System.out.println(arrlist);
		
		
	}

}
