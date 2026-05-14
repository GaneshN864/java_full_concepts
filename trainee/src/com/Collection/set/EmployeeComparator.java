package com.Collection.set;

public class EmployeeComparator implements Comparable<EmployeeComparator> {
	private String name;
	private int age;
	
	public EmployeeComparator() {}

	public EmployeeComparator(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "\nEmployeeWorkingForComparator [name=" + name + ", age=" + age + "]\n";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public int compareTo(EmployeeComparator o) {
		
				
		return Integer.compare(this.getAge(),o.getAge());
	}
}
