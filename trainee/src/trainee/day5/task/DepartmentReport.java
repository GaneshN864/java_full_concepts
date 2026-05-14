package trainee.day5.task;

import java.util.List;

public class DepartmentReport {
	public static void generateSalaryReport(List <Employee> e) {
		for(Employee emp:e) {
			System.out.println(emp.calculateSalary());
		}
	}
}
