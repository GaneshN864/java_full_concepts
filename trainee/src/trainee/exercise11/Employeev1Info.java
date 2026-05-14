package trainee.exercise11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Employeev1Info {
	public static void main(String[] args) {
//		try(ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("src/data/EmployeeV1.txt"))){
//			objectOutputStream.writeObject(new Employeev1(1, "Kamal"));
//		}catch (Exception e) {
//			System.out.println("Exception during Writing");
//		}
		
		try (ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/data/EmployeeV1.txt"))){
//		Employeev1 employeev1=(Employeev1)objectInputStream.readObject();
//		System.out.println(employeev1);
		System.out.println(objectInputStream.readObject());
		} catch (Exception e) {
//			e.printStackTrace();
			System.out.println("Exception in reading");
		}
	}

}
