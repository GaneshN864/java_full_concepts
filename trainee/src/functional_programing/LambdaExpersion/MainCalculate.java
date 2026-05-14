package functional_programing.LambdaExpersion;


public class MainCalculate {
	public static void main(String[] args) {
		Calculate<Integer> add=(a,b)->{
			return a+b;
		};
		Calculate<Integer> mul=(a,b)->{
			return a*b;
		};
		
		System.out.println(add.operation(10, 20));
		System.out.println(mul.operation(10, 20));
		System.out.println(new MainCalculate().mul(mul));
	}
	 Integer mul(Calculate<Integer> mul) {
		 return mul.operation(20, 20);
}
}
