package trainee.exception;

import java.util.Scanner;

public class TryAndResourse {
	public static void main(String[] args) {
//		Scanner scanner =new Scanner(System.in);
//		try(scanner){
//			System.out.println(10);
//		}catch(Exception e) {
//			int a=scanner.nextInt();
//			System.out.println(a);
//		}
		
		
		
		int a=20;
		try(Scanner scanner =new Scanner(System.in);){
			System.out.println(10);
		}catch(Exception e) {
//			int a=scanner.nextInt();
			System.out.println(a);
		}
		

	}

}
