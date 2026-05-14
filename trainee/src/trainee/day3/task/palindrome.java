package trainee.day3.task;

import java.util.Scanner;

public class palindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value: ");
		String str=sc.nextLine();
		StringBuilder sb=new StringBuilder(str);
		StringBuilder sb2=new StringBuilder(str);
		
		sb.reverse();
		String str2=String.valueOf(sb);
		if(str.equals(str2)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("not Palindrome");
	
		}
		
		if(sb.equals(sb2)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("not Palindrome");
	
		}
		
	}

}
