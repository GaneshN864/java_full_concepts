package trainee.exercise10;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class ReviewReaderTool {
	public static void main(String[] args) {
		try(FileReader fileReader=new FileReader("src/data/feedback.txt")){
			int a=fileReader.read();
			while(a!=-1) {
				System.out.print((char)a);
				a=fileReader.read();
			}
			
		} catch (Exception e) {
			System.out.println("Error Occur Try Again");
		}
		
	}


}
