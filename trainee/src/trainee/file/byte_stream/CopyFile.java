package trainee.file.byte_stream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFile {
	public static void main(String[] args)throws IOException {
		FileInputStream fileInputStream = null;
//		FileOutputStream fileOutputStream = null;
		try {
			fileInputStream = new FileInputStream("src/data/simple.txt");
			
			byte[] byteArray=fileInputStream.readAllBytes();
			
//			fileOutputStream =new FileOutputStream("src/data/Copynatual.txt");
//			fileOutputStream.write(byteArray);
			for (byte b : byteArray) {
				System.out.print((char)b);
			}
			

		} catch (Exception e) {
			System.out.println("Error");
		}finally {
			fileInputStream.close();
//			fileOutputStream.close();
		}
	}
}
