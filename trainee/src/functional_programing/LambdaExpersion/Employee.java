package functional_programing.LambdaExpersion;

import java.util.function.BiFunction;

public class Employee {
	
	private String firstName;
	private String lastName;
	private int deptID;
	private double salary;
	private String fullName;
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.fullName=concat.apply(firstName, this.lastName);
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.fullName=concat.apply(this.firstName, lastName);
		this.lastName = lastName;
	}
	public int getDeptID() {
		return deptID;
	}
	public void setDeptID(int deptID) {
		this.deptID = deptID;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Employee(String firstName, String lastName, int deptID, double salary) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.deptID = deptID;
		this.salary = salary;
		this.fullName=concat.apply(firstName, lastName);
	}
	
	public static BiFunction<String, String, String> concat = (str1,str2)-> str1+str2;

	@Override
	public String toString() {
		return "Employee [firstName=" + firstName + ", lastName=" + lastName + ", deptID=" + deptID + ", salary="
				+ salary + ", fullName=" + fullName + "]";
	}

	
	

}
