package trainee.day8.task;



public class Main {
	public static void main(String[] args) {
//		//Configuration management: 
//		
//		ConfigManager cm=ConfigManager.getInstance("localhost:3306", "3306", "Sql");
//		ConfigManager cm2=ConfigManager.getInstance("localhost:3306", "3306", "oracle");
//		System.out.println(cm==cm2);

//		//order record
//		
//		OrderRecord orderRecord=new OrderRecord("123467","Mobile",20000);
//		OrderRecord orderRecord1=new OrderRecord("1234566543","Labtop",250000);
//		System.out.println(orderRecord);
//		System.out.println(orderRecord1);
		
//		//Employee
//		Employee employee=new Employee.EmployeeBuilder().setEmpIdName(134, "Ganesh").builder();
//		employee.displayEmployee();
//		Employee employee1=new Employee.EmployeeBuilder().setEmpIdName(134, "Ganesh").setDepartment("Traning").setDesignationString("trainee").setSalary(12000).builder();
//		employee1.displayEmployee();
		
//		//department Employee
//		Employee employee=new Employee.EmployeeBuilder().setEmpIdName(134, "Ganesh").builder();
//		Employee employee1=new Employee.EmployeeBuilder().setEmpIdName(134, "Ganesh").setDepartment("Traning").setDesignationString("trainee").setSalary(12000).builder();
//		Department dept=new Department(123, "Testing");
////		dept.displayDepartmentInfo();
////		dept.addEmployee(employee);
////		dept.addEmployee(employee1);
////		dept.displayDepartmentInfo();
//		dept=null;
//		employee.displayEmployee();
//		employee1.displayEmployee();
		
//		//Library and Book
//		Library library=new Library("Vicky Library","java programming",2000);
//		library.addBooks("Python", 200);
//		library.display();
//		Library library2=new Library("Ganesh Library");
//		
//		library2.addBooks("C", 100);
//		library2.addBooks("C++", 200000);
//		library2.display();
//		
//		library=null;
//		library.display();// null pointer Exception
		
		
//		//AppSetting 
//		AppSetting appSetting=new AppSetting.Builder().theme("dark").build();
//		System.out.println(appSetting);
//		appSetting.setLanguage("Tamil");
//		System.out.println(appSetting);
//		
//		AppSetting appSetting1=new AppSetting.Builder().theme("dark").fontSize(1.2f).build();
//		System.out.println(appSetting1);
//		
//		System.out.println(appSetting==appSetting1);
		
//		//hospital
//		Patient patient1=new Patient("Vicky", 21);
//		Patient patient2=new Patient("Ganesh", 21);
//		Patient patient=new Patient("Vasu", 23);
//		
//		Doctor doctor1=new Doctor("Mani");
//		Doctor doctor2=new Doctor("Bathri");
//		
//		Hospital hospital=new Hospital("GOV");
//		hospital.addDoctor(doctor1);
//		doctor1.addPatients(patient);
//		
//		hospital.addDoctor(doctor2);
//		doctor2.addPatients(patient1);
//		doctor2.addPatients(patient2);
//		
//		hospital.displayInfo();
//		doctor1.displayInfo();
//		patient.displayInfo();
		
//		//order
//		Order order=new Order("Mobile",2,20000.00);
//		order.addOrderItem("Laptop", 3, 100000.00);
//		order.displayOrderSummary();
		
		//Hotal
		Hotal hotal=new Hotal(3);
		hotal.addRooms(1);
		hotal.addRooms(3);
		System.out.println(hotal);
		
		Reservation reservation=new Reservation.Builder().setDuration(2).setGuestName("Ganesh").setRoomType("Double bed Room").build();
		System.out.println(reservation);
				
		HotalConfig hotalConfig=HotalConfig.getConfig("TAj", "Mumbai");
		System.out.println(hotalConfig);
	}
}
