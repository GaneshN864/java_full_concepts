package trainee.file.byte_stream.characterstream;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class bufferedWriter {
	public static void main(String[] args) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/data/newBufferWriter.txt"))) {
			bw.write("Hi Hello i am Buffer Writer");
			bw.write("Hi i am new Line");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
