package com.Collection.List;

import java.util.Arrays;

public class Main<T> {
//	private T[] list;
	private int i = 0;
	private T[] list1 =(T[]) new Object[10];

	public void add(T a) {
		
		if((list1.length%10)==0) {
			addSize();
		}
	}
	
	public void addSize() {
		T[] newlist= (T[]) new Object[list1.length+10];
		int i=0;
		for(T a:list1) {
			newlist[i]=a;
			i++;
		}
		list1=newlist;
	}
}
