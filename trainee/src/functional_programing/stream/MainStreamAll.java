package functional_programing.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class MainStreamAll {
	public static void main(String[] args) {
		List<Integer> number = List.of(0, 1, 2, 3, 4, 5, 6, 7);
		List<String> name = List.of("kamal", "ganesh", "arya", "aari","kamal","parven");

		number.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

		name.stream().filter(n -> n.startsWith("a") || n.startsWith("A")).map(String::toUpperCase)
				.forEach(System.out::println);

		System.out.println();

		name.stream().map(String::toUpperCase).forEach(System.out::println);

		// 1.get only number greater then 5 and return count

		long count = number.stream().filter((n) -> n >= 5).count();
		System.out.println(count);

		// 2.create a list containing name longer than 4 character

		List name2 = name.stream().filter(str -> str.length() > 4).toList();
		name2.stream().forEach(System.out::println);

		Set<String> nameSet = new HashSet<>(name.stream().filter(str -> str.length() > 4).toList());

		
		// 3.get the square of each number
		number.stream().map(n -> n * 2).forEach(System.out::print);
		System.out.println();
		number.stream().forEach((n) -> {
			System.out.print(n * 2);
		});
		System.out.println();
		
		//4.Sort the name and print the name
		
		name.stream().sorted().forEach(System.out::println);
		
		//5.sort the name by length
		
		name.stream().sorted((str1,str2)->Integer.compare(str1.length(),str2.length())).forEach(System.out::println);
		name.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

		System.out.println();
		
		//6.get district item and print
		name.stream().distinct().toList().forEach(System.out::println);
		System.out.println();
		
		//7.get items that do not start with p
		
		name.stream().filter((str)->(!str.startsWith("p")||!str.startsWith("P"))).forEach(System.out::print);
		System.out.println();
		//8.Find the first element from the items list
		name.stream().findFirst().get();
		System.out.println(name.stream().findFirst().get());
		
		name.stream().findAny().get();
		//stream is not suitable for random thing to do
		System.out.println(name.parallelStream().findAny().get());
		
		System.out.println();
		
		//peek
		name.stream().filter(n -> n.startsWith("a") || n.startsWith("A")).peek(System.out::println).map(String::toUpperCase)
		.forEach(System.out::println);
	}
}
