package trainee.exception;

import java.util.Scanner;

public class InputMissMatch {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int a=0;
		System.out.println("Enter your age:");
		try {
			a=scanner.nextInt();
			
		} catch (Exception e) {
			System.out.println("please!!!- Enter the correct value:");
//			scanner.next();
			a=scanner.nextInt();
		}finally {
			System.out.println("Age"+a);
			scanner.close();
		}
		System.out.println("Hello");
		
	}

}
