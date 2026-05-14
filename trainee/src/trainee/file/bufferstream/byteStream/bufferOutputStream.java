package trainee.file.bufferstream.byteStream;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class bufferOutputStream {
	public static void main(String[] args) {
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("src/data/sample.txt"))) {
			bos.write("New BufferReader".getBytes());
		} catch (IOException e) {

		}
	}

}
