package com.Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class WaysToCreateArrayList {
	public static void main(String[] args) {
		
		List<String> arr_list = new ArrayList<>();
		List<String> linedlist = new LinkedList<>();
		arr_list.add("Java");
		arr_list.stream().dropWhile(null)
		// modifiable like array refference only shared
		List<String> list2 = new ArrayList<>(Arrays.asList("A", "B", "C"));
		list2.add("0");

		List<String> list3 = Arrays.asList("A", "B", "C");
//	list3.add("dfjkd") exception

		List<String> list4 = List.of("a", "b", "c");// imutable List java 9)
//	list4.add("df");    no
//	list4.remove("B");  no

		// List copy
		List<String> original_list = new ArrayList<>();
		original_list.add("A");
		original_list.add("B");

		List<String> copy_list = List.copyOf(original_list);// return new immutable List | if change copy not affect

		System.out.println("original_list: " + original_list);
		System.out.println("copy_list: " + copy_list);

		original_list.add("C");
		original_list.set(0, "D");
		original_list.add("dd");
		System.out.println("original_list: " + original_list);
		System.out.println("copy_list: " + copy_list);

		// singleton List
		List<String> list5 = Collections.singletonList("A");
		// thirdPartyMethod(list5)//creating string in list type
		// list5.add("B")
		// list5.set(0, "c"); no
		// Empty list
		List<String> emptyList1 = Collections.emptyList();// immutable
		List<String> emptyList2 = List.of();// immutable

		List<String> emptyList = null;
		try {
			System.out.println("check " + emptyList.size());
			for (String i : emptyList) {
				System.out.println("trace " + i);
			}
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
		}

		// emptyList1.add("df");no
		// if method is returning a List
		/*
		 * List m(){ if(){ return list1; }else{ return Collections.emptyList(); or
		 * List.of(); } }
		 */
		// checkAndIterateListValues();

		// List with placeholders
		List<String> list6 = Collections.nCopies(100, "*");
		System.out.println(list6);
		System.out.println(list6);
		List<String> list7 = new ArrayList(100);
		list7.add("kamal");
		System.out.println(list7.get(0));

		// Synchronized List(thread safe)
		List<String> list8 = Collections.synchronizedList(new ArrayList<>());
		list8.add("A");

	}
}
