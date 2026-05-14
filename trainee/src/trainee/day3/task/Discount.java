package trainee.day3.task;

import java.util.Scanner;

public class Discount {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Purchase Amount: ");
		float amount=sc.nextFloat();
		if(amount>=5000) {
			System.out.println("Your Bill Amount is: "+(amount-(amount*0.10)));
		}
		else if(amount>=3000) {
			System.out.println("Your Bill Amount is: "+(amount-(amount*0.05)));
		}
		else {
			System.out.println("Your Bill Amount is: "+amount);
		}
	}

}
