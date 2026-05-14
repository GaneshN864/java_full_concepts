package trainee.day5.task;

public final class ContractEmployee extends Employee {
	
	private int contractDuration;
	
	public int getContractDuration() {
		return contractDuration;
	}
	public void setContractDuration(int contractDuration) {
		this.contractDuration = contractDuration;
	}
	public ContractEmployee(int empId, String name, float salary,int contractDuration){
		super(empId,name,salary);
		this.contractDuration=contractDuration;
	}
	public void displayDetails(Employee e) {
		System.out.println("Employee ID: "+e.getEmpId());
		System.out.println("Employee name: "+e.getName());
		System.out.println("Employee Salary: "+e.getSalary());
		System.out.println("Employee contract Duration: "+contractDuration);
	}
	public double calculateSalary() {
		return this.getSalary();
	}
}
