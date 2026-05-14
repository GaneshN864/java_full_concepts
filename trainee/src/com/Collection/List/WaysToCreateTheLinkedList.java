package com.Collection.List;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class WaysToCreateTheLinkedList {
	public static void main(String[] args) {
		LinkedList<String> list1=new LinkedList<String>();
		list1.add("A");
		list1.add("B");
		//Creating Linked list from a immutable List
		List<String> base=List.of("A","B","c");
		LinkedList<String> list2=new LinkedList<String>(base);
		list2.add("D");
		
		//Creating a linked list Using Arrays.asList()
		LinkedList<String> list3=new LinkedList<String>(Arrays.asList("A","B"));
		list3.add("C");
		
		//Create a LinkedList Copy
		LinkedList<String> original=new LinkedList<String>();
		original.add("A");
		original.add("B");
		
		LinkedList<String> copy=new LinkedList<String>(original);
		
		
	}

}
