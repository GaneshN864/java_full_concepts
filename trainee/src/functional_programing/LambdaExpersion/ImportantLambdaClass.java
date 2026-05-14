package functional_programing.LambdaExpersion;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ImportantLambdaClass {
	static Supplier<Integer> otp = () -> (int) (Math.random() * 900000) + 100000;

	public static void main(String[] args) {
		System.out.println(ImportantLambdaClass.otp.get());

		Function<String, String> upper = (str) -> str.toUpperCase();
		System.out.println(upper.apply("ganesh"));
		
		Consumer<String> upperprint = (str) -> System.out.println( str.toUpperCase());
		upperprint.accept("ganesh");
	}

}
