package trainee.nio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class WriteAndReadByChennalAndBuffer {
	public static void main(String[] args) {
		Path path = Paths.get("src/data/write_and_read_by_bufferAndChennal.txt");
		

		//writing to file;
		try (FileChannel fc=FileChannel.open(path,StandardOpenOption.CREATE,
				StandardOpenOption.READ,
				StandardOpenOption.WRITE)){
//			ByteBuffer byteBuffer = ByteBuffer.allocate(1024);
			String content="Hello Hi, I am from Buffer";
			ByteBuffer byteBuffer = ByteBuffer.wrap(content.getBytes());
			fc.write(byteBuffer);
			fc.position(0);
			
			//reading
			ByteBuffer byteBuffer1=ByteBuffer.allocate(100);
			
			int byteint =fc.read(byteBuffer1);
			byteBuffer1.flip();
			
			byte[] byteArray=new byte[byteBuffer1.remaining()];
			System.out.println(new String(byteArray) );
					
					
					
					
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("I am in writing");
		}
		
	
		
	}
}
