package trainee.day3.task;

import java.util.Scanner;

public class Vehicle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String[] type= {"1.Car","2.Bike","3.Truck"};
		for(String str: type) {
			System.out.println(str);
		}
		System.out.print("Enter your type:");
		int num;
		boolean a=true;
		do {
			num=sc.nextInt();
		switch(num) {
		case 1:{
			System.out.println("type: car \nParking Charge: 50");
			a=false;
			break;
		}
		case 2:{
			System.out.println("type: Bike \nParking Charge: 20");
			a=false;
			break;
		}
		case 3:{
			System.out.println("type: Truck \nParking Charge: 100");
			a=false;
			break;
		}
		default:{
			System.out.println("Enter correct Input: ");
		}
		}}while(a);
	}

}
