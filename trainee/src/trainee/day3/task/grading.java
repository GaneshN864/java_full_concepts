package trainee.day3.task;

import java.util.Scanner;

public class grading {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean a=false;
		do {
			System.out.print("Enter your mark: ");
			int mark=sc.nextInt();
			if(mark<0 || mark>100){
				System.out.println("Enter correct Marks");
				a=true;
				continue;
			}
			if(mark>=90&&mark<=100) {System.out.println("A+");}
			else if(mark>=80) {System.out.println("A");}
			else if(mark>=70) {System.out.println("B");}
			else if(mark>=60) {System.out.println("C");}
			else {System.out.println("F");}
			a=false;
		}while(a);
	}

}
