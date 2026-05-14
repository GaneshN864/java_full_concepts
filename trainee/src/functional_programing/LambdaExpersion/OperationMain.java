package functional_programing.LambdaExpersion;

public class OperationMain {
	
	public static int calculate(int a,int b,Operation o) {
		return o.perform(a, b);
	}
	
	public static void main(String[] args) {
		
		int add=calculate(10, 20,(a,b)->a+b);
		int mul=calculate(10, 20,(a,b)->a*b);
		
		System.out.println(add);
		System.out.println(mul);
		
	}
	
//	public static int calculate(int a,int b,Comparator<Integer> o) {
//		return o.compare(a, b);
//	}
//	
//	public static void main(String[] args) {
//		
//		int add=calculate(10, 20,(a,b)->a+b);
//		int mul=calculate(10, 20,(a,b)->a*b);
//		
//		System.out.println(add);
//		System.out.println(mul);
//		
//	}

}
