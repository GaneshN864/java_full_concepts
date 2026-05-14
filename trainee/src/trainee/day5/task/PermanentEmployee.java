package trainee.day5.task;

public final class PermanentEmployee extends Employee implements BonusEligibility {
	private int bonus;
	
	 public int getBonus() {
		return bonus;
	}
	public void setBonus(int bonus) {
		this.bonus = bonus;
	}
	 public PermanentEmployee(int empId, String name, float salary,int bonus){
		super(empId,name,salary);
		this.bonus=bonus;
	}
	public void displayDetails(Employee e) {
		System.out.println("Employee ID: "+e.getEmpId());
		System.out.println("Employee name: "+e.getName());
		System.out.println("Employee Salary: "+e.getSalary());
		System.out.println("Employee bonus: "+bonus);
	}
	public double calculateSalary() {
		return this.getSalary()-(this.getSalary()*0.15);
	}
	
	public double calculateBouns(double salary) {
		return salary*0.15;
	}
}
