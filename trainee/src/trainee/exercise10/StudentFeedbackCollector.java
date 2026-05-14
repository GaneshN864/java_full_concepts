package trainee.exercise10;

import java.io.FileWriter;
import java.util.Scanner;

public class StudentFeedbackCollector {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		try(FileWriter fileWriter=new FileWriter("src/data/feedback.txt",true);scanner){
			System.out.print("Enter your Feedback: ");
			fileWriter.write(scanner.nextLine());
			fileWriter.append("         --Submitted\n");
		} catch (Exception e) {
			System.out.println("Error Occur Try Again");
		}
		System.out.println("FeedBack Submitted");
	}

}
