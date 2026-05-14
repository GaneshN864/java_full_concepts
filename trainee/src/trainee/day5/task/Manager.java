package trainee.day5.task;

import java.util.Scanner;

public final class Manager extends Employee{
//	static Scanner sc=new Scanner(System.in);
	private int teamSize;
	private float departmentBudget;
	
	public Manager() {}

	public Manager(int empId, String name, float salary,int teamSize,float departmentBudget) {
		super(empId, name, salary);
		setTeamSize(teamSize);
		setDepartmentBudget(departmentBudget);
	}
	
	
	
	
	
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
			if(teamSize<0){
				System.out.println("Enter the correct team size: ");
				return;
			}
		
		
		this.teamSize = teamSize;
	}
	public float getDepartmentBudget() {
		
		return departmentBudget;
	}
	public void setDepartmentBudget(float departmentBudget) {
	
			if(departmentBudget<0){
				System.out.println("Enter the correct team size: ");
				return;
			}
		this.departmentBudget = departmentBudget;
	}
	
	public void displayDetails(Employee e) {
		System.out.println("========================================");
		System.out.println("Employee ID: "+e.getEmpId());
		System.out.println("Manager name: "+e.getName());
		System.out.println("Employee Salary: "+e.getSalary());
		System.out.println("Team Size: "+teamSize);
		System.out.println("department Budget: "+departmentBudget);
		
	}
	
	public double calculateSalary() {
		return this.getSalary()-(this.getSalary()*0.15);
	}

	
	
}
