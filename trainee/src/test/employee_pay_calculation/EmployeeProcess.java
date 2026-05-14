package test.employee_pay_calculation;

import java.util.ArrayList;

public class EmployeeProcess {

	public static void CalculateSalary(ArrayList<Employee> emp) {

		if (emp == null) {
			System.out.println("Employee not found");
			return;
		}
		for (Employee employee : emp) {

			if (employee == null) {
				System.out.println("Employee details not defined Correctly");
				System.out.println("=========================================================================");
				continue;
			}

			System.out.println("Employee name: " + employee.getName());
			System.out.println("Basic Salary :" + employee.getBaseSalary());
			if (employee instanceof FullTimeEmployee) {
				FullTimeEmployee fullTimeEmployee = (FullTimeEmployee) employee;
				System.out.println("Fianl Salary: "
						+ (employee.getBaseSalary() + (employee.getBaseSalary() * fullTimeEmployee.getBouns())));
			} else if (employee instanceof ContractEmployee) {
				ContractEmployee contractEmployee = (ContractEmployee) employee;
				System.out.println("Fianl Salary: " + (employee.getBaseSalary() + contractEmployee.getFixed()));
			}
			System.out.println("=========================================================================");
		}
	}
}
