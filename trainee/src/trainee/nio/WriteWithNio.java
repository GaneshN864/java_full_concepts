package trainee.nio;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class WriteWithNio {
	public static void main(String[] args) {
		Path path=Paths.get("src/data/nio_Write.txt");
		String content="Hello from java\n"+"writing the file using files. write";
		String c="Kamal";
		
		try {
			Files.write(path, content.getBytes());
			System.out.println("Successful");
		}catch (Exception e) {
			System.out.println("Exception");
		}
		try {
			byte[]byteArray=	Files.readAllBytes(path);
			for (byte b : byteArray) {
				System.out.print((char)b);
			}
			
		}catch (Exception e) {
			System.out.println("Exception");
		}
	}

}
