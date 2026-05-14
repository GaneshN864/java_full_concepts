package trainee.file.datastream;

import java.io.DataInputStream;
import java.io.FileInputStream;

public class dataRead {
	public static void main(String[] args) {
		try(DataInputStream dis=new DataInputStream(new FileInputStream("src/data/dataOutputStream.txt"))) {
			System.out.println("Name: "+dis.readUTF());
			System.out.println("Age: "+dis.readInt());
			System.out.println("Mark: "+dis.readFloat());
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
