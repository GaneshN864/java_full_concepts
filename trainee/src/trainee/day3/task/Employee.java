package trainee.day3.task;

import java.util.Scanner;

public class Employee {
	static Scanner sc=new Scanner(System.in);
	private String name;
	private String department;
	private float salary;
	
	
	public Employee() {
		
		System.out.println("Enter your name: ");
		name=sc.nextLine();
		System.out.println("Enter your department: ");
		department=sc.nextLine();
		System.out.println("Enter your Salary: ");
		salary =sc.nextFloat();
		String details=toString();
		System.out.println(details);
		
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
//	public float getSalary() {
//		return salary;
//	}
	
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", department=" + department +  "]";
	}
	
	
	
	public static void main(String[] args) {
		
		Employee e= new Employee();
		
		
		
		
	} 
}
