package trainee.file.characterStream;

import java.io.FileWriter;
import java.io.IOException;

public class File_Writer {
	public static void main(String[] args) throws IOException {
		FileWriter fileWriter = null;
		try {
			fileWriter = new FileWriter("src/data/fileWriter.txt");

			fileWriter.write(" I am a File Writer");
			
			fileWriter.append(" Hi Every one Append");
//			fileWriter.flush();

		} catch (Exception e) {
			System.out.println("File Exception");
	}
			finally {
			fileWriter.close();
		}
	}

}
