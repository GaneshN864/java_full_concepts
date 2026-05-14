package trainee.file.characterStream;

import java.io.FileReader;

public class File_Reader {
	public static void main(String[] args) {
		FileReader fileReader=null;
		try {
			fileReader =new FileReader("src/data/fileWriter.txt");
			int a=0;
			while((a=fileReader.read())!=-1) {
				System.out.print((char)a);
			}
			
		}catch(Exception e) {
			
		}
	}
}
