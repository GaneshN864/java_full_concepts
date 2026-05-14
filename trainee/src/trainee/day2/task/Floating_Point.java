package trainee.day2.task;

public class Floating_Point {
	public static void main(String[] args) {
		//task1
		float a=0.1F,b=0.2F,c;
		c=a*b;
		System.out.println(c); //because of the binary conversion it make the error when we converting the decimal value the binary some value are go so that it give the too long decimal value in some cases .
		c=(float)(Math.round(c*100.0)/100.0);
		System.out.println(c);
		
		//task2
		double balance=1.03;
		double deduction=0.42;
		double result=balance-deduction;
		System.out.println(result);
		
		// Manual calculation the answer will be 0.61 but the result of the java program is 0.6100000000000001
		//the difference is 0.00000000000001
		
		result= Math.round(result*100.0)/100.0;
		System.out.println(result);
	}

}
