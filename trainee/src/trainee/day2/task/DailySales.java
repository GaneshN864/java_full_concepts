package trainee.day2.task;

import java.util.Scanner;

public class DailySales {

	public static void main(String[] args) {
		double amount[]=new double[7];
		double count=0;
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<amount.length;i++) {
			System.out.print("Enter the day"+(i+1)+" sales amount:" );
			amount[i]=sc.nextDouble();
			System.out.println();
			count+=amount[i];
		}
		for(int i=0;i<amount.length;i++) {
			System.out.println(" Day "+(i+1)+"sales amount: " + amount[i] );
		}
		System.out.println("Total amount is "+ count);

	}

}
