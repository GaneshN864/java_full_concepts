package trainee.exercise11;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class BillingSystem {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		try (DataOutputStream dataOutputStream=new DataOutputStream(new FileOutputStream("src/data/BillingRecords.bin"));scanner){
			System.out.println("Enter Day Number: ");
			dataOutputStream.writeInt(scanner.nextInt());
			System.out.println("Enter Total Order: ");
			dataOutputStream.writeInt(scanner.nextInt());
			System.out.println("Enter Revenue for the day: ");
			dataOutputStream.writeDouble(scanner.nextDouble());
		} catch (Exception e) {
			System.out.println("Exception occured in writing");
		}
//		
		try (DataInputStream dataInputStream = new DataInputStream(
				new FileInputStream("src/data/BillingRecords.bin"))) {

			System.out.println("Day number: " + dataInputStream.readInt());
			System.out.println("Total Order : " + dataInputStream.readInt());
			System.out.println("Revenue for the day: " + dataInputStream.readDouble());
			System.out.println("____________________________________________________________________");
		} catch (Exception e) {

			System.out.println("Exception occur in readinng");
		}
	}
}
