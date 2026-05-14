package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Department {
	private int deptId;
	private String name;
	private List<Employee> empList;
	
	public Department(int deptId, String name) {
		this.deptId = deptId;
		this.name = name;
	}
	
	public void addEmployee(Employee ed) {
		if(empList==null) {
			empList=new ArrayList<Employee>();
		}
		empList.add(ed);
	}
	
	public void displayDepartmentInfo() {
		System.out.println("Department Name :"+name);
		System.out.println("Department ID :"+deptId);
		System.out.println("Employee List :");
		if(empList==null) {
			System.out.println("No Employee in the Department");
		}else {
			for(Employee ed:empList){
				System.out.println();
				ed.displayEmployee();
			}
		}
		
	}
	

}
