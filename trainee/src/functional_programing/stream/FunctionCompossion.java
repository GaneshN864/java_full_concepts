package functional_programing.stream;

import java.util.List;
import java.util.function.Function;

public class FunctionCompossion {
	public static void main(String[] args) {
		List<Person> list = List.of(new Person("Kamal", 21, "male", "chennai"),
				new Person("ganesh", 22, "male", "chennai"), new Person("vicky", 21, "male", "chengalpat"),
				new Person("kamala", 20, "Female", "Kanchipuram"));

		Function<Person, String> getName = Person::getName;

		Function<String, String> toUpperCase = String::toUpperCase;
		
		Function<Person,String> addSalutation = (p)->p.getGender().equalsIgnoreCase("male")?"Mr":"Mrs";
 
//		Function<Person, String> nameUpdate = getName.andThen(toUpperCase);
		Function<Person, String> nameUpdate = toUpperCase.compose(getName);

		for (Person person : list) {
			System.out.println(addSalutation.apply(person)+" "+nameUpdate.apply(person));
		}
		
		System.out.println(toUpperCase.apply("kamal"));
	}

}
