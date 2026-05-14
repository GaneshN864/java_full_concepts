package trainee.nio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
//import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileAndPath {
	public static void main(String[] args) {
		Path path=Paths.get("src/data/BufferedAllocation.txt");
		
		String string="Hi i am from Buffer";
		
		ByteBuffer byteToWrit =ByteBuffer.allocate(1024);
		byteToWrit.wrap(string.getBytes());
		
		try(FileChannel fileChannel=FileChannel.open(path)){
			fileChannel.write(byteToWrit);
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}
