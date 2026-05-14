package trainee.day3.task;

import java.util.Scanner;

public class StringMethod {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value: ");
		String str=sc.nextLine();
		System.out.println("The length is: "+str.length());
		str=str.trim();
		int c=str.split(" ").length;
		System.out.println("The number of letter is "+(str.length()-(c-1)));
		System.out.println("Java is contain in the string: "+str.toLowerCase().contains("java"));
		System.out.println(str.toLowerCase() +"\n"+ str.toUpperCase());
	}

}
