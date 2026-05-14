package trainee.day3.task;

public class StringTrimAndStrip {
	public static void main(String[] args) {
		String s1=" abc ";
		String s2="\tabc\t";
		String s3="\u2000abc\u2000";
		String s4="\u205f abc ";
		String s5="\tabc\n";
		
		System.out.println(s1);
		System.out.println(s1.trim());
		System.out.println(s1.strip());
		System.out.println();
		System.out.println(s2);
		System.out.println(s2.trim());
		System.out.println(s2.strip());
		System.out.println();
		System.out.println(s3);
		System.out.println(s3.trim());
		System.out.println(s3.strip());
		System.out.println();
		System.out.println(s4);
		System.out.println(s4.trim());
		System.out.println(s4.strip());
		System.out.println();
		System.out.println(s5);
		System.out.println(s5.trim());
		System.out.println(s5.strip());
		
		
		
		
	}

}
