package trainee.exercise10;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TaskLogger {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		try(BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter("src/data/task_log.txt",true))){
			System.out.print("Enter your Task: ");
			bufferedWriter.write(new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(new Date())+" "+scanner.nextLine());
			bufferedWriter.newLine();
		}catch (Exception e) {
			System.out.println("Try Again");
		}
		System.out.println("Task Added");
	}
}
