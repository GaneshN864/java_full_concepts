package test.employee_pay_calculation;

public class FullTimeEmployee extends Employee {
	static double bouns=0.2;
	
	public FullTimeEmployee(String name, double baseSalary) {
		super(name, baseSalary);
	}

	public double getBouns() {
		return bouns;
	}	
}
