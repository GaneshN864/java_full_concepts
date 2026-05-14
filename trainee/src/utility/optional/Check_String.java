package utility.optional;

import java.util.Optional;

public class Check_String {
	public static void main(String[] args) {
		String name="Ganesh";
		Optional<String> optionalName=Optional.ofNullable(null);
		
//		optionalName=Optional.empty();
		
		if(optionalName.isEmpty()) {
			System.out.println("Is Empty");
		}
		if (optionalName.isPresent()) {
			System.out.println("Name: "+optionalName);
		}
//		System.out.println(Integer.MAX_VALUE);
	
	}
}
