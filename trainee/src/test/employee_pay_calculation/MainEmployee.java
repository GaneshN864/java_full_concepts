package test.employee_pay_calculation;

import java.util.ArrayList;

public class MainEmployee {
	public static void main(String[] args) {
		
		ArrayList<Employee> employees=new ArrayList<Employee>();
				
		Employee f1=new FullTimeEmployee("Vicky",27000.00);
		Employee f2=new FullTimeEmployee("Vignesh",28000.00);
		Employee f3=new FullTimeEmployee("Vasu",30000.00);
		Employee c1=new ContractEmployee("Ganesh",30000.00);
		Employee c2=new ContractEmployee("Mohan",35000.00);
		Employee c3=new ContractEmployee("Kamal",36000.00);
		
		employees.add(f1);
		employees.add(f2);
		employees.add(f3);
		employees.add(c1);
		employees.add(c2);
		employees.add(null);
		employees.add(c3);
		EmployeeProcess.CalculateSalary(employees);
		
	}
}
