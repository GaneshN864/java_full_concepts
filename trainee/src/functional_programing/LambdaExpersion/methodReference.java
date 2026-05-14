package functional_programing.LambdaExpersion;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;



public class methodReference {
	public static void main(String[] args) {
		//normal
		Function<String, String> upper1=(str1)->str1.toUpperCase();
		System.out.println(upper1.apply("Ganesh"));
		//method reference
		Function<String, String> upper2=String::toUpperCase;
		System.out.println(upper2.apply("Ganesh"));
		
		//normal
		Consumer<String> printer=(str)-> System.out.println(str);
		printer.accept("KAMAL");
		//method reference
		Consumer<String> printer1= System.out::println;
		printer1.accept("KAMAL");
		
		//normal 
		Function<Integer, Double> square=(num)->Math.sqrt(num);
		System.out.println(square.apply(3));
		//method Reference
		Function<Integer, Double> square1=Math::sqrt;
		System.out.println(square1.apply(3));
		
		//method reference only work on only with the parameter we passed to the lambda expression
		
		Comparator<String> comp= (a,b) -> a.compareTo(b);
		comp=String::compareTo;
		System.out.println("Comaparing String: "+comp.compare("java", "java-python"));
		
//		Supplier<ArrayList<String>> 
		
	}

}
 