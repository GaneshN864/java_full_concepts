package trainee.exercise11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;



public class EmployeeInfo {
	public static void main(String[] args) {
		try (ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("src/data/EmployeeInfo.obj"))){
			objectOutputStream.writeObject(new Employee(1, "KAMAL", 20000.00));
			objectOutputStream.writeObject(new Employee(2, "Ganesh", 20000.00));
		} catch (Exception e) {
			System.out.println("Exception occur in writing");
		}
		try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/data/EmployeeInfo.obj"))) {
		Employee e=(Employee)	objectInputStream.readObject();
		while(e!=null) {
			System.out.println(e);
			e=(Employee)	objectInputStream.readObject();

		}
		} catch (Exception e) {
//			e.printStackTrace();
		}
	}

}
