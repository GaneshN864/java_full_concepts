package trainee.day5.task;

import java.util.Objects;

public abstract sealed class Employee permits PermanentEmployee,ContractEmployee,Manager,Intern{
	private int empId;
	private String name;
	private float salary;
	
	public Employee() {}
	
	public Employee(int empId,String name) {
		this.empId = empId;
		this.name = name;
	}
	
	public Employee(int empId, String name, float salary) {
		this.empId = empId;
		this.name = name;
		setSalary(salary);
	}
	
	public Employee(Employee e) {
		this.empId = e.empId;
		this.name = e.name;
		setSalary(e.salary);
		
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		if(salary>=0) {
		this.salary=salary;
		}
		else {System.out.println("Salary shouldn't be negative");}
	}

	@Override
	public int hashCode() {
		return Objects.hash(empId, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return empId == other.empId && Objects.equals(name, other.name)
				&& Float.floatToIntBits(salary) == Float.floatToIntBits(other.salary);
	}
	
	public static void generateReport(Employee emp) {
		
			if(emp instanceof PermanentEmployee) {
				PermanentEmployee p=(PermanentEmployee)emp;
				p.displayDetails(emp);
			}
			else if(emp instanceof ContractEmployee) {
				ContractEmployee c=(ContractEmployee)emp;
				c.displayDetails(emp);
			}
			else if(emp instanceof Manager){
				Manager m=(Manager)emp;
				m.displayDetails(emp);
			}
		}
	
	public abstract double calculateSalary();
	public abstract void displayDetails(Employee e);
	}
	


