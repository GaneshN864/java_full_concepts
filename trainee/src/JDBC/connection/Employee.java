package JDBC.connection;

//entity class
public class Employee {
	private String emp_name;
	private int emp_id;
	private double salary;
	private int dept_id;
	public String getEmp_name() {
		return emp_name;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getDept_id() {
		return dept_id;
	}
	public void setDept_id(int dept_id) {
		this.dept_id = dept_id;
	}
	public Employee(String emp_name, int emp_id, double salary, int dept_id) {
		super();
		this.emp_name = emp_name;
		this.emp_id = emp_id;
		this.salary = salary;
		this.dept_id = dept_id;
	}
	@Override
	public String toString() {
		return "Employee [emp_name=" + emp_name + ", emp_id=" + emp_id + ", salary=" + salary + ", dept_id=" + dept_id
				+ "]";
	}
	
	

}
