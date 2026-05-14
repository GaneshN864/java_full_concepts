package trainee.file.byte_stream.characterstream;

import java.io.BufferedReader;
import java.io.FileReader;

public class bufferedReader {
	public static void main(String[] args) {
		try(BufferedReader br=new BufferedReader(new FileReader("src/data/newBufferWriter.txt"))){
			String string=br.readLine();
			while(string!=null) {
				System.out.println(string);
				string=br.readLine();
			}
		}catch(Exception e) {
			
		}
	}

}
