package test.employee_pay_calculation;

public class ContractEmployee extends Employee{
	static double fixed=500;
	
	public ContractEmployee(String name, double baseSalary) {
		super(name, baseSalary);
	}
	public double getFixed() {
		return fixed;
	}
}
