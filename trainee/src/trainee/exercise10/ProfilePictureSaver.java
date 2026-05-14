package trainee.exercise10;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ProfilePictureSaver {
	public static void main(String[] args) {
	
		try(FileOutputStream fileOutputStream=new FileOutputStream("src/data/profile_pin.bin");FileInputStream fileInputStream=new FileInputStream("src/data/natual.jpg")){
			byte byteArray[]=fileInputStream.readAllBytes();
			fileOutputStream.write(byteArray);
			System.out.println("Successfully Written");
			
		}catch(IOException e) {
			System.out.println("Not Successfully");
		}
	}
}
