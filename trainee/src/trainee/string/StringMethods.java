package trainee.string;

import java.util.Arrays;

public class StringMethods {
public static void main(String[] args) {
	String s1="aWelcome to java programming";
	System.out.println(s1.replace('e',' '));
	System.out.println(s1);
	String s2[]=s1.split("");
	System.out.println(Arrays.toString(s2));
	System.out.println(s1.length());
	   
	
	Integer a=10;
	String b=String.valueOf(a);
	System.out.println(b);
	
	
	
	
	System.out.println(s1.codePointAt(0));
	
	
	
	
}
	

}
