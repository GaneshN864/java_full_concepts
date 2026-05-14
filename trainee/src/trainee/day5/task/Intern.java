package trainee.day5.task;

public final class Intern extends Employee{
	
	public Intern() {}
	public Intern(int empId,String name) {
		super(empId,name);
	}

	@Override
	public double calculateSalary() {
		// TODO Auto-generated method stub
		return 10000.00;
	}

	@Override
	public void displayDetails(Employee e) {
		HrDepartment.displayEmployeeDetails(e);
		
	}

}
