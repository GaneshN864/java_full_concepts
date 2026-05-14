package trainee.day5.task;

public class FinanceDepartment implements Payable{
	private void processSalary(Employee e) {
		System.out.println("Salary is processing.....");
		processPayment(e.getSalary());
	}
	@Override
	public void processPayment(double amount) {
		System.out.println("your Salary is: "+amount);
		
	}
	public void processEmpSalary(Employee e) {
		processSalary(e);
	}
}
