package assessment.questionthree;

public class Employee {
	private String name;
	private volatile double salary;
	
	
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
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
	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
	
	
	static boolean flag=false;
	
	synchronized void increamentSalary(double amount) {
		salary=salary-amount;
		flag=true;
		notify();
	}
	synchronized void calculateSalary(double taxAmount)  {
		while(flag) {
			try {
				wait();
			} catch (InterruptedException e) {
//				 TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		salary+=taxAmount;
	}
}
