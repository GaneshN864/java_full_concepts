package dailytask;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class day4 {
	public static void main(String[] args) {
		List<Integer> list=List.of(1,2,3,5,6,4,4,5);
		List<String> listname=List.of("Vicky","ganesh","kamal","kamal","Vicky");
		
		list.stream().filter((n)->n%2==0).forEach(System.out::println);
		System.out.println();
		List<String> newNameList=listname.stream().map(String::toUpperCase).toList();
		newNameList.stream().forEach(System.out::println);
		
		Optional<Integer> total=list.stream().reduce((n,m)->n+m);
		System.out.println(total);
		
		list.stream().distinct().forEach(System.out::println);
		System.out.println(list.stream().min(Integer::compareTo));
		System.out.println(list.stream().max(Integer::compareTo));
//		list.stream().max(Integer::compareTo);
		
		System.out.println(listname.stream().reduce((n,m)->n+","+m).get());
		
//		Map<Integer,List<String>> name=listname.stream().collect(Collectors.groupingBy(String::length));
//		
//		
//		for(Map.Entry<Integer,List<String>> entry : name.entrySet()) {
//			System.out.print("Key: "+entry.getKey());
//			System.out.println("Names "+entry.getValue().toString());
//		}
//		
		Map<String,Long> nam=listname.stream().collect(Collectors.groupingBy((s)->s,Collectors.counting()));
		for(Map.Entry<String,Long> entry : nam.entrySet()) {
			System.out.print("Key: "+entry.getKey()+" ");
			System.out.println("Names "+entry.getValue().toString());
		}
		
	}

}
