package functional_programing.LambdaExpersion;

import java.util.function.Predicate;

public class CheckAge {
//	
//	public static boolean age(int a) {
//		return a>18;
//	}
	public static void main(String[] args) {
//		Predicate<Integer> p = (Integer age) -> {return age > 18;};
		Predicate<Integer> p = (age) -> age > 18;

		boolean result = p.test(18);
		boolean result1 = p.test(120);
		System.out.println(result);
		System.out.println(result1);

//		System.out.println(age(20));
	}
}
