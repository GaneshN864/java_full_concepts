package test.security_login;

import java.util.Scanner;

public class UserLogin {
	static Scanner scanner=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter your name: ");
		String name=scanner.nextLine();
		System.out.println("Enter your Password: ");
		String Password=scanner.nextLine();
		
		try {
			Validation.validate(name, Password);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
