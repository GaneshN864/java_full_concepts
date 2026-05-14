package trainee.file.bufferstream.byteStream;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class bufferInputStream {
	public static void main(String[] args) {
		try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("src/data/sample.txt"))) {
//			int a=0;
//			while((a=bis.read())!=-1) {
//				System.out.print((char)a);
//			}
//			
			byte[] b=bis.readAllBytes();
			for (byte c : b) {
				System.out.print((char)c);
			}
		} catch (IOException e) {

		}
	}

}
