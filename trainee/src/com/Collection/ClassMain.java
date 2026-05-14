package com.Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;


public class ClassMain {
public static void main(String[] args) {
	//adding employee object to a list
	List <Employee>employees = new ArrayList<>();
	
	employees.add(new Employee("kamal",22));
	employees.add(new Employee("dinesh",23));
	employees.add(new Employee("gopal",22));
	employees.add(new Employee("chandru",23));
	employees.add(new Employee("rizwan",22));
	employees.add(new Employee("karthi",23));
	
	Employee e1=null;
	Employee e2=new Employee();
	employees.add(e2);
	employees.add(e1);

	
//	for(Employee e: employees) {
//		System.out.println(e);
//		if(e == null) {
//			employees.remove(e);
//	}
//	}
	
	Iterator<Employee> itr = employees.iterator();
	
	System.out.println("Iterating employee list: ");
	
	while(itr.hasNext()) {
		Employee emp = itr.next();
		System.out.println(emp);
		if(emp == null) {
			itr.remove();
			System.out.println("------------------");
			for(Employee e: employees) {
				System.out.println(e);
			}
			//while removing it will afftect to original array
			System.out.println("------------------");
		}
	}
	System.out.println("\n\n");
	for(Employee emp: employees) {
		System.out.println(emp);
	}
	
	//using list iterator
	ListIterator<Employee> itr2= employees.listIterator();
	
	while(itr2.hasNext()) {
		itr2.next();
		System.out.println("trace while");
		Employee emp = itr2.previous();
		System.out.println(emp);
	}
	
}
}
