package com.Collection;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class WaysToCreateLinkedList {
public static void main(String[] args) {
	/*
	 * We cannot create linked list immutable
	 * */
	
	LinkedList<String> list1 = new LinkedList<>();
	list1.add("A");
	list1.add("B");
	System.out.println(list1.get(1));
	System.out.println(list1.size());
	//creating linkedList from a immutable list
	List<String> base = List.of("A","B","C");
	LinkedList<String> list2 = new LinkedList<>(base);
	list2.add("D");
	
	//create a linkedList using Arrays.asList()
	LinkedList<String> list3 = new LinkedList<>(Arrays.asList("A","B","C"));
	list3.add("D");
	
	//create a LinkedList copy
	LinkedList<String> original = new LinkedList<>();
	original.add("A");
	original.add("B");
	
	LinkedList<String> copy = new LinkedList<>(original);
	
//	LinkedList<String> list1 = List.of("A","B");
	
}
}
