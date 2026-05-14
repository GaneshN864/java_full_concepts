package trainee.exception;

import java.util.ArrayList;
import java.util.List;

public class MemoryOutOfBound {
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<Integer>();
		int i=0;
		while(true) {
			System.out.println(i);
			list.add(i++);
		}
	}

}
