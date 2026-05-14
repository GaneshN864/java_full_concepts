package com.Collection.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<>();

		employees.add(new Employee("Ganesh", 21));
		employees.add(new Employee("Kamal", 22));
		employees.add(new Employee("Vicky", 21));
		employees.add(new Employee("Mohan", 23));

		Employee e1 = new Employee();
		Employee e2 = null;
		employees.add(null);
		employees.add(e1);
		employees.add(e2);

//		for (Employee employee : employees) {
//			
//			System.out.println(employee);
//			if(employee == null) {
//				employees.remove(employee);
//			}
//		}

		Iterator<Employee> iterator = employees.iterator();
		System.out.println("Iterator Employee List: ");
		while (iterator.hasNext()) {
			Employee emp = iterator.next();
			System.out.println(emp);

			if (emp == null) {
//				employees.remove(emp);  //it wrong
				iterator.remove();
			}
		}
//		System.out.println(employees);
		ListIterator<Employee> itr = employees.listIterator();
		while (itr.hasNext()) {
			Employee employee = itr.next();
//			Employee employee = itr.previous();
			System.out.println(employee);
		}

		ListIterator<Employee> itr1 = employees.listIterator(employees.size());
		while (itr1.hasPrevious()) {
			Employee employee = itr1.previous();
			System.out.println(employee);
		}
	}
}
