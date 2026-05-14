package trainee.day3.task;

import java.util.Scanner;

public class TicketBooking {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of Ticket you want: ");
		int ticket=sc.nextInt();
		if(ticket>=5) {
			System.out.println("Number of ticket booked : "+ticket);
			System.out.println(String.format("Total amount is: %.2f",((ticket*200)-((ticket*200)*0.20))));
			System.out.println("Your Discount is 20% "+((ticket*200)*0.20));
		}
		else if(ticket>=2 && ticket<=4) {
			System.out.println("Number of ticket booked : "+ticket);
			System.out.println(String.format("Total amount is: %.2f",((ticket*200)-((ticket*200)*0.10))));
			System.out.println("Your Discount is 10% "+((ticket*200)*0.10));
			
		}
		else {
			System.out.println("Number of ticket booked : "+ticket);
			System.out.println(String.format("Total amount is: %.2f",(ticket*200.00)));
			System.out.println("no discount");
		}
	}

}
