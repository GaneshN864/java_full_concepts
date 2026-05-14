package trainee.exception;

public class arithmethicException {

	public static void main(String[] args) {
//		System.out.println("Program Starts");
//		int a=10/0;
//		System.out.println(a);
//		System.out.println("Program end");
		System.out.println("Program Start");
		try {
			method1();
			String []aStrings=null;
			aStrings[1]="Ganesh";
		}catch(ArithmeticException e) {
			System.out.println(e);

		}catch (NullPointerException e) {
			
			System.out.println("String array is empty");
			System.out.println(e);
		}
		System.out.println("End of the program");

	}
	static void method1()throws ArithmeticException {
		System.out.println(10/10);
	}

}
