package utility.formatter;

import java.util.Formatter;

public class Formate {
	public static void main(String[] args) {
		int age=20;
		double salary=200.0;
		char c='a';
		System.out.format("Age: %d salary : %.2f",age,salary);
		
		StringBuilder sb=new StringBuilder();
		Formatter formatter=new Formatter(sb);
		formatter.format("Age : %d", age);
		formatter.format("Salary: %.2f",salary);
		
		System.out.println(sb.toString());
		
		formatter.close();
	}

}
