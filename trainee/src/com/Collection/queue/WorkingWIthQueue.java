package com.Collection.queue;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

import com.Collection.Employee;

public class WorkingWIthQueue {
	public static void main(String[] args) {
		Queue<Employee> arr_queue = new ArrayDeque<>();
		Queue<Employee> arr_linkedList = new LinkedList<>();
		
		Employee e1 = new Employee("ganesh",70);
		Employee e2 = new Employee("dinga",60);
		Employee e3 = new Employee("manga",50);
		Employee e4 = new Employee("sanga",40);
		Employee e5 = new Employee("jinga",30);
		Employee e6 = new Employee("junga",40);
		Employee e7 = new Employee("thenga",30);
		
		arr_queue.add(e1);
		arr_queue.add(e2);
		arr_queue.add(e3);
		arr_queue.add(e4);
		arr_queue.add(e5);
		arr_queue.add(e6);
		arr_queue.add(e7);
		
		arr_linkedList.add(e1);
		arr_linkedList.add(e2);
		arr_linkedList.add(e3);
		arr_linkedList.add(e4);
		arr_linkedList.add(e5);
		arr_linkedList.add(e6);
		arr_linkedList.add(e7);
		
		System.out.println("arr_queue     : "+arr_queue);
		System.out.println("arr_LinkedList: "+arr_linkedList);
		
		
		//fetching elements using iterator
		System.out.println("\nGetting elemts using iterator");
		Iterator<Employee> iter= arr_queue.iterator();
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		System.out.println("First element: "+arr_queue.peek());
		System.out.println("First element: "+arr_linkedList.peek());
		
		System.out.println("Removed using poll: "+arr_queue.poll());//return null if the queue is empty
		System.out.println("Removed using poll: "+arr_linkedList.poll());
		
		System.out.println("arr_queue: "+arr_queue);
		
		System.out.println("Removed using remove: "+arr_queue.remove());//returns Exception if the queue is empty NPE
		System.out.println("Removed using remove: "+arr_linkedList.remove());
		
	}
}
