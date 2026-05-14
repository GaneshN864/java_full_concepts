package trainee.exception;

public class FinallyReturn {
	public static void main(String[] args) {
		int result;

			result=method();	
		
		System.out.println(result);
		
	}
	static int method()  {
		try {
			System.out.println("TRY");
			return 10/0;
		}
//		catch (Exception e) {
//			System.out.println("catch");
//			return 120;
//		}
	finally {
			System.out.println("Finally");
			return 20;
		}
//		
		
		
//		try {
//			System.out.println(10/0);
//		}finally {
//			System.out.println("Finally");
//		}
//		System.out.println("After Finally");
	}
	
}
