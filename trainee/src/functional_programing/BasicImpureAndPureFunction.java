package functional_programing;

import java.util.ArrayList;
import java.util.List;

public class BasicImpureAndPureFunction {
	
	int count;
	
	public void increament(int i) {
		count++;
		System.out.println(i);
	}

	String[] str=new String[] {"a","b","c"};
	public String impureFunction() {
		str[1]="Kamal";
		return str[1];
	}
	
	public String pureFunction() {
		
		return str[1];
	}
	
	
	// in this wny pure it not changing the value from the outside the list is created inside the function
	public void pureFunction1() {
		List<String> list=new ArrayList<>();
		list.add("Kamal");
	}
	// why it is pure means x =5 means it is always return 25 only so it is pure
	public int square(int x) {
		return x*x;
	}
	
	public static void main(String[] args) {
		BasicImpureAndPureFunction b=new BasicImpureAndPureFunction();
		System.out.println(b.count);

		b.increament(10);
		
		System.out.println(b.count);
	}
	
	
	//impure and mutable(it change the list outside of the scope);
	List<Integer> list1=new ArrayList<>();
	public void mutable() {
		list1.add(12);
	}
 	
	
	//pure and mutable it not changing the value in the list from the outside
	public List<Integer> immutable() {
		List<Integer> list2=new ArrayList<>(list1);
		list2.add(20);
		return list2;
	}
	
	

}
