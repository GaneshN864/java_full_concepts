package functional_programing.stream;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class PersonMainCollect {
	public static void main(String[] args) {
		List<Person> list = List.of(new Person("Kamal", 21, "male", "chennai"),
				new Person("ganesh", 22, "male", "chennai"), new Person("vicky", 21, "male", "chengalpat"),new Person("kamala",20,"Female","Kanchipuram"));
		//set
		
		Set<String> personList = list.stream()
				.filter(p -> p.getLocation().equalsIgnoreCase("Chennai"))
				.map(p -> p.getName()).collect(Collectors.toSet());
		
		System.out.println(personList);
		
		//map //more important
		
		Map<String,List<Person>> grouped=list.stream().collect(Collectors.groupingBy(Person::getLocation));
		System.out.println(grouped);
		
		Map<String,Long> groupedByGender=list.stream().collect(Collectors.groupingBy(Person::getGender,Collectors.counting()));
		System.out.println(groupedByGender);
		
		//get the person who appears last in the ascending order
		
		Optional<String> optional = list.stream().map(Person::getName).collect(Collectors.maxBy(String::compareTo));
		System.out.println(optional);
		
		//create a map that is grouped by the city and contains the list of names in that city
		
		Map<String,List<String>> personByCity=list.stream()
				.collect(Collectors.groupingBy(
						Person::getLocation,
						Collectors.mapping(Person::getName, Collectors.toList())));
		
		Iterator<Person> personIterator = list.iterator();
		while(personIterator.hasNext()) {
			Person p=(Person) personIterator.next();
			System.out.println(p.getName());
		}
		
	}

}
