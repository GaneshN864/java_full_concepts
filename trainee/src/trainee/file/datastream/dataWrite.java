package trainee.file.datastream;

import java.io.DataOutputStream;
import java.io.FileOutputStream;

public class dataWrite {
	public static void main(String[] args) {
		String nameString = "Ganesh";
		int a = 20;
		float b = 20.0f;

		try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("src/data/dataOutputStream.txt"))) {
			dos.writeUTF(nameString);
			dos.writeInt(a);
			dos.writeFloat(b);

		} catch (Exception e) {

		}
	}

}
