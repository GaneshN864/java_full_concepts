package trainee.exercise10;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class MultiLingual {
	public static void main(String[] args) {
		try(OutputStreamWriter outputStreamWriter=new OutputStreamWriter(new FileOutputStream("src/data/multilangiage.txt"),StandardCharsets.UTF_16)) {
			outputStreamWriter.write("வணக்கம்");
			outputStreamWriter.write("नमस्ते");
			outputStreamWriter.write("こんにちは");
			
		} catch (Exception e) {
			System.out.println("Exception Write");
		}
		try (BufferedReader bufferedReader=new BufferedReader( new FileReader("src/data/multilangiage.txt",StandardCharsets.UTF_16))){
			String string=bufferedReader.readLine();
			while(string!=null) {
				System.out.println(string);
				string=bufferedReader.readLine();
			}
		} catch (Exception e) {
			System.out.println("Exception reading");
		}
	}

}
