package trainee.exercise10;

import java.io.BufferedReader;
import java.io.FileReader;


public class NotesViewer {
	public static void main(String[] args) {
		int i=1;
		try (BufferedReader bufferedReader = new BufferedReader(new FileReader("src/data/notes.txt"))) {
			String string=bufferedReader.readLine();
			
			while(string!=null) {
				System.out.println("Line "+i+" "+string);
				i++;
				string=bufferedReader.readLine();
			}
		} catch (Exception e) {
			System.out.println("Error Occur Try Again");
		}
		System.out.println("Total Number of Lines is " +(--i) );
	}
}
