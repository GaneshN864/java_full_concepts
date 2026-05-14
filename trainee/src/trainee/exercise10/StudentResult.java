package trainee.exercise10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Scanner;

public class StudentResult {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		
		try(BufferedWriter bw=new BufferedWriter(new FileWriter("src/data/student_report.txt",true));scanner) {
			System.out.println("Enter student name: ");
			bw.write("Name: "+scanner.nextLine());
			bw.newLine();
			System.out.println("Enter your mark: ");
			bw.write("Mark: "+scanner.nextLine());
			bw.newLine();
			System.out.println("Enter Result: ");
			bw.write("Mark: "+scanner.nextLine());
			bw.newLine();
			bw.write("-------------------------------------------------");
			bw.newLine();
		}catch (Exception e) {
			System.out.println("Error in writing");
		}
		try (BufferedReader br=new BufferedReader(new FileReader("src/data/student_report.txt"))){
			System.out.println("---------------------Student Report----------------------------");
			String string=br.readLine();
			while(string!=null) {
				System.out.println(string);
				string=br.readLine();
			}
			
		} catch (Exception e) {
			System.out.println("Error in Reading");
		}
	}

}
