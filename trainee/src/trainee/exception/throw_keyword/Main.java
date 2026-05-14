package trainee.exception.throw_keyword;

public class Main {
	
	
	public static void main(String[] args) {
		try {
			method1();
		}catch (Exception e) {
//			e.printStackTrace();
			System.out.println(e.getMessage());
//			System.out.println(e);
//			System.out.println("I am Main");
		}
		
	}
	
	

	public static void method1() {
		method2();
	}

	
	
	public static void method2() {
		System.out.println("Hello Method2");
//		int a=10/0;
		method3();
	
	}

	
	public static void method3() {
		
		System.out.println("Hello from Method 3");
		try {
//		throw new ArithmeticException();
////		throw new ArithmeticException("Give the correct input");
		int a=10/0;
		} catch (Exception e) {
			throw new ArithmeticException("Please Try Again after some time");
//			throw e;
		}
		
	}
}
