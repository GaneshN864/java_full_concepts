package functional_programing.LambdaExpersion;

import java.util.function.Function;

public class HigherOrderFunction {
	//Higher order Function 
	public static double applyOperation(int a,Function<Integer,Double> fun) {
		return fun.apply(a);
	}
	//Higher order Function because the method return the method
	public static Function<Integer,Integer> multi(int factor){
		return (factor1)-> factor1*factor;
	}
	public static void main(String[] args) {
		//                          vvvvvvvvvvvvvvvvv here we pass the method to the method
		double a=applyOperation(10, (b)->Math.sqrt(b));
		
		Function<Integer,Integer> mul=multi(10);
		System.out.println(mul.apply(10));
		
		
		Function<String,String> str=createFormatter("lower");
		System.out.println(str.apply("Ganesh"));

	}
	public static Function<String, String> createFormatter(String format){
		if("upper".equalsIgnoreCase(format)) {
			return String::toUpperCase;
		}else if("Lower".equalsIgnoreCase(format)) {
			return String::toLowerCase;
		}else {
			return (str)->str;
		}
	}
	
	

}
