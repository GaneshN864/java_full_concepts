package trainee.file.byte_stream;

import java.io.FileInputStream;

public class LearnFileInputStream {
	public static void main(String[] args) {
		FileInputStream fileInputStream=null;
		try {
			fileInputStream=new FileInputStream("src/data/natual.jpg");
			
			int x=0;
			while((x=fileInputStream.read())!=-1) {
				System.out.print(x);
			}
			
			
		} catch (Exception e) {
			System.out.println("Exception");
		}
	}

}
