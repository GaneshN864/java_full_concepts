package trainee.exercise11;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class StudentInfo {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		try (DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream("src/data/StudentInfo.txt"));
				ObjectOutputStream objectOutputStream = new ObjectOutputStream(
						dataOutputStream)) {

			objectOutputStream.writeObject(new Student("Kamal", "A+"));
			System.out.println("Enter Math Mark: ");
			dataOutputStream.writeInt(scanner.nextInt());
			System.out.println("Enter Science Mark: ");
			dataOutputStream.writeInt(scanner.nextInt());
			System.out.println("Enter English Mark: ");
			dataOutputStream.writeInt(scanner.nextInt());

		} catch (Exception e) {
//			e.printStackTrace();
			System.out.println("Exception Occur in Writing");
		}

		try (DataInputStream dataInputStream = new DataInputStream(new FileInputStream("src/data/StudentInfo.txt"));
				ObjectInputStream objectInputStream = new ObjectInputStream(dataInputStream)) {
			System.out.println(objectInputStream.readObject());
			System.out.println("Math: " + dataInputStream.readInt());
			System.out.println("Science: " + dataInputStream.readInt());
			System.out.println("English: " + dataInputStream.readInt());
		} catch (Exception e) {
			
			System.out.println("Exception Occur in reading");
		}

	}
}
