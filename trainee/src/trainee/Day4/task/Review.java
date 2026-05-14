package trainee.Day4.task;

import java.util.Scanner;

public class Review {
	private int reviewId;
	private float rating;
	private String comment;
	private String reviewerName;
	public Review(int reviewId, float rating, String comment, String reviewerName) {
		super();
		this.reviewId = reviewId;
		this.rating = rating;
		this.comment = comment;
		this.reviewerName = reviewerName;
	}
	@Override
	public String toString() {
		return "Review [reviewId=" + reviewId + ", rating=" + rating + ", comment=" + comment + ", reviewerName="
				+ reviewerName + "]";
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your ID:");
		int id=sc.nextInt();
		System.out.println();
		float rating;boolean a;
		do {
		System.out.print("Enter your Rating: ");
		rating =sc.nextFloat();
		System.out.println();
		if(rating<=0 || rating>=6) {
			System.out.println("Enter correct rating");
			a=true;
			continue;
		}
		a=false;
		}while(a);
		sc.nextLine();
		System.out.print("Enter your Commonds: ");
		String command=sc.nextLine();
		System.out.println();
		System.out.print("Enter your Name");
		String name=sc.nextLine();
		System.out.println();
		
		
		Review r=new Review(id,rating,command,name);
		System.out.println(r);
	}

}
