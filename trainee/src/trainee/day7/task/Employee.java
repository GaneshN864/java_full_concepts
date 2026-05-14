package trainee.day7.task;

public class Employee {
	private int id;
	private String name;
	private double salary;

	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public Employee() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	class ReportGenerator {
		public void report(Employee emp) {
			System.out.println("Employee name:"+emp.getName());
			System.out.println("Employee id:"+emp.getId());
			System.out.println("Employee Salary:"+emp.getSalary());
		}
		public void report() {
			System.out.println("Employee name:"+name);
			System.out.println("Employee id:"+id);
			System.out.println("Employee Salary:"+salary);
		}

	}
}
