package functional_programing.LambdaExpersion;

import java.util.Comparator;
import java.util.TreeSet;

public class Treeset {
	public static void main(String[] args) {

		Comparator<String> com = (s1, s2) -> s1.compareTo(s2);

		TreeSet<String> t = new TreeSet<String>(com);

		t.add("Kamal");
		t.add("Ganesh");
		t.add("Vicky");

		System.out.println(t);
	}

}
