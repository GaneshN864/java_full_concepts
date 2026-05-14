package trainee.file.byte_stream;

import java.io.FileOutputStream;
import java.io.IOException;

public class LearnFileOutputStream {
	public static void main(String[] args) throws IOException {
		FileOutputStream fileOutputStream = null ;
		try {
			fileOutputStream = new FileOutputStream("src/data/newsimple.txt"); // 
//			fileOutputStream = new FileOutputStream("src/data/newsimple.txt",true);
			String string = "I am File Output Stream old to new";

			byte[] byteArray = string.getBytes();

			fileOutputStream.write(byteArray);

		} catch (Exception e) {
			System.out.println("Exception");
		}finally {
			fileOutputStream.close();
		}

	}

}
