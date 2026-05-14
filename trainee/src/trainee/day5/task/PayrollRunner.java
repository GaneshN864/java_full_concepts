package trainee.day5.task;

public class PayrollRunner {
	
//	Employee emp;
	double payout;
	static FinanceDepartment fd=new FinanceDepartment();
	public void payroll(Employee e[]) {
		for(Employee emp:e) {
			payout+=emp.getSalary();
			emp.calculateSalary();
			if(emp instanceof PermanentEmployee) {
				((PermanentEmployee) emp).calculateBouns(emp.getSalary());
			}
			fd.processEmpSalary(emp);
		}
		System.out.println("Total payout: "+payout);
	}
	

}
