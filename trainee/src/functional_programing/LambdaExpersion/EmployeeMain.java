package functional_programing.LambdaExpersion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

//import static functional_programing.LambdaExpersion.Employee.concat;
public class EmployeeMain {
	public static void main(String[] args) {
		Employee emp1=new Employee("ganesh","Moorthi",1,200000);
		String fullname= Employee.concat.apply(emp1.getFirstName(),emp1.getLastName());
		System.out.println(fullname);
		
		System.out.println(emp1);
		emp1.setLastName("moorthi");
		System.out.println(emp1);
		emp1.setFirstName("Ganesh");
		System.out.println(emp1);
		
//		String great="welcome";// great is effectively final because we use inside the lambda expression ;
//		great=great+"hi";
//		Function<Employee,String> fullname2=(e)->{
//			great=great+"";
//			return great+""+fullname;
//		};
//		
//		great=great+"hi";
		
		//we cannot change the reference inside the lambda expression;
		
		
		
		
		
		
	}

}
