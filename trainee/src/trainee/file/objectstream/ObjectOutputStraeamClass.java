package trainee.file.objectstream;


import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ObjectOutputStraeamClass {
	public static void main(String[] args) {
		Student student=new Student("123", 10, "KAMAL", 100);
		
		try (ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("src/data/objectOutputStream.ser"))){
			objectOutputStream.writeObject(student);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
