package trainee.day8.task;

public class Employee {
	private int empId;
	private String name,department,designationString;
	private double salary;
	
	
	private Employee(EmployeeBuilder eb) {
		this.empId = eb.empId;
		this.name = eb.name;
		this.department = eb.department;
		this.designationString = eb.designationString;
		this.salary = eb.salary;
	}
	
	public void displayEmployee() {
		System.out.println("Employee Id: "+empId);
		System.out.println("Employee Name:"+name);
		System.out.println("Employee department: "+department);
		System.out.println("Employee Designation:"+designationString);
		System.out.println("Employee salary: "+salary);
	}
	
	static class EmployeeBuilder {
		private int empId;
		private String name,department,designationString;
		private double salary;
		
		public EmployeeBuilder setEmpIdName(int empId,String name) {
			this.empId = empId;
			this.name = name;
			return this;
		}
		
		public EmployeeBuilder setDepartment(String department) {
			this.department = department;
			return this;
		}
		public EmployeeBuilder setDesignationString(String designationString) {
			this.designationString = designationString;
			return this;
		}
		public EmployeeBuilder setSalary(double salary) {
			this.salary = salary;
			return this;
		}
		
		public Employee builder() {
			return new Employee(this);
		}
		
		
	}
	

}
