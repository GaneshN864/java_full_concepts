package trainee.file.objectstream;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class EmployeeObjectStream {
	public static void main(String[] args) {
//		Employee employee = new Employee(10, "vicky");
//		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(
//				new FileOutputStream("src/data/Employee.ser",true))) {
//			
//			objectOutputStream.writeObject(employee);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			System.out.println("Exception");
//		}
////		
		try (ObjectInputStream objectInputStream = new ObjectInputStream(
				new FileInputStream("src/data/Employee.ser"))) {

//			Employee employee2 = (Employee) objectInputStream.readObject();
////			Object employee2 =  objectInputStream.readObject();
//			System.out.println(employee2);
			
			while(true) {
				try {
					Employee emp=(Employee)objectInputStream.readObject();
					System.out.println(emp);
				}catch(EOFException e) {
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in reading");
		}
	}
}
