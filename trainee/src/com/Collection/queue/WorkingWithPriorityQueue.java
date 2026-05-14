package com.Collection.queue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import com.Collection.Employee;

public class WorkingWithPriorityQueue {
	public static void main(String[] args) {
		PriorityQueue<Integer> pq1 = new PriorityQueue<>();
		PriorityQueue<String> pq2 = new PriorityQueue<String>();
		PriorityQueue<Employee> pq3 = null;
		
		pq1.add(30);
		pq1.add(10);
		pq1.add(20);
		pq1.add(5);
		
		System.out.println(pq1);
		
		String[] str= {"chapuni","chuppuni","manguni","kondaiya"};
		
		List<String> list= Arrays.asList(str);
		pq2.addAll(list);
		System.out.println(list);
		System.out.println(pq2);
		System.out.println(pq1.peek());
	
		Comparator<Employee> employee_order = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				
				return Integer.compare(o1.getAge(), o2.getAge());
			}
			
		};
		
		pq3 = new PriorityQueue<Employee>(employee_order);
		
		pq3.offer(new Employee("dinga",20));
		pq3.offer(new Employee("sanga",30));
		pq3.offer(new Employee("junga",40));
		pq3.offer(new Employee("manga",10));
		pq3.offer(new Employee("manga",10));
		
		System.out.println(pq3);
	}
}
