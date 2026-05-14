package com.Collection.set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class MainEmployeeWorkingForComparator {
	public static void main(String[] args) {
		LinkedHashSet<Integer> lh = new LinkedHashSet<>();
		lh.add(23);
		lh.add(3);
		System.out.println(lh.getFirst());
		Comparator<EmployeeComparator> employee_order_name = new Comparator<EmployeeComparator>() {

			@Override
			public int compare(EmployeeComparator o1, EmployeeComparator o2) {


				return o1.getName().compareTo(o2.getName());

			}
		};

		Set<EmployeeComparator> employees = new TreeSet<>();

		employees.add(new EmployeeComparator("kamal", 22));
		employees.add(new EmployeeComparator("vimal", 12));
		employees.add(new EmployeeComparator("pavan", 10));
		employees.add(new EmployeeComparator("Vimal", 12));
List<EmployeeComparator> list = new ArrayList<>(employees);
		Collections.sort(list,employee_order_name );
		System.out.println(employees);
		System.out.println(list);
		System.out.println(("".equals("")));
//System.out.println(Integer.valueOf(new EmployeeComparator("kamal", 22)+""));
		Thread.yield();
	}
}
//return type