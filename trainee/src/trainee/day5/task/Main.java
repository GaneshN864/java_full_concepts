package trainee.day5.task;

//import java.awt.event.PaintEvent;

public class Main {
	public static void main(String[] args) {
//	Employee e1=new Employee(123,"vicky",20000.00f);
//	Employee e2=new Employee(123,"vicky",20000.00f);
		HrDepartment hr = new HrDepartment();

//	hr.displayDetails(e1);
//	hr.displayDetails(e2);

//	e2.setSalary(100000);
//	e1.setSalary(-100);

		PermanentEmployee pe1 = new PermanentEmployee(12, "vicky", 10000.00f, 1000);
//	pe1.displayDetails(pe1);

		ContractEmployee ce1 = new ContractEmployee(13, "ganesh", 20000.00f, 3);
//	ce1.displayDetails(ce1);
		Manager mr1=new Manager(1,"Vasu",40000.00f,5,2500000);
		Department d = new Department(12, "Software Engineering", null);

		d.addEmployee(pe1);
		d.addEmployee(ce1);
		d.addEmployee(mr1);
//	d.display();
//	d.addEmployee(e2);
		// d.display();

		Payroll pr = new Payroll(d, 2000, 10);

		Department d1 = new Department(12, "Software Engineering", null);

		System.out.println(d.equals(d1));

		Employee.generateReport(ce1);
		
//		System.out.println(pe1.calculateSalary());
//		System.out.println(ce1.calculateSalary());
//		System.out.println(mr1.calculateSalary());
		
		DepartmentReport.generateSalaryReport(d.getL());
		
		HrDepartment.displayEmployeeDetails(ce1);

	}

}
