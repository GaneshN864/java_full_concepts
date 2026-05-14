package trainee.file.objectstream;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ObjectInputStreamClass {
	public static void main(String[] args) {
		try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/data/objectOutputStream.ser"))){
			Student student=(Student)objectInputStream.readObject();
			System.out.println(student);
		}catch(Exception e) {
			
		}
	}
}
