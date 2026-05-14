package trainee.exception;

import java.util.Scanner;

public class StringTypeException {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		String str = scanner.nextLine();

		try {
//			str=null;
			if ("null".equalsIgnoreCase(str) || " ".equalsIgnoreCase(str) || "".equalsIgnoreCase(str)) {
				System.out.println("Null Value Inserted");
				str = null;
			}
			System.out.println(str.length());
			System.out.println(str.charAt(str.length()));
		} catch (NullPointerException e1) {
			System.out.println("Null Value Exception");
		} catch (StringIndexOutOfBoundsException e2) {
			System.out.println("Index Out bound Exception");
		} finally {
			System.out.println("End ");
			scanner.close();
		}
	}

}
