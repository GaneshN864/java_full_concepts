package functional_programing.LambdaExpersion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaException {

	interface ConcatNames {
		void concat(String s1, String s2);
	}

	public static void main(String[] args) {
		
//Example 1:
		//firstWay:
		ConcatNames con = (s1, s2) -> System.out.println(s1.toUpperCase() + " " + s2.toUpperCase());

		try {
			con.concat("Ganesh", "Moorthy");
		} catch (Exception e) {
			e.printStackTrace();
		}
		//way2:
		ConcatNames con2 = (s1, s2) ->{
		try {
			System.out.println(s1.toLowerCase() + " " + s2.toLowerCase());
		}catch (Exception e) {
			e.printStackTrace();
		}
	};

		con2.concat("Ganesh", "Moorthy");

			
			
//Example 2:			
		List<String> nameList = new ArrayList<>();
		nameList.add("Ganesh");
		nameList.add(null);
		Function<String, String> full = (list) -> {
			try {
				return list.concat("hello");
			} catch (NullPointerException e) {
//				System.out.println("Null value");
				return null;
			}

		};
		Iterator<String> iterator = nameList.iterator();
		while (iterator.hasNext()) {
			System.out.println(full.apply(iterator.next()));
		}
		
		
//Example 3:
		
		//It is Wrong way to handle the checked Exception lambda expression cannot throw the Exception
//		Predicate<String> fileExists=(filename)->{
//			try {
//				return Files.exists(Path.of(filename));
//			}catch(Exception e) {
////				throw new RuntimeException();
////				throw new Exception();
//				return false;
//			}
//		};
////		try {
//			boolean exist=fileExists.test("src/data/Employee.ser");
////		}catch(Exception e) {
////			System.out.println("I am Error");
////		}
//		
//		System.out.println(exist);
//		
		
		//Correct Way of doing 
		
		Predicate<String> fileExist1=wrap((filename)-> Files.exists(Path.of(filename)));
		System.out.println(fileExist1.test("src/data/Employee.ser"));
		
	}
	public static Predicate<String> wrap(Predicate<String> predit){
		return (input)->{
			try {
				return predit.test(input);
			}catch(Exception e) {
				throw new RuntimeException(e);
			}
		};
	}

}
