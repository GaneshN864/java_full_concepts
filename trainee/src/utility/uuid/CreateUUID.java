package utility.uuid;

import java.util.UUID;

public class CreateUUID {
	public static void main(String[] args) {
		UUID id=UUID.randomUUID();
		System.out.println(id);
		
		String str1=id.toString();
		System.out.println(str1);
		
	}
}
