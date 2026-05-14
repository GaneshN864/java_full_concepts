package trainee.day3.task;

import java.util.Scanner;

public class EmailChecking {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Email: ");
		String str=sc.nextLine();
		char start=str.charAt(0),end=str.charAt(str.length()-1);
		if((str.contains("@") && str.contains(".")) &&(Character.isLetter(start)&&Character.isLetter(end))) {
			System.out.println("Valid Email");
		}
		else {
			System.out.println("Not Valid Email");
		}
	}

}
