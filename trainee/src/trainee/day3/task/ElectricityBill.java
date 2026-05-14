package trainee.day3.task;

import java.util.Scanner;

public class ElectricityBill {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter units: ");
		int units=sc.nextInt();
		System.out.println();
		if(units>200) {
			int count=((units-200)*10)+500+800;
			System.out.println("Total payable Amount is: rupees "+count);
		}
		else if(units>100 && units<=200) {
			int count=((units-100)*8)+500;
			System.out.println("Total payable Amount is: rupees "+count);
		}
		else {
			System.out.println("Total payable Amount is: rupees "+(units*5));
		}
	}

}
